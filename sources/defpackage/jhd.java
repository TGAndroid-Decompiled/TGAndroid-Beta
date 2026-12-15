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
public final class jhd implements rhd, g65 {
    public final ReentrantLock a;
    public final Condition b;
    public final Context c;
    public final f65 d;
    public final chd e;
    public final pt f;
    public final HashMap i = new HashMap();
    public final hh4 j;
    public final pt k;
    public final by5 l;
    public volatile hhd m;
    public int n;
    public final ehd o;
    public final qhd p;

    public jhd(Context context, ehd ehdVar, ReentrantLock reentrantLock, Looper looper, f65 f65Var, pt ptVar, hh4 hh4Var, pt ptVar2, by5 by5Var, ArrayList arrayList, qhd qhdVar) {
        this.c = context;
        this.a = reentrantLock;
        this.d = f65Var;
        this.f = ptVar;
        this.j = hh4Var;
        this.k = ptVar2;
        this.l = by5Var;
        this.o = ehdVar;
        this.p = qhdVar;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ajd) arrayList.get(i)).c = this;
        }
        this.e = new chd(this, looper, (byte) 1);
        this.b = reentrantLock.newCondition();
        this.m = new jv8(this, (byte) 28);
    }

    @Override
    public final void a() {
        this.m.a();
    }

    @Override
    public final boolean b(pjd pjdVar) {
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
            z55 z55Var = (z55) this.f.get(apVar.b);
            l7f.h(z55Var);
            z55Var.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final boolean f() {
        return this.m instanceof vgd;
    }

    @Override
    public final th0 g(th0 th0Var) {
        th0Var.l();
        return this.m.g(th0Var);
    }

    public final void h() {
        this.a.lock();
        try {
            this.m = new jv8(this, (byte) 28);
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
