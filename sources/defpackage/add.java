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
public final class add implements idd, u35 {
    public final ReentrantLock a;
    public final Condition b;
    public final Context c;
    public final t35 d;
    public final tcd e;
    public final bt f;
    public final HashMap i = new HashMap();
    public final zf4 j;
    public final bt k;
    public final mv5 l;
    public volatile ycd m;
    public int n;
    public final vcd o;
    public final hdd p;

    public add(Context context, vcd vcdVar, ReentrantLock reentrantLock, Looper looper, t35 t35Var, bt btVar, zf4 zf4Var, bt btVar2, mv5 mv5Var, ArrayList arrayList, hdd hddVar) {
        this.c = context;
        this.a = reentrantLock;
        this.d = t35Var;
        this.f = btVar;
        this.j = zf4Var;
        this.k = btVar2;
        this.l = mv5Var;
        this.o = vcdVar;
        this.p = hddVar;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((qed) arrayList.get(i)).c = this;
        }
        this.e = new tcd(this, looper, (byte) 1);
        this.b = reentrantLock.newCondition();
        this.m = new v59(this, (byte) 21);
    }

    @Override
    public final void a() {
        this.m.a();
    }

    @Override
    public final boolean b(ffd ffdVar) {
        return false;
    }

    @Override
    public final hh0 c(hh0 hh0Var) {
        hh0Var.l();
        return this.m.c(hh0Var);
    }

    @Override
    public final void d() {
        if (this.m.m1()) {
            this.i.clear();
        }
    }

    @Override
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mState=").println(this.m);
        Iterator it = ((zs) this.k.keySet()).iterator();
        while (it.hasNext()) {
            mo moVar = (mo) it.next();
            printWriter.append((CharSequence) str).append((CharSequence) moVar.c).println(":");
            n35 n35Var = (n35) this.f.get(moVar.b);
            v2f.h(n35Var);
            n35Var.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final boolean g() {
        return this.m instanceof mcd;
    }

    public final void h() {
        this.a.lock();
        try {
            this.m = new v59(this, (byte) 21);
            this.m.H1();
            this.b.signalAll();
        } finally {
            this.a.unlock();
        }
    }

    @Override
    public final void onConnected(Bundle bundle) {
        this.a.lock();
        try {
            this.m.J(bundle);
        } finally {
            this.a.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.lock();
        try {
            this.m.F0(i);
        } finally {
            this.a.unlock();
        }
    }

    @Override
    public final void f() {
    }
}
