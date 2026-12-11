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
public final class gfd implements ofd, n55 {
    public final ReentrantLock a;
    public final Condition b;
    public final Context c;
    public final m55 d;
    public final zed e;
    public final ot f;
    public final HashMap i = new HashMap();
    public final qg4 j;
    public final ot k;
    public final cx5 l;
    public volatile efd m;
    public int n;
    public final bfd o;
    public final nfd p;

    public gfd(Context context, bfd bfdVar, ReentrantLock reentrantLock, Looper looper, m55 m55Var, ot otVar, qg4 qg4Var, ot otVar2, cx5 cx5Var, ArrayList arrayList, nfd nfdVar) {
        this.c = context;
        this.a = reentrantLock;
        this.d = m55Var;
        this.f = otVar;
        this.j = qg4Var;
        this.k = otVar2;
        this.l = cx5Var;
        this.o = bfdVar;
        this.p = nfdVar;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((wgd) arrayList.get(i)).c = this;
        }
        this.e = new zed(this, looper, (byte) 1);
        this.b = reentrantLock.newCondition();
        this.m = new fu8(this, (byte) 26);
    }

    @Override
    public final void a() {
        this.m.a();
    }

    @Override
    public final boolean b(khd khdVar) {
        return false;
    }

    @Override
    public final th0 c(th0 th0Var) {
        th0Var.l();
        return this.m.c(th0Var);
    }

    @Override
    public final void d() {
        if (this.m.g1()) {
            this.i.clear();
        }
    }

    @Override
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mState=").println(this.m);
        Iterator it = ((mt) this.k.keySet()).iterator();
        while (it.hasNext()) {
            zo zoVar = (zo) it.next();
            printWriter.append((CharSequence) str).append((CharSequence) zoVar.c).println(":");
            h55 h55Var = (h55) this.f.get(zoVar.b);
            f5f.h(h55Var);
            h55Var.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final boolean g() {
        return this.m instanceof sed;
    }

    public final void h() {
        this.a.lock();
        try {
            this.m = new fu8(this, (byte) 26);
            this.m.F1();
            this.b.signalAll();
        } finally {
            this.a.unlock();
        }
    }

    @Override
    public final void onConnected(Bundle bundle) {
        this.a.lock();
        try {
            this.m.I(bundle);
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
