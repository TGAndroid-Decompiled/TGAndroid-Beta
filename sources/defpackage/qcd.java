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
public final class qcd implements fbd {
    public final Context a;
    public final sad b;
    public final Looper c;
    public final xad d;
    public final xad e;
    public final Map f;
    public final v15 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public gt2 l = null;
    public gt2 m = null;
    public boolean n = false;
    public byte p = 0;

    public qcd(Context context, sad sadVar, ReentrantLock reentrantLock, Looper looper, a25 a25Var, ps psVar, ps psVar2, ie4 ie4Var, ut5 ut5Var, v15 v15Var, ArrayList arrayList, ArrayList arrayList2, ps psVar3, ps psVar4) {
        this.a = context;
        this.b = sadVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = v15Var;
        this.d = new xad(context, sadVar, reentrantLock, looper, a25Var, psVar2, null, psVar4, null, arrayList2, new d39(this, (byte) 24));
        this.e = new xad(context, sadVar, reentrantLock, looper, a25Var, psVar, ie4Var, psVar3, ut5Var, arrayList, new du8(this, (byte) 27));
        ?? npaVar = new npa(0);
        Iterator it = ((ns) psVar2.keySet()).iterator();
        while (it.hasNext()) {
            npaVar.put((xn) it.next(), this.d);
        }
        Iterator it2 = ((ns) psVar.keySet()).iterator();
        while (it2.hasNext()) {
            npaVar.put((xn) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(npaVar);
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
    public final boolean b(cdd cddVar) {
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
                xad xadVar = this.e;
                if (!(xadVar.m instanceof jad)) {
                    this.i.add(cddVar);
                    if (this.p == 0) {
                        this.p = (byte) 1;
                    }
                    this.m = null;
                    xadVar.a();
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
    public final jg0 c(jg0 jg0Var) {
        PendingIntent activity;
        xad xadVar = (xad) this.f.get(jg0Var.o);
        r0f.i(xadVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (xadVar != this.e) {
            xad xadVar2 = this.d;
            xadVar2.getClass();
            jg0Var.l();
            return xadVar2.m.c(jg0Var);
        } else if (i()) {
            v15 v15Var = this.j;
            if (v15Var == null) {
                activity = null;
            } else {
                activity = PendingIntent.getActivity(this.a, System.identityHashCode(this.b), v15Var.m(), hcd.a | 134217728);
            }
            jg0Var.o(new Status(4, null, activity, null));
            return jg0Var;
        } else {
            xad xadVar3 = this.e;
            xadVar3.getClass();
            jg0Var.l();
            return xadVar3.m.c(jg0Var);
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
            this.m = new gt2(4, null, null);
            if (z) {
                new qc9(this.c, (byte) 1).post(new mqa(this, (byte) 24));
            } else {
                h();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qcd.g():boolean");
    }

    public final void h() {
        Set<cdd> set = this.i;
        for (cdd cddVar : set) {
            cddVar.i.release();
        }
        set.clear();
    }

    public final boolean i() {
        gt2 gt2Var = this.m;
        if (gt2Var != null && gt2Var.b == 4) {
            return true;
        }
        return false;
    }

    public final void j() {
        gt2 gt2Var;
        gt2 gt2Var2;
        gt2 gt2Var3 = this.l;
        xad xadVar = this.d;
        if (gt2Var3 != null && gt2Var3.c()) {
            gt2 gt2Var4 = this.m;
            if ((gt2Var4 != null && gt2Var4.c()) || i()) {
                byte b = this.p;
                if (b != 1) {
                    if (b != 2) {
                        Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                        this.p = (byte) 0;
                        return;
                    }
                    sad sadVar = this.b;
                    r0f.h(sadVar);
                    sadVar.g1(this.k);
                }
                h();
                this.p = (byte) 0;
                return;
            }
            gt2 gt2Var5 = this.m;
            if (gt2Var5 != null) {
                if (this.p == 1) {
                    h();
                    return;
                }
                k(gt2Var5);
                xadVar.d();
                return;
            }
            return;
        }
        gt2 gt2Var6 = this.l;
        xad xadVar2 = this.e;
        if (gt2Var6 != null && (gt2Var2 = this.m) != null && gt2Var2.c()) {
            xadVar2.d();
            gt2 gt2Var7 = this.l;
            r0f.h(gt2Var7);
            k(gt2Var7);
            return;
        }
        gt2 gt2Var8 = this.l;
        if (gt2Var8 != null && (gt2Var = this.m) != null) {
            if (xadVar2.n < xadVar.n) {
                gt2Var8 = gt2Var;
            }
            k(gt2Var8);
        }
    }

    public final void k(gt2 gt2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.v(gt2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
