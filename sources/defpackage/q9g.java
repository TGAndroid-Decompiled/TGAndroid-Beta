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
public final class q9g implements d8g {
    public final Context a;
    public final q7g b;
    public final Looper c;
    public final v7g d;
    public final v7g e;
    public final Map f;
    public final q75 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public wu2 l = null;
    public wu2 m = null;
    public boolean n = false;
    public byte p = 0;

    public q9g(Context context, q7g q7gVar, ReentrantLock reentrantLock, Looper looper, w75 w75Var, bu buVar, bu buVar2, bi4 bi4Var, sy5 sy5Var, q75 q75Var, ArrayList arrayList, ArrayList arrayList2, bu buVar3, bu buVar4) {
        this.a = context;
        this.b = q7gVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = q75Var;
        this.d = new v7g(context, q7gVar, reentrantLock, looper, w75Var, buVar2, null, buVar4, null, arrayList2, new q8b(this, (byte) 13));
        this.e = new v7g(context, q7gVar, reentrantLock, looper, w75Var, buVar, bi4Var, buVar3, sy5Var, arrayList, new whe(this, (byte) 10));
        ?? qvaVar = new qva(0);
        Iterator it = ((zt) buVar2.keySet()).iterator();
        while (it.hasNext()) {
            qvaVar.put((kp) it.next(), this.d);
        }
        Iterator it2 = ((zt) buVar.keySet()).iterator();
        while (it2.hasNext()) {
            qvaVar.put((kp) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(qvaVar);
    }

    @Override
    public final boolean a(bag bagVar) {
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
                v7g v7gVar = this.e;
                if (!(v7gVar.m instanceof h7g)) {
                    this.i.add(bagVar);
                    if (this.p == 0) {
                        this.p = (byte) 1;
                    }
                    this.m = null;
                    v7gVar.d();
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
    public final ji0 e(ji0 ji0Var) {
        PendingIntent activity;
        v7g v7gVar = (v7g) this.f.get(ji0Var.o);
        ryh.i(v7gVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (v7gVar != this.e) {
            v7g v7gVar2 = this.d;
            v7gVar2.getClass();
            ji0Var.l();
            return v7gVar2.m.e(ji0Var);
        } else if (i()) {
            q75 q75Var = this.j;
            if (q75Var == null) {
                activity = null;
            } else {
                activity = PendingIntent.getActivity(this.a, System.identityHashCode(this.b), q75Var.m(), f9g.a | 134217728);
            }
            ji0Var.o(new Status(4, null, activity, null));
            return ji0Var;
        } else {
            v7g v7gVar3 = this.e;
            v7gVar3.getClass();
            ji0Var.l();
            return v7gVar3.m.e(ji0Var);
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
            this.m = new wu2(4, null, null);
            if (z) {
                new yi9(this.c, (byte) 1).post(new o9g(this, (byte) 0));
            } else {
                h();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q9g.g():boolean");
    }

    public final void h() {
        Set<bag> set = this.i;
        for (bag bagVar : set) {
            bagVar.i.release();
        }
        set.clear();
    }

    public final boolean i() {
        wu2 wu2Var = this.m;
        if (wu2Var != null && wu2Var.b == 4) {
            return true;
        }
        return false;
    }

    public final void j() {
        wu2 wu2Var;
        wu2 wu2Var2;
        wu2 wu2Var3 = this.l;
        v7g v7gVar = this.d;
        if (wu2Var3 != null && wu2Var3.d()) {
            wu2 wu2Var4 = this.m;
            if ((wu2Var4 != null && wu2Var4.d()) || i()) {
                byte b = this.p;
                if (b != 1) {
                    if (b != 2) {
                        Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                        this.p = (byte) 0;
                        return;
                    }
                    q7g q7gVar = this.b;
                    ryh.h(q7gVar);
                    q7gVar.V(this.k);
                }
                h();
                this.p = (byte) 0;
                return;
            }
            wu2 wu2Var5 = this.m;
            if (wu2Var5 != null) {
                if (this.p == 1) {
                    h();
                    return;
                }
                k(wu2Var5);
                v7gVar.b();
                return;
            }
            return;
        }
        wu2 wu2Var6 = this.l;
        v7g v7gVar2 = this.e;
        if (wu2Var6 != null && (wu2Var2 = this.m) != null && wu2Var2.d()) {
            v7gVar2.b();
            wu2 wu2Var7 = this.l;
            ryh.h(wu2Var7);
            k(wu2Var7);
            return;
        }
        wu2 wu2Var8 = this.l;
        if (wu2Var8 != null && (wu2Var = this.m) != null) {
            if (v7gVar2.n < v7gVar.n) {
                wu2Var8 = wu2Var;
            }
            k(wu2Var8);
        }
    }

    public final void k(wu2 wu2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.h(wu2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
