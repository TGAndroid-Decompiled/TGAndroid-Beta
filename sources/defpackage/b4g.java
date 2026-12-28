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
public final class b4g implements j4g, w75 {
    public final ReentrantLock a;
    public final Condition b;
    public final Context c;
    public final v75 d;
    public final u3g e;
    public final bu f;
    public final HashMap i = new HashMap();
    public final ai4 j;
    public final bu k;
    public final ry5 l;
    public volatile z3g m;
    public int n;
    public final w3g o;
    public final i4g p;

    public b4g(Context context, w3g w3gVar, ReentrantLock reentrantLock, Looper looper, v75 v75Var, bu buVar, ai4 ai4Var, bu buVar2, ry5 ry5Var, ArrayList arrayList, i4g i4gVar) {
        this.c = context;
        this.a = reentrantLock;
        this.d = v75Var;
        this.f = buVar;
        this.j = ai4Var;
        this.k = buVar2;
        this.l = ry5Var;
        this.o = w3gVar;
        this.p = i4gVar;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((s5g) arrayList.get(i)).c = this;
        }
        this.e = new u3g(this, looper, (byte) 1);
        this.b = reentrantLock.newCondition();
        this.m = new x6b(this, (byte) 11);
    }

    @Override
    public final boolean a(h6g h6gVar) {
        return false;
    }

    @Override
    public final void b() {
        if (this.m.j0()) {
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
            p75 p75Var = (p75) this.f.get(mpVar.b);
            dvh.h(p75Var);
            p75Var.e(str.concat("  "), fileDescriptor, printWriter, strArr);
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
        return this.m instanceof n3g;
    }

    public final void h() {
        this.a.lock();
        try {
            this.m = new x6b(this, (byte) 11);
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
