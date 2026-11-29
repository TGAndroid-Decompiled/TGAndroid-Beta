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
public final class r9d implements z9d, c25 {
    public final ReentrantLock a;
    public final Condition b;
    public final Context c;
    public final b25 d;
    public final k9d e;
    public final qt f;
    public final HashMap i = new HashMap();
    public final q0c j;
    public final qt k;
    public final mt5 l;
    public volatile p9d m;
    public int n;
    public final m9d o;
    public final y9d p;

    public r9d(Context context, m9d m9dVar, ReentrantLock reentrantLock, Looper looper, b25 b25Var, qt qtVar, q0c q0cVar, qt qtVar2, mt5 mt5Var, ArrayList arrayList, y9d y9dVar) {
        this.c = context;
        this.a = reentrantLock;
        this.d = b25Var;
        this.f = qtVar;
        this.j = q0cVar;
        this.k = qtVar2;
        this.l = mt5Var;
        this.o = m9dVar;
        this.p = y9dVar;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((hbd) arrayList.get(i)).c = this;
        }
        this.e = new k9d(this, looper, (byte) 1);
        this.b = reentrantLock.newCondition();
        this.m = new e29(this, (byte) 22);
    }

    @Override
    public final void a() {
        this.m.a();
    }

    @Override
    public final boolean b(wbd wbdVar) {
        return false;
    }

    @Override
    public final kh0 c(kh0 kh0Var) {
        kh0Var.l();
        return this.m.c(kh0Var);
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
        Iterator it = ((ot) this.k.keySet()).iterator();
        while (it.hasNext()) {
            ap apVar = (ap) it.next();
            printWriter.append((CharSequence) str).append((CharSequence) apVar.c).println(":");
            w15 w15Var = (w15) this.f.get(apVar.b);
            hze.h(w15Var);
            w15Var.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final boolean g() {
        return this.m instanceof d9d;
    }

    public final void h() {
        this.a.lock();
        try {
            this.m = new e29(this, (byte) 22);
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
