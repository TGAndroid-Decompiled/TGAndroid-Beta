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
public final class vkd implements dld, q65 {
    public final ReentrantLock a;
    public final Condition b;
    public final Context c;
    public final p65 d;
    public final okd e;
    public final pt f;
    public final HashMap i = new HashMap();
    public final eh4 j;
    public final pt k;
    public final oy5 l;
    public volatile tkd m;
    public int n;
    public final qkd o;
    public final cld p;

    public vkd(Context context, qkd qkdVar, ReentrantLock reentrantLock, Looper looper, p65 p65Var, pt ptVar, eh4 eh4Var, pt ptVar2, oy5 oy5Var, ArrayList arrayList, cld cldVar) {
        this.c = context;
        this.a = reentrantLock;
        this.d = p65Var;
        this.f = ptVar;
        this.j = eh4Var;
        this.k = ptVar2;
        this.l = oy5Var;
        this.o = qkdVar;
        this.p = cldVar;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((lmd) arrayList.get(i)).c = this;
        }
        this.e = new okd(this, looper, (byte) 1);
        this.b = reentrantLock.newCondition();
        this.m = new rdd(this, (byte) 1);
    }

    @Override
    public final void a() {
        this.m.a();
    }

    @Override
    public final th0 b(th0 th0Var) {
        th0Var.l();
        return this.m.b(th0Var);
    }

    @Override
    public final boolean c(zmd zmdVar) {
        return false;
    }

    @Override
    public final void d() {
        if (this.m.p()) {
            this.i.clear();
        }
    }

    @Override
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mState=").println(this.m);
        Iterator it = ((nt) this.k.keySet()).iterator();
        while (it.hasNext()) {
            ap apVar = (ap) it.next();
            printWriter.append((CharSequence) str).append((CharSequence) apVar.c).println(":");
            k65 k65Var = (k65) this.f.get(apVar.b);
            saf.h(k65Var);
            k65Var.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final boolean g() {
        return this.m instanceof hkd;
    }

    public final void h() {
        this.a.lock();
        try {
            this.m = new rdd(this, (byte) 1);
            this.m.r();
            this.b.signalAll();
        } finally {
            this.a.unlock();
        }
    }

    @Override
    public final void onConnected(Bundle bundle) {
        this.a.lock();
        try {
            this.m.d(bundle);
        } finally {
            this.a.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.lock();
        try {
            this.m.i(i);
        } finally {
            this.a.unlock();
        }
    }

    @Override
    public final void f() {
    }
}
