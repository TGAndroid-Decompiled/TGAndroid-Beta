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
public final class omd implements dld {
    public final Context a;
    public final qkd b;
    public final Looper c;
    public final vkd d;
    public final vkd e;
    public final Map f;
    public final k65 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public kv2 l = null;
    public kv2 m = null;
    public boolean n = false;
    public byte p = 0;

    public omd(Context context, qkd qkdVar, ReentrantLock reentrantLock, Looper looper, p65 p65Var, pt ptVar, pt ptVar2, eh4 eh4Var, oy5 oy5Var, k65 k65Var, ArrayList arrayList, ArrayList arrayList2, pt ptVar3, pt ptVar4) {
        this.a = context;
        this.b = qkdVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = k65Var;
        this.d = new vkd(context, qkdVar, reentrantLock, looper, p65Var, ptVar2, null, ptVar4, null, arrayList2, new rdd(this, (byte) 3));
        this.e = new vkd(context, qkdVar, reentrantLock, looper, p65Var, ptVar, eh4Var, ptVar3, oy5Var, arrayList, new dgd(this, (byte) 3));
        ?? nxaVar = new nxa(0);
        Iterator it = ((nt) ptVar2.keySet()).iterator();
        while (it.hasNext()) {
            nxaVar.put((yo) it.next(), this.d);
        }
        Iterator it2 = ((nt) ptVar.keySet()).iterator();
        while (it2.hasNext()) {
            nxaVar.put((yo) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(nxaVar);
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
    public final th0 b(th0 th0Var) {
        PendingIntent activity;
        vkd vkdVar = (vkd) this.f.get(th0Var.o);
        raf.i(vkdVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (vkdVar != this.e) {
            vkd vkdVar2 = this.d;
            vkdVar2.getClass();
            th0Var.l();
            return vkdVar2.m.b(th0Var);
        } else if (i()) {
            k65 k65Var = this.j;
            if (k65Var == null) {
                activity = null;
            } else {
                activity = PendingIntent.getActivity(this.a, System.identityHashCode(this.b), k65Var.m(), fmd.a | 134217728);
            }
            th0Var.o(new Status(4, null, activity, null));
            return th0Var;
        } else {
            vkd vkdVar3 = this.e;
            vkdVar3.getClass();
            th0Var.l();
            return vkdVar3.m.b(th0Var);
        }
    }

    @Override
    public final boolean c(zmd zmdVar) {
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
                vkd vkdVar = this.e;
                if (!(vkdVar.m instanceof hkd)) {
                    this.i.add(zmdVar);
                    if (this.p == 0) {
                        this.p = (byte) 1;
                    }
                    this.m = null;
                    vkdVar.a();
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
            this.m = new kv2(4, null, null);
            if (z) {
                new yj9(this.c, (byte) 1).post(new uva(this, (byte) 26));
            } else {
                h();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.omd.g():boolean");
    }

    public final void h() {
        Set<zmd> set = this.i;
        for (zmd zmdVar : set) {
            zmdVar.i.release();
        }
        set.clear();
    }

    public final boolean i() {
        kv2 kv2Var = this.m;
        if (kv2Var != null && kv2Var.b == 4) {
            return true;
        }
        return false;
    }

    public final void j() {
        kv2 kv2Var;
        kv2 kv2Var2;
        kv2 kv2Var3 = this.l;
        vkd vkdVar = this.d;
        if (kv2Var3 != null && kv2Var3.d()) {
            kv2 kv2Var4 = this.m;
            if ((kv2Var4 != null && kv2Var4.d()) || i()) {
                byte b = this.p;
                if (b != 1) {
                    if (b != 2) {
                        Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                        this.p = (byte) 0;
                        return;
                    }
                    qkd qkdVar = this.b;
                    raf.h(qkdVar);
                    qkdVar.o(this.k);
                }
                h();
                this.p = (byte) 0;
                return;
            }
            kv2 kv2Var5 = this.m;
            if (kv2Var5 != null) {
                if (this.p == 1) {
                    h();
                    return;
                }
                k(kv2Var5);
                vkdVar.d();
                return;
            }
            return;
        }
        kv2 kv2Var6 = this.l;
        vkd vkdVar2 = this.e;
        if (kv2Var6 != null && (kv2Var2 = this.m) != null && kv2Var2.d()) {
            vkdVar2.d();
            kv2 kv2Var7 = this.l;
            raf.h(kv2Var7);
            k(kv2Var7);
            return;
        }
        kv2 kv2Var8 = this.l;
        if (kv2Var8 != null && (kv2Var = this.m) != null) {
            if (vkdVar2.n < vkdVar.n) {
                kv2Var8 = kv2Var;
            }
            k(kv2Var8);
        }
    }

    public final void k(kv2 kv2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.c(kv2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
