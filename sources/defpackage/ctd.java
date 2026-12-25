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
public final class ctd implements ktd, bc5 {
    public final ReentrantLock a;
    public final Condition b;
    public final Context c;
    public final ac5 d;
    public final vsd e;
    public final ru f;
    public final HashMap i = new HashMap();
    public final yl4 j;
    public final ru k;
    public final k46 l;
    public volatile atd m;
    public int n;
    public final xsd o;
    public final jtd p;

    public ctd(Context context, xsd xsdVar, ReentrantLock reentrantLock, Looper looper, ac5 ac5Var, ru ruVar, yl4 yl4Var, ru ruVar2, k46 k46Var, ArrayList arrayList, jtd jtdVar) {
        this.c = context;
        this.a = reentrantLock;
        this.d = ac5Var;
        this.f = ruVar;
        this.j = yl4Var;
        this.k = ruVar2;
        this.l = k46Var;
        this.o = xsdVar;
        this.p = jtdVar;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((tud) arrayList.get(i)).c = this;
        }
        this.e = new vsd(this, looper, (byte) 1);
        this.b = reentrantLock.newCondition();
        this.m = new ef9(this, (byte) 27);
    }

    @Override
    public final boolean a(jvd jvdVar) {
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
            vb5 vb5Var = (vb5) this.f.get(bqVar.b);
            rjf.h(vb5Var);
            vb5Var.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final boolean g() {
        return this.m instanceof osd;
    }

    public final void h() {
        this.a.lock();
        try {
            this.m = new ef9(this, (byte) 27);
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
