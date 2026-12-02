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
public final class bw2 implements md, Continuation, OnFailureListener, omb, if3, tic, pp3, ew6, SuccessContinuation, bc9, yx, kv2, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativeRunnable {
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
        ((w37) obj).k(((wp) this.b).b, (s37) this.c, (gx6) this.d);
    }

    @Override
    public final vb6 apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 16:
                v17 v17Var = (v17) obj4;
                Handler handler = v17Var.l;
                mr6 mr6Var = new mr6(v17Var, (u07) obj3, new jl6(v17Var, (b37) obj2, (v07) obj, (byte) 11));
                tfa tfaVar = new tfa(0);
                String str = hic.a;
                ?? obj5 = new Object();
                hic.X(handler, new uyb((Object) obj5, mr6Var, tfaVar, (byte) 9));
                return obj5;
            default:
                v17 v17Var2 = (v17) obj4;
                u07 u07Var = (u07) obj3;
                Handler handler2 = v17Var2.l;
                mr6 mr6Var2 = new mr6(v17Var2, u07Var, new l27(v17Var2, (k37) obj2, u07Var, (List) obj, (byte) 1));
                tfa tfaVar2 = new tfa(0);
                String str2 = hic.a;
                ?? obj6 = new Object();
                hic.X(handler2, new uyb((Object) obj6, mr6Var2, tfaVar2, (byte) 9));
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
                hw6 hw6Var = (hw6) obj;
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
                            dw6 dw6Var = (dw6) arrayList5.get(i7);
                            String str2 = dw6Var.a;
                            if (str2 != null && !str2.startsWith("animated_") && (arrayList4 = (ArrayList) qy3Var.d.get(dw6Var.a)) != null) {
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
                        HashMap hashMap = hw6Var.e0;
                        int i9 = 0;
                        while (i9 < arrayList5.size()) {
                            dw6 dw6Var2 = (dw6) arrayList5.get(i9);
                            int i10 = i4;
                            String str3 = dw6Var2.a;
                            if (str3 != null && !str3.startsWith("animated_") && (arrayList3 = (ArrayList) hashMap.get(dw6Var2.a)) != null && !arrayList3.isEmpty()) {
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
                        ArrayList arrayList10 = hw6Var.t0[i];
                        int i12 = i;
                        while (i12 < arrayList5.size()) {
                            dw6 dw6Var3 = (dw6) arrayList5.get(i12);
                            String str4 = dw6Var3.a;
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
                                        String V = t87.V(arrayList2.get(i14), null, null);
                                        if (V != null && V.contains(dw6Var3.a)) {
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
                        String str5 = ((dw6) arrayList5.get(i4)).a;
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
            zg7.s1(lg3Var.a).f0(-lg3Var.P1.id, ((Integer) arrayList.get(i3)).intValue(), d);
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj = arrayList2.get(i2);
            i2++;
            zg7.s1(lg3Var.a).f0(lg3Var.T1, ((Integer) obj).intValue(), d);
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
        ro5 ro5Var = (ro5) this.c;
        Activity activity = (Activity) this.d;
        if (t87.B1(message.peer_id) == pVar.m0.id && (message.action instanceof TLRPC.TL_messageActionPaymentSent)) {
            ol.d3(new l27(pVar, ro5Var, activity, message, (byte) 16));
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
        ((ed5) this.b).e1((LaunchActivity) this.c, (le2) this.d, view, i);
    }

    @Override
    public final te9 l(int i, r7c r7cVar, int[] iArr) {
        gf3 gf3Var = (gf3) this.b;
        String str = (String) this.c;
        String str2 = (String) this.d;
        gs5 p = js5.p();
        for (int i2 = 0; i2 < r7cVar.a; i2++) {
            p.c(new hf3(i, r7cVar, i2, gf3Var, iArr[i2], str, str2));
        }
        return p.f();
    }

    @Override
    public final Object m() {
        qe3 qe3Var = (qe3) this.b;
        qb0 qb0Var = (qb0) this.c;
        oa0 oa0Var = (oa0) this.d;
        nx9 nx9Var = qe3Var.d;
        nx9Var.getClass();
        wr8 wr8Var = qb0Var.c;
        String str = oa0Var.a;
        String str2 = qb0Var.a;
        String c = lze.c("SQLiteEventStore");
        if (Log.isLoggable(c, 3)) {
            Log.d(c, "Storing event with priority=" + wr8Var + ", name=" + str + " for destination " + str2);
        }
        ((Long) nx9Var.c(new o98(nx9Var, oa0Var, qb0Var, (byte) 8))).getClass();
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
                mka.d0 = (String) obj2;
                mka.x();
                mka.a = false;
                dataSettingsActivity.s0(dataSettingsActivity.n);
                cr5.z().e(new a93(dataSettingsActivity, (byte) 2));
                ((AlertDialog$Builder) obj).a.M0.run();
                return;
            case 11:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) obj;
                ol.u1(editTextBoldCursor2);
                ((AlertDialog$Builder) obj2).a.M0.run();
                dh4 dh4Var = ((bh4) obj3).F.c;
                dh4Var.d.title = editTextBoldCursor2.getText().toString();
                dh4Var.i0(true);
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = dh4Var.d;
                if (dh4Var.F != 0) {
                    dh4Var.getConnectionsManager().cancelRequest(dh4Var.F, true);
                    dh4Var.F = 0;
                }
                TL_chatlists.TL_chatlists_editExportedInvite tL_chatlists_editExportedInvite = new TL_chatlists.TL_chatlists_editExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_editExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                tL_inputChatlistDialogFilter.filter_id = dh4Var.c.a;
                tL_chatlists_editExportedInvite.slug = dh4Var.e0();
                tL_chatlists_editExportedInvite.revoked = tL_exportedChatlistInvite.revoked;
                tL_chatlists_editExportedInvite.flags |= 2;
                tL_chatlists_editExportedInvite.title = tL_exportedChatlistInvite.title;
                dh4Var.F = dh4Var.getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new og4(dh4Var, (byte) 0));
                qic qicVar = dh4Var.y;
                if (qicVar != null) {
                    qicVar.a(tL_exportedChatlistInvite);
                    return;
                }
                return;
            case 14:
                EditTextBoldCursor editTextBoldCursor3 = (EditTextBoldCursor) obj;
                ol.u1(editTextBoldCursor3);
                ((fc5) obj3).b.P2.z(editTextBoldCursor3.getText().toString());
                ((AlertDialog$Builder) obj2).a.M0.run();
                return;
            case 15:
                j86 j86Var = (j86) obj3;
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.User user2 = (TLRPC.User) obj2;
                j86Var.dismiss();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i2);
                    zg7.s1(j86Var.a).Z3(chat, false);
                    zg7.s1(j86Var.a).d0(chat.id, user2);
                }
                return;
            case 19:
                p57 p57Var = (p57) obj3;
                TLRPC.User user3 = (TLRPC.User) obj2;
                ((boolean[]) obj)[0] = true;
                if (user3 != null) {
                    zg7.s1(p57Var.f).X3.edit().putBoolean("inlinegeo_" + user3.id, true).commit();
                    p57Var.G();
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
        hy4 gy4Var;
        CancellationSignal cancellationSignal = (CancellationSignal) this.b;
        Executor executor = (Executor) this.c;
        e43 e43Var = (e43) this.d;
        exc.getClass();
        if (exc instanceof no) {
            int statusCode = ((no) exc).getStatusCode();
            if (statusCode == 16) {
                gy4Var = new ey4(exc.getMessage());
            } else if (o43.b.contains(Integer.valueOf(statusCode))) {
                gy4Var = new iy4(exc.getMessage());
            } else {
                gy4Var = new gy4("Get digital credential failed, failure: " + exc, (byte) 2);
            }
        } else {
            gy4Var = new gy4("Get digital credential failed, failure: " + exc, (byte) 2);
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (c53.a(cancellationSignal)) {
            return;
        }
        executor.execute(new y43(e43Var, gy4Var, (byte) 0));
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
        gw8 c = FirebaseMessaging.c(firebaseMessaging.b);
        cl4 cl4Var = firebaseMessaging.a;
        cl4Var.a();
        if ("[DEFAULT]".equals(cl4Var.b)) {
            d = "";
        } else {
            d = cl4Var.d();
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
            cl4 cl4Var2 = firebaseMessaging.a;
            cl4Var2.a();
            String str3 = cl4Var2.b;
            if ("[DEFAULT]".equals(str3)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                    cl4Var2.a();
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
                new n17(firebaseMessaging.b, (byte) 1).O(intent);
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
