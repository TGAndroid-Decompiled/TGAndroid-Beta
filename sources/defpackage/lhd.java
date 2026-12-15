package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
public final class lhd implements thd, i65 {
    public final ReentrantLock a;
    public final Condition b;
    public final Context c;
    public final h65 d;
    public final ehd e;
    public final pt f;
    public final HashMap i = new HashMap();
    public final hh4 j;
    public final pt k;
    public final dy5 l;
    public volatile jhd m;
    public int n;
    public final ghd o;
    public final shd p;

    public lhd(Context context, ghd ghdVar, ReentrantLock reentrantLock, Looper looper, h65 h65Var, pt ptVar, hh4 hh4Var, pt ptVar2, dy5 dy5Var, ArrayList arrayList, shd shdVar) {
        this.c = context;
        this.a = reentrantLock;
        this.d = h65Var;
        this.f = ptVar;
        this.j = hh4Var;
        this.k = ptVar2;
        this.l = dy5Var;
        this.o = ghdVar;
        this.p = shdVar;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((cjd) arrayList.get(i)).c = this;
        }
        this.e = new ehd(this, looper, (byte) 1);
        this.b = reentrantLock.newCondition();
        this.m = new lv8(this, (byte) 28);
    }

    @Override
    public final void a() {
        this.m.a();
    }

    @Override
    public final boolean b(rjd rjdVar) {
        return false;
    }

    @Override
    public final void c() {
        if (this.m.c1()) {
            this.i.clear();
        }
    }

    @Override
    public final void d(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mState=").println(this.m);
        Iterator it = ((nt) this.k.keySet()).iterator();
        while (it.hasNext()) {
            ap apVar = (ap) it.next();
            printWriter.append((CharSequence) str).append((CharSequence) apVar.c).println(":");
            b65 b65Var = (b65) this.f.get(apVar.b);
            n7f.h(b65Var);
            b65Var.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final boolean f() {
        return this.m instanceof xgd;
    }

    @Override
    public final th0 g(th0 th0Var) {
        th0Var.l();
        return this.m.g(th0Var);
    }

    public final void h() {
        this.a.lock();
        try {
            this.m = new lv8(this, (byte) 28);
            this.m.x1();
            this.b.signalAll();
        } finally {
            this.a.unlock();
        }
    }

    @Override
    public final void onConnected(Bundle bundle) {
        this.a.lock();
        try {
            this.m.O(bundle);
        } finally {
            this.a.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.lock();
        try {
            this.m.J0(i);
        } finally {
            this.a.unlock();
        }
    }

    @Override
    public final void e() {
    }
}
