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
public final class tdd implements icd {
    public final Context a;
    public final vbd b;
    public final Looper c;
    public final acd d;
    public final acd e;
    public final Map f;
    public final t25 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public zt2 l = null;
    public zt2 m = null;
    public boolean n = false;
    public byte p = 0;

    public tdd(Context context, vbd vbdVar, ReentrantLock reentrantLock, Looper looper, z25 z25Var, os osVar, os osVar2, ef4 ef4Var, su5 su5Var, t25 t25Var, ArrayList arrayList, ArrayList arrayList2, os osVar3, os osVar4) {
        this.a = context;
        this.b = vbdVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = t25Var;
        this.d = new acd(context, vbdVar, reentrantLock, looper, z25Var, osVar2, null, osVar4, null, arrayList2, new qu8(this, (byte) 26));
        this.e = new acd(context, vbdVar, reentrantLock, looper, z25Var, osVar, ef4Var, osVar3, su5Var, arrayList, new wm8(this, (byte) 29));
        ?? uqaVar = new uqa(0);
        Iterator it = ((ms) osVar2.keySet()).iterator();
        while (it.hasNext()) {
            uqaVar.put((wn) it.next(), this.d);
        }
        Iterator it2 = ((ms) osVar.keySet()).iterator();
        while (it2.hasNext()) {
            uqaVar.put((wn) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(uqaVar);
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
    public final boolean b(eed eedVar) {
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
                acd acdVar = this.e;
                if (!(acdVar.m instanceof mbd)) {
                    this.i.add(eedVar);
                    if (this.p == 0) {
                        this.p = (byte) 1;
                    }
                    this.m = null;
                    acdVar.a();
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
    public final ug0 c(ug0 ug0Var) {
        PendingIntent activity;
        acd acdVar = (acd) this.f.get(ug0Var.o);
        w1f.i(acdVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (acdVar != this.e) {
            acd acdVar2 = this.d;
            acdVar2.getClass();
            ug0Var.l();
            return acdVar2.m.c(ug0Var);
        } else if (i()) {
            t25 t25Var = this.j;
            if (t25Var == null) {
                activity = null;
            } else {
                activity = PendingIntent.getActivity(this.a, System.identityHashCode(this.b), t25Var.m(), kdd.a | 134217728);
            }
            ug0Var.o(new Status(4, null, activity, null));
            return ug0Var;
        } else {
            acd acdVar3 = this.e;
            acdVar3.getClass();
            ug0Var.l();
            return acdVar3.m.c(ug0Var);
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
            this.m = new zt2(4, null, null);
            if (z) {
                new ud9(this.c, (byte) 1).post(new zoa(this, (byte) 26));
            } else {
                h();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tdd.g():boolean");
    }

    public final void h() {
        Set<eed> set = this.i;
        for (eed eedVar : set) {
            eedVar.i.release();
        }
        set.clear();
    }

    public final boolean i() {
        zt2 zt2Var = this.m;
        if (zt2Var != null && zt2Var.b == 4) {
            return true;
        }
        return false;
    }

    public final void j() {
        zt2 zt2Var;
        zt2 zt2Var2;
        zt2 zt2Var3 = this.l;
        acd acdVar = this.d;
        if (zt2Var3 != null && zt2Var3.c()) {
            zt2 zt2Var4 = this.m;
            if ((zt2Var4 != null && zt2Var4.c()) || i()) {
                byte b = this.p;
                if (b != 1) {
                    if (b != 2) {
                        Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                        this.p = (byte) 0;
                        return;
                    }
                    vbd vbdVar = this.b;
                    w1f.h(vbdVar);
                    vbdVar.j1(this.k);
                }
                h();
                this.p = (byte) 0;
                return;
            }
            zt2 zt2Var5 = this.m;
            if (zt2Var5 != null) {
                if (this.p == 1) {
                    h();
                    return;
                }
                k(zt2Var5);
                acdVar.d();
                return;
            }
            return;
        }
        zt2 zt2Var6 = this.l;
        acd acdVar2 = this.e;
        if (zt2Var6 != null && (zt2Var2 = this.m) != null && zt2Var2.c()) {
            acdVar2.d();
            zt2 zt2Var7 = this.l;
            w1f.h(zt2Var7);
            k(zt2Var7);
            return;
        }
        zt2 zt2Var8 = this.l;
        if (zt2Var8 != null && (zt2Var = this.m) != null) {
            if (acdVar2.n < acdVar.n) {
                zt2Var8 = zt2Var;
            }
            k(zt2Var8);
        }
    }

    public final void k(zt2 zt2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.v(zt2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
