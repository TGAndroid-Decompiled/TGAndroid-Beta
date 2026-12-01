package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.p;
import org.webrtc.AddIceObserver;
import org.webrtc.DataChannel;
import org.webrtc.IceCandidate;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.RTCStatsCollectorCallback;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
import org.webrtc.StatsObserver;
public final class iv2 implements ed, Continuation, OnFailureListener, ulb, pe3, vhc, wo3, lv6, SuccessContinuation, ib9, lx, ru2, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativeRunnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public iv2(g43 g43Var, CancellationSignal cancellationSignal, Executor executor, l33 l33Var) {
        this.a = (byte) 2;
        this.b = cancellationSignal;
        this.c = executor;
        this.d = l33Var;
    }

    @Override
    public final void a(long j, long j2) {
        tn3 tn3Var = (tn3) this.c;
        long[] jArr = (long[]) this.d;
        long[] jArr2 = (long[]) DictationAsr.h.get((String) this.b);
        if (jArr2 != null) {
            jArr2[0] = j;
            if (j2 > 0) {
                jArr2[1] = j2;
            }
        }
        if (j2 > 0) {
            if (tn3Var != null) {
                tn3Var.k = Math.min(1.0f, ((float) j) / ((float) j2));
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime - jArr[0] > 100) {
                jArr[0] = elapsedRealtime;
                DictationAsr.o();
            }
        }
    }

    @Override
    public final void accept(Object obj) {
        ((d37) obj).k(((jp) this.b).b, (z27) this.c, (nw6) this.d);
    }

    @Override
    public final bb6 apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 16:
                c17 c17Var = (c17) obj4;
                Handler handler = c17Var.l;
                tq6 tq6Var = new tq6(c17Var, (b07) obj3, new pk6(c17Var, (i27) obj2, (c07) obj, (byte) 11));
                dfa dfaVar = new dfa(0);
                String str = jhc.a;
                ?? obj5 = new Object();
                jhc.X(handler, new jyb(obj5, tq6Var, dfaVar, (byte) 8));
                return obj5;
            default:
                c17 c17Var2 = (c17) obj4;
                b07 b07Var = (b07) obj3;
                Handler handler2 = c17Var2.l;
                tq6 tq6Var2 = new tq6(c17Var2, b07Var, new s17(c17Var2, (r27) obj2, b07Var, (List) obj, (byte) 1));
                dfa dfaVar2 = new dfa(0);
                String str2 = jhc.a;
                ?? obj6 = new Object();
                jhc.X(handler2, new jyb(obj6, tq6Var2, dfaVar2, (byte) 8));
                return obj6;
        }
    }

    @Override
    public final void b(int i, TLObject tLObject) {
        sf3 sf3Var = (sf3) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        long d = bh3.d(tLObject);
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            fg7.s1(sf3Var.a).f0(-sf3Var.P1.id, ((Integer) arrayList.get(i3)).intValue(), d);
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj = arrayList2.get(i2);
            i2++;
            fg7.s1(sf3Var.a).f0(sf3Var.T1, ((Integer) obj).intValue(), d);
        }
    }

    public final boolean c(TLRPC.Message message) {
        p pVar = (p) this.b;
        xn5 xn5Var = (xn5) this.c;
        Activity activity = (Activity) this.d;
        if (a87.B1(message.peer_id) == pVar.m0.id && (message.action instanceof TLRPC.TL_messageActionPaymentSent)) {
            gl.d3(new s17(pVar, xn5Var, activity, message, (byte) 16));
            return true;
        }
        return false;
    }

    @Override
    public final Object call() {
        DataChannel lambda$createDataChannel$3;
        RtpTransceiver lambda$addTransceiver$29;
        Boolean lambda$getStats$32;
        RtpSender lambda$addTrack$25;
        RtpTransceiver lambda$addTransceiver$30;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        PeerConnection peerConnection = (PeerConnection) this.b;
        switch (b) {
            case 22:
                lambda$createDataChannel$3 = peerConnection.lambda$createDataChannel$3((String) obj2, (DataChannel.Init) obj);
                return lambda$createDataChannel$3;
            case 23:
            case 24:
            case 27:
            default:
                lambda$addTransceiver$30 = peerConnection.lambda$addTransceiver$30((MediaStreamTrack.MediaType) obj2, (RtpTransceiver.RtpTransceiverInit) obj);
                return lambda$addTransceiver$30;
            case 25:
                lambda$addTransceiver$29 = peerConnection.lambda$addTransceiver$29((MediaStreamTrack) obj2, (RtpTransceiver.RtpTransceiverInit) obj);
                return lambda$addTransceiver$29;
            case 26:
                lambda$getStats$32 = peerConnection.lambda$getStats$32((MediaStreamTrack) obj2, (StatsObserver) obj);
                return lambda$getStats$32;
            case 28:
                lambda$addTrack$25 = peerConnection.lambda$addTrack$25((MediaStreamTrack) obj2, (List) obj);
                return lambda$addTrack$25;
        }
    }

    @Override
    public final void f(String str, ArrayList arrayList) {
        int i;
        int i2;
        ArrayList<TLRPC.Document> arrayList2;
        int i3;
        ArrayList arrayList3;
        boolean z;
        ArrayList arrayList4;
        ArrayList arrayList5 = arrayList;
        byte b = this.a;
        int i4 = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 8:
                xx3 xx3Var = (xx3) obj3;
                ov6 ov6Var = (ov6) obj;
                ArrayList arrayList6 = xx3Var.h;
                SparseIntArray sparseIntArray = xx3Var.E;
                ArrayList arrayList7 = xx3Var.n;
                yx3 yx3Var = xx3Var.O;
                ArrayList arrayList8 = xx3Var.w;
                HashSet hashSet = xx3Var.M;
                ArrayList arrayList9 = xx3Var.s;
                if (TextUtils.equals((String) obj2, xx3Var.I)) {
                    ArrayList j = zw3.j(xx3Var.I, null);
                    for (int i5 = 0; i5 < j.size(); i5++) {
                        try {
                            ?? obj4 = new Object();
                            obj4.a = ((xw3) j.get(i5)).c.toString();
                            arrayList5.add(obj4);
                        } catch (Exception unused) {
                        }
                    }
                    xx3Var.y = 0;
                    arrayList9.clear();
                    arrayList8.clear();
                    sparseIntArray.clear();
                    arrayList7.clear();
                    int i6 = 1;
                    xx3Var.y++;
                    arrayList9.add(null);
                    arrayList8.add(0L);
                    if (yx3Var.a == 0) {
                        hashSet.clear();
                        for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                            kv6 kv6Var = (kv6) arrayList5.get(i7);
                            String str2 = kv6Var.a;
                            if (str2 != null && !str2.startsWith("animated_") && (arrayList4 = (ArrayList) xx3Var.d.get(kv6Var.a)) != null) {
                                hashSet.addAll(arrayList4);
                            }
                        }
                        arrayList8.addAll(hashSet);
                        for (int i8 = 0; i8 < hashSet.size(); i8++) {
                            arrayList9.add(null);
                        }
                        xx3Var.y = hashSet.size() + xx3Var.y;
                        i = 0;
                        i2 = 1;
                    } else {
                        HashMap hashMap = ov6Var.e0;
                        int i9 = 0;
                        while (i9 < arrayList5.size()) {
                            kv6 kv6Var2 = (kv6) arrayList5.get(i9);
                            int i10 = i4;
                            String str3 = kv6Var2.a;
                            if (str3 != null && !str3.startsWith("animated_") && (arrayList3 = (ArrayList) hashMap.get(kv6Var2.a)) != null && !arrayList3.isEmpty()) {
                                i3 = i6;
                                for (int i11 = i10; i11 < arrayList3.size(); i11++) {
                                    TLRPC.Document document = (TLRPC.Document) arrayList3.get(i11);
                                    if (document != null && !arrayList9.contains(document)) {
                                        arrayList9.add(document);
                                        xx3Var.y++;
                                    }
                                }
                            } else {
                                i3 = i6;
                            }
                            i9++;
                            i6 = i3;
                            i4 = i10;
                        }
                        i = i4;
                        i2 = i6;
                        ArrayList arrayList10 = ov6Var.t0[i];
                        int i12 = i;
                        while (i12 < arrayList5.size()) {
                            kv6 kv6Var3 = (kv6) arrayList5.get(i12);
                            String str4 = kv6Var3.a;
                            if (str4 != null && !str4.startsWith("animated_")) {
                                for (int i13 = i; i13 < arrayList10.size(); i13++) {
                                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i13);
                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                        arrayList2 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                    } else if (!stickerSetCovered.covers.isEmpty()) {
                                        arrayList2 = stickerSetCovered.covers;
                                    } else if (stickerSetCovered.cover != null) {
                                        ArrayList<TLRPC.Document> arrayList11 = new ArrayList<>();
                                        arrayList11.add(stickerSetCovered.cover);
                                        arrayList2 = arrayList11;
                                    }
                                    for (int i14 = i; i14 < arrayList2.size(); i14++) {
                                        String V = a87.V(arrayList2.get(i14), null, null);
                                        if (V != null && V.contains(kv6Var3.a)) {
                                            arrayList9.add(arrayList2.get(i14));
                                            xx3Var.y++;
                                        }
                                    }
                                }
                            }
                            i12++;
                            arrayList5 = arrayList;
                        }
                    }
                    String J3 = gl.J3((xx3Var.I + "").toLowerCase());
                    for (int i15 = i; i15 < arrayList6.size(); i15++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList6.get(i15);
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            String J32 = gl.J3((tL_messages_stickerSet.set.title + "").toLowerCase());
                            if (J32.startsWith(J3) || J32.contains(" ".concat(J3))) {
                                int size = arrayList7.size();
                                arrayList7.add(tL_messages_stickerSet);
                                sparseIntArray.put(xx3Var.y, size);
                                arrayList9.add(null);
                                xx3Var.y++;
                                arrayList9.addAll(tL_messages_stickerSet.documents);
                                xx3Var.y = tL_messages_stickerSet.documents.size() + xx3Var.y;
                            }
                        }
                    }
                    int i16 = i2;
                    if (arrayList8.size() <= i16 && arrayList9.size() <= i16) {
                        z = i16;
                    } else {
                        z = i;
                    }
                    xx3Var.x = z;
                    if (z != 0) {
                        xx3Var.y += i16;
                    } else {
                        xx3Var.L += i16;
                    }
                    xx3Var.J = xx3Var.I;
                    xx3Var.f();
                    nx3 nx3Var = yx3Var.b;
                    int i17 = nx3.q3;
                    boolean z2 = i;
                    nx3Var.F1(z2 ? 1 : 0, z2 ? 1 : 0);
                    yx3Var.f.c(z2);
                    yx3Var.e.n(z2);
                    return;
                }
                return;
            case 9:
                Runnable runnable = (Runnable) obj;
                x24 x24Var = ((w24) obj3).a;
                if (((String) obj2).equals(x24Var.w)) {
                    x24Var.x = str;
                    x24Var.n.addAll(arrayList5);
                    runnable.run();
                    return;
                }
                return;
            default:
                r34 r34Var = (r34) obj3;
                HashMap hashMap2 = (HashMap) obj2;
                Runnable runnable2 = (Runnable) obj;
                HashMap hashMap3 = r34Var.f;
                if (r34Var.x.N == r34Var.b) {
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        String str5 = ((kv6) arrayList5.get(i4)).a;
                        ArrayList arrayList12 = (ArrayList) hashMap2.get(str5);
                        if (arrayList12 != null && !arrayList12.isEmpty() && !hashMap3.containsKey(arrayList12)) {
                            hashMap3.put(arrayList12, str5);
                            r34Var.h.add(arrayList12);
                        }
                        i4++;
                    }
                    runnable2.run();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        ((jc5) this.b).e1((LaunchActivity) this.c, (yd2) this.d, view, i);
    }

    @Override
    public final ce9 i(int i, w6c w6cVar, int[] iArr) {
        ne3 ne3Var = (ne3) this.b;
        String str = (String) this.c;
        String str2 = (String) this.d;
        mr5 p = pr5.p();
        for (int i2 = 0; i2 < w6cVar.a; i2++) {
            p.c(new oe3(i, w6cVar, i2, ne3Var, iArr[i2], str, str2));
        }
        return p.f();
    }

    @Override
    public final Object n() {
        xd3 xd3Var = (xd3) this.b;
        db0 db0Var = (db0) this.c;
        ba0 ba0Var = (ba0) this.d;
        ww9 ww9Var = xd3Var.d;
        ww9Var.getClass();
        gr8 gr8Var = db0Var.c;
        String str = ba0Var.a;
        String str2 = db0Var.a;
        String c = mye.c("SQLiteEventStore");
        if (Log.isLoggable(c, 3)) {
            StringBuilder sb = new StringBuilder("Storing event with priority=");
            sb.append(gr8Var);
            sb.append(", name=");
            sb.append(str);
            sb.append(" for destination ");
            et2.w(sb, str2, c);
        }
        ((Long) ww9Var.c(new x88(ww9Var, ba0Var, db0Var, (byte) 8))).getClass();
        xd3Var.a.F(db0Var, 1, false);
        return null;
    }

    @Override
    public final void onFailure(Exception exc) {
        nx4 mx4Var;
        CancellationSignal cancellationSignal = (CancellationSignal) this.b;
        Executor executor = (Executor) this.c;
        l33 l33Var = (l33) this.d;
        exc.getClass();
        if (exc instanceof zn) {
            int statusCode = ((zn) exc).getStatusCode();
            if (statusCode == 16) {
                mx4Var = new kx4(exc.getMessage());
            } else if (v33.b.contains(Integer.valueOf(statusCode))) {
                mx4Var = new ox4(exc.getMessage());
            } else {
                mx4Var = new mx4("Get digital credential failed, failure: " + exc, (byte) 2);
            }
        } else {
            mx4Var = new mx4("Get digital credential failed, failure: " + exc, (byte) 2);
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (j43.a(cancellationSignal)) {
            return;
        }
        executor.execute(new f43(l33Var, mx4Var, (byte) 0));
    }

    @Override
    public final void r(hd hdVar, int i) {
        String str;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ContactsActivity contactsActivity = (ContactsActivity) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (editTextBoldCursor != null) {
                    str = editTextBoldCursor.getText().toString();
                } else {
                    str = "0";
                }
                contactsActivity.g0(user, false, str);
                return;
            case 3:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                dataSettingsActivity.getClass();
                vja.e0 = (String) obj2;
                vja.x();
                vja.a = false;
                dataSettingsActivity.r0(dataSettingsActivity.n);
                iq5.z().e(new h83(dataSettingsActivity, (byte) 2));
                ((AlertDialog$Builder) obj).a.M0.run();
                return;
            case 11:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) obj;
                gl.u1(editTextBoldCursor2);
                ((AlertDialog$Builder) obj2).a.M0.run();
                ig4 ig4Var = ((gg4) obj3).F.c;
                ig4Var.d.title = editTextBoldCursor2.getText().toString();
                ig4Var.h0(true);
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = ig4Var.d;
                if (ig4Var.F != 0) {
                    ig4Var.getConnectionsManager().cancelRequest(ig4Var.F, true);
                    ig4Var.F = 0;
                }
                TL_chatlists.TL_chatlists_editExportedInvite tL_chatlists_editExportedInvite = new TL_chatlists.TL_chatlists_editExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_editExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                tL_inputChatlistDialogFilter.filter_id = ig4Var.c.a;
                tL_chatlists_editExportedInvite.slug = ig4Var.d0();
                tL_chatlists_editExportedInvite.revoked = tL_exportedChatlistInvite.revoked;
                tL_chatlists_editExportedInvite.flags |= 2;
                tL_chatlists_editExportedInvite.title = tL_exportedChatlistInvite.title;
                ig4Var.F = ig4Var.getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new tf4(ig4Var, (byte) 0));
                shc shcVar = ig4Var.y;
                if (shcVar != null) {
                    shcVar.a(tL_exportedChatlistInvite);
                    return;
                }
                return;
            case 14:
                EditTextBoldCursor editTextBoldCursor3 = (EditTextBoldCursor) obj;
                gl.u1(editTextBoldCursor3);
                ((lb5) obj3).b.P2.z(editTextBoldCursor3.getText().toString());
                ((AlertDialog$Builder) obj2).a.M0.run();
                return;
            case 15:
                p76 p76Var = (p76) obj3;
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.User user2 = (TLRPC.User) obj2;
                p76Var.dismiss();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i2);
                    fg7.s1(p76Var.a).a4(chat, false);
                    fg7.s1(p76Var.a).d0(chat.id, user2);
                }
                return;
            case 19:
                w47 w47Var = (w47) obj3;
                TLRPC.User user3 = (TLRPC.User) obj2;
                ((boolean[]) obj)[0] = true;
                if (user3 != null) {
                    fg7.s1(w47Var.f).X3.edit().putBoolean("inlinegeo_" + user3.id, true).commit();
                    w47Var.G();
                    return;
                }
                return;
            default:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj3;
                notificationsSettingsActivity.getClass();
                notificationsSettingsActivity.presentFragment(new NotificationsCustomSettingsActivity(-1, (ArrayList) obj2, (ArrayList) obj, false));
                return;
        }
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        PeerConnection peerConnection = (PeerConnection) this.b;
        switch (b) {
            case 23:
                peerConnection.lambda$getStats$37((RtpReceiver) obj2, (RTCStatsCollectorCallback) obj);
                return;
            case 24:
                peerConnection.lambda$getStats$35((RtpSender) obj2, (RTCStatsCollectorCallback) obj);
                return;
            default:
                peerConnection.lambda$addIceCandidate$14((IceCandidate) obj2, (AddIceObserver) obj);
                return;
        }
    }

    @Override
    public final Task then(Object obj) {
        String d;
        FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.b;
        String str = (String) this.c;
        w20 w20Var = (w20) this.d;
        String str2 = (String) obj;
        tn4 c = FirebaseMessaging.c(firebaseMessaging.b);
        ik4 ik4Var = firebaseMessaging.a;
        ik4Var.a();
        if ("[DEFAULT]".equals(ik4Var.b)) {
            d = "";
        } else {
            d = ik4Var.d();
        }
        String a = firebaseMessaging.i.a();
        synchronized (c) {
            String b = w20.b(System.currentTimeMillis(), str2, a);
            if (b != null) {
                SharedPreferences.Editor edit = c.a.edit();
                edit.putString(d + "|T|" + str + "|*", b);
                edit.commit();
            }
        }
        if (firebaseMessaging.d.o() || w20Var == null || !str2.equals((String) w20Var.b)) {
            ik4 ik4Var2 = firebaseMessaging.a;
            ik4Var2.a();
            String str3 = ik4Var2.b;
            if ("[DEFAULT]".equals(str3)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                    ik4Var2.a();
                    sb.append(str3);
                    Log.d("FirebaseMessaging", sb.toString());
                }
                boolean o = firebaseMessaging.d.o();
                Intent intent = new Intent();
                intent.putExtra("token", str2);
                if (o) {
                    intent.setAction("com.google.firebase.messaging.FCM_REGISTERED");
                } else {
                    intent.setAction("com.google.firebase.messaging.NEW_TOKEN");
                }
                new u07(firebaseMessaging.b, (byte) 1).P(intent);
            }
        }
        return Tasks.forResult(str2);
    }

    public iv2(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public iv2(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }

    @Override
    public final void H(View view, float f, float f2) {
    }

    @Override
    public final Object then(Task task) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.b;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
        CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.d;
        if (task.isSuccessful()) {
            taskCompletionSource.trySetResult(task.getResult());
        } else if (task.getException() != null) {
            taskCompletionSource.trySetException(task.getException());
        } else if (atomicBoolean.getAndSet(true)) {
            cancellationTokenSource.cancel();
        }
        return Tasks.forResult(null);
    }
}
