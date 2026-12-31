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
public final class fhg implements tfg {
    public final Context a;
    public final gfg b;
    public final Looper c;
    public final lfg d;
    public final lfg e;
    public final Map f;
    public final w45 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public gt2 l = null;
    public gt2 m = null;
    public boolean n = false;
    public byte p = 0;

    public fhg(Context context, gfg gfgVar, ReentrantLock reentrantLock, Looper looper, b55 b55Var, cu cuVar, cu cuVar2, xf4 xf4Var, iv5 iv5Var, w45 w45Var, ArrayList arrayList, ArrayList arrayList2, cu cuVar3, cu cuVar4) {
        this.a = context;
        this.b = gfgVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = w45Var;
        this.d = new lfg(context, gfgVar, reentrantLock, looper, b55Var, cuVar2, null, cuVar4, null, arrayList2, new ina(this, (byte) 15));
        this.e = new lfg(context, gfgVar, reentrantLock, looper, b55Var, cuVar, xf4Var, cuVar3, iv5Var, arrayList, new m59(this, (byte) 29));
        ?? zoaVar = new zoa(0);
        Iterator it = ((au) cuVar2.keySet()).iterator();
        while (it.hasNext()) {
            zoaVar.put((mp) it.next(), this.d);
        }
        Iterator it2 = ((au) cuVar.keySet()).iterator();
        while (it2.hasNext()) {
            zoaVar.put((mp) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(zoaVar);
    }

    @Override
    public final boolean a(qhg qhgVar) {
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
                lfg lfgVar = this.e;
                if (!(lfgVar.m instanceof xeg)) {
                    this.i.add(qhgVar);
                    if (this.p == 0) {
                        this.p = (byte) 1;
                    }
                    this.m = null;
                    lfgVar.d();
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
        this.m = null;
        this.l = null;
        this.p = (byte) 0;
        this.d.b();
        this.e.b();
        h();
    }

    @Override
    public final void c(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.e.c(str.concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.d.c(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override
    public final void d() {
        this.p = (byte) 2;
        this.n = false;
        this.m = null;
        this.l = null;
        this.d.d();
        this.e.d();
    }

    @Override
    public final di0 e(di0 di0Var) {
        PendingIntent activity;
        lfg lfgVar = (lfg) this.f.get(di0Var.o);
        z6i.i(lfgVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (lfgVar != this.e) {
            lfg lfgVar2 = this.d;
            lfgVar2.getClass();
            di0Var.l();
            return lfgVar2.m.e(di0Var);
        } else if (i()) {
            w45 w45Var = this.j;
            if (w45Var == null) {
                activity = null;
            } else {
                activity = PendingIntent.getActivity(this.a, System.identityHashCode(this.b), w45Var.m(), wgg.a | 134217728);
            }
            di0Var.o(new Status(4, null, activity, null));
            return di0Var;
        } else {
            lfg lfgVar3 = this.e;
            lfgVar3.getClass();
            di0Var.l();
            return lfgVar3.m.e(di0Var);
        }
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
            this.e.b();
            this.m = new gt2(4, null, null);
            if (z) {
                new od9(this.c, (byte) 1).post(new cgg(this, (byte) 2));
            } else {
                h();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fhg.g():boolean");
    }

    public final void h() {
        Set<qhg> set = this.i;
        for (qhg qhgVar : set) {
            qhgVar.i.release();
        }
        set.clear();
    }

    public final boolean i() {
        gt2 gt2Var = this.m;
        if (gt2Var != null && gt2Var.b == 4) {
            return true;
        }
        return false;
    }

    public final void j() {
        gt2 gt2Var;
        gt2 gt2Var2;
        gt2 gt2Var3 = this.l;
        lfg lfgVar = this.d;
        if (gt2Var3 != null && gt2Var3.d()) {
            gt2 gt2Var4 = this.m;
            if ((gt2Var4 != null && gt2Var4.d()) || i()) {
                byte b = this.p;
                if (b != 1) {
                    if (b != 2) {
                        Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                        this.p = (byte) 0;
                        return;
                    }
                    gfg gfgVar = this.b;
                    z6i.h(gfgVar);
                    gfgVar.p0(this.k);
                }
                h();
                this.p = (byte) 0;
                return;
            }
            gt2 gt2Var5 = this.m;
            if (gt2Var5 != null) {
                if (this.p == 1) {
                    h();
                    return;
                }
                k(gt2Var5);
                lfgVar.b();
                return;
            }
            return;
        }
        gt2 gt2Var6 = this.l;
        lfg lfgVar2 = this.e;
        if (gt2Var6 != null && (gt2Var2 = this.m) != null && gt2Var2.d()) {
            lfgVar2.b();
            gt2 gt2Var7 = this.l;
            z6i.h(gt2Var7);
            k(gt2Var7);
            return;
        }
        gt2 gt2Var8 = this.l;
        if (gt2Var8 != null && (gt2Var = this.m) != null) {
            if (lfgVar2.n < lfgVar.n) {
                gt2Var8 = gt2Var;
            }
            k(gt2Var8);
        }
    }

    public final void k(gt2 gt2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.j(gt2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
