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
import org.telegram.ui.m;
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
public final class ew2 implements re, Continuation, OnFailureListener, xob, dg3, g8f, br3, py6, SuccessContinuation, ze9, yy, nv2, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativeRunnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ew2(x43 x43Var, CancellationSignal cancellationSignal, Executor executor, c43 c43Var) {
        this.a = (byte) 2;
        this.b = cancellationSignal;
        this.c = executor;
        this.d = c43Var;
    }

    @Override
    public final void a(long j, long j2) {
        xp3 xp3Var = (xp3) this.c;
        long[] jArr = (long[]) this.d;
        long[] jArr2 = (long[]) DictationAsr.i.get((String) this.b);
        if (jArr2 != null) {
            jArr2[0] = j;
            if (j2 > 0) {
                jArr2[1] = j2;
            }
        }
        if (j2 > 0) {
            if (xp3Var != null) {
                xp3Var.n = Math.min(1.0f, ((float) j) / ((float) j2));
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
        ((e67) obj).d(((wq) this.b).b, (a67) this.c, (rz6) this.d);
    }

    @Override
    public final se6 apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 16:
                d47 d47Var = (d47) obj4;
                Handler handler = d47Var.l;
                vm6 vm6Var = new vm6(d47Var, (c37) obj3, new in6(d47Var, (j57) obj2, (d37) obj, (byte) 17));
                mia miaVar = new mia(0);
                String str = t7f.a;
                ?? obj5 = new Object();
                t7f.c0(handler, new pdb(obj5, vm6Var, miaVar, (byte) 24));
                return obj5;
            default:
                d47 d47Var2 = (d47) obj4;
                c37 c37Var = (c37) obj3;
                Handler handler2 = d47Var2.l;
                vm6 vm6Var2 = new vm6(d47Var2, c37Var, new t47(d47Var2, (s57) obj2, c37Var, (List) obj, (byte) 1));
                mia miaVar2 = new mia(0);
                String str2 = t7f.a;
                ?? obj6 = new Object();
                t7f.c0(handler2, new pdb(obj6, vm6Var2, miaVar2, (byte) 24));
                return obj6;
        }
    }

    @Override
    public final void b(int i, TLObject tLObject) {
        xh3 xh3Var = (xh3) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        long d = fj3.d(tLObject);
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            gj7.w1(xh3Var.a).g0(-xh3Var.S1.id, ((Integer) arrayList.get(i3)).intValue(), d);
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj = arrayList2.get(i2);
            i2++;
            gj7.w1(xh3Var.a).g0(xh3Var.W1, ((Integer) obj).intValue(), d);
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
                j04 j04Var = (j04) obj3;
                sy6 sy6Var = (sy6) obj;
                ArrayList arrayList6 = j04Var.h;
                SparseIntArray sparseIntArray = j04Var.H;
                ArrayList arrayList7 = j04Var.n;
                k04 k04Var = j04Var.R;
                ArrayList arrayList8 = j04Var.w;
                HashSet hashSet = j04Var.P;
                ArrayList arrayList9 = j04Var.s;
                if (TextUtils.equals((String) obj2, j04Var.L)) {
                    ArrayList j = nz3.j(j04Var.L, null);
                    for (int i5 = 0; i5 < j.size(); i5++) {
                        try {
                            ?? obj4 = new Object();
                            obj4.a = ((lz3) j.get(i5)).c.toString();
                            arrayList5.add(obj4);
                        } catch (Exception unused) {
                        }
                    }
                    j04Var.y = 0;
                    arrayList9.clear();
                    arrayList8.clear();
                    sparseIntArray.clear();
                    arrayList7.clear();
                    int i6 = 1;
                    j04Var.y++;
                    arrayList9.add(null);
                    arrayList8.add(0L);
                    if (k04Var.a == 0) {
                        hashSet.clear();
                        for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                            oy6 oy6Var = (oy6) arrayList5.get(i7);
                            String str2 = oy6Var.a;
                            if (str2 != null && !str2.startsWith("animated_") && (arrayList4 = (ArrayList) j04Var.d.get(oy6Var.a)) != null) {
                                hashSet.addAll(arrayList4);
                            }
                        }
                        arrayList8.addAll(hashSet);
                        for (int i8 = 0; i8 < hashSet.size(); i8++) {
                            arrayList9.add(null);
                        }
                        j04Var.y = hashSet.size() + j04Var.y;
                        i = 0;
                        i2 = 1;
                    } else {
                        HashMap hashMap = sy6Var.h0;
                        int i9 = 0;
                        while (i9 < arrayList5.size()) {
                            oy6 oy6Var2 = (oy6) arrayList5.get(i9);
                            int i10 = i4;
                            String str3 = oy6Var2.a;
                            if (str3 != null && !str3.startsWith("animated_") && (arrayList3 = (ArrayList) hashMap.get(oy6Var2.a)) != null && !arrayList3.isEmpty()) {
                                i3 = i6;
                                for (int i11 = i10; i11 < arrayList3.size(); i11++) {
                                    TLRPC.Document document = (TLRPC.Document) arrayList3.get(i11);
                                    if (document != null && !arrayList9.contains(document)) {
                                        arrayList9.add(document);
                                        j04Var.y++;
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
                        ArrayList arrayList10 = sy6Var.w0[i];
                        int i12 = i;
                        while (i12 < arrayList5.size()) {
                            oy6 oy6Var3 = (oy6) arrayList5.get(i12);
                            String str4 = oy6Var3.a;
                            if (str4 != null && !str4.startsWith("animated_")) {
                                for (int i13 = i; i13 < arrayList10.size(); i13++) {
                                    rrc rrcVar = (rrc) arrayList10.get(i13);
                                    if (rrcVar instanceof trc) {
                                        arrayList2 = ((trc) rrcVar).documents;
                                    } else if (!rrcVar.covers.isEmpty()) {
                                        arrayList2 = rrcVar.covers;
                                    } else if (rrcVar.cover != null) {
                                        ArrayList<TLRPC.Document> arrayList11 = new ArrayList<>();
                                        arrayList11.add(rrcVar.cover);
                                        arrayList2 = arrayList11;
                                    }
                                    for (int i14 = i; i14 < arrayList2.size(); i14++) {
                                        String W = xa7.W(arrayList2.get(i14), null, null);
                                        if (W != null && W.contains(oy6Var3.a)) {
                                            arrayList9.add(arrayList2.get(i14));
                                            j04Var.y++;
                                        }
                                    }
                                }
                            }
                            i12++;
                            arrayList5 = arrayList;
                        }
                    }
                    String N3 = nm.N3((j04Var.L + "").toLowerCase());
                    for (int i15 = i; i15 < arrayList6.size(); i15++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList6.get(i15);
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            String N32 = nm.N3((tL_messages_stickerSet.set.title + "").toLowerCase());
                            if (N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                int size = arrayList7.size();
                                arrayList7.add(tL_messages_stickerSet);
                                sparseIntArray.put(j04Var.y, size);
                                arrayList9.add(null);
                                j04Var.y++;
                                arrayList9.addAll(tL_messages_stickerSet.documents);
                                j04Var.y = tL_messages_stickerSet.documents.size() + j04Var.y;
                            }
                        }
                    }
                    int i16 = i2;
                    if (arrayList8.size() <= i16 && arrayList9.size() <= i16) {
                        z = i16;
                    } else {
                        z = i;
                    }
                    j04Var.x = z;
                    if (z != 0) {
                        j04Var.y += i16;
                    } else {
                        j04Var.O += i16;
                    }
                    j04Var.M = j04Var.L;
                    j04Var.f();
                    a04 a04Var = k04Var.b;
                    int i17 = a04.r3;
                    boolean z2 = i;
                    a04Var.I1(z2 ? 1 : 0, z2 ? 1 : 0);
                    k04Var.f.c(z2);
                    k04Var.e.n(z2);
                    return;
                }
                return;
            case 9:
                Runnable runnable = (Runnable) obj;
                u44 u44Var = ((t44) obj3).a;
                if (((String) obj2).equals(u44Var.w)) {
                    u44Var.x = str;
                    u44Var.n.addAll(arrayList5);
                    runnable.run();
                    return;
                }
                return;
            default:
                n54 n54Var = (n54) obj3;
                HashMap hashMap2 = (HashMap) obj2;
                Runnable runnable2 = (Runnable) obj;
                HashMap hashMap3 = n54Var.f;
                if (n54Var.x.Q == n54Var.b) {
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        String str5 = ((oy6) arrayList5.get(i4)).a;
                        ArrayList arrayList12 = (ArrayList) hashMap2.get(str5);
                        if (arrayList12 != null && !arrayList12.isEmpty() && !hashMap3.containsKey(arrayList12)) {
                            hashMap3.put(arrayList12, str5);
                            n54Var.h.add(arrayList12);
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
        m mVar = (m) this.b;
        jr5 jr5Var = (jr5) this.c;
        Activity activity = (Activity) this.d;
        if (xa7.G1(message.peer_id) == mVar.p0.id && (message.action instanceof kdc)) {
            nm.h3(new t47(mVar, jr5Var, activity, message, (byte) 16));
            return true;
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        ((mg5) this.b).f1((LaunchActivity) this.c, (ne2) this.d, view, i);
    }

    @Override
    public final oh9 g(int i, wwe wweVar, int[] iArr) {
        bg3 bg3Var = (bg3) this.b;
        String str = (String) this.c;
        String str2 = (String) this.d;
        bv5 p = dv5.p();
        for (int i2 = 0; i2 < wweVar.a; i2++) {
            p.c(new cg3(i, wweVar, i2, bg3Var, iArr[i2], str, str2));
        }
        return p.g();
    }

    @Override
    public final Object h() {
        kf3 kf3Var = (kf3) this.b;
        vc0 vc0Var = (vc0) this.c;
        tb0 tb0Var = (tb0) this.d;
        h0a h0aVar = kf3Var.d;
        h0aVar.getClass();
        dv8 dv8Var = vc0Var.c;
        String str = tb0Var.a;
        String str2 = vc0Var.a;
        String c = drh.c("SQLiteEventStore");
        if (Log.isLoggable(c, 3)) {
            Log.d(c, "Storing event with priority=" + dv8Var + ", name=" + str + " for destination " + str2);
        }
        ((Long) h0aVar.d(new bd8(h0aVar, tb0Var, vc0Var, (byte) 8))).getClass();
        kf3Var.a.I(vc0Var, 1, false);
        return null;
    }

    @Override
    public final void onFailure(Exception exc) {
        q05 p05Var;
        CancellationSignal cancellationSignal = (CancellationSignal) this.b;
        Executor executor = (Executor) this.c;
        c43 c43Var = (c43) this.d;
        exc.getClass();
        if (exc instanceof np) {
            int statusCode = ((np) exc).getStatusCode();
            if (statusCode == 16) {
                p05Var = new n05(exc.getMessage());
            } else if (m43.b.contains(Integer.valueOf(statusCode))) {
                p05Var = new r05(exc.getMessage());
            } else {
                p05Var = new p05("Get digital credential failed, failure: " + exc, (byte) 2);
            }
        } else {
            p05Var = new p05("Get digital credential failed, failure: " + exc, (byte) 2);
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (a53.a(cancellationSignal)) {
            return;
        }
        executor.execute(new w43(c43Var, p05Var, (byte) 0));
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
        n40 n40Var = (n40) this.d;
        String str2 = (String) obj;
        f98 c = FirebaseMessaging.c(firebaseMessaging.b);
        dn4 dn4Var = firebaseMessaging.a;
        dn4Var.a();
        if ("[DEFAULT]".equals(dn4Var.b)) {
            d = "";
        } else {
            d = dn4Var.d();
        }
        String a = firebaseMessaging.i.a();
        synchronized (c) {
            String c2 = n40.c(System.currentTimeMillis(), str2, a);
            if (c2 != null) {
                SharedPreferences.Editor edit = ((SharedPreferences) c.b).edit();
                edit.putString(d + "|T|" + str + "|*", c2);
                edit.commit();
            }
        }
        if (firebaseMessaging.d.t() || n40Var == null || !str2.equals((String) n40Var.b)) {
            dn4 dn4Var2 = firebaseMessaging.a;
            dn4Var2.a();
            String str3 = dn4Var2.b;
            if ("[DEFAULT]".equals(str3)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                    dn4Var2.a();
                    sb.append(str3);
                    Log.d("FirebaseMessaging", sb.toString());
                }
                boolean t = firebaseMessaging.d.t();
                Intent intent = new Intent();
                intent.putExtra("token", str2);
                if (t) {
                    intent.setAction("com.google.firebase.messaging.FCM_REGISTERED");
                } else {
                    intent.setAction("com.google.firebase.messaging.NEW_TOKEN");
                }
                new v37(firebaseMessaging.b, (byte) 1).G(intent);
            }
        }
        return Tasks.forResult(str2);
    }

    @Override
    public final void u(ze zeVar, int i) {
        String str;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ContactsActivity contactsActivity = (ContactsActivity) obj3;
                qzc qzcVar = (qzc) obj2;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (editTextBoldCursor != null) {
                    str = editTextBoldCursor.getText().toString();
                } else {
                    str = "0";
                }
                contactsActivity.o0(qzcVar, false, str);
                return;
            case 3:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                dataSettingsActivity.getClass();
                fna.c0 = (String) obj2;
                fna.z();
                fna.a = false;
                dataSettingsActivity.A0(dataSettingsActivity.n);
                xt5.z().e(new b93(dataSettingsActivity, (byte) 2));
                ((AlertDialog$Builder) obj).a.M0.run();
                return;
            case 11:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) obj;
                nm.x1(editTextBoldCursor2);
                ((AlertDialog$Builder) obj2).a.M0.run();
                ej4 ej4Var = ((cj4) obj3).I.c;
                ej4Var.d.title = editTextBoldCursor2.getText().toString();
                ej4Var.q0(true);
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = ej4Var.d;
                if (ej4Var.I != 0) {
                    ej4Var.getConnectionsManager().cancelRequest(ej4Var.I, true);
                    ej4Var.I = 0;
                }
                hsd hsdVar = new hsd();
                ?? tLObject = new TLObject();
                hsdVar.chatlist = tLObject;
                tLObject.filter_id = ej4Var.c.a;
                hsdVar.slug = ej4Var.m0();
                hsdVar.revoked = tL_exportedChatlistInvite.revoked;
                hsdVar.title = tL_exportedChatlistInvite.title;
                ej4Var.I = ej4Var.getConnectionsManager().sendRequest(hsdVar, new oi4(ej4Var, (byte) 0));
                d8f d8fVar = ej4Var.y;
                if (d8fVar != null) {
                    d8fVar.a(tL_exportedChatlistInvite);
                    return;
                }
                return;
            case 14:
                EditTextBoldCursor editTextBoldCursor3 = (EditTextBoldCursor) obj;
                nm.x1(editTextBoldCursor3);
                ((rf5) obj3).b.S2.z(editTextBoldCursor3.getText().toString());
                ((AlertDialog$Builder) obj2).a.M0.run();
                return;
            case 15:
                gb6 gb6Var = (gb6) obj3;
                ArrayList arrayList = (ArrayList) obj;
                qzc qzcVar2 = (qzc) obj2;
                gb6Var.dismiss();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    tub tubVar = (tub) arrayList.get(i2);
                    gj7.w1(gb6Var.a).h4(tubVar, false);
                    gj7.w1(gb6Var.a).e0(tubVar.id, qzcVar2);
                }
                return;
            case 19:
                x77 x77Var = (x77) obj3;
                qzc qzcVar3 = (qzc) obj2;
                ((boolean[]) obj)[0] = true;
                if (qzcVar3 != null) {
                    gj7.w1(x77Var.f).c4.edit().putBoolean("inlinegeo_" + qzcVar3.id, true).commit();
                    x77Var.G();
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
    public final boolean z(View view) {
        return false;
    }

    public ew2(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public ew2(Object obj, Object obj2, Object obj3, boolean z, byte b) {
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
