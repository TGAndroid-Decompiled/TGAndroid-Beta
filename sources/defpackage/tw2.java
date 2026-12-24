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
import org.telegram.tlgen.TLMethod_chatlists_editExportedInvite;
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
public final class tw2 implements vd, Continuation, OnFailureListener, ftb, bg3, fqc, qq3, rz6, SuccessContinuation, qh9, ky, cw2, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativeRunnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public tw2(q53 q53Var, CancellationSignal cancellationSignal, Executor executor, w43 w43Var) {
        this.a = (byte) 2;
        this.b = cancellationSignal;
        this.c = executor;
        this.d = w43Var;
    }

    @Override
    public final void a(long j, long j2) {
        np3 np3Var = (np3) this.c;
        long[] jArr = (long[]) this.d;
        long[] jArr2 = (long[]) DictationAsr.i.get((String) this.b);
        if (jArr2 != null) {
            jArr2[0] = j;
            if (j2 > 0) {
                jArr2[1] = j2;
            }
        }
        if (j2 > 0) {
            if (np3Var != null) {
                np3Var.n = Math.min(1.0f, ((float) j) / ((float) j2));
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime - jArr[0] > 100) {
                jArr[0] = elapsedRealtime;
                DictationAsr.v();
            }
        }
    }

    @Override
    public final void accept(Object obj) {
        ((j77) obj).k(((kq) this.b).b, (f77) this.c, (t07) this.d);
    }

    @Override
    public final cf6 apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 16:
                i57 i57Var = (i57) obj4;
                Handler handler = i57Var.l;
                xo6 xo6Var = new xo6(i57Var, (g47) obj3, new vn6(i57Var, (o67) obj2, (h47) obj, (byte) 16));
                mla mlaVar = new mla(0);
                String str = spc.a;
                ?? obj5 = new Object();
                spc.X(handler, new djb(obj5, xo6Var, mlaVar, (byte) 24));
                return obj5;
            default:
                i57 i57Var2 = (i57) obj4;
                g47 g47Var = (g47) obj3;
                Handler handler2 = i57Var2.l;
                xo6 xo6Var2 = new xo6(i57Var2, g47Var, new h67(i57Var2, (x67) obj2, g47Var, (List) obj, (byte) 0));
                mla mlaVar2 = new mla(0);
                String str2 = spc.a;
                ?? obj6 = new Object();
                spc.X(handler2, new djb(obj6, xo6Var2, mlaVar2, (byte) 24));
                return obj6;
        }
    }

    @Override
    public final void b(int i, TLObject tLObject) {
        eh3 eh3Var = (eh3) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        long d = qi3.d(tLObject);
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            pk7.u1(eh3Var.a).f0(-eh3Var.P1.id, ((Integer) arrayList.get(i3)).intValue(), d);
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj = arrayList2.get(i2);
            i2++;
            pk7.u1(eh3Var.a).f0(eh3Var.T1, ((Integer) obj).intValue(), d);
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
                pz3 pz3Var = (pz3) obj3;
                uz6 uz6Var = (uz6) obj;
                ArrayList arrayList6 = pz3Var.h;
                SparseIntArray sparseIntArray = pz3Var.E;
                ArrayList arrayList7 = pz3Var.n;
                qz3 qz3Var = pz3Var.O;
                ArrayList arrayList8 = pz3Var.w;
                HashSet hashSet = pz3Var.M;
                ArrayList arrayList9 = pz3Var.s;
                if (TextUtils.equals((String) obj2, pz3Var.I)) {
                    ArrayList j = sy3.j(pz3Var.I, null);
                    for (int i5 = 0; i5 < j.size(); i5++) {
                        try {
                            ?? obj4 = new Object();
                            obj4.a = ((qy3) j.get(i5)).c.toString();
                            arrayList5.add(obj4);
                        } catch (Exception unused) {
                        }
                    }
                    pz3Var.y = 0;
                    arrayList9.clear();
                    arrayList8.clear();
                    sparseIntArray.clear();
                    arrayList7.clear();
                    int i6 = 1;
                    pz3Var.y++;
                    arrayList9.add(null);
                    arrayList8.add(0L);
                    if (qz3Var.a == 0) {
                        hashSet.clear();
                        for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                            qz6 qz6Var = (qz6) arrayList5.get(i7);
                            String str2 = qz6Var.a;
                            if (str2 != null && !str2.startsWith("animated_") && (arrayList4 = (ArrayList) pz3Var.d.get(qz6Var.a)) != null) {
                                hashSet.addAll(arrayList4);
                            }
                        }
                        arrayList8.addAll(hashSet);
                        for (int i8 = 0; i8 < hashSet.size(); i8++) {
                            arrayList9.add(null);
                        }
                        pz3Var.y = hashSet.size() + pz3Var.y;
                        i = 0;
                        i2 = 1;
                    } else {
                        HashMap hashMap = uz6Var.e0;
                        int i9 = 0;
                        while (i9 < arrayList5.size()) {
                            qz6 qz6Var2 = (qz6) arrayList5.get(i9);
                            int i10 = i4;
                            String str3 = qz6Var2.a;
                            if (str3 != null && !str3.startsWith("animated_") && (arrayList3 = (ArrayList) hashMap.get(qz6Var2.a)) != null && !arrayList3.isEmpty()) {
                                i3 = i6;
                                for (int i11 = i10; i11 < arrayList3.size(); i11++) {
                                    TLRPC.Document document = (TLRPC.Document) arrayList3.get(i11);
                                    if (document != null && !arrayList9.contains(document)) {
                                        arrayList9.add(document);
                                        pz3Var.y++;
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
                        ArrayList arrayList10 = uz6Var.t0[i];
                        int i12 = i;
                        while (i12 < arrayList5.size()) {
                            qz6 qz6Var3 = (qz6) arrayList5.get(i12);
                            String str4 = qz6Var3.a;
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
                                        String W = fc7.W(arrayList2.get(i14), null, null);
                                        if (W != null && W.contains(qz6Var3.a)) {
                                            arrayList9.add(arrayList2.get(i14));
                                            pz3Var.y++;
                                        }
                                    }
                                }
                            }
                            i12++;
                            arrayList5 = arrayList;
                        }
                    }
                    String M3 = bm.M3((pz3Var.I + "").toLowerCase());
                    for (int i15 = i; i15 < arrayList6.size(); i15++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList6.get(i15);
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            String M32 = bm.M3((tL_messages_stickerSet.set.title + "").toLowerCase());
                            if (M32.startsWith(M3) || M32.contains(" ".concat(M3))) {
                                int size = arrayList7.size();
                                arrayList7.add(tL_messages_stickerSet);
                                sparseIntArray.put(pz3Var.y, size);
                                arrayList9.add(null);
                                pz3Var.y++;
                                arrayList9.addAll(tL_messages_stickerSet.documents);
                                pz3Var.y = tL_messages_stickerSet.documents.size() + pz3Var.y;
                            }
                        }
                    }
                    int i16 = i2;
                    if (arrayList8.size() <= i16 && arrayList9.size() <= i16) {
                        z = i16;
                    } else {
                        z = i;
                    }
                    pz3Var.x = z;
                    if (z != 0) {
                        pz3Var.y += i16;
                    } else {
                        pz3Var.L += i16;
                    }
                    pz3Var.J = pz3Var.I;
                    pz3Var.f();
                    fz3 fz3Var = qz3Var.b;
                    int i17 = fz3.o3;
                    boolean z2 = i;
                    fz3Var.H1(z2 ? 1 : 0, z2 ? 1 : 0);
                    qz3Var.f.c(z2);
                    qz3Var.e.n(z2);
                    return;
                }
                return;
            case 9:
                Runnable runnable = (Runnable) obj;
                n44 n44Var = ((m44) obj3).a;
                if (((String) obj2).equals(n44Var.w)) {
                    n44Var.x = str;
                    n44Var.n.addAll(arrayList5);
                    runnable.run();
                    return;
                }
                return;
            default:
                h54 h54Var = (h54) obj3;
                HashMap hashMap2 = (HashMap) obj2;
                Runnable runnable2 = (Runnable) obj;
                HashMap hashMap3 = h54Var.f;
                if (h54Var.x.N == h54Var.b) {
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        String str5 = ((qz6) arrayList5.get(i4)).a;
                        ArrayList arrayList12 = (ArrayList) hashMap2.get(str5);
                        if (arrayList12 != null && !arrayList12.isEmpty() && !hashMap3.containsKey(arrayList12)) {
                            hashMap3.put(arrayList12, str5);
                            h54Var.h.add(arrayList12);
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
        tr5 tr5Var = (tr5) this.c;
        Activity activity = (Activity) this.d;
        if (fc7.F1(message.peer_id) == pVar.m0.id && (message.action instanceof TLRPC.TL_messageActionPaymentSent)) {
            bm.g3(new h67(pVar, tr5Var, activity, message, (byte) 15));
            return true;
        }
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        ((jg5) this.b).f1((LaunchActivity) this.c, (ze2) this.d, view, i);
    }

    @Override
    public final gk9 k(int i, sec secVar, int[] iArr) {
        zf3 zf3Var = (zf3) this.b;
        String str = (String) this.c;
        String str2 = (String) this.d;
        iv5 p = lv5.p();
        for (int i2 = 0; i2 < secVar.a; i2++) {
            p.c(new ag3(i, secVar, i2, zf3Var, iArr[i2], str, str2));
        }
        return p.f();
    }

    @Override
    public final Object n() {
        jf3 jf3Var = (jf3) this.b;
        cc0 cc0Var = (cc0) this.c;
        ab0 ab0Var = (ab0) this.d;
        w2a w2aVar = jf3Var.d;
        w2aVar.getClass();
        fx8 fx8Var = cc0Var.c;
        String str = ab0Var.a;
        String str2 = cc0Var.a;
        String c = g7f.c("SQLiteEventStore");
        if (Log.isLoggable(c, 3)) {
            Log.d(c, "Storing event with priority=" + fx8Var + ", name=" + str + " for destination " + str2);
        }
        ((Long) w2aVar.d(new ve8(w2aVar, ab0Var, cc0Var, (byte) 8))).getClass();
        jf3Var.a.D(cc0Var, 1, false);
        return null;
    }

    @Override
    public final void onFailure(Exception exc) {
        vz4 uz4Var;
        CancellationSignal cancellationSignal = (CancellationSignal) this.b;
        Executor executor = (Executor) this.c;
        w43 w43Var = (w43) this.d;
        exc.getClass();
        if (exc instanceof bp) {
            int statusCode = ((bp) exc).getStatusCode();
            if (statusCode == 16) {
                uz4Var = new sz4(exc.getMessage());
            } else if (g53.b.contains(Integer.valueOf(statusCode))) {
                uz4Var = new wz4(exc.getMessage());
            } else {
                uz4Var = new uz4("Get digital credential failed, failure: " + exc, (byte) 2);
            }
        } else {
            uz4Var = new uz4("Get digital credential failed, failure: " + exc, (byte) 2);
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (t53.a(cancellationSignal)) {
            return;
        }
        executor.execute(new p53(w43Var, uz4Var, (byte) 0));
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
        t30 t30Var = (t30) this.d;
        String str2 = (String) obj;
        qp4 c = FirebaseMessaging.c(firebaseMessaging.b);
        dm4 dm4Var = firebaseMessaging.a;
        dm4Var.a();
        if ("[DEFAULT]".equals(dm4Var.b)) {
            d = "";
        } else {
            d = dm4Var.d();
        }
        String a = firebaseMessaging.i.a();
        synchronized (c) {
            String b = t30.b(System.currentTimeMillis(), str2, a);
            if (b != null) {
                SharedPreferences.Editor edit = c.a.edit();
                edit.putString(d + "|T|" + str + "|*", b);
                edit.commit();
            }
        }
        if (firebaseMessaging.d.r() || t30Var == null || !str2.equals((String) t30Var.b)) {
            dm4 dm4Var2 = firebaseMessaging.a;
            dm4Var2.a();
            String str3 = dm4Var2.b;
            if ("[DEFAULT]".equals(str3)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                    dm4Var2.a();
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
                new a57(firebaseMessaging.b).M(intent);
            }
        }
        return Tasks.forResult(str2);
    }

    @Override
    public final void u(de deVar, int i) {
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
                hqa.c0 = (String) obj2;
                hqa.z();
                hqa.a = false;
                dataSettingsActivity.t0(dataSettingsActivity.n);
                fu5.z().e(new r93(dataSettingsActivity, (byte) 2));
                ((AlertDialog$Builder) obj).a.J0.run();
                return;
            case 11:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) obj;
                bm.x1(editTextBoldCursor2);
                ((AlertDialog$Builder) obj2).a.J0.run();
                hi4 hi4Var = ((fi4) obj3).F.c;
                hi4Var.d.title = editTextBoldCursor2.getText().toString();
                hi4Var.i0(true);
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = hi4Var.d;
                if (hi4Var.F != 0) {
                    hi4Var.getConnectionsManager().cancelRequest(hi4Var.F, true);
                    hi4Var.F = 0;
                }
                TLMethod_chatlists_editExportedInvite tLMethod_chatlists_editExportedInvite = new TLMethod_chatlists_editExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tLMethod_chatlists_editExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                tL_inputChatlistDialogFilter.filter_id = hi4Var.c.a;
                tLMethod_chatlists_editExportedInvite.slug = hi4Var.e0();
                tLMethod_chatlists_editExportedInvite.revoked = tL_exportedChatlistInvite.revoked;
                tLMethod_chatlists_editExportedInvite.title = tL_exportedChatlistInvite.title;
                hi4Var.F = hi4Var.getConnectionsManager().sendRequest(tLMethod_chatlists_editExportedInvite, new sh4(hi4Var, (byte) 0));
                cqc cqcVar = hi4Var.y;
                if (cqcVar != null) {
                    cqcVar.a(tL_exportedChatlistInvite);
                    return;
                }
                return;
            case 14:
                EditTextBoldCursor editTextBoldCursor3 = (EditTextBoldCursor) obj;
                bm.x1(editTextBoldCursor3);
                ((kf5) obj3).b.P2.z(editTextBoldCursor3.getText().toString());
                ((AlertDialog$Builder) obj2).a.J0.run();
                return;
            case 15:
                qb6 qb6Var = (qb6) obj3;
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.User user2 = (TLRPC.User) obj2;
                qb6Var.dismiss();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i2);
                    pk7.u1(qb6Var.a).d4(chat, false);
                    pk7.u1(qb6Var.a).d0(chat.id, user2);
                }
                return;
            case 19:
                b97 b97Var = (b97) obj3;
                TLRPC.User user3 = (TLRPC.User) obj2;
                ((boolean[]) obj)[0] = true;
                if (user3 != null) {
                    pk7.u1(b97Var.f).Z3.edit().putBoolean("inlinegeo_" + user3.id, true).commit();
                    b97Var.G();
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
    public final boolean v(View view) {
        return false;
    }

    public tw2(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public tw2(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }

    @Override
    public final void s(View view, float f, float f2) {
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
