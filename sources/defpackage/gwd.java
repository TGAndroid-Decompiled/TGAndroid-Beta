package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import j$.util.DesugarCollections;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;
public final class gwd implements tud {
    public final Context a;
    public final gud b;
    public final Looper c;
    public final lud d;
    public final lud e;
    public final Map f;
    public final yb5 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public vx2 l = null;
    public vx2 m = null;
    public boolean n = false;
    public byte p = 0;

    public gwd(Context context, gud gudVar, ReentrantLock reentrantLock, Looper looper, dc5 dc5Var, ru ruVar, ru ruVar2, am4 am4Var, n46 n46Var, yb5 yb5Var, ArrayList arrayList, ArrayList arrayList2, ru ruVar3, ru ruVar4) {
        this.a = context;
        this.b = gudVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = yb5Var;
        this.d = new lud(context, gudVar, reentrantLock, looper, dc5Var, ruVar2, null, ruVar4, null, arrayList2, new eg9(this, (byte) 29));
        this.e = new lud(context, gudVar, reentrantLock, looper, dc5Var, ruVar, am4Var, ruVar3, n46Var, arrayList, new r39(this, (byte) 27));
        ?? f5bVar = new f5b(0);
        Iterator it = ((pu) ruVar2.keySet()).iterator();
        while (it.hasNext()) {
            f5bVar.put((zp) it.next(), this.d);
        }
        Iterator it2 = ((pu) ruVar.keySet()).iterator();
        while (it2.hasNext()) {
            f5bVar.put((zp) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(f5bVar);
    }

    @Override
    public final boolean a(swd swdVar) {
        boolean z;
        this.o.lock();
        try {
            ReentrantLock reentrantLock = this.o;
            reentrantLock.lock();
            boolean z2 = true;
            if (this.p == 2) {
                z = true;
            } else {
                z = false;
            }
            reentrantLock.unlock();
            if (z || g()) {
                lud ludVar = this.e;
                if (!(ludVar.m instanceof xtd)) {
                    this.i.add(swdVar);
                    if (this.p == 0) {
                        this.p = (byte) 1;
                    }
                    this.m = null;
                    ludVar.b();
                    return z2;
                }
            }
            z2 = false;
            return z2;
        } finally {
            this.o.unlock();
        }
    }

    @Override
    public final void b() {
        this.p = (byte) 2;
        this.n = false;
        this.m = null;
        this.l = null;
        this.d.b();
        this.e.b();
    }

    @Override
    public final fj0 c(fj0 fj0Var) {
        PendingIntent activity;
        lud ludVar = (lud) this.f.get(fj0Var.o);
        zkf.i(ludVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (ludVar != this.e) {
            lud ludVar2 = this.d;
            ludVar2.getClass();
            fj0Var.l();
            return ludVar2.m.c(fj0Var);
        } else if (i()) {
            yb5 yb5Var = this.j;
            if (yb5Var == null) {
                activity = null;
            } else {
                activity = PendingIntent.getActivity(this.a, System.identityHashCode(this.b), yb5Var.m(), vvd.a | 134217728);
            }
            fj0Var.o(new Status(4, null, activity, null));
            return fj0Var;
        } else {
            lud ludVar3 = this.e;
            ludVar3.getClass();
            fj0Var.l();
            return ludVar3.m.c(fj0Var);
        }
    }

    @Override
    public final void d() {
        this.m = null;
        this.l = null;
        this.p = (byte) 0;
        this.d.d();
        this.e.d();
        h();
    }

    @Override
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.e.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.d.e(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override
    public final void f() {
        boolean z;
        ReentrantLock reentrantLock = this.o;
        reentrantLock.lock();
        try {
            reentrantLock.lock();
            if (this.p == 2) {
                z = true;
            } else {
                z = false;
            }
            reentrantLock.unlock();
            this.e.d();
            this.m = new vx2(4, null, null);
            if (z) {
                new rq9(this.c, (byte) 1).post(new l3b(this, (byte) 26));
            } else {
                h();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gwd.g():boolean");
    }

    public final void h() {
        Set<swd> set = this.i;
        for (swd swdVar : set) {
            swdVar.i.release();
        }
        set.clear();
    }

    public final boolean i() {
        vx2 vx2Var = this.m;
        if (vx2Var != null && vx2Var.b == 4) {
            return true;
        }
        return false;
    }

    public final void j() {
        vx2 vx2Var;
        vx2 vx2Var2;
        vx2 vx2Var3 = this.l;
        lud ludVar = this.d;
        if (vx2Var3 != null && vx2Var3.d()) {
            vx2 vx2Var4 = this.m;
            if ((vx2Var4 != null && vx2Var4.d()) || i()) {
                byte b = this.p;
                if (b != 1) {
                    if (b != 2) {
                        Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                        this.p = (byte) 0;
                        return;
                    }
                    gud gudVar = this.b;
                    zkf.h(gudVar);
                    gudVar.O(this.k);
                }
                h();
                this.p = (byte) 0;
                return;
            }
            vx2 vx2Var5 = this.m;
            if (vx2Var5 != null) {
                if (this.p == 1) {
                    h();
                    return;
                }
                k(vx2Var5);
                ludVar.d();
                return;
            }
            return;
        }
        vx2 vx2Var6 = this.l;
        lud ludVar2 = this.e;
        if (vx2Var6 != null && (vx2Var2 = this.m) != null && vx2Var2.d()) {
            ludVar2.d();
            vx2 vx2Var7 = this.l;
            zkf.h(vx2Var7);
            k(vx2Var7);
            return;
        }
        vx2 vx2Var8 = this.l;
        if (vx2Var8 != null && (vx2Var = this.m) != null) {
            if (ludVar2.n < ludVar.n) {
                vx2Var8 = vx2Var;
            }
            k(vx2Var8);
        }
    }

    public final void k(vx2 vx2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.f(vx2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
