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
public final class bw2 implements md, Continuation, OnFailureListener, nmb, if3, sic, pp3, dw6, SuccessContinuation, ac9, yx, kv2, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativeRunnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public bw2(z43 z43Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var) {
        this.a = (byte) 2;
        this.b = cancellationSignal;
        this.c = executor;
        this.d = e43Var;
    }

    @Override
    public final void a(long j, long j2) {
        lo3 lo3Var = (lo3) this.c;
        long[] jArr = (long[]) this.d;
        long[] jArr2 = (long[]) DictationAsr.i.get((String) this.b);
        if (jArr2 != null) {
            jArr2[0] = j;
            if (j2 > 0) {
                jArr2[1] = j2;
            }
        }
        if (j2 > 0) {
            if (lo3Var != null) {
                lo3Var.k = Math.min(1.0f, ((float) j) / ((float) j2));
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
        ((v37) obj).k(((wp) this.b).b, (r37) this.c, (fx6) this.d);
    }

    @Override
    public final ub6 apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 16:
                u17 u17Var = (u17) obj4;
                Handler handler = u17Var.l;
                lr6 lr6Var = new lr6(u17Var, (t07) obj3, new il6(u17Var, (a37) obj2, (u07) obj, (byte) 11));
                sfa sfaVar = new sfa(0);
                String str = gic.a;
                ?? obj5 = new Object();
                gic.X(handler, new tyb((Object) obj5, lr6Var, sfaVar, (byte) 9));
                return obj5;
            default:
                u17 u17Var2 = (u17) obj4;
                t07 t07Var = (t07) obj3;
                Handler handler2 = u17Var2.l;
                lr6 lr6Var2 = new lr6(u17Var2, t07Var, new k27(u17Var2, (j37) obj2, t07Var, (List) obj, (byte) 1));
                sfa sfaVar2 = new sfa(0);
                String str2 = gic.a;
                ?? obj6 = new Object();
                gic.X(handler2, new tyb((Object) obj6, lr6Var2, sfaVar2, (byte) 9));
                return obj6;
        }
    }

    @Override
    public final void b(String str, ArrayList arrayList) {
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
                qy3 qy3Var = (qy3) obj3;
                gw6 gw6Var = (gw6) obj;
                ArrayList arrayList6 = qy3Var.h;
                SparseIntArray sparseIntArray = qy3Var.E;
                ArrayList arrayList7 = qy3Var.n;
                ry3 ry3Var = qy3Var.O;
                ArrayList arrayList8 = qy3Var.w;
                HashSet hashSet = qy3Var.M;
                ArrayList arrayList9 = qy3Var.s;
                if (TextUtils.equals((String) obj2, qy3Var.I)) {
                    ArrayList j = sx3.j(qy3Var.I, null);
                    for (int i5 = 0; i5 < j.size(); i5++) {
                        try {
                            ?? obj4 = new Object();
                            obj4.a = ((qx3) j.get(i5)).c.toString();
                            arrayList5.add(obj4);
                        } catch (Exception unused) {
                        }
                    }
                    qy3Var.y = 0;
                    arrayList9.clear();
                    arrayList8.clear();
                    sparseIntArray.clear();
                    arrayList7.clear();
                    int i6 = 1;
                    qy3Var.y++;
                    arrayList9.add(null);
                    arrayList8.add(0L);
                    if (ry3Var.a == 0) {
                        hashSet.clear();
                        for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                            cw6 cw6Var = (cw6) arrayList5.get(i7);
                            String str2 = cw6Var.a;
                            if (str2 != null && !str2.startsWith("animated_") && (arrayList4 = (ArrayList) qy3Var.d.get(cw6Var.a)) != null) {
                                hashSet.addAll(arrayList4);
                            }
                        }
                        arrayList8.addAll(hashSet);
                        for (int i8 = 0; i8 < hashSet.size(); i8++) {
                            arrayList9.add(null);
                        }
                        qy3Var.y = hashSet.size() + qy3Var.y;
                        i = 0;
                        i2 = 1;
                    } else {
                        HashMap hashMap = gw6Var.e0;
                        int i9 = 0;
                        while (i9 < arrayList5.size()) {
                            cw6 cw6Var2 = (cw6) arrayList5.get(i9);
                            int i10 = i4;
                            String str3 = cw6Var2.a;
                            if (str3 != null && !str3.startsWith("animated_") && (arrayList3 = (ArrayList) hashMap.get(cw6Var2.a)) != null && !arrayList3.isEmpty()) {
                                i3 = i6;
                                for (int i11 = i10; i11 < arrayList3.size(); i11++) {
                                    TLRPC.Document document = (TLRPC.Document) arrayList3.get(i11);
                                    if (document != null && !arrayList9.contains(document)) {
                                        arrayList9.add(document);
                                        qy3Var.y++;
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
                        ArrayList arrayList10 = gw6Var.t0[i];
                        int i12 = i;
                        while (i12 < arrayList5.size()) {
                            cw6 cw6Var3 = (cw6) arrayList5.get(i12);
                            String str4 = cw6Var3.a;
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
                                        String V = s87.V(arrayList2.get(i14), null, null);
                                        if (V != null && V.contains(cw6Var3.a)) {
                                            arrayList9.add(arrayList2.get(i14));
                                            qy3Var.y++;
                                        }
                                    }
                                }
                            }
                            i12++;
                            arrayList5 = arrayList;
                        }
                    }
                    String J3 = ol.J3((qy3Var.I + "").toLowerCase());
                    for (int i15 = i; i15 < arrayList6.size(); i15++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList6.get(i15);
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            String J32 = ol.J3((tL_messages_stickerSet.set.title + "").toLowerCase());
                            if (J32.startsWith(J3) || J32.contains(" ".concat(J3))) {
                                int size = arrayList7.size();
                                arrayList7.add(tL_messages_stickerSet);
                                sparseIntArray.put(qy3Var.y, size);
                                arrayList9.add(null);
                                qy3Var.y++;
                                arrayList9.addAll(tL_messages_stickerSet.documents);
                                qy3Var.y = tL_messages_stickerSet.documents.size() + qy3Var.y;
                            }
                        }
                    }
                    int i16 = i2;
                    if (arrayList8.size() <= i16 && arrayList9.size() <= i16) {
                        z = i16;
                    } else {
                        z = i;
                    }
                    qy3Var.x = z;
                    if (z != 0) {
                        qy3Var.y += i16;
                    } else {
                        qy3Var.L += i16;
                    }
                    qy3Var.J = qy3Var.I;
                    qy3Var.f();
                    hy3 hy3Var = ry3Var.b;
                    int i17 = hy3.q3;
                    boolean z2 = i;
                    hy3Var.G1(z2 ? 1 : 0, z2 ? 1 : 0);
                    ry3Var.f.c(z2);
                    ry3Var.e.n(z2);
                    return;
                }
                return;
            case 9:
                Runnable runnable = (Runnable) obj;
                r34 r34Var = ((q34) obj3).a;
                if (((String) obj2).equals(r34Var.w)) {
                    r34Var.x = str;
                    r34Var.n.addAll(arrayList5);
                    runnable.run();
                    return;
                }
                return;
            default:
                l44 l44Var = (l44) obj3;
                HashMap hashMap2 = (HashMap) obj2;
                Runnable runnable2 = (Runnable) obj;
                HashMap hashMap3 = l44Var.f;
                if (l44Var.x.N == l44Var.b) {
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        String str5 = ((cw6) arrayList5.get(i4)).a;
                        ArrayList arrayList12 = (ArrayList) hashMap2.get(str5);
                        if (arrayList12 != null && !arrayList12.isEmpty() && !hashMap3.containsKey(arrayList12)) {
                            hashMap3.put(arrayList12, str5);
                            l44Var.h.add(arrayList12);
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
    public final void c(int i, TLObject tLObject) {
        lg3 lg3Var = (lg3) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        long d = uh3.d(tLObject);
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            yg7.s1(lg3Var.a).f0(-lg3Var.P1.id, ((Integer) arrayList.get(i3)).intValue(), d);
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj = arrayList2.get(i2);
            i2++;
            yg7.s1(lg3Var.a).f0(lg3Var.T1, ((Integer) obj).intValue(), d);
        }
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

    public final boolean d(TLRPC.Message message) {
        p pVar = (p) this.b;
        qo5 qo5Var = (qo5) this.c;
        Activity activity = (Activity) this.d;
        if (s87.B1(message.peer_id) == pVar.m0.id && (message.action instanceof TLRPC.TL_messageActionPaymentSent)) {
            ol.d3(new k27(pVar, qo5Var, activity, message, (byte) 16));
            return true;
        }
        return false;
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        ((dd5) this.b).e1((LaunchActivity) this.c, (le2) this.d, view, i);
    }

    @Override
    public final se9 l(int i, q7c q7cVar, int[] iArr) {
        gf3 gf3Var = (gf3) this.b;
        String str = (String) this.c;
        String str2 = (String) this.d;
        fs5 p = is5.p();
        for (int i2 = 0; i2 < q7cVar.a; i2++) {
            p.c(new hf3(i, q7cVar, i2, gf3Var, iArr[i2], str, str2));
        }
        return p.f();
    }

    @Override
    public final Object m() {
        qe3 qe3Var = (qe3) this.b;
        qb0 qb0Var = (qb0) this.c;
        oa0 oa0Var = (oa0) this.d;
        mx9 mx9Var = qe3Var.d;
        mx9Var.getClass();
        vr8 vr8Var = qb0Var.c;
        String str = oa0Var.a;
        String str2 = qb0Var.a;
        String c = kze.c("SQLiteEventStore");
        if (Log.isLoggable(c, 3)) {
            Log.d(c, "Storing event with priority=" + vr8Var + ", name=" + str + " for destination " + str2);
        }
        ((Long) mx9Var.c(new n98(mx9Var, oa0Var, qb0Var, (byte) 8))).getClass();
        qe3Var.a.F(qb0Var, 1, false);
        return null;
    }

    @Override
    public final void n(pd pdVar, int i) {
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
                contactsActivity.h0(user, false, str);
                return;
            case 3:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                dataSettingsActivity.getClass();
                lka.d0 = (String) obj2;
                lka.x();
                lka.a = false;
                dataSettingsActivity.s0(dataSettingsActivity.n);
                br5.z().e(new a93(dataSettingsActivity, (byte) 2));
                ((AlertDialog$Builder) obj).a.M0.run();
                return;
            case 11:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) obj;
                ol.u1(editTextBoldCursor2);
                ((AlertDialog$Builder) obj2).a.M0.run();
                ch4 ch4Var = ((ah4) obj3).F.c;
                ch4Var.d.title = editTextBoldCursor2.getText().toString();
                ch4Var.i0(true);
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = ch4Var.d;
                if (ch4Var.F != 0) {
                    ch4Var.getConnectionsManager().cancelRequest(ch4Var.F, true);
                    ch4Var.F = 0;
                }
                TL_chatlists.TL_chatlists_editExportedInvite tL_chatlists_editExportedInvite = new TL_chatlists.TL_chatlists_editExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_editExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                tL_inputChatlistDialogFilter.filter_id = ch4Var.c.a;
                tL_chatlists_editExportedInvite.slug = ch4Var.e0();
                tL_chatlists_editExportedInvite.revoked = tL_exportedChatlistInvite.revoked;
                tL_chatlists_editExportedInvite.flags |= 2;
                tL_chatlists_editExportedInvite.title = tL_exportedChatlistInvite.title;
                ch4Var.F = ch4Var.getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new ng4(ch4Var, (byte) 0));
                pic picVar = ch4Var.y;
                if (picVar != null) {
                    picVar.a(tL_exportedChatlistInvite);
                    return;
                }
                return;
            case 14:
                EditTextBoldCursor editTextBoldCursor3 = (EditTextBoldCursor) obj;
                ol.u1(editTextBoldCursor3);
                ((ec5) obj3).b.P2.z(editTextBoldCursor3.getText().toString());
                ((AlertDialog$Builder) obj2).a.M0.run();
                return;
            case 15:
                i86 i86Var = (i86) obj3;
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.User user2 = (TLRPC.User) obj2;
                i86Var.dismiss();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i2);
                    yg7.s1(i86Var.a).Z3(chat, false);
                    yg7.s1(i86Var.a).d0(chat.id, user2);
                }
                return;
            case 19:
                o57 o57Var = (o57) obj3;
                TLRPC.User user3 = (TLRPC.User) obj2;
                ((boolean[]) obj)[0] = true;
                if (user3 != null) {
                    yg7.s1(o57Var.f).X3.edit().putBoolean("inlinegeo_" + user3.id, true).commit();
                    o57Var.G();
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
    public final void onFailure(Exception exc) {
        gy4 fy4Var;
        CancellationSignal cancellationSignal = (CancellationSignal) this.b;
        Executor executor = (Executor) this.c;
        e43 e43Var = (e43) this.d;
        exc.getClass();
        if (exc instanceof no) {
            int statusCode = ((no) exc).getStatusCode();
            if (statusCode == 16) {
                fy4Var = new dy4(exc.getMessage());
            } else if (o43.b.contains(Integer.valueOf(statusCode))) {
                fy4Var = new hy4(exc.getMessage());
            } else {
                fy4Var = new fy4("Get digital credential failed, failure: " + exc, (byte) 2);
            }
        } else {
            fy4Var = new fy4("Get digital credential failed, failure: " + exc, (byte) 2);
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (c53.a(cancellationSignal)) {
            return;
        }
        executor.execute(new y43(e43Var, fy4Var, (byte) 0));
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
        j30 j30Var = (j30) this.d;
        String str2 = (String) obj;
        fw8 c = FirebaseMessaging.c(firebaseMessaging.b);
        bl4 bl4Var = firebaseMessaging.a;
        bl4Var.a();
        if ("[DEFAULT]".equals(bl4Var.b)) {
            d = "";
        } else {
            d = bl4Var.d();
        }
        String a = firebaseMessaging.i.a();
        synchronized (c) {
            String b = j30.b(System.currentTimeMillis(), str2, a);
            if (b != null) {
                SharedPreferences.Editor edit = ((SharedPreferences) c.b).edit();
                edit.putString(d + "|T|" + str + "|*", b);
                edit.commit();
            }
        }
        if (firebaseMessaging.d.r() || j30Var == null || !str2.equals((String) j30Var.b)) {
            bl4 bl4Var2 = firebaseMessaging.a;
            bl4Var2.a();
            String str3 = bl4Var2.b;
            if ("[DEFAULT]".equals(str3)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                    bl4Var2.a();
                    sb.append(str3);
                    Log.d("FirebaseMessaging", sb.toString());
                }
                boolean r = firebaseMessaging.d.r();
                Intent intent = new Intent();
                intent.putExtra("token", str2);
                if (r) {
                    intent.setAction("com.google.firebase.messaging.FCM_REGISTERED");
                } else {
                    intent.setAction("com.google.firebase.messaging.NEW_TOKEN");
                }
                new m17(firebaseMessaging.b, (byte) 1).O(intent);
            }
        }
        return Tasks.forResult(str2);
    }

    public bw2(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public bw2(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }

    @Override
    public final void J(View view, float f, float f2) {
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
