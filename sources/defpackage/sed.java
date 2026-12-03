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
    public final m35 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public ru2 l = null;
    public ru2 m = null;
    public boolean n = false;
    public byte p = 0;

    public sed(Context context, ucd ucdVar, ReentrantLock reentrantLock, Looper looper, s35 s35Var, bt btVar, bt btVar2, yf4 yf4Var, lv5 lv5Var, m35 m35Var, ArrayList arrayList, ArrayList arrayList2, bt btVar3, bt btVar4) {
        this.a = context;
        this.b = ucdVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = m35Var;
        this.d = new zcd(context, ucdVar, reentrantLock, looper, s35Var, btVar2, null, btVar4, null, arrayList2, new u59(this, (byte) 23));
        this.e = new zcd(context, ucdVar, reentrantLock, looper, s35Var, btVar, yf4Var, btVar3, lv5Var, arrayList, new xc9(this, (byte) 22));
        ?? kraVar = new kra(0);
        Iterator it = ((zs) btVar2.keySet()).iterator();
        while (it.hasNext()) {
            kraVar.put((ko) it.next(), this.d);
        }
        Iterator it2 = ((zs) btVar.keySet()).iterator();
        while (it2.hasNext()) {
            kraVar.put((ko) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(kraVar);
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
    public final hh0 c(hh0 hh0Var) {
        PendingIntent activity;
        zcd zcdVar = (zcd) this.f.get(hh0Var.o);
        u2f.i(zcdVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (zcdVar != this.e) {
            zcd zcdVar2 = this.d;
            zcdVar2.getClass();
            hh0Var.l();
            return zcdVar2.m.c(hh0Var);
        } else if (i()) {
            m35 m35Var = this.j;
            if (m35Var == null) {
                activity = null;
            } else {
                activity = PendingIntent.getActivity(this.a, System.identityHashCode(this.b), m35Var.m(), jed.a | 134217728);
            }
            hh0Var.o(new Status(4, null, activity, null));
            return hh0Var;
        } else {
            zcd zcdVar3 = this.e;
            zcdVar3.getClass();
            hh0Var.l();
            return zcdVar3.m.c(hh0Var);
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
                new ke9(this.c, (byte) 1).post(new opa(this, (byte) 26));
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
        zcd zcdVar = this.d;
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
                    ucd ucdVar = this.b;
                    u2f.h(ucdVar);
                    ucdVar.g1(this.k);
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
                zcdVar.d();
                return;
            }
            return;
        }
        ru2 ru2Var6 = this.l;
        zcd zcdVar2 = this.e;
        if (ru2Var6 != null && (ru2Var2 = this.m) != null && ru2Var2.c()) {
            zcdVar2.d();
            ru2 ru2Var7 = this.l;
            u2f.h(ru2Var7);
            k(ru2Var7);
            return;
        }
        ru2 ru2Var8 = this.l;
        if (ru2Var8 != null && (ru2Var = this.m) != null) {
            if (zcdVar2.n < zcdVar.n) {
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
