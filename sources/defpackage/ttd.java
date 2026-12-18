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
public final class ttd implements gsd {
    public final Context a;
    public final trd b;
    public final Looper c;
    public final yrd d;
    public final yrd e;
    public final Map f;
    public final oa5 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public sw2 l = null;
    public sw2 m = null;
    public boolean n = false;
    public byte p = 0;

    public ttd(Context context, trd trdVar, ReentrantLock reentrantLock, Looper looper, va5 va5Var, rt rtVar, rt rtVar2, wk4 wk4Var, g36 g36Var, oa5 oa5Var, ArrayList arrayList, ArrayList arrayList2, rt rtVar3, rt rtVar4) {
        this.a = context;
        this.b = trdVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = oa5Var;
        this.d = new yrd(context, trdVar, reentrantLock, looper, va5Var, rtVar2, null, rtVar4, null, arrayList2, new zzb(this, (byte) 9));
        this.e = new yrd(context, trdVar, reentrantLock, looper, va5Var, rtVar, wk4Var, rtVar3, g36Var, arrayList, new d99(this, (byte) 24));
        ?? j3bVar = new j3b(0);
        Iterator it = ((pt) rtVar2.keySet()).iterator();
        while (it.hasNext()) {
            j3bVar.put((zo) it.next(), this.d);
        }
        Iterator it2 = ((pt) rtVar.keySet()).iterator();
        while (it2.hasNext()) {
            j3bVar.put((zo) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(j3bVar);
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
    public final fi0 b(fi0 fi0Var) {
        PendingIntent activity;
        yrd yrdVar = (yrd) this.f.get(fi0Var.o);
        mif.i(yrdVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (yrdVar != this.e) {
            yrd yrdVar2 = this.d;
            yrdVar2.getClass();
            fi0Var.l();
            return yrdVar2.m.b(fi0Var);
        } else if (i()) {
            oa5 oa5Var = this.j;
            if (oa5Var == null) {
                activity = null;
            } else {
                activity = PendingIntent.getActivity(this.a, System.identityHashCode(this.b), oa5Var.m(), itd.a | 134217728);
            }
            fi0Var.o(new Status(4, null, activity, null));
            return fi0Var;
        } else {
            yrd yrdVar3 = this.e;
            yrdVar3.getClass();
            fi0Var.l();
            return yrdVar3.m.b(fi0Var);
        }
    }

    @Override
    public final boolean c(fud fudVar) {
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
                yrd yrdVar = this.e;
                if (!(yrdVar.m instanceof krd)) {
                    this.i.add(fudVar);
                    if (this.p == 0) {
                        this.p = (byte) 1;
                    }
                    this.m = null;
                    yrdVar.a();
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
            this.m = new sw2(4, null, null);
            if (z) {
                new yo9(this.c, (byte) 1).post(new x1b(this, (byte) 25));
            } else {
                h();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ttd.g():boolean");
    }

    public final void h() {
        Set<fud> set = this.i;
        for (fud fudVar : set) {
            fudVar.i.release();
        }
        set.clear();
    }

    public final boolean i() {
        sw2 sw2Var = this.m;
        if (sw2Var != null && sw2Var.b == 4) {
            return true;
        }
        return false;
    }

    public final void j() {
        sw2 sw2Var;
        sw2 sw2Var2;
        sw2 sw2Var3 = this.l;
        yrd yrdVar = this.d;
        if (sw2Var3 != null && sw2Var3.c()) {
            sw2 sw2Var4 = this.m;
            if ((sw2Var4 != null && sw2Var4.c()) || i()) {
                byte b = this.p;
                if (b != 1) {
                    if (b != 2) {
                        Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                        this.p = (byte) 0;
                        return;
                    }
                    trd trdVar = this.b;
                    mif.h(trdVar);
                    trdVar.y(this.k);
                }
                h();
                this.p = (byte) 0;
                return;
            }
            sw2 sw2Var5 = this.m;
            if (sw2Var5 != null) {
                if (this.p == 1) {
                    h();
                    return;
                }
                k(sw2Var5);
                yrdVar.d();
                return;
            }
            return;
        }
        sw2 sw2Var6 = this.l;
        yrd yrdVar2 = this.e;
        if (sw2Var6 != null && (sw2Var2 = this.m) != null && sw2Var2.c()) {
            yrdVar2.d();
            sw2 sw2Var7 = this.l;
            mif.h(sw2Var7);
            k(sw2Var7);
            return;
        }
        sw2 sw2Var8 = this.l;
        if (sw2Var8 != null && (sw2Var = this.m) != null) {
            if (yrdVar2.n < yrdVar.n) {
                sw2Var8 = sw2Var;
            }
            k(sw2Var8);
        }
    }

    public final void k(sw2 sw2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.e(sw2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
