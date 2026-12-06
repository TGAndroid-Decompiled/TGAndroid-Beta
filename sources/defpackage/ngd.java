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
public final class ngd implements cfd {
    public final Context a;
    public final ped b;
    public final Looper c;
    public final ued d;
    public final ued e;
    public final Map f;
    public final c45 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public wu2 l = null;
    public wu2 m = null;
    public boolean n = false;
    public byte p = 0;

    public ngd(Context context, ped pedVar, ReentrantLock reentrantLock, Looper looper, i45 i45Var, ht htVar, ht htVar2, ng4 ng4Var, aw5 aw5Var, c45 c45Var, ArrayList arrayList, ArrayList arrayList2, ht htVar3, ht htVar4) {
        this.a = context;
        this.b = pedVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = c45Var;
        this.d = new ued(context, pedVar, reentrantLock, looper, i45Var, htVar2, null, htVar4, null, arrayList2, new he9(this, (byte) 23));
        this.e = new ued(context, pedVar, reentrantLock, looper, i45Var, htVar, ng4Var, htVar3, aw5Var, arrayList, new sg9(this, (byte) 22));
        ?? ktaVar = new kta(0);
        Iterator it = ((ft) htVar2.keySet()).iterator();
        while (it.hasNext()) {
            ktaVar.put((qo) it.next(), this.d);
        }
        Iterator it2 = ((ft) htVar.keySet()).iterator();
        while (it2.hasNext()) {
            ktaVar.put((qo) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(ktaVar);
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
    public final boolean b(zgd zgdVar) {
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
                ued uedVar = this.e;
                if (!(uedVar.m instanceof ged)) {
                    this.i.add(zgdVar);
                    if (this.p == 0) {
                        this.p = (byte) 1;
                    }
                    this.m = null;
                    uedVar.a();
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
    public final mh0 c(mh0 mh0Var) {
        PendingIntent activity;
        ued uedVar = (ued) this.f.get(mh0Var.o);
        r4f.i(uedVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (uedVar != this.e) {
            ued uedVar2 = this.d;
            uedVar2.getClass();
            mh0Var.l();
            return uedVar2.m.c(mh0Var);
        } else if (i()) {
            c45 c45Var = this.j;
            if (c45Var == null) {
                activity = null;
            } else {
                activity = PendingIntent.getActivity(this.a, System.identityHashCode(this.b), c45Var.m(), egd.a | 134217728);
            }
            mh0Var.o(new Status(4, null, activity, null));
            return mh0Var;
        } else {
            ued uedVar3 = this.e;
            uedVar3.getClass();
            mh0Var.l();
            return uedVar3.m.c(mh0Var);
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
            this.m = new wu2(4, null, null);
            if (z) {
                new ag9(this.c, (byte) 1).post(new jra(this, (byte) 25));
            } else {
                h();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ngd.g():boolean");
    }

    public final void h() {
        Set<zgd> set = this.i;
        for (zgd zgdVar : set) {
            zgdVar.i.release();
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
        ued uedVar = this.d;
        if (wu2Var3 != null && wu2Var3.c()) {
            wu2 wu2Var4 = this.m;
            if ((wu2Var4 != null && wu2Var4.c()) || i()) {
                byte b = this.p;
                if (b != 1) {
                    if (b != 2) {
                        Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                        this.p = (byte) 0;
                        return;
                    }
                    ped pedVar = this.b;
                    r4f.h(pedVar);
                    pedVar.d1(this.k);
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
                uedVar.d();
                return;
            }
            return;
        }
        wu2 wu2Var6 = this.l;
        ued uedVar2 = this.e;
        if (wu2Var6 != null && (wu2Var2 = this.m) != null && wu2Var2.c()) {
            uedVar2.d();
            wu2 wu2Var7 = this.l;
            r4f.h(wu2Var7);
            k(wu2Var7);
            return;
        }
        wu2 wu2Var8 = this.l;
        if (wu2Var8 != null && (wu2Var = this.m) != null) {
            if (uedVar2.n < uedVar.n) {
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
            this.b.v(wu2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
