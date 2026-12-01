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
public final class udd implements jcd {
    public final Context a;
    public final wbd b;
    public final Looper c;
    public final bcd d;
    public final bcd e;
    public final Map f;
    public final s25 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public zt2 l = null;
    public zt2 m = null;
    public boolean n = false;
    public byte p = 0;

    public udd(Context context, wbd wbdVar, ReentrantLock reentrantLock, Looper looper, y25 y25Var, os osVar, os osVar2, df4 df4Var, ru5 ru5Var, s25 s25Var, ArrayList arrayList, ArrayList arrayList2, os osVar3, os osVar4) {
        this.a = context;
        this.b = wbdVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = s25Var;
        this.d = new bcd(context, wbdVar, reentrantLock, looper, y25Var, osVar2, null, osVar4, null, arrayList2, new ru8(this, (byte) 26));
        this.e = new bcd(context, wbdVar, reentrantLock, looper, y25Var, osVar, df4Var, osVar3, ru5Var, arrayList, new xm8(this, (byte) 29));
        ?? vqaVar = new vqa(0);
        Iterator it = ((ms) osVar2.keySet()).iterator();
        while (it.hasNext()) {
            vqaVar.put((wn) it.next(), this.d);
        }
        Iterator it2 = ((ms) osVar.keySet()).iterator();
        while (it2.hasNext()) {
            vqaVar.put((wn) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(vqaVar);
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
    public final boolean b(fed fedVar) {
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
                bcd bcdVar = this.e;
                if (!(bcdVar.m instanceof nbd)) {
                    this.i.add(fedVar);
                    if (this.p == 0) {
                        this.p = (byte) 1;
                    }
                    this.m = null;
                    bcdVar.a();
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
        bcd bcdVar = (bcd) this.f.get(ug0Var.o);
        x1f.i(bcdVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (bcdVar != this.e) {
            bcd bcdVar2 = this.d;
            bcdVar2.getClass();
            ug0Var.l();
            return bcdVar2.m.c(ug0Var);
        } else if (i()) {
            s25 s25Var = this.j;
            if (s25Var == null) {
                activity = null;
            } else {
                activity = PendingIntent.getActivity(this.a, System.identityHashCode(this.b), s25Var.m(), ldd.a | 134217728);
            }
            ug0Var.o(new Status(4, null, activity, null));
            return ug0Var;
        } else {
            bcd bcdVar3 = this.e;
            bcdVar3.getClass();
            ug0Var.l();
            return bcdVar3.m.c(ug0Var);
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
                new vd9(this.c, (byte) 1).post(new apa(this, (byte) 26));
            } else {
                h();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.udd.g():boolean");
    }

    public final void h() {
        Set<fed> set = this.i;
        for (fed fedVar : set) {
            fedVar.i.release();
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
        bcd bcdVar = this.d;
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
                    wbd wbdVar = this.b;
                    x1f.h(wbdVar);
                    wbdVar.j1(this.k);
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
                bcdVar.d();
                return;
            }
            return;
        }
        zt2 zt2Var6 = this.l;
        bcd bcdVar2 = this.e;
        if (zt2Var6 != null && (zt2Var2 = this.m) != null && zt2Var2.c()) {
            bcdVar2.d();
            zt2 zt2Var7 = this.l;
            x1f.h(zt2Var7);
            k(zt2Var7);
            return;
        }
        zt2 zt2Var8 = this.l;
        if (zt2Var8 != null && (zt2Var = this.m) != null) {
            if (bcdVar2.n < bcdVar.n) {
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
