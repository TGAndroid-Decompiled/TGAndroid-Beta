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
public final class nfd implements vfd, n55 {
    public final ReentrantLock a;
    public final Condition b;
    public final Context c;
    public final m55 d;
    public final gfd e;
    public final ot f;
    public final HashMap i = new HashMap();
    public final rg4 j;
    public final ot k;
    public final ex5 l;
    public volatile lfd m;
    public int n;
    public final ifd o;
    public final ufd p;

    public nfd(Context context, ifd ifdVar, ReentrantLock reentrantLock, Looper looper, m55 m55Var, ot otVar, rg4 rg4Var, ot otVar2, ex5 ex5Var, ArrayList arrayList, ufd ufdVar) {
        this.c = context;
        this.a = reentrantLock;
        this.d = m55Var;
        this.f = otVar;
        this.j = rg4Var;
        this.k = otVar2;
        this.l = ex5Var;
        this.o = ifdVar;
        this.p = ufdVar;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((dhd) arrayList.get(i)).c = this;
        }
        this.e = new gfd(this, looper, (byte) 1);
        this.b = reentrantLock.newCondition();
        this.m = new n19(this, (byte) 24);
    }

    @Override
    public final void a() {
        this.m.a();
    }

    @Override
    public final boolean b(shd shdVar) {
        return false;
    }

    @Override
    public final sh0 c(sh0 sh0Var) {
        sh0Var.l();
        return this.m.c(sh0Var);
    }

    @Override
    public final void d() {
        if (this.m.h1()) {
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
            o5f.h(h55Var);
            h55Var.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final boolean g() {
        return this.m instanceof zed;
    }

    public final void h() {
        this.a.lock();
        try {
            this.m = new n19(this, (byte) 24);
            this.m.I1();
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
            this.m.G0(i);
        } finally {
            this.a.unlock();
        }
    }

    @Override
    public final void f() {
    }
}
