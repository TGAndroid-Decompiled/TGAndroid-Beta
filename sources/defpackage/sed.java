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
public final class sed implements hdd {
    public final Context a;
    public final ucd b;
    public final Looper c;
    public final zcd d;
    public final zcd e;
    public final Map f;
    public final o35 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public su2 l = null;
    public su2 m = null;
    public boolean n = false;
    public byte p = 0;

    public sed(Context context, ucd ucdVar, ReentrantLock reentrantLock, Looper looper, u35 u35Var, ct ctVar, ct ctVar2, ag4 ag4Var, nv5 nv5Var, o35 o35Var, ArrayList arrayList, ArrayList arrayList2, ct ctVar3, ct ctVar4) {
        this.a = context;
        this.b = ucdVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = o35Var;
        this.d = new zcd(context, ucdVar, reentrantLock, looper, u35Var, ctVar2, null, ctVar4, null, arrayList2, new v59(this, (byte) 23));
        this.e = new zcd(context, ucdVar, reentrantLock, looper, u35Var, ctVar, ag4Var, ctVar3, nv5Var, arrayList, new yc9(this, (byte) 22));
        ?? lraVar = new lra(0);
        Iterator it = ((at) ctVar2.keySet()).iterator();
        while (it.hasNext()) {
            lraVar.put((lo) it.next(), this.d);
        }
        Iterator it2 = ((at) ctVar.keySet()).iterator();
        while (it2.hasNext()) {
            lraVar.put((lo) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(lraVar);
    }

    @Override
    public final void a() {
        this.p = (byte) 2;
        this.n = false;
        this.m = null;
        this.l = null;
        this.d.a();
        this.e.a();
    }

    @Override
    public final boolean b(efd efdVar) {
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
                zcd zcdVar = this.e;
                if (!(zcdVar.m instanceof lcd)) {
                    this.i.add(efdVar);
                    if (this.p == 0) {
                        this.p = (byte) 1;
                    }
                    this.m = null;
                    zcdVar.a();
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
    public final ih0 c(ih0 ih0Var) {
        PendingIntent activity;
        zcd zcdVar = (zcd) this.f.get(ih0Var.o);
        u2f.i(zcdVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (zcdVar != this.e) {
            zcd zcdVar2 = this.d;
            zcdVar2.getClass();
            ih0Var.l();
            return zcdVar2.m.c(ih0Var);
        } else if (i()) {
            o35 o35Var = this.j;
            if (o35Var == null) {
                activity = null;
            } else {
                activity = PendingIntent.getActivity(this.a, System.identityHashCode(this.b), o35Var.m(), jed.a | 134217728);
            }
            ih0Var.o(new Status(4, null, activity, null));
            return ih0Var;
        } else {
            zcd zcdVar3 = this.e;
            zcdVar3.getClass();
            ih0Var.l();
            return zcdVar3.m.c(ih0Var);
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
            this.m = new su2(4, null, null);
            if (z) {
                new le9(this.c, (byte) 1).post(new ppa(this, (byte) 26));
            } else {
                h();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sed.g():boolean");
    }

    public final void h() {
        Set<efd> set = this.i;
        for (efd efdVar : set) {
            efdVar.i.release();
        }
        set.clear();
    }

    public final boolean i() {
        su2 su2Var = this.m;
        if (su2Var != null && su2Var.b == 4) {
            return true;
        }
        return false;
    }

    public final void j() {
        su2 su2Var;
        su2 su2Var2;
        su2 su2Var3 = this.l;
        zcd zcdVar = this.d;
        if (su2Var3 != null && su2Var3.c()) {
            su2 su2Var4 = this.m;
            if ((su2Var4 != null && su2Var4.c()) || i()) {
                byte b = this.p;
                if (b != 1) {
                    if (b != 2) {
                        Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                        this.p = (byte) 0;
                        return;
                    }
                    ucd ucdVar = this.b;
                    u2f.h(ucdVar);
                    ucdVar.g1(this.k);
                }
                h();
                this.p = (byte) 0;
                return;
            }
            su2 su2Var5 = this.m;
            if (su2Var5 != null) {
                if (this.p == 1) {
                    h();
                    return;
                }
                k(su2Var5);
                zcdVar.d();
                return;
            }
            return;
        }
        su2 su2Var6 = this.l;
        zcd zcdVar2 = this.e;
        if (su2Var6 != null && (su2Var2 = this.m) != null && su2Var2.c()) {
            zcdVar2.d();
            su2 su2Var7 = this.l;
            u2f.h(su2Var7);
            k(su2Var7);
            return;
        }
        su2 su2Var8 = this.l;
        if (su2Var8 != null && (su2Var = this.m) != null) {
            if (zcdVar2.n < zcdVar.n) {
                su2Var8 = su2Var;
            }
            k(su2Var8);
        }
    }

    public final void k(su2 su2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.f(su2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
