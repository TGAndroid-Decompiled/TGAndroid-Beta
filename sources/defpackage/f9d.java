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
public final class f9d implements n9d, h15 {
    public final ReentrantLock a;
    public final Condition b;
    public final Context c;
    public final g15 d;
    public final y8d e;
    public final ps f;
    public final HashMap i = new HashMap();
    public final f0c j;
    public final ps k;
    public final rs5 l;
    public volatile d9d m;
    public int n;
    public final a9d o;
    public final m9d p;

    public f9d(Context context, a9d a9dVar, ReentrantLock reentrantLock, Looper looper, g15 g15Var, ps psVar, f0c f0cVar, ps psVar2, rs5 rs5Var, ArrayList arrayList, m9d m9dVar) {
        this.c = context;
        this.a = reentrantLock;
        this.d = g15Var;
        this.f = psVar;
        this.j = f0cVar;
        this.k = psVar2;
        this.l = rs5Var;
        this.o = a9dVar;
        this.p = m9dVar;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((vad) arrayList.get(i)).c = this;
        }
        this.e = new y8d(this, looper, (byte) 1);
        this.b = reentrantLock.newCondition();
        this.m = new t29(this, (byte) 21);
    }

    @Override
    public final void a() {
        this.m.a();
    }

    @Override
    public final boolean b(jbd jbdVar) {
        return false;
    }

    @Override
    public final jg0 c(jg0 jg0Var) {
        jg0Var.l();
        return this.m.c(jg0Var);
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
        Iterator it = ((ns) this.k.keySet()).iterator();
        while (it.hasNext()) {
            yn ynVar = (yn) it.next();
            printWriter.append((CharSequence) str).append((CharSequence) ynVar.c).println(":");
            a15 a15Var = (a15) this.f.get(ynVar.b);
            vye.h(a15Var);
            a15Var.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final boolean g() {
        return this.m instanceof r8d;
    }

    public final void h() {
        this.a.lock();
        try {
            this.m = new t29(this, (byte) 21);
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
