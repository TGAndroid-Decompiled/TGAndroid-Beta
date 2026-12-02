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
public final class ted implements idd {
    public final Context a;
    public final vcd b;
    public final Looper c;
    public final add d;
    public final add e;
    public final Map f;
    public final n35 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public ru2 l = null;
    public ru2 m = null;
    public boolean n = false;
    public byte p = 0;

    public ted(Context context, vcd vcdVar, ReentrantLock reentrantLock, Looper looper, t35 t35Var, bt btVar, bt btVar2, zf4 zf4Var, mv5 mv5Var, n35 n35Var, ArrayList arrayList, ArrayList arrayList2, bt btVar3, bt btVar4) {
        this.a = context;
        this.b = vcdVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = n35Var;
        this.d = new add(context, vcdVar, reentrantLock, looper, t35Var, btVar2, null, btVar4, null, arrayList2, new v59(this, (byte) 23));
        this.e = new add(context, vcdVar, reentrantLock, looper, t35Var, btVar, zf4Var, btVar3, mv5Var, arrayList, new yc9(this, (byte) 22));
        ?? lraVar = new lra(0);
        Iterator it = ((zs) btVar2.keySet()).iterator();
        while (it.hasNext()) {
            lraVar.put((ko) it.next(), this.d);
        }
        Iterator it2 = ((zs) btVar.keySet()).iterator();
        while (it2.hasNext()) {
            lraVar.put((ko) it2.next(), this.e);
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
    public final boolean b(ffd ffdVar) {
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
                add addVar = this.e;
                if (!(addVar.m instanceof mcd)) {
                    this.i.add(ffdVar);
                    if (this.p == 0) {
                        this.p = (byte) 1;
                    }
                    this.m = null;
                    addVar.a();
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
    public final hh0 c(hh0 hh0Var) {
        PendingIntent activity;
        add addVar = (add) this.f.get(hh0Var.o);
        v2f.i(addVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (addVar != this.e) {
            add addVar2 = this.d;
            addVar2.getClass();
            hh0Var.l();
            return addVar2.m.c(hh0Var);
        } else if (i()) {
            n35 n35Var = this.j;
            if (n35Var == null) {
                activity = null;
            } else {
                activity = PendingIntent.getActivity(this.a, System.identityHashCode(this.b), n35Var.m(), ked.a | 134217728);
            }
            hh0Var.o(new Status(4, null, activity, null));
            return hh0Var;
        } else {
            add addVar3 = this.e;
            addVar3.getClass();
            hh0Var.l();
            return addVar3.m.c(hh0Var);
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
            this.m = new ru2(4, null, null);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ted.g():boolean");
    }

    public final void h() {
        Set<ffd> set = this.i;
        for (ffd ffdVar : set) {
            ffdVar.i.release();
        }
        set.clear();
    }

    public final boolean i() {
        ru2 ru2Var = this.m;
        if (ru2Var != null && ru2Var.b == 4) {
            return true;
        }
        return false;
    }

    public final void j() {
        ru2 ru2Var;
        ru2 ru2Var2;
        ru2 ru2Var3 = this.l;
        add addVar = this.d;
        if (ru2Var3 != null && ru2Var3.c()) {
            ru2 ru2Var4 = this.m;
            if ((ru2Var4 != null && ru2Var4.c()) || i()) {
                byte b = this.p;
                if (b != 1) {
                    if (b != 2) {
                        Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                        this.p = (byte) 0;
                        return;
                    }
                    vcd vcdVar = this.b;
                    v2f.h(vcdVar);
                    vcdVar.g1(this.k);
                }
                h();
                this.p = (byte) 0;
                return;
            }
            ru2 ru2Var5 = this.m;
            if (ru2Var5 != null) {
                if (this.p == 1) {
                    h();
                    return;
                }
                k(ru2Var5);
                addVar.d();
                return;
            }
            return;
        }
        ru2 ru2Var6 = this.l;
        add addVar2 = this.e;
        if (ru2Var6 != null && (ru2Var2 = this.m) != null && ru2Var2.c()) {
            addVar2.d();
            ru2 ru2Var7 = this.l;
            v2f.h(ru2Var7);
            k(ru2Var7);
            return;
        }
        ru2 ru2Var8 = this.l;
        if (ru2Var8 != null && (ru2Var = this.m) != null) {
            if (addVar2.n < addVar.n) {
                ru2Var8 = ru2Var;
            }
            k(ru2Var8);
        }
    }

    public final void k(ru2 ru2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.f(ru2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
