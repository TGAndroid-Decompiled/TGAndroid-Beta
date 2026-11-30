package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.os.Parcel;
import android.os.PowerManager;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicLong;
public final class qkc implements it7, ihb, b94, ac9, vgd, v34, OnCompleteListener, rqd, ncd, Continuation {
    public final byte a;
    public Object b;
    public Object c;

    public qkc(byte b) {
        this.a = b;
        switch (b) {
            case 4:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                return;
            case 9:
                this.b = new HashMap();
                this.c = new HashMap();
                return;
            default:
                this.b = new b08();
                this.c = new h2d();
                return;
        }
    }

    private final void c(java.lang.Object r50, java.lang.Object r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qkc.c(java.lang.Object, java.lang.Object):void");
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        wkc wkcVar = (wkc) this.c;
        i5d i = zjc.i(view, i5dVar);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = wkcVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            i5d b = zjc.b(wkcVar.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override
    public final v34 a(Class cls, us7 us7Var) {
        ((HashMap) this.b).put(cls, us7Var);
        ((HashMap) this.c).remove(cls);
        return this;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 6:
                nad nadVar = new nad((mb4) this.b, (TaskCompletionSource) obj2, (byte) 0);
                ead eadVar = (ead) ((bbd) obj).k();
                Parcel c = eadVar.c();
                s9d.c(c, nadVar);
                s9d.b(c, (eo) this.c);
                eadVar.d(c, 1);
                return;
            case 10:
                c(obj, obj2);
                return;
            default:
                omd omdVar = (omd) this.b;
                String str = (String) this.c;
                yof yofVar = (yof) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (omdVar.G == 2) {
                    z = true;
                }
                vye.j("Not connected to device", z);
                ned nedVar = (ned) yofVar.k();
                Parcel R = nedVar.R();
                R.writeString(str);
                nedVar.W(R, 5);
                synchronized (omdVar.t) {
                    if (omdVar.q != null) {
                        taskCompletionSource.setException(ptd.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        omdVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override
    public final void b(Bitmap bitmap) {
        z9b z9bVar = (z9b) this.b;
        z9bVar.c = bitmap;
        qcf qcfVar = (qcf) this.c;
        qcfVar.l = z9bVar;
        qcfVar.b();
    }

    @Override
    public final void b0(String str, long j, int i, hgd hgdVar, long j2, long j3) {
        ((ogd) this.c).g = null;
        vgd vgdVar = (vgd) this.b;
        if (vgdVar != null) {
            vgdVar.b0(str, j, i, hgdVar, j2, j3);
        }
    }

    public final synchronized void d(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    bid.f("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    bid.f("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                    return;
                }
                PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                this.c = newWakeLock;
                newWakeLock.setReferenceCounted(false);
            }
        }
        PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) this.c;
        if (wakeLock == null) {
            return;
        }
        if (z && z2) {
            z3 = true;
        }
        if (z3) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    public final int e(Context context, a15 a15Var) {
        vye.h(context);
        vye.h(a15Var);
        int i = 0;
        if (!a15Var.v()) {
            return 0;
        }
        int i2 = a15Var.i();
        int f = f(i2);
        if (f != -1) {
            return f;
        }
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            int i3 = 0;
            while (true) {
                if (i3 < sparseIntArray.size()) {
                    int keyAt = sparseIntArray.keyAt(i3);
                    if (keyAt > i2 && sparseIntArray.get(keyAt) == 0) {
                        break;
                    }
                    i3++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i == -1) {
                i = ((g15) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    public final int f(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    public final void g(Status status, boolean z) {
        HashMap hashMap;
        HashMap hashMap2;
        Map map = (Map) this.b;
        synchronized (map) {
            hashMap = new HashMap(map);
        }
        Map map2 = (Map) this.c;
        synchronized (map2) {
            hashMap2 = new HashMap(map2);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).e(status);
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((TaskCompletionSource) entry2.getKey()).trySetException(new zn(status));
            }
        }
    }

    public final void h(toe toeVar) {
        try {
            q(toeVar, (zse) this.b);
        } catch (Throwable th) {
            lod.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void i(toe toeVar, int i, long j) {
        try {
            ose oseVar = (ose) ((zse) this.b).g();
            oseVar.b();
            zse.p((zse) oseVar.b, i);
            zse zseVar = (zse) oseVar.a();
            this.b = zseVar;
            if (j != 0) {
                ose oseVar2 = (ose) zseVar.g();
                oseVar2.b();
                zse.r((zse) oseVar2.b, j);
                zseVar = (zse) oseVar2.a();
            }
            q(toeVar, zseVar);
        } catch (Throwable th) {
            lod.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final ygb j(int i, int i2, byte[] bArr) {
        return ck9.c(this, bArr, i2);
    }

    public final void k(toe toeVar, long j, boolean z) {
        try {
            hoe hoeVar = (hoe) toeVar.g();
            tue tueVar = (tue) toeVar.o().g();
            tueVar.b();
            tve.n((tve) tueVar.b, z);
            hoeVar.b();
            toe.r((toe) hoeVar.b, (tve) tueVar.a());
            toe toeVar2 = (toe) hoeVar.a();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            zse zseVar = (zse) this.b;
            if (i != 0) {
                ose oseVar = (ose) zseVar.g();
                oseVar.b();
                zse.r((zse) oseVar.b, j);
                zseVar = (zse) oseVar.a();
            }
            q(toeVar2, zseVar);
        } catch (Throwable th) {
            lod.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void l(byte[] r19, int r20, int r21, defpackage.hhb r22, defpackage.xt2 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qkc.l(byte[], int, int, hhb, xt2):void");
    }

    public final void m(toe toeVar, int i, long j, boolean z) {
        try {
            ose oseVar = (ose) ((zse) this.b).g();
            oseVar.b();
            zse.p((zse) oseVar.b, i);
            this.b = (zse) oseVar.a();
            hoe hoeVar = (hoe) toeVar.g();
            tue tueVar = (tue) toeVar.o().g();
            tueVar.b();
            tve.n((tve) tueVar.b, z);
            hoeVar.b();
            toe.r((toe) hoeVar.b, (tve) tueVar.a());
            toe toeVar2 = (toe) hoeVar.a();
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            zse zseVar = (zse) this.b;
            if (i2 != 0) {
                ose oseVar2 = (ose) zseVar.g();
                oseVar2.b();
                zse.r((zse) oseVar2.b, j);
                zseVar = (zse) oseVar2.a();
            }
            q(toeVar2, zseVar);
        } catch (Throwable th) {
            lod.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void n(jre jreVar) {
        try {
            yve t = hwe.t();
            t.c((zse) this.b);
            t.b();
            hwe.p((hwe) t.b, jreVar);
            ((o31) this.c).p((hwe) t.a());
        } catch (Throwable th) {
            lod.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void o(nxe nxeVar) {
        try {
            yve t = hwe.t();
            t.c((zse) this.b);
            t.b();
            hwe.r((hwe) t.b, nxeVar);
            ((o31) this.c).p((hwe) t.a());
        } catch (Throwable th) {
            lod.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void onComplete(Task task) {
        boolean z;
        boolean z2;
        nd1 nd1Var;
        boolean z3;
        String str;
        ekd ekdVar = (ekd) this.b;
        nd1 nd1Var2 = (nd1) this.c;
        px6 px6Var = ekdVar.b;
        mf6 mf6Var = ekd.i;
        if (task.isSuccessful()) {
            Bundle bundle = (Bundle) task.getResult();
            if (bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED")) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (true != z3) {
                str = "not existed";
            } else {
                str = "existed";
            }
            mf6Var.b("The module-to-client output switcher flag %s", str);
            if (z3) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(mf6Var.a, mf6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(nd1Var2.y)));
                if (!z && nd1Var2.y) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (px6Var == null && (nd1Var = ekdVar.c) != null) {
                    boolean z4 = nd1Var.w;
                    boolean z5 = nd1Var.s;
                    qx6 qx6Var = new qx6();
                    if (Build.VERSION.SDK_INT >= 30) {
                        qx6Var.b = z2;
                        qx6Var.d = z4;
                        qx6Var.c = z5;
                    }
                    px6.i(new rx6(qx6Var));
                    Log.i(mf6Var.a, mf6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(ekdVar.f), Boolean.valueOf(z2), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                    if (z4) {
                        mld mldVar = ekdVar.e;
                        vye.h(mldVar);
                        ljd ljdVar = new ljd(mldVar);
                        px6.b();
                        px6.c().f = ljdVar;
                        wcf.a(y8f.CAST_TRANSFER_TO_LOCAL_ENABLED);
                        return;
                    }
                    return;
                }
            }
        }
        z = true;
        Log.i(mf6Var.a, mf6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(nd1Var2.y)));
        if (!z) {
        }
        z2 = false;
        if (px6Var == null) {
        }
    }

    public final void p(cye cyeVar) {
        if (cyeVar == null) {
            return;
        }
        try {
            yve t = hwe.t();
            t.c((zse) this.b);
            t.b();
            hwe.s((hwe) t.b, cyeVar);
            ((o31) this.c).p((hwe) t.a());
        } catch (Throwable th) {
            lod.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void q(toe toeVar, zse zseVar) {
        if (toeVar == null) {
            return;
        }
        try {
            yve t = hwe.t();
            t.c(zseVar);
            t.b();
            hwe.n((hwe) t.b, toeVar);
            ((o31) this.c).p((hwe) t.a());
        } catch (Throwable th) {
            lod.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void r(tpe tpeVar, zse zseVar) {
        try {
            yve t = hwe.t();
            t.c(zseVar);
            t.b();
            hwe.o((hwe) t.b, tpeVar);
            ((o31) this.c).p((hwe) t.a());
        } catch (Throwable th) {
            lod.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final int s() {
        return 1;
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        s5d s5dVar = (s5d) this.c;
        s5dVar.c.a(f);
        s5dVar.d.a(f);
        s5dVar.b.a(f);
        ((Runnable) this.b).run();
    }

    @Override
    public final void t0(String str, long j, long j2, long j3) {
        vgd vgdVar = (vgd) this.b;
        if (vgdVar != null) {
            vgdVar.t0(str, j, j2, j3);
        }
    }

    @Override
    public final Object then(Task task) {
        es9 es9Var = (es9) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        if (bundle2 != null && bundle2.containsKey("google.messenger")) {
            return es9Var.d(bundle).onSuccessTask(xo3.d, udd.a);
        }
        return task;
    }

    @Override
    public final void v0(float r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qkc.v0(float, int):void");
    }

    @Override
    public final void reset() {
    }

    public qkc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public qkc(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public qkc(Context context, zse zseVar) {
        this.a = (byte) 13;
        o31 o31Var = new o31((byte) 12);
        try {
            y7c.b(context);
            o31Var.c = y7c.a().c(r51.e).a("PLAY_BILLING_LIBRARY", new w34("proto"), new Object());
        } catch (Throwable unused) {
            o31Var.b = true;
        }
        this.c = o31Var;
        this.b = zseVar;
    }

    public qkc(IBinder iBinder) {
        this.a = (byte) 20;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new vud(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public qkc(ewd ewdVar) {
        this.a = (byte) 18;
        this.c = new Object();
        this.b = ewdVar;
        w9f.O3();
    }

    public qkc(g15 g15Var) {
        this.a = (byte) 5;
        this.b = new SparseIntArray();
        vye.h(g15Var);
        this.c = g15Var;
    }

    public qkc(byte b, boolean z) {
        this.a = b;
    }

    public qkc(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 21:
                this.c = new AtomicLong(-1L);
                this.b = new e15(context, mb4.o, new ymb("mlkit:vision"), d15.c);
                return;
            default:
                this.b = context;
                return;
        }
    }

    public qkc(wkc wkcVar) {
        this.a = (byte) 0;
        this.c = wkcVar;
        this.b = new Rect();
    }
}
