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
public final class fw2 implements re, Continuation, OnFailureListener, frb, eg3, xbf, cr3, wz6, SuccessContinuation, rg9, yy, ov2, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativeRunnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public fw2(y43 y43Var, CancellationSignal cancellationSignal, Executor executor, d43 d43Var) {
        this.a = (byte) 2;
        this.b = cancellationSignal;
        this.c = executor;
        this.d = d43Var;
    }

    @Override
    public final void a(long j, long j2) {
        yp3 yp3Var = (yp3) this.c;
        long[] jArr = (long[]) this.d;
        long[] jArr2 = (long[]) DictationAsr.i.get((String) this.b);
        if (jArr2 != null) {
            jArr2[0] = j;
            if (j2 > 0) {
                jArr2[1] = j2;
            }
        }
        if (j2 > 0) {
            if (yp3Var != null) {
                yp3Var.n = Math.min(1.0f, ((float) j) / ((float) j2));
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
        ((l77) obj).d(((wq) this.b).b, (h77) this.c, (y07) this.d);
    }

    @Override
    public final we6 apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 16:
                l57 l57Var = (l57) obj4;
                Handler handler = l57Var.l;
                dn6 dn6Var = new dn6(l57Var, (j47) obj3, new un6(l57Var, (r67) obj2, (k47) obj, (byte) 18));
                gka gkaVar = new gka(0);
                String str = lbf.a;
                ?? obj5 = new Object();
                lbf.c0(handler, new bfb((Object) obj5, dn6Var, gkaVar, (byte) 26));
                return obj5;
            default:
                l57 l57Var2 = (l57) obj4;
                j47 j47Var = (j47) obj3;
                Handler handler2 = l57Var2.l;
                dn6 dn6Var2 = new dn6(l57Var2, j47Var, new f57(l57Var2, (a77) obj2, j47Var, (List) obj, (byte) 2));
                gka gkaVar2 = new gka(0);
                String str2 = lbf.a;
                ?? obj6 = new Object();
                lbf.c0(handler2, new bfb((Object) obj6, dn6Var2, gkaVar2, (byte) 26));
                return obj6;
        }
    }

    @Override
    public final void b(int i, TLObject tLObject) {
        yh3 yh3Var = (yh3) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        long d = gj3.d(tLObject);
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            mk7.w1(yh3Var.a).g0(-yh3Var.S1.id, ((Integer) arrayList.get(i3)).intValue(), d);
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj = arrayList2.get(i2);
            i2++;
            mk7.w1(yh3Var.a).g0(yh3Var.W1, ((Integer) obj).intValue(), d);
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
                k04 k04Var = (k04) obj3;
                zz6 zz6Var = (zz6) obj;
                ArrayList arrayList6 = k04Var.h;
                SparseIntArray sparseIntArray = k04Var.H;
                ArrayList arrayList7 = k04Var.n;
                l04 l04Var = k04Var.R;
                ArrayList arrayList8 = k04Var.w;
                HashSet hashSet = k04Var.P;
                ArrayList arrayList9 = k04Var.s;
                if (TextUtils.equals((String) obj2, k04Var.L)) {
                    ArrayList j = oz3.j(k04Var.L, null);
                    for (int i5 = 0; i5 < j.size(); i5++) {
                        try {
                            ?? obj4 = new Object();
                            obj4.a = ((mz3) j.get(i5)).c.toString();
                            arrayList5.add(obj4);
                        } catch (Exception unused) {
                        }
                    }
                    k04Var.y = 0;
                    arrayList9.clear();
                    arrayList8.clear();
                    sparseIntArray.clear();
                    arrayList7.clear();
                    int i6 = 1;
                    k04Var.y++;
                    arrayList9.add(null);
                    arrayList8.add(0L);
                    if (l04Var.a == 0) {
                        hashSet.clear();
                        for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                            vz6 vz6Var = (vz6) arrayList5.get(i7);
                            String str2 = vz6Var.a;
                            if (str2 != null && !str2.startsWith("animated_") && (arrayList4 = (ArrayList) k04Var.d.get(vz6Var.a)) != null) {
                                hashSet.addAll(arrayList4);
                            }
                        }
                        arrayList8.addAll(hashSet);
                        for (int i8 = 0; i8 < hashSet.size(); i8++) {
                            arrayList9.add(null);
                        }
                        k04Var.y = hashSet.size() + k04Var.y;
                        i = 0;
                        i2 = 1;
                    } else {
                        HashMap hashMap = zz6Var.h0;
                        int i9 = 0;
                        while (i9 < arrayList5.size()) {
                            vz6 vz6Var2 = (vz6) arrayList5.get(i9);
                            int i10 = i4;
                            String str3 = vz6Var2.a;
                            if (str3 != null && !str3.startsWith("animated_") && (arrayList3 = (ArrayList) hashMap.get(vz6Var2.a)) != null && !arrayList3.isEmpty()) {
                                i3 = i6;
                                for (int i11 = i10; i11 < arrayList3.size(); i11++) {
                                    TLRPC.Document document = (TLRPC.Document) arrayList3.get(i11);
                                    if (document != null && !arrayList9.contains(document)) {
                                        arrayList9.add(document);
                                        k04Var.y++;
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
                        ArrayList arrayList10 = zz6Var.w0[i];
                        int i12 = i;
                        while (i12 < arrayList5.size()) {
                            vz6 vz6Var3 = (vz6) arrayList5.get(i12);
                            String str4 = vz6Var3.a;
                            if (str4 != null && !str4.startsWith("animated_")) {
                                for (int i13 = i; i13 < arrayList10.size(); i13++) {
                                    juc jucVar = (juc) arrayList10.get(i13);
                                    if (jucVar instanceof luc) {
                                        arrayList2 = ((luc) jucVar).documents;
                                    } else if (!jucVar.covers.isEmpty()) {
                                        arrayList2 = jucVar.covers;
                                    } else if (jucVar.cover != null) {
                                        ArrayList<TLRPC.Document> arrayList11 = new ArrayList<>();
                                        arrayList11.add(jucVar.cover);
                                        arrayList2 = arrayList11;
                                    }
                                    for (int i14 = i; i14 < arrayList2.size(); i14++) {
                                        String W = dc7.W(arrayList2.get(i14), null, null);
                                        if (W != null && W.contains(vz6Var3.a)) {
                                            arrayList9.add(arrayList2.get(i14));
                                            k04Var.y++;
                                        }
                                    }
                                }
                            }
                            i12++;
                            arrayList5 = arrayList;
                        }
                    }
                    String N3 = nm.N3((k04Var.L + "").toLowerCase());
                    for (int i15 = i; i15 < arrayList6.size(); i15++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList6.get(i15);
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            String N32 = nm.N3((tL_messages_stickerSet.set.title + "").toLowerCase());
                            if (N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                int size = arrayList7.size();
                                arrayList7.add(tL_messages_stickerSet);
                                sparseIntArray.put(k04Var.y, size);
                                arrayList9.add(null);
                                k04Var.y++;
                                arrayList9.addAll(tL_messages_stickerSet.documents);
                                k04Var.y = tL_messages_stickerSet.documents.size() + k04Var.y;
                            }
                        }
                    }
                    int i16 = i2;
                    if (arrayList8.size() <= i16 && arrayList9.size() <= i16) {
                        z = i16;
                    } else {
                        z = i;
                    }
                    k04Var.x = z;
                    if (z != 0) {
                        k04Var.y += i16;
                    } else {
                        k04Var.O += i16;
                    }
                    k04Var.M = k04Var.L;
                    k04Var.f();
                    b04 b04Var = l04Var.b;
                    int i17 = b04.r3;
                    boolean z2 = i;
                    b04Var.I1(z2 ? 1 : 0, z2 ? 1 : 0);
                    l04Var.f.c(z2);
                    l04Var.e.n(z2);
                    return;
                }
                return;
            case 9:
                Runnable runnable = (Runnable) obj;
                v44 v44Var = ((u44) obj3).a;
                if (((String) obj2).equals(v44Var.w)) {
                    v44Var.x = str;
                    v44Var.n.addAll(arrayList5);
                    runnable.run();
                    return;
                }
                return;
            default:
                o54 o54Var = (o54) obj3;
                HashMap hashMap2 = (HashMap) obj2;
                Runnable runnable2 = (Runnable) obj;
                HashMap hashMap3 = o54Var.f;
                if (o54Var.x.Q == o54Var.b) {
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        String str5 = ((vz6) arrayList5.get(i4)).a;
                        ArrayList arrayList12 = (ArrayList) hashMap2.get(str5);
                        if (arrayList12 != null && !arrayList12.isEmpty() && !hashMap3.containsKey(arrayList12)) {
                            hashMap3.put(arrayList12, str5);
                            o54Var.h.add(arrayList12);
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
        lr5 lr5Var = (lr5) this.c;
        Activity activity = (Activity) this.d;
        if (dc7.G1(message.peer_id) == mVar.p0.id && (message.action instanceof cgc)) {
            nm.h3(new f57(mVar, lr5Var, activity, message, (byte) 17));
            return true;
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        ((og5) this.b).f1((LaunchActivity) this.c, (oe2) this.d, view, i);
    }

    @Override
    public final gj9 g(int i, a0f a0fVar, int[] iArr) {
        cg3 cg3Var = (cg3) this.b;
        String str = (String) this.c;
        String str2 = (String) this.d;
        dv5 p = fv5.p();
        for (int i2 = 0; i2 < a0fVar.a; i2++) {
            p.c(new dg3(i, a0fVar, i2, cg3Var, iArr[i2], str, str2));
        }
        return p.g();
    }

    @Override
    public final Object h() {
        lf3 lf3Var = (lf3) this.b;
        vc0 vc0Var = (vc0) this.c;
        tb0 tb0Var = (tb0) this.d;
        a2a a2aVar = lf3Var.d;
        a2aVar.getClass();
        ww8 ww8Var = vc0Var.c;
        String str = tb0Var.a;
        String str2 = vc0Var.a;
        String c = wuh.c("SQLiteEventStore");
        if (Log.isLoggable(c, 3)) {
            Log.d(c, "Storing event with priority=" + ww8Var + ", name=" + str + " for destination " + str2);
        }
        ((Long) a2aVar.d(new ue8(a2aVar, tb0Var, vc0Var, (byte) 8))).getClass();
        lf3Var.a.I(vc0Var, 1, false);
        return null;
    }

    @Override
    public final void onFailure(Exception exc) {
        r05 q05Var;
        CancellationSignal cancellationSignal = (CancellationSignal) this.b;
        Executor executor = (Executor) this.c;
        d43 d43Var = (d43) this.d;
        exc.getClass();
        if (exc instanceof np) {
            int statusCode = ((np) exc).getStatusCode();
            if (statusCode == 16) {
                q05Var = new o05(exc.getMessage());
            } else if (n43.b.contains(Integer.valueOf(statusCode))) {
                q05Var = new s05(exc.getMessage());
            } else {
                q05Var = new q05("Get digital credential failed, failure: " + exc, (byte) 2);
            }
        } else {
            q05Var = new q05("Get digital credential failed, failure: " + exc, (byte) 2);
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (b53.a(cancellationSignal)) {
            return;
        }
        executor.execute(new x43(d43Var, q05Var, (byte) 0));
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
        xa8 c = FirebaseMessaging.c(firebaseMessaging.b);
        en4 en4Var = firebaseMessaging.a;
        en4Var.a();
        if ("[DEFAULT]".equals(en4Var.b)) {
            d = "";
        } else {
            d = en4Var.d();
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
            en4 en4Var2 = firebaseMessaging.a;
            en4Var2.a();
            String str3 = en4Var2.b;
            if ("[DEFAULT]".equals(str3)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                    en4Var2.a();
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
                new c57(firebaseMessaging.b, (byte) 1).G(intent);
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
                k2d k2dVar = (k2d) obj2;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (editTextBoldCursor != null) {
                    str = editTextBoldCursor.getText().toString();
                } else {
                    str = "0";
                }
                contactsActivity.o0(k2dVar, false, str);
                return;
            case 3:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                dataSettingsActivity.getClass();
                apa.c0 = (String) obj2;
                apa.z();
                apa.a = false;
                dataSettingsActivity.A0(dataSettingsActivity.n);
                zt5.z().e(new c93(dataSettingsActivity, (byte) 2));
                ((AlertDialog$Builder) obj).a.M0.run();
                return;
            case 11:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) obj;
                nm.x1(editTextBoldCursor2);
                ((AlertDialog$Builder) obj2).a.M0.run();
                fj4 fj4Var = ((dj4) obj3).I.c;
                fj4Var.d.title = editTextBoldCursor2.getText().toString();
                fj4Var.q0(true);
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = fj4Var.d;
                if (fj4Var.I != 0) {
                    fj4Var.getConnectionsManager().cancelRequest(fj4Var.I, true);
                    fj4Var.I = 0;
                }
                cvd cvdVar = new cvd();
                ?? tLObject = new TLObject();
                cvdVar.chatlist = tLObject;
                tLObject.filter_id = fj4Var.c.a;
                cvdVar.slug = fj4Var.m0();
                cvdVar.revoked = tL_exportedChatlistInvite.revoked;
                cvdVar.title = tL_exportedChatlistInvite.title;
                fj4Var.I = fj4Var.getConnectionsManager().sendRequest(cvdVar, new pi4(fj4Var, (byte) 0));
                ubf ubfVar = fj4Var.y;
                if (ubfVar != null) {
                    ubfVar.a(tL_exportedChatlistInvite);
                    return;
                }
                return;
            case 14:
                EditTextBoldCursor editTextBoldCursor3 = (EditTextBoldCursor) obj;
                nm.x1(editTextBoldCursor3);
                ((tf5) obj3).b.S2.z(editTextBoldCursor3.getText().toString());
                ((AlertDialog$Builder) obj2).a.M0.run();
                return;
            case 15:
                kb6 kb6Var = (kb6) obj3;
                ArrayList arrayList = (ArrayList) obj;
                k2d k2dVar2 = (k2d) obj2;
                kb6Var.dismiss();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    bxb bxbVar = (bxb) arrayList.get(i2);
                    mk7.w1(kb6Var.a).f4(bxbVar, false);
                    mk7.w1(kb6Var.a).e0(bxbVar.id, k2dVar2);
                }
                return;
            case 19:
                d97 d97Var = (d97) obj3;
                k2d k2dVar3 = (k2d) obj2;
                ((boolean[]) obj)[0] = true;
                if (k2dVar3 != null) {
                    mk7.w1(d97Var.f).c4.edit().putBoolean("inlinegeo_" + k2dVar3.id, true).commit();
                    d97Var.G();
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

    public fw2(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public fw2(Object obj, Object obj2, Object obj3, boolean z, byte b) {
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
