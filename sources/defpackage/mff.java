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
public final class mff implements zdf {
    public final Context a;
    public final mdf b;
    public final Looper c;
    public final rdf d;
    public final rdf e;
    public final Map f;
    public final sb5 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public nx2 l = null;
    public nx2 m = null;
    public boolean n = false;
    public byte p = 0;

    public mff(Context context, mdf mdfVar, ReentrantLock reentrantLock, Looper looper, xb5 xb5Var, pu puVar, pu puVar2, tl4 tl4Var, f46 f46Var, sb5 sb5Var, ArrayList arrayList, ArrayList arrayList2, pu puVar3, pu puVar4) {
        this.a = context;
        this.b = mdfVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = sb5Var;
        this.d = new rdf(context, mdfVar, reentrantLock, looper, xb5Var, puVar2, null, puVar4, null, arrayList2, new tee(this, (byte) 5));
        this.e = new rdf(context, mdfVar, reentrantLock, looper, xb5Var, puVar, tl4Var, puVar3, f46Var, arrayList, new qs8(this, (byte) 29));
        ?? x4bVar = new x4b(0);
        Iterator it = ((nu) puVar2.keySet()).iterator();
        while (it.hasNext()) {
            x4bVar.put((xp) it.next(), this.d);
        }
        Iterator it2 = ((nu) puVar.keySet()).iterator();
        while (it2.hasNext()) {
            x4bVar.put((xp) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(x4bVar);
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
    public final cj0 b(cj0 cj0Var) {
        PendingIntent activity;
        rdf rdfVar = (rdf) this.f.get(cj0Var.o);
        g4h.i(rdfVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (rdfVar != this.e) {
            rdf rdfVar2 = this.d;
            rdfVar2.getClass();
            cj0Var.l();
            return rdfVar2.m.b(cj0Var);
        } else if (i()) {
            sb5 sb5Var = this.j;
            if (sb5Var == null) {
                activity = null;
            } else {
                activity = PendingIntent.getActivity(this.a, System.identityHashCode(this.b), sb5Var.m(), bff.a | 134217728);
            }
            cj0Var.o(new Status(4, null, activity, null));
            return cj0Var;
        } else {
            rdf rdfVar3 = this.e;
            rdfVar3.getClass();
            cj0Var.l();
            return rdfVar3.m.b(cj0Var);
        }
    }

    @Override
    public final boolean c(zff zffVar) {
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
                rdf rdfVar = this.e;
                if (!(rdfVar.m instanceof ddf)) {
                    this.i.add(zffVar);
                    if (this.p == 0) {
                        this.p = (byte) 1;
                    }
                    this.m = null;
                    rdfVar.a();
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
            this.m = new nx2(4, null, null);
            if (z) {
                new lq9(this.c, (byte) 1).post(new d3b(this, (byte) 26));
            } else {
                h();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mff.g():boolean");
    }

    public final void h() {
        Set<zff> set = this.i;
        for (zff zffVar : set) {
            zffVar.i.release();
        }
        set.clear();
    }

    public final boolean i() {
        nx2 nx2Var = this.m;
        if (nx2Var != null && nx2Var.b == 4) {
            return true;
        }
        return false;
    }

    public final void j() {
        nx2 nx2Var;
        nx2 nx2Var2;
        nx2 nx2Var3 = this.l;
        rdf rdfVar = this.d;
        if (nx2Var3 != null && nx2Var3.d()) {
            nx2 nx2Var4 = this.m;
            if ((nx2Var4 != null && nx2Var4.d()) || i()) {
                byte b = this.p;
                if (b != 1) {
                    if (b != 2) {
                        Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                        this.p = (byte) 0;
                        return;
                    }
                    mdf mdfVar = this.b;
                    g4h.h(mdfVar);
                    mdfVar.M(this.k);
                }
                h();
                this.p = (byte) 0;
                return;
            }
            nx2 nx2Var5 = this.m;
            if (nx2Var5 != null) {
                if (this.p == 1) {
                    h();
                    return;
                }
                k(nx2Var5);
                rdfVar.d();
                return;
            }
            return;
        }
        nx2 nx2Var6 = this.l;
        rdf rdfVar2 = this.e;
        if (nx2Var6 != null && (nx2Var2 = this.m) != null && nx2Var2.d()) {
            rdfVar2.d();
            nx2 nx2Var7 = this.l;
            g4h.h(nx2Var7);
            k(nx2Var7);
            return;
        }
        nx2 nx2Var8 = this.l;
        if (nx2Var8 != null && (nx2Var = this.m) != null) {
            if (rdfVar2.n < rdfVar.n) {
                nx2Var8 = nx2Var;
            }
            k(nx2Var8);
        }
    }

    public final void k(nx2 nx2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.e(nx2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
