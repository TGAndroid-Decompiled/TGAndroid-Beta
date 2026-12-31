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
public final class qu2 implements te, Continuation, OnFailureListener, ujb, ne3, bkf, mp3, zv6, SuccessContinuation, gb9, uy, zt2, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativeRunnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public qu2(j33 j33Var, CancellationSignal cancellationSignal, Executor executor, p23 p23Var) {
        this.a = (byte) 2;
        this.b = cancellationSignal;
        this.c = executor;
        this.d = p23Var;
    }

    @Override
    public final void a(long j, long j2) {
        io3 io3Var = (io3) this.c;
        long[] jArr = (long[]) this.d;
        long[] jArr2 = (long[]) DictationAsr.i.get((String) this.b);
        if (jArr2 != null) {
            jArr2[0] = j;
            if (j2 > 0) {
                jArr2[1] = j2;
            }
        }
        if (j2 > 0) {
            if (io3Var != null) {
                io3Var.n = Math.min(1.0f, ((float) j) / ((float) j2));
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
        ((o37) obj).c(((yq) this.b).b, (k37) this.c, (ax6) this.d);
    }

    @Override
    public final ib6 apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 16:
                n17 n17Var = (n17) obj4;
                Handler handler = n17Var.l;
                mj6 mj6Var = new mj6(n17Var, (l07) obj3, new dk6(n17Var, (u27) obj2, (m07) obj, (byte) 18));
                yda ydaVar = new yda(0);
                String str = pjf.a;
                ?? obj5 = new Object();
                pjf.c0(handler, new w7b((Object) obj5, mj6Var, ydaVar, (byte) 26));
                return obj5;
            default:
                n17 n17Var2 = (n17) obj4;
                l07 l07Var = (l07) obj3;
                Handler handler2 = n17Var2.l;
                mj6 mj6Var2 = new mj6(n17Var2, l07Var, new h17(n17Var2, (d37) obj2, l07Var, (List) obj, (byte) 2));
                yda ydaVar2 = new yda(0);
                String str2 = pjf.a;
                ?? obj6 = new Object();
                pjf.c0(handler2, new w7b((Object) obj6, mj6Var2, ydaVar2, (byte) 26));
                return obj6;
        }
    }

    @Override
    public final wd9 b(int i, i8f i8fVar, int[] iArr) {
        le3 le3Var = (le3) this.b;
        String str = (String) this.c;
        String str2 = (String) this.d;
        tr5 p = vr5.p();
        for (int i2 = 0; i2 < i8fVar.a; i2++) {
            p.c(new me3(i, i8fVar, i2, le3Var, iArr[i2], str, str2));
        }
        return p.g();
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
                ty3 ty3Var = (ty3) obj3;
                cw6 cw6Var = (cw6) obj;
                ArrayList arrayList6 = ty3Var.h;
                SparseIntArray sparseIntArray = ty3Var.H;
                ArrayList arrayList7 = ty3Var.n;
                uy3 uy3Var = ty3Var.R;
                ArrayList arrayList8 = ty3Var.w;
                HashSet hashSet = ty3Var.P;
                ArrayList arrayList9 = ty3Var.s;
                if (TextUtils.equals((String) obj2, ty3Var.L)) {
                    ArrayList j = wx3.j(ty3Var.L, null);
                    for (int i5 = 0; i5 < j.size(); i5++) {
                        try {
                            ?? obj4 = new Object();
                            obj4.a = ((ux3) j.get(i5)).c.toString();
                            arrayList5.add(obj4);
                        } catch (Exception unused) {
                        }
                    }
                    ty3Var.y = 0;
                    arrayList9.clear();
                    arrayList8.clear();
                    sparseIntArray.clear();
                    arrayList7.clear();
                    int i6 = 1;
                    ty3Var.y++;
                    arrayList9.add(null);
                    arrayList8.add(0L);
                    if (uy3Var.a == 0) {
                        hashSet.clear();
                        for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                            yv6 yv6Var = (yv6) arrayList5.get(i7);
                            String str2 = yv6Var.a;
                            if (str2 != null && !str2.startsWith("animated_") && (arrayList4 = (ArrayList) ty3Var.d.get(yv6Var.a)) != null) {
                                hashSet.addAll(arrayList4);
                            }
                        }
                        arrayList8.addAll(hashSet);
                        for (int i8 = 0; i8 < hashSet.size(); i8++) {
                            arrayList9.add(null);
                        }
                        ty3Var.y = hashSet.size() + ty3Var.y;
                        i = 0;
                        i2 = 1;
                    } else {
                        HashMap hashMap = cw6Var.h0;
                        int i9 = 0;
                        while (i9 < arrayList5.size()) {
                            yv6 yv6Var2 = (yv6) arrayList5.get(i9);
                            int i10 = i4;
                            String str3 = yv6Var2.a;
                            if (str3 != null && !str3.startsWith("animated_") && (arrayList3 = (ArrayList) hashMap.get(yv6Var2.a)) != null && !arrayList3.isEmpty()) {
                                i3 = i6;
                                for (int i11 = i10; i11 < arrayList3.size(); i11++) {
                                    TLRPC.Document document = (TLRPC.Document) arrayList3.get(i11);
                                    if (document != null && !arrayList9.contains(document)) {
                                        arrayList9.add(document);
                                        ty3Var.y++;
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
                        ArrayList arrayList10 = cw6Var.w0[i];
                        int i12 = i;
                        while (i12 < arrayList5.size()) {
                            yv6 yv6Var3 = (yv6) arrayList5.get(i12);
                            String str4 = yv6Var3.a;
                            if (str4 != null && !str4.startsWith("animated_")) {
                                for (int i13 = i; i13 < arrayList10.size(); i13++) {
                                    szc szcVar = (szc) arrayList10.get(i13);
                                    if (szcVar instanceof uzc) {
                                        arrayList2 = ((uzc) szcVar).documents;
                                    } else if (!szcVar.covers.isEmpty()) {
                                        arrayList2 = szcVar.covers;
                                    } else if (szcVar.cover != null) {
                                        ArrayList<TLRPC.Document> arrayList11 = new ArrayList<>();
                                        arrayList11.add(szcVar.cover);
                                        arrayList2 = arrayList11;
                                    }
                                    for (int i14 = i; i14 < arrayList2.size(); i14++) {
                                        String W = z77.W(arrayList2.get(i14), null, null);
                                        if (W != null && W.contains(yv6Var3.a)) {
                                            arrayList9.add(arrayList2.get(i14));
                                            ty3Var.y++;
                                        }
                                    }
                                }
                            }
                            i12++;
                            arrayList5 = arrayList;
                        }
                    }
                    String N3 = pm.N3((ty3Var.L + "").toLowerCase());
                    for (int i15 = i; i15 < arrayList6.size(); i15++) {
                        dpd dpdVar = (dpd) arrayList6.get(i15);
                        if (dpdVar != null && dpdVar.set != null) {
                            String N32 = pm.N3((dpdVar.set.title + "").toLowerCase());
                            if (N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                int size = arrayList7.size();
                                arrayList7.add(dpdVar);
                                sparseIntArray.put(ty3Var.y, size);
                                arrayList9.add(null);
                                ty3Var.y++;
                                arrayList9.addAll(dpdVar.documents);
                                ty3Var.y = dpdVar.documents.size() + ty3Var.y;
                            }
                        }
                    }
                    int i16 = i2;
                    if (arrayList8.size() <= i16 && arrayList9.size() <= i16) {
                        z = i16;
                    } else {
                        z = i;
                    }
                    ty3Var.x = z;
                    if (z != 0) {
                        ty3Var.y += i16;
                    } else {
                        ty3Var.O += i16;
                    }
                    ty3Var.M = ty3Var.L;
                    ty3Var.f();
                    ky3 ky3Var = uy3Var.b;
                    int i17 = ky3.r3;
                    boolean z2 = i;
                    ky3Var.I1(z2 ? 1 : 0, z2 ? 1 : 0);
                    uy3Var.f.c(z2);
                    uy3Var.e.n(z2);
                    return;
                }
                return;
            case 9:
                Runnable runnable = (Runnable) obj;
                z24 z24Var = ((y24) obj3).a;
                if (((String) obj2).equals(z24Var.w)) {
                    z24Var.x = str;
                    z24Var.n.addAll(arrayList5);
                    runnable.run();
                    return;
                }
                return;
            default:
                r34 r34Var = (r34) obj3;
                HashMap hashMap2 = (HashMap) obj2;
                Runnable runnable2 = (Runnable) obj;
                HashMap hashMap3 = r34Var.f;
                if (r34Var.x.Q == r34Var.b) {
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        String str5 = ((yv6) arrayList5.get(i4)).a;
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
    public final void d(int i, TLObject tLObject) {
        gg3 gg3Var = (gg3) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        long d = nth.d(tLObject);
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            gg7.w1(gg3Var.a).g0(-gg3Var.S1.id, ((Integer) arrayList.get(i3)).intValue(), d);
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj = arrayList2.get(i2);
            i2++;
            gg7.w1(gg3Var.a).g0(gg3Var.W1, ((Integer) obj).intValue(), d);
        }
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        ((rd5) this.b).f1((LaunchActivity) this.c, (ed2) this.d, view, i);
    }

    public final boolean f(fac facVar) {
        m mVar = (m) this.b;
        fo5 fo5Var = (fo5) this.c;
        Activity activity = (Activity) this.d;
        if (z77.G1(facVar.peer_id) == mVar.p0.id && (facVar.action instanceof ncc)) {
            pm.h3(new h17(mVar, fo5Var, activity, facVar, (byte) 18));
            return true;
        }
        return false;
    }

    @Override
    public final Object l() {
        td3 td3Var = (td3) this.b;
        qc0 qc0Var = (qc0) this.c;
        ob0 ob0Var = (ob0) this.d;
        cw9 cw9Var = td3Var.d;
        cw9Var.getClass();
        xr8 xr8Var = qc0Var.c;
        String str = ob0Var.a;
        String str2 = qc0Var.a;
        String c = b3i.c("SQLiteEventStore");
        if (Log.isLoggable(c, 3)) {
            Log.d(c, "Storing event with priority=" + xr8Var + ", name=" + str + " for destination " + str2);
        }
        ((Long) cw9Var.d(new da8(cw9Var, ob0Var, qc0Var, (byte) 8))).getClass();
        td3Var.a.K(qc0Var, 1, false);
        return null;
    }

    @Override
    public final void onFailure(Exception exc) {
        by4 ay4Var;
        CancellationSignal cancellationSignal = (CancellationSignal) this.b;
        Executor executor = (Executor) this.c;
        p23 p23Var = (p23) this.d;
        exc.getClass();
        if (exc instanceof pp) {
            int statusCode = ((pp) exc).getStatusCode();
            if (statusCode == 16) {
                ay4Var = new yx4(exc.getMessage());
            } else if (y23.b.contains(Integer.valueOf(statusCode))) {
                ay4Var = new cy4(exc.getMessage());
            } else {
                ay4Var = new ay4("Get digital credential failed, failure: " + exc, (byte) 2);
            }
        } else {
            ay4Var = new ay4("Get digital credential failed, failure: " + exc, (byte) 2);
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (m33.a(cancellationSignal)) {
            return;
        }
        executor.execute(new i33(p23Var, ay4Var, (byte) 0));
    }

    @Override
    public final void q(bf bfVar, int i) {
        String str;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ContactsActivity contactsActivity = (ContactsActivity) obj3;
                s8d s8dVar = (s8d) obj2;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (editTextBoldCursor != null) {
                    str = editTextBoldCursor.getText().toString();
                } else {
                    str = "0";
                }
                contactsActivity.n0(s8dVar, false, str);
                return;
            case 3:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                dataSettingsActivity.getClass();
                oia.c0 = (String) obj2;
                oia.z();
                oia.a = false;
                dataSettingsActivity.z0(dataSettingsActivity.n);
                sq5.z().e(new n73(dataSettingsActivity, (byte) 2));
                ((AlertDialog$Builder) obj).a.M0.run();
                return;
            case 11:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) obj;
                pm.x1(editTextBoldCursor2);
                ((AlertDialog$Builder) obj2).a.M0.run();
                zg4 zg4Var = (zg4) ((yg4) obj3).I.d;
                zg4Var.d.title = editTextBoldCursor2.getText().toString();
                zg4Var.p0(true);
                oxb oxbVar = zg4Var.d;
                if (zg4Var.I != 0) {
                    zg4Var.getConnectionsManager().cancelRequest(zg4Var.I, true);
                    zg4Var.I = 0;
                }
                e4e e4eVar = new e4e();
                ?? tLObject = new TLObject();
                e4eVar.chatlist = tLObject;
                tLObject.filter_id = zg4Var.c.a;
                e4eVar.slug = zg4Var.l0();
                e4eVar.revoked = oxbVar.revoked;
                e4eVar.title = oxbVar.title;
                zg4Var.I = zg4Var.getConnectionsManager().sendRequest(e4eVar, new lg4(zg4Var, (byte) 0));
                yjf yjfVar = zg4Var.y;
                if (yjfVar != null) {
                    yjfVar.a(oxbVar);
                    return;
                }
                return;
            case 14:
                EditTextBoldCursor editTextBoldCursor3 = (EditTextBoldCursor) obj;
                pm.x1(editTextBoldCursor3);
                ((rd5) ((aa2) obj3).c).S2.z(editTextBoldCursor3.getText().toString());
                ((AlertDialog$Builder) obj2).a.M0.run();
                return;
            case 15:
                z76 z76Var = (z76) obj3;
                ArrayList arrayList = (ArrayList) obj;
                s8d s8dVar2 = (s8d) obj2;
                z76Var.dismiss();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    iqb iqbVar = (iqb) arrayList.get(i2);
                    gg7.w1(z76Var.a).f4(false, iqbVar);
                    gg7.w1(z76Var.a).e0(iqbVar.id, s8dVar2);
                }
                return;
            case 19:
                d57 d57Var = (d57) obj3;
                s8d s8dVar3 = (s8d) obj2;
                ((boolean[]) obj)[0] = true;
                if (s8dVar3 != null) {
                    gg7.w1(d57Var.f).c4.edit().putBoolean("inlinegeo_" + s8dVar3.id, true).commit();
                    d57Var.G();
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
        i40 i40Var = (i40) this.d;
        String str2 = (String) obj;
        ina c = FirebaseMessaging.c(firebaseMessaging.b);
        rk4 rk4Var = firebaseMessaging.a;
        rk4Var.a();
        if ("[DEFAULT]".equals(rk4Var.b)) {
            d = "";
        } else {
            d = rk4Var.d();
        }
        String a = firebaseMessaging.i.a();
        synchronized (c) {
            String c2 = i40.c(System.currentTimeMillis(), str2, a);
            if (c2 != null) {
                SharedPreferences.Editor edit = ((SharedPreferences) c.b).edit();
                edit.putString(d + "|T|" + str + "|*", c2);
                edit.commit();
            }
        }
        if (firebaseMessaging.d.v() || i40Var == null || !str2.equals((String) i40Var.b)) {
            rk4 rk4Var2 = firebaseMessaging.a;
            rk4Var2.a();
            String str3 = rk4Var2.b;
            if ("[DEFAULT]".equals(str3)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                    rk4Var2.a();
                    sb.append(str3);
                    Log.d("FirebaseMessaging", sb.toString());
                }
                boolean v = firebaseMessaging.d.v();
                Intent intent = new Intent();
                intent.putExtra("token", str2);
                if (v) {
                    intent.setAction("com.google.firebase.messaging.FCM_REGISTERED");
                } else {
                    intent.setAction("com.google.firebase.messaging.NEW_TOKEN");
                }
                new e17(firebaseMessaging.b, (byte) 1).y(intent);
            }
        }
        return Tasks.forResult(str2);
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    public qu2(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public qu2(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }

    @Override
    public final void o(View view, float f, float f2) {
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
