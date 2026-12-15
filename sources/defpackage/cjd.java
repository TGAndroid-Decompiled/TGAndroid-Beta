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
public final class cjd implements phd {
    public final Context a;
    public final chd b;
    public final Looper c;
    public final hhd d;
    public final hhd e;
    public final Map f;
    public final y55 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public mv2 l = null;
    public mv2 m = null;
    public boolean n = false;
    public byte p = 0;

    public cjd(Context context, chd chdVar, ReentrantLock reentrantLock, Looper looper, e65 e65Var, pt ptVar, pt ptVar2, gh4 gh4Var, ay5 ay5Var, y55 y55Var, ArrayList arrayList, ArrayList arrayList2, pt ptVar3, pt ptVar4) {
        this.a = context;
        this.b = chdVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = y55Var;
        this.d = new hhd(context, chdVar, reentrantLock, looper, e65Var, ptVar2, null, ptVar4, null, arrayList2, new ajd(this, (byte) 0));
        this.e = new hhd(context, chdVar, reentrantLock, looper, e65Var, ptVar, gh4Var, ptVar3, ay5Var, arrayList, new vid(this, (byte) 1));
        ?? lvaVar = new lva(0);
        Iterator it = ((nt) ptVar2.keySet()).iterator();
        while (it.hasNext()) {
            lvaVar.put((yo) it.next(), this.d);
        }
        Iterator it2 = ((nt) ptVar.keySet()).iterator();
        while (it2.hasNext()) {
            lvaVar.put((yo) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(lvaVar);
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
    public final boolean b(njd njdVar) {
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
            if (z || f()) {
                hhd hhdVar = this.e;
                if (!(hhdVar.m instanceof tgd)) {
                    this.i.add(njdVar);
                    if (this.p == 0) {
                        this.p = (byte) 1;
                    }
                    this.m = null;
                    hhdVar.a();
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
    public final void c() {
        this.m = null;
        this.l = null;
        this.p = (byte) 0;
        this.d.c();
        this.e.c();
        h();
    }

    @Override
    public final void d(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.e.d(str.concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.d.d(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override
    public final void e() {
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
            this.e.c();
            this.m = new mv2(4, null, null);
            if (z) {
                new ai9(this.c, (byte) 1).post(new aua(this, (byte) 25));
            } else {
                h();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cjd.f():boolean");
    }

    @Override
    public final th0 g(th0 th0Var) {
        PendingIntent activity;
        hhd hhdVar = (hhd) this.f.get(th0Var.o);
        j7f.i(hhdVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (hhdVar != this.e) {
            hhd hhdVar2 = this.d;
            hhdVar2.getClass();
            th0Var.l();
            return hhdVar2.m.g(th0Var);
        } else if (i()) {
            y55 y55Var = this.j;
            if (y55Var == null) {
                activity = null;
            } else {
                activity = PendingIntent.getActivity(this.a, System.identityHashCode(this.b), y55Var.m(), rid.a | 134217728);
            }
            th0Var.o(new Status(4, null, activity, null));
            return th0Var;
        } else {
            hhd hhdVar3 = this.e;
            hhdVar3.getClass();
            th0Var.l();
            return hhdVar3.m.g(th0Var);
        }
    }

    public final void h() {
        Set<njd> set = this.i;
        for (njd njdVar : set) {
            njdVar.i.release();
        }
        set.clear();
    }

    public final boolean i() {
        mv2 mv2Var = this.m;
        if (mv2Var != null && mv2Var.b == 4) {
            return true;
        }
        return false;
    }

    public final void j() {
        mv2 mv2Var;
        mv2 mv2Var2;
        mv2 mv2Var3 = this.l;
        hhd hhdVar = this.d;
        if (mv2Var3 != null && mv2Var3.c()) {
            mv2 mv2Var4 = this.m;
            if ((mv2Var4 != null && mv2Var4.c()) || i()) {
                byte b = this.p;
                if (b != 1) {
                    if (b != 2) {
                        Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                        this.p = (byte) 0;
                        return;
                    }
                    chd chdVar = this.b;
                    j7f.h(chdVar);
                    chdVar.d(this.k);
                }
                h();
                this.p = (byte) 0;
                return;
            }
            mv2 mv2Var5 = this.m;
            if (mv2Var5 != null) {
                if (this.p == 1) {
                    h();
                    return;
                }
                k(mv2Var5);
                hhdVar.c();
                return;
            }
            return;
        }
        mv2 mv2Var6 = this.l;
        hhd hhdVar2 = this.e;
        if (mv2Var6 != null && (mv2Var2 = this.m) != null && mv2Var2.c()) {
            hhdVar2.c();
            mv2 mv2Var7 = this.l;
            j7f.h(mv2Var7);
            k(mv2Var7);
            return;
        }
        mv2 mv2Var8 = this.l;
        if (mv2Var8 != null && (mv2Var = this.m) != null) {
            if (hhdVar2.n < hhdVar.n) {
                mv2Var8 = mv2Var;
            }
            k(mv2Var8);
        }
    }

    public final void k(mv2 mv2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.a(mv2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
