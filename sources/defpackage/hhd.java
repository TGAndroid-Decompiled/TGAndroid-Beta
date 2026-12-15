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
public final class hhd implements phd, f65 {
    public final ReentrantLock a;
    public final Condition b;
    public final Context c;
    public final e65 d;
    public final ahd e;
    public final pt f;
    public final HashMap i = new HashMap();
    public final gh4 j;
    public final pt k;
    public final ay5 l;
    public volatile fhd m;
    public int n;
    public final chd o;
    public final ohd p;

    public hhd(Context context, chd chdVar, ReentrantLock reentrantLock, Looper looper, e65 e65Var, pt ptVar, gh4 gh4Var, pt ptVar2, ay5 ay5Var, ArrayList arrayList, ohd ohdVar) {
        this.c = context;
        this.a = reentrantLock;
        this.d = e65Var;
        this.f = ptVar;
        this.j = gh4Var;
        this.k = ptVar2;
        this.l = ay5Var;
        this.o = chdVar;
        this.p = ohdVar;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((yid) arrayList.get(i)).c = this;
        }
        this.e = new ahd(this, looper, (byte) 1);
        this.b = reentrantLock.newCondition();
        this.m = new iv8(this, (byte) 28);
    }

    @Override
    public final void a() {
        this.m.a();
    }

    @Override
    public final boolean b(njd njdVar) {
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
            y55 y55Var = (y55) this.f.get(apVar.b);
            j7f.h(y55Var);
            y55Var.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final boolean f() {
        return this.m instanceof tgd;
    }

    @Override
    public final th0 g(th0 th0Var) {
        th0Var.l();
        return this.m.g(th0Var);
    }

    public final void h() {
        this.a.lock();
        try {
            this.m = new iv8(this, (byte) 28);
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
