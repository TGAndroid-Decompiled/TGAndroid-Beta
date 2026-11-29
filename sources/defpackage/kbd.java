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
public final class kbd implements z9d {
    public final Context a;
    public final m9d b;
    public final Looper c;
    public final r9d d;
    public final r9d e;
    public final Map f;
    public final w15 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public cu2 l = null;
    public cu2 m = null;
    public boolean n = false;
    public byte p = 0;

    public kbd(Context context, m9d m9dVar, ReentrantLock reentrantLock, Looper looper, b25 b25Var, qt qtVar, qt qtVar2, q0c q0cVar, mt5 mt5Var, w15 w15Var, ArrayList arrayList, ArrayList arrayList2, qt qtVar3, qt qtVar4) {
        this.a = context;
        this.b = m9dVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = w15Var;
        this.d = new r9d(context, m9dVar, reentrantLock, looper, b25Var, qtVar2, null, qtVar4, null, arrayList2, new e29(this, (byte) 24));
        this.e = new r9d(context, m9dVar, reentrantLock, looper, b25Var, qtVar, q0cVar, qtVar3, mt5Var, arrayList, new et8(this, (byte) 27));
        ?? poaVar = new poa(0);
        Iterator it = ((ot) qtVar2.keySet()).iterator();
        while (it.hasNext()) {
            poaVar.put((yo) it.next(), this.d);
        }
        Iterator it2 = ((ot) qtVar.keySet()).iterator();
        while (it2.hasNext()) {
            poaVar.put((yo) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(poaVar);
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
    public final boolean b(wbd wbdVar) {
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
                r9d r9dVar = this.e;
                if (!(r9dVar.m instanceof d9d)) {
                    this.i.add(wbdVar);
                    if (this.p == 0) {
                        this.p = (byte) 1;
                    }
                    this.m = null;
                    r9dVar.a();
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
    public final kh0 c(kh0 kh0Var) {
        PendingIntent activity;
        r9d r9dVar = (r9d) this.f.get(kh0Var.o);
        hze.i(r9dVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (r9dVar != this.e) {
            r9d r9dVar2 = this.d;
            r9dVar2.getClass();
            kh0Var.l();
            return r9dVar2.m.c(kh0Var);
        } else if (i()) {
            w15 w15Var = this.j;
            if (w15Var == null) {
                activity = null;
            } else {
                activity = PendingIntent.getActivity(this.a, System.identityHashCode(this.b), w15Var.m(), bbd.a | 134217728);
            }
            kh0Var.o(new Status(4, null, activity, null));
            return kh0Var;
        } else {
            r9d r9dVar3 = this.e;
            r9dVar3.getClass();
            kh0Var.l();
            return r9dVar3.m.c(kh0Var);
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
            this.m = new cu2(4, null, null);
            if (z) {
                new tb9(this.c, (byte) 1).post(new mpa(this, (byte) 24));
            } else {
                h();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kbd.g():boolean");
    }

    public final void h() {
        Set<wbd> set = this.i;
        for (wbd wbdVar : set) {
            wbdVar.i.release();
        }
        set.clear();
    }

    public final boolean i() {
        cu2 cu2Var = this.m;
        if (cu2Var != null && cu2Var.b == 4) {
            return true;
        }
        return false;
    }

    public final void j() {
        cu2 cu2Var;
        cu2 cu2Var2;
        cu2 cu2Var3 = this.l;
        r9d r9dVar = this.d;
        if (cu2Var3 != null && cu2Var3.c()) {
            cu2 cu2Var4 = this.m;
            if ((cu2Var4 != null && cu2Var4.c()) || i()) {
                byte b = this.p;
                if (b != 1) {
                    if (b != 2) {
                        Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                        this.p = (byte) 0;
                        return;
                    }
                    m9d m9dVar = this.b;
                    hze.h(m9dVar);
                    m9dVar.g1(this.k);
                }
                h();
                this.p = (byte) 0;
                return;
            }
            cu2 cu2Var5 = this.m;
            if (cu2Var5 != null) {
                if (this.p == 1) {
                    h();
                    return;
                }
                k(cu2Var5);
                r9dVar.d();
                return;
            }
            return;
        }
        cu2 cu2Var6 = this.l;
        r9d r9dVar2 = this.e;
        if (cu2Var6 != null && (cu2Var2 = this.m) != null && cu2Var2.c()) {
            r9dVar2.d();
            cu2 cu2Var7 = this.l;
            hze.h(cu2Var7);
            k(cu2Var7);
            return;
        }
        cu2 cu2Var8 = this.l;
        if (cu2Var8 != null && (cu2Var = this.m) != null) {
            if (r9dVar2.n < r9dVar.n) {
                cu2Var8 = cu2Var;
            }
            k(cu2Var8);
        }
    }

    public final void k(cu2 cu2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.v(cu2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
