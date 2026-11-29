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
public final class kv2 implements fe, Continuation, OnFailureListener, sjb, re3, ufc, wo3, fu6, SuccessContinuation, j99, ny, tu2, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativeRunnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public kv2(h43 h43Var, CancellationSignal cancellationSignal, Executor executor, o33 o33Var) {
        this.a = (byte) 2;
        this.b = cancellationSignal;
        this.c = executor;
        this.d = o33Var;
    }

    @Override
    public final void a(long j, long j2) {
        un3 un3Var = (un3) this.c;
        long[] jArr = (long[]) this.d;
        long[] jArr2 = (long[]) DictationAsr.h.get((String) this.b);
        if (jArr2 != null) {
            jArr2[0] = j;
            if (j2 > 0) {
                jArr2[1] = j2;
            }
        }
        if (j2 > 0) {
            if (un3Var != null) {
                un3Var.k = Math.min(1.0f, ((float) j) / ((float) j2));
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
        ((w17) obj).k(((kq) this.b).b, (s17) this.c, (hv6) this.d);
    }

    @Override
    public final v96 apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 16:
                vz6 vz6Var = (vz6) obj4;
                Handler handler = vz6Var.l;
                mp6 mp6Var = new mp6(vz6Var, (uy6) obj3, new aj6(vz6Var, (c17) obj2, (vy6) obj, (byte) 12));
                zca zcaVar = new zca(0);
                String str = ifc.a;
                ?? obj5 = new Object();
                ifc.X(handler, new c9c(obj5, mp6Var, zcaVar, (byte) 3));
                return obj5;
            default:
                vz6 vz6Var2 = (vz6) obj4;
                uy6 uy6Var = (uy6) obj3;
                Handler handler2 = vz6Var2.l;
                mp6 mp6Var2 = new mp6(vz6Var2, uy6Var, new l07(vz6Var2, (k17) obj2, uy6Var, (List) obj, (byte) 1));
                zca zcaVar2 = new zca(0);
                String str2 = ifc.a;
                ?? obj6 = new Object();
                ifc.X(handler2, new c9c(obj6, mp6Var2, zcaVar2, (byte) 3));
                return obj6;
        }
    }

    @Override
    public final void b(int i, TLObject tLObject) {
        vf3 vf3Var = (vf3) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        long d = fh3.d(tLObject);
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            ye7.t1(vf3Var.a).f0(-vf3Var.T1.id, ((Integer) arrayList.get(i3)).intValue(), d);
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj = arrayList2.get(i2);
            i2++;
            ye7.t1(vf3Var.a).f0(vf3Var.X1, ((Integer) obj).intValue(), d);
        }
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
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
                tx3 tx3Var = (tx3) obj3;
                iu6 iu6Var = (iu6) obj;
                ArrayList arrayList6 = tx3Var.h;
                SparseIntArray sparseIntArray = tx3Var.E;
                ArrayList arrayList7 = tx3Var.n;
                ux3 ux3Var = tx3Var.O;
                ArrayList arrayList8 = tx3Var.w;
                HashSet hashSet = tx3Var.M;
                ArrayList arrayList9 = tx3Var.s;
                if (TextUtils.equals((String) obj2, tx3Var.I)) {
                    ArrayList j = uw3.j(tx3Var.I, null);
                    for (int i5 = 0; i5 < j.size(); i5++) {
                        try {
                            ?? obj4 = new Object();
                            obj4.a = ((sw3) j.get(i5)).c.toString();
                            arrayList5.add(obj4);
                        } catch (Exception unused) {
                        }
                    }
                    tx3Var.y = 0;
                    arrayList9.clear();
                    arrayList8.clear();
                    sparseIntArray.clear();
                    arrayList7.clear();
                    int i6 = 1;
                    tx3Var.y++;
                    arrayList9.add(null);
                    arrayList8.add(0L);
                    if (ux3Var.a == 0) {
                        hashSet.clear();
                        for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                            eu6 eu6Var = (eu6) arrayList5.get(i7);
                            String str2 = eu6Var.a;
                            if (str2 != null && !str2.startsWith("animated_") && (arrayList4 = (ArrayList) tx3Var.d.get(eu6Var.a)) != null) {
                                hashSet.addAll(arrayList4);
                            }
                        }
                        arrayList8.addAll(hashSet);
                        for (int i8 = 0; i8 < hashSet.size(); i8++) {
                            arrayList9.add(null);
                        }
                        tx3Var.y = hashSet.size() + tx3Var.y;
                        i = 0;
                        i2 = 1;
                    } else {
                        HashMap hashMap = iu6Var.e0;
                        int i9 = 0;
                        while (i9 < arrayList5.size()) {
                            eu6 eu6Var2 = (eu6) arrayList5.get(i9);
                            int i10 = i4;
                            String str3 = eu6Var2.a;
                            if (str3 != null && !str3.startsWith("animated_") && (arrayList3 = (ArrayList) hashMap.get(eu6Var2.a)) != null && !arrayList3.isEmpty()) {
                                i3 = i6;
                                for (int i11 = i10; i11 < arrayList3.size(); i11++) {
                                    TLRPC.Document document = (TLRPC.Document) arrayList3.get(i11);
                                    if (document != null && !arrayList9.contains(document)) {
                                        arrayList9.add(document);
                                        tx3Var.y++;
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
                        ArrayList arrayList10 = iu6Var.t0[i];
                        int i12 = i;
                        while (i12 < arrayList5.size()) {
                            eu6 eu6Var3 = (eu6) arrayList5.get(i12);
                            String str4 = eu6Var3.a;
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
                                        String V = s67.V(arrayList2.get(i14), null, null);
                                        if (V != null && V.contains(eu6Var3.a)) {
                                            arrayList9.add(arrayList2.get(i14));
                                            tx3Var.y++;
                                        }
                                    }
                                }
                            }
                            i12++;
                            arrayList5 = arrayList;
                        }
                    }
                    String I3 = hm.I3((tx3Var.I + "").toLowerCase());
                    for (int i15 = i; i15 < arrayList6.size(); i15++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList6.get(i15);
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            String I32 = hm.I3((tL_messages_stickerSet.set.title + "").toLowerCase());
                            if (I32.startsWith(I3) || I32.contains(" ".concat(I3))) {
                                int size = arrayList7.size();
                                arrayList7.add(tL_messages_stickerSet);
                                sparseIntArray.put(tx3Var.y, size);
                                arrayList9.add(null);
                                tx3Var.y++;
                                arrayList9.addAll(tL_messages_stickerSet.documents);
                                tx3Var.y = tL_messages_stickerSet.documents.size() + tx3Var.y;
                            }
                        }
                    }
                    int i16 = i2;
                    if (arrayList8.size() <= i16 && arrayList9.size() <= i16) {
                        z = i16;
                    } else {
                        z = i;
                    }
                    tx3Var.x = z;
                    if (z != 0) {
                        tx3Var.y += i16;
                    } else {
                        tx3Var.L += i16;
                    }
                    tx3Var.J = tx3Var.I;
                    tx3Var.f();
                    jx3 jx3Var = ux3Var.b;
                    int i17 = jx3.q3;
                    boolean z2 = i;
                    jx3Var.B1(z2 ? 1 : 0, z2 ? 1 : 0);
                    ux3Var.f.c(z2);
                    ux3Var.e.n(z2);
                    return;
                }
                return;
            case 9:
                Runnable runnable = (Runnable) obj;
                t24 t24Var = ((s24) obj3).a;
                if (((String) obj2).equals(t24Var.w)) {
                    t24Var.x = str;
                    t24Var.n.addAll(arrayList5);
                    runnable.run();
                    return;
                }
                return;
            default:
                n34 n34Var = (n34) obj3;
                HashMap hashMap2 = (HashMap) obj2;
                Runnable runnable2 = (Runnable) obj;
                HashMap hashMap3 = n34Var.f;
                if (n34Var.x.N == n34Var.b) {
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        String str5 = ((eu6) arrayList5.get(i4)).a;
                        ArrayList arrayList12 = (ArrayList) hashMap2.get(str5);
                        if (arrayList12 != null && !arrayList12.isEmpty() && !hashMap3.containsKey(arrayList12)) {
                            hashMap3.put(arrayList12, str5);
                            n34Var.h.add(arrayList12);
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
        qm5 qm5Var = (qm5) this.c;
        Activity activity = (Activity) this.d;
        if (s67.B1(message.peer_id) == pVar.m0.id && (message.action instanceof TLRPC.TL_messageActionPaymentSent)) {
            hm.c3(new l07(pVar, qm5Var, activity, message, (byte) 15));
            return true;
        }
        return false;
    }

    @Override
    public final bc9 f(int i, u4c u4cVar, int[] iArr) {
        pe3 pe3Var = (pe3) this.b;
        String str = (String) this.c;
        String str2 = (String) this.d;
        hq5 p = kq5.p();
        for (int i2 = 0; i2 < u4cVar.a; i2++) {
            p.c(new qe3(i, u4cVar, i2, pe3Var, iArr[i2], str, str2));
        }
        return p.f();
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        ((db5) this.b).k1((LaunchActivity) this.c, (be2) this.d, view, i);
    }

    @Override
    public final Object k() {
        zd3 zd3Var = (zd3) this.b;
        tb0 tb0Var = (tb0) this.c;
        ra0 ra0Var = (ra0) this.d;
        wu9 wu9Var = zd3Var.d;
        wu9Var.getClass();
        dp8 dp8Var = tb0Var.c;
        String str = ra0Var.a;
        String str2 = tb0Var.a;
        String c = zve.c("SQLiteEventStore");
        if (Log.isLoggable(c, 3)) {
            StringBuilder sb = new StringBuilder("Storing event with priority=");
            sb.append(dp8Var);
            sb.append(", name=");
            sb.append(str);
            sb.append(" for destination ");
            ht2.x(sb, str2, c);
        }
        ((Long) wu9Var.c(new w68(wu9Var, ra0Var, tb0Var, (byte) 8))).getClass();
        zd3Var.a.E(tb0Var, 1, false);
        return null;
    }

    @Override
    public final void onFailure(Exception exc) {
        qw4 pw4Var;
        CancellationSignal cancellationSignal = (CancellationSignal) this.b;
        Executor executor = (Executor) this.c;
        o33 o33Var = (o33) this.d;
        exc.getClass();
        if (exc instanceof bp) {
            int statusCode = ((bp) exc).getStatusCode();
            if (statusCode == 16) {
                pw4Var = new nw4(exc.getMessage());
            } else if (x33.b.contains(Integer.valueOf(statusCode))) {
                pw4Var = new rw4(exc.getMessage());
            } else {
                pw4Var = new pw4("Get digital credential failed, failure: " + exc, (byte) 2);
            }
        } else {
            pw4Var = new pw4("Get digital credential failed, failure: " + exc, (byte) 2);
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (k43.a(cancellationSignal)) {
            return;
        }
        executor.execute(new g43(o33Var, pw4Var, (byte) 0));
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
        m30 m30Var = (m30) this.d;
        String str2 = (String) obj;
        ha9 c = FirebaseMessaging.c(firebaseMessaging.b);
        oj4 oj4Var = firebaseMessaging.a;
        oj4Var.a();
        if ("[DEFAULT]".equals(oj4Var.b)) {
            d = "";
        } else {
            d = oj4Var.d();
        }
        String a = firebaseMessaging.i.a();
        synchronized (c) {
            String b = m30.b(System.currentTimeMillis(), str2, a);
            if (b != null) {
                SharedPreferences.Editor edit = ((SharedPreferences) c.b).edit();
                edit.putString(d + "|T|" + str + "|*", b);
                edit.commit();
            }
        }
        if (firebaseMessaging.d.r() || m30Var == null || !str2.equals((String) m30Var.b)) {
            oj4 oj4Var2 = firebaseMessaging.a;
            oj4Var2.a();
            String str3 = oj4Var2.b;
            if ("[DEFAULT]".equals(str3)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                    oj4Var2.a();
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
                new nz6(firebaseMessaging.b, (byte) 1).E(intent);
            }
        }
        return Tasks.forResult(str2);
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void v(ie ieVar, int i) {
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
                rha.e0 = (String) obj2;
                rha.x();
                rha.a = false;
                dataSettingsActivity.s0(dataSettingsActivity.n);
                dp5.z().e(new j83(dataSettingsActivity, (byte) 2));
                ((AlertDialog$Builder) obj).a.M0.run();
                return;
            case 11:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) obj;
                hm.t1(editTextBoldCursor2);
                ((AlertDialog$Builder) obj2).a.M0.run();
                nf4 nf4Var = ((lf4) obj3).F.c;
                nf4Var.d.title = editTextBoldCursor2.getText().toString();
                nf4Var.i0(true);
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = nf4Var.d;
                if (nf4Var.F != 0) {
                    nf4Var.getConnectionsManager().cancelRequest(nf4Var.F, true);
                    nf4Var.F = 0;
                }
                TL_chatlists.TL_chatlists_editExportedInvite tL_chatlists_editExportedInvite = new TL_chatlists.TL_chatlists_editExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_editExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                tL_inputChatlistDialogFilter.filter_id = nf4Var.c.a;
                tL_chatlists_editExportedInvite.slug = nf4Var.e0();
                tL_chatlists_editExportedInvite.revoked = tL_exportedChatlistInvite.revoked;
                tL_chatlists_editExportedInvite.flags |= 2;
                tL_chatlists_editExportedInvite.title = tL_exportedChatlistInvite.title;
                nf4Var.F = nf4Var.getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new ye4(nf4Var, (byte) 0));
                rfc rfcVar = nf4Var.y;
                if (rfcVar != null) {
                    rfcVar.a(tL_exportedChatlistInvite);
                    return;
                }
                return;
            case 14:
                EditTextBoldCursor editTextBoldCursor3 = (EditTextBoldCursor) obj;
                hm.t1(editTextBoldCursor3);
                ((ea5) obj3).b.T2.z(editTextBoldCursor3.getText().toString());
                ((AlertDialog$Builder) obj2).a.M0.run();
                return;
            case 15:
                j66 j66Var = (j66) obj3;
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.User user2 = (TLRPC.User) obj2;
                j66Var.dismiss();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i2);
                    ye7.t1(j66Var.a).b4(chat, false);
                    ye7.t1(j66Var.a).d0(chat.id, user2);
                }
                return;
            case 19:
                p37 p37Var = (p37) obj3;
                TLRPC.User user3 = (TLRPC.User) obj2;
                ((boolean[]) obj)[0] = true;
                if (user3 != null) {
                    ye7.t1(p37Var.f).X3.edit().putBoolean("inlinegeo_" + user3.id, true).commit();
                    p37Var.G();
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

    public kv2(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public kv2(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }

    @Override
    public final void r(View view, float f, float f2) {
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
