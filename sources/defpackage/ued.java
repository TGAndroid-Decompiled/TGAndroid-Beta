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
public final class ued implements cfd, j45 {
    public final ReentrantLock a;
    public final Condition b;
    public final Context c;
    public final i45 d;
    public final ned e;
    public final ht f;
    public final HashMap i = new HashMap();
    public final ng4 j;
    public final ht k;
    public final aw5 l;
    public volatile sed m;
    public int n;
    public final ped o;
    public final bfd p;

    public ued(Context context, ped pedVar, ReentrantLock reentrantLock, Looper looper, i45 i45Var, ht htVar, ng4 ng4Var, ht htVar2, aw5 aw5Var, ArrayList arrayList, bfd bfdVar) {
        this.c = context;
        this.a = reentrantLock;
        this.d = i45Var;
        this.f = htVar;
        this.j = ng4Var;
        this.k = htVar2;
        this.l = aw5Var;
        this.o = pedVar;
        this.p = bfdVar;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((kgd) arrayList.get(i)).c = this;
        }
        this.e = new ned(this, looper, (byte) 1);
        this.b = reentrantLock.newCondition();
        this.m = new he9(this, (byte) 21);
    }

    @Override
    public final void a() {
        this.m.a();
    }

    @Override
    public final boolean b(zgd zgdVar) {
        return false;
    }

    @Override
    public final mh0 c(mh0 mh0Var) {
        mh0Var.l();
        return this.m.c(mh0Var);
    }

    @Override
    public final void d() {
        if (this.m.f1()) {
            this.i.clear();
        }
    }

    @Override
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mState=").println(this.m);
        Iterator it = ((ft) this.k.keySet()).iterator();
        while (it.hasNext()) {
            so soVar = (so) it.next();
            printWriter.append((CharSequence) str).append((CharSequence) soVar.c).println(":");
            c45 c45Var = (c45) this.f.get(soVar.b);
            r4f.h(c45Var);
            c45Var.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final boolean g() {
        return this.m instanceof ged;
    }

    public final void h() {
        this.a.lock();
        try {
            this.m = new he9(this, (byte) 21);
            this.m.G1();
            this.b.signalAll();
        } finally {
            this.a.unlock();
        }
    }

    @Override
    public final void onConnected(Bundle bundle) {
        this.a.lock();
        try {
            this.m.h(bundle);
        } finally {
            this.a.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.lock();
        try {
            this.m.E0(i);
        } finally {
            this.a.unlock();
        }
    }

    @Override
    public final void f() {
    }
}
