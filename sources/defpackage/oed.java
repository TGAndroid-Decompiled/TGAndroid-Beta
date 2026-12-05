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
public final class oed implements wed, d45 {
    public final ReentrantLock a;
    public final Condition b;
    public final Context c;
    public final c45 d;
    public final hed e;
    public final ct f;
    public final HashMap i = new HashMap();
    public final jg4 j;
    public final ct k;
    public final vv5 l;
    public volatile med m;
    public int n;
    public final jed o;
    public final ved p;

    public oed(Context context, jed jedVar, ReentrantLock reentrantLock, Looper looper, c45 c45Var, ct ctVar, jg4 jg4Var, ct ctVar2, vv5 vv5Var, ArrayList arrayList, ved vedVar) {
        this.c = context;
        this.a = reentrantLock;
        this.d = c45Var;
        this.f = ctVar;
        this.j = jg4Var;
        this.k = ctVar2;
        this.l = vv5Var;
        this.o = jedVar;
        this.p = vedVar;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((fgd) arrayList.get(i)).c = this;
        }
        this.e = new hed(this, looper, (byte) 1);
        this.b = reentrantLock.newCondition();
        this.m = new ct8(this, (byte) 26);
    }

    @Override
    public final void a() {
        this.m.a();
    }

    @Override
    public final boolean b(tgd tgdVar) {
        return false;
    }

    @Override
    public final ih0 c(ih0 ih0Var) {
        ih0Var.l();
        return this.m.c(ih0Var);
    }

    @Override
    public final void d() {
        if (this.m.n1()) {
            this.i.clear();
        }
    }

    @Override
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mState=").println(this.m);
        Iterator it = ((at) this.k.keySet()).iterator();
        while (it.hasNext()) {
            no noVar = (no) it.next();
            printWriter.append((CharSequence) str).append((CharSequence) noVar.c).println(":");
            w35 w35Var = (w35) this.f.get(noVar.b);
            n4f.h(w35Var);
            w35Var.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final boolean g() {
        return this.m instanceof aed;
    }

    public final void h() {
        this.a.lock();
        try {
            this.m = new ct8(this, (byte) 26);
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
            this.m.J(bundle);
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
