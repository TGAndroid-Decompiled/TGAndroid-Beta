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
public final class lud implements tud, ec5 {
    public final ReentrantLock a;
    public final Condition b;
    public final Context c;
    public final dc5 d;
    public final eud e;
    public final ru f;
    public final HashMap i = new HashMap();
    public final am4 j;
    public final ru k;
    public final n46 l;
    public volatile jud m;
    public int n;
    public final gud o;
    public final sud p;

    public lud(Context context, gud gudVar, ReentrantLock reentrantLock, Looper looper, dc5 dc5Var, ru ruVar, am4 am4Var, ru ruVar2, n46 n46Var, ArrayList arrayList, sud sudVar) {
        this.c = context;
        this.a = reentrantLock;
        this.d = dc5Var;
        this.f = ruVar;
        this.j = am4Var;
        this.k = ruVar2;
        this.l = n46Var;
        this.o = gudVar;
        this.p = sudVar;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((cwd) arrayList.get(i)).c = this;
        }
        this.e = new eud(this, looper, (byte) 1);
        this.b = reentrantLock.newCondition();
        this.m = new eg9(this, (byte) 27);
    }

    @Override
    public final boolean a(swd swdVar) {
        return false;
    }

    @Override
    public final void b() {
        this.m.b();
    }

    @Override
    public final fj0 c(fj0 fj0Var) {
        fj0Var.l();
        return this.m.c(fj0Var);
    }

    @Override
    public final void d() {
        if (this.m.Q()) {
            this.i.clear();
        }
    }

    @Override
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mState=").println(this.m);
        Iterator it = ((pu) this.k.keySet()).iterator();
        while (it.hasNext()) {
            bq bqVar = (bq) it.next();
            printWriter.append((CharSequence) str).append((CharSequence) bqVar.c).println(":");
            yb5 yb5Var = (yb5) this.f.get(bqVar.b);
            zkf.h(yb5Var);
            yb5Var.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final boolean g() {
        return this.m instanceof xtd;
    }

    public final void h() {
        this.a.lock();
        try {
            this.m = new eg9(this, (byte) 27);
            this.m.X();
            this.b.signalAll();
        } finally {
            this.a.unlock();
        }
    }

    @Override
    public final void onConnected(Bundle bundle) {
        this.a.lock();
        try {
            this.m.e(bundle);
        } finally {
            this.a.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.lock();
        try {
            this.m.E(i);
        } finally {
            this.a.unlock();
        }
    }

    @Override
    public final void f() {
    }
}
