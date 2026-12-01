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
public final class acd implements icd, a35 {
    public final ReentrantLock a;
    public final Condition b;
    public final Context c;
    public final z25 d;
    public final tbd e;
    public final os f;
    public final HashMap i = new HashMap();
    public final ef4 j;
    public final os k;
    public final su5 l;
    public volatile ybd m;
    public int n;
    public final vbd o;
    public final hcd p;

    public acd(Context context, vbd vbdVar, ReentrantLock reentrantLock, Looper looper, z25 z25Var, os osVar, ef4 ef4Var, os osVar2, su5 su5Var, ArrayList arrayList, hcd hcdVar) {
        this.c = context;
        this.a = reentrantLock;
        this.d = z25Var;
        this.f = osVar;
        this.j = ef4Var;
        this.k = osVar2;
        this.l = su5Var;
        this.o = vbdVar;
        this.p = hcdVar;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((qdd) arrayList.get(i)).c = this;
        }
        this.e = new tbd(this, looper, (byte) 1);
        this.b = reentrantLock.newCondition();
        this.m = new qu8(this, (byte) 24);
    }

    @Override
    public final void a() {
        this.m.a();
    }

    @Override
    public final boolean b(eed eedVar) {
        return false;
    }

    @Override
    public final ug0 c(ug0 ug0Var) {
        ug0Var.l();
        return this.m.c(ug0Var);
    }

    @Override
    public final void d() {
        if (this.m.p1()) {
            this.i.clear();
        }
    }

    @Override
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mState=").println(this.m);
        Iterator it = ((ms) this.k.keySet()).iterator();
        while (it.hasNext()) {
            yn ynVar = (yn) it.next();
            printWriter.append((CharSequence) str).append((CharSequence) ynVar.c).println(":");
            t25 t25Var = (t25) this.f.get(ynVar.b);
            w1f.h(t25Var);
            t25Var.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final boolean g() {
        return this.m instanceof mbd;
    }

    public final void h() {
        this.a.lock();
        try {
            this.m = new qu8(this, (byte) 24);
            this.m.K1();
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
            this.m.I0(i);
        } finally {
            this.a.unlock();
        }
    }

    @Override
    public final void f() {
    }
}
