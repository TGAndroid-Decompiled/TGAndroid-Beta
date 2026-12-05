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
public final class igd implements wed {
    public final Context a;
    public final jed b;
    public final Looper c;
    public final oed d;
    public final oed e;
    public final Map f;
    public final w35 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public su2 l = null;
    public su2 m = null;
    public boolean n = false;
    public byte p = 0;

    public igd(Context context, jed jedVar, ReentrantLock reentrantLock, Looper looper, c45 c45Var, ct ctVar, ct ctVar2, jg4 jg4Var, vv5 vv5Var, w35 w35Var, ArrayList arrayList, ArrayList arrayList2, ct ctVar3, ct ctVar4) {
        this.a = context;
        this.b = jedVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = w35Var;
        this.d = new oed(context, jedVar, reentrantLock, looper, c45Var, ctVar2, null, ctVar4, null, arrayList2, new ct8(this, (byte) 28));
        this.e = new oed(context, jedVar, reentrantLock, looper, c45Var, ctVar, jg4Var, ctVar3, vv5Var, arrayList, new mc9(this, (byte) 24));
        ?? xsaVar = new xsa(0);
        Iterator it = ((at) ctVar2.keySet()).iterator();
        while (it.hasNext()) {
            xsaVar.put((lo) it.next(), this.d);
        }
        Iterator it2 = ((at) ctVar.keySet()).iterator();
        while (it2.hasNext()) {
            xsaVar.put((lo) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(xsaVar);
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
    public final boolean b(tgd tgdVar) {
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
                oed oedVar = this.e;
                if (!(oedVar.m instanceof aed)) {
                    this.i.add(tgdVar);
                    if (this.p == 0) {
                        this.p = (byte) 1;
                    }
                    this.m = null;
                    oedVar.a();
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
    public final ih0 c(ih0 ih0Var) {
        PendingIntent activity;
        oed oedVar = (oed) this.f.get(ih0Var.o);
        n4f.i(oedVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (oedVar != this.e) {
            oed oedVar2 = this.d;
            oedVar2.getClass();
            ih0Var.l();
            return oedVar2.m.c(ih0Var);
        } else if (i()) {
            w35 w35Var = this.j;
            if (w35Var == null) {
                activity = null;
            } else {
                activity = PendingIntent.getActivity(this.a, System.identityHashCode(this.b), w35Var.m(), yfd.a | 134217728);
            }
            ih0Var.o(new Status(4, null, activity, null));
            return ih0Var;
        } else {
            oed oedVar3 = this.e;
            oedVar3.getClass();
            ih0Var.l();
            return oedVar3.m.c(ih0Var);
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
            this.m = new su2(4, null, null);
            if (z) {
                new qf9(this.c, (byte) 1).post(new wqa(this, (byte) 26));
            } else {
                h();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.igd.g():boolean");
    }

    public final void h() {
        Set<tgd> set = this.i;
        for (tgd tgdVar : set) {
            tgdVar.i.release();
        }
        set.clear();
    }

    public final boolean i() {
        su2 su2Var = this.m;
        if (su2Var != null && su2Var.b == 4) {
            return true;
        }
        return false;
    }

    public final void j() {
        su2 su2Var;
        su2 su2Var2;
        su2 su2Var3 = this.l;
        oed oedVar = this.d;
        if (su2Var3 != null && su2Var3.c()) {
            su2 su2Var4 = this.m;
            if ((su2Var4 != null && su2Var4.c()) || i()) {
                byte b = this.p;
                if (b != 1) {
                    if (b != 2) {
                        Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                        this.p = (byte) 0;
                        return;
                    }
                    jed jedVar = this.b;
                    n4f.h(jedVar);
                    jedVar.h1(this.k);
                }
                h();
                this.p = (byte) 0;
                return;
            }
            su2 su2Var5 = this.m;
            if (su2Var5 != null) {
                if (this.p == 1) {
                    h();
                    return;
                }
                k(su2Var5);
                oedVar.d();
                return;
            }
            return;
        }
        su2 su2Var6 = this.l;
        oed oedVar2 = this.e;
        if (su2Var6 != null && (su2Var2 = this.m) != null && su2Var2.c()) {
            oedVar2.d();
            su2 su2Var7 = this.l;
            n4f.h(su2Var7);
            k(su2Var7);
            return;
        }
        su2 su2Var8 = this.l;
        if (su2Var8 != null && (su2Var = this.m) != null) {
            if (oedVar2.n < oedVar.n) {
                su2Var8 = su2Var;
            }
            k(su2Var8);
        }
    }

    public final void k(su2 su2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.w(su2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
