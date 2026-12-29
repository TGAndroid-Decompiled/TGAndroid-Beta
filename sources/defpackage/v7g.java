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
public final class v7g implements d8g, x75 {
    public final ReentrantLock a;
    public final Condition b;
    public final Context c;
    public final w75 d;
    public final o7g e;
    public final bu f;
    public final HashMap i = new HashMap();
    public final bi4 j;
    public final bu k;
    public final sy5 l;
    public volatile t7g m;
    public int n;
    public final q7g o;
    public final c8g p;

    public v7g(Context context, q7g q7gVar, ReentrantLock reentrantLock, Looper looper, w75 w75Var, bu buVar, bi4 bi4Var, bu buVar2, sy5 sy5Var, ArrayList arrayList, c8g c8gVar) {
        this.c = context;
        this.a = reentrantLock;
        this.d = w75Var;
        this.f = buVar;
        this.j = bi4Var;
        this.k = buVar2;
        this.l = sy5Var;
        this.o = q7gVar;
        this.p = c8gVar;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((m9g) arrayList.get(i)).c = this;
        }
        this.e = new o7g(this, looper, (byte) 1);
        this.b = reentrantLock.newCondition();
        this.m = new q8b(this, (byte) 11);
    }

    @Override
    public final boolean a(bag bagVar) {
        return false;
    }

    @Override
    public final void b() {
        if (this.m.k0()) {
            this.i.clear();
        }
    }

    @Override
    public final void c(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mState=").println(this.m);
        Iterator it = ((zt) this.k.keySet()).iterator();
        while (it.hasNext()) {
            mp mpVar = (mp) it.next();
            printWriter.append((CharSequence) str).append((CharSequence) mpVar.c).println(":");
            q75 q75Var = (q75) this.f.get(mpVar.b);
            ryh.h(q75Var);
            q75Var.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final void d() {
        this.m.d();
    }

    @Override
    public final ji0 e(ji0 ji0Var) {
        ji0Var.l();
        return this.m.e(ji0Var);
    }

    @Override
    public final boolean g() {
        return this.m instanceof h7g;
    }

    public final void h() {
        this.a.lock();
        try {
            this.m = new q8b(this, (byte) 11);
            this.m.q0();
            this.b.signalAll();
        } finally {
            this.a.unlock();
        }
    }

    @Override
    public final void onConnected(Bundle bundle) {
        this.a.lock();
        try {
            this.m.i(bundle);
        } finally {
            this.a.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.lock();
        try {
            this.m.M(i);
        } finally {
            this.a.unlock();
        }
    }

    @Override
    public final void f() {
    }
}
