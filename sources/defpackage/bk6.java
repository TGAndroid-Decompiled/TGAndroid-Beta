package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
public final class bk6 {
    public final dzb a;
    public final Thread b;
    public final fzb c;
    public final zj6 d;
    public final CopyOnWriteArraySet e;
    public final ArrayDeque f;
    public final ArrayDeque g;
    public final Object h;
    public boolean i;
    public final boolean j;

    public bk6(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, dzb dzbVar, zj6 zj6Var, boolean z) {
        this.a = dzbVar;
        this.b = thread;
        this.e = copyOnWriteArraySet;
        this.d = zj6Var;
        this.h = new Object();
        this.f = new ArrayDeque();
        this.g = new ArrayDeque();
        if (looper != null && dzbVar != null && zj6Var != null) {
            this.c = dzbVar.a(looper, new fu3(this, (byte) 1));
        } else {
            this.c = null;
        }
        this.j = z;
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this.h) {
            if (this.i) {
                return;
            }
            this.e.add(new ak6(obj));
        }
    }

    public final void b() {
        boolean z;
        if (this.j) {
            if (Thread.currentThread() == this.b) {
                z = true;
            } else {
                z = false;
            }
            nif.q(z);
        }
        ArrayDeque arrayDeque = this.g;
        if (!arrayDeque.isEmpty()) {
            if (this.d != null) {
                fzb fzbVar = this.c;
                fzbVar.getClass();
                Handler handler = fzbVar.a;
                if (!handler.hasMessages(1)) {
                    ezb a = fzbVar.a(1);
                    Message message = a.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    a.a();
                }
            }
            ArrayDeque arrayDeque2 = this.f;
            boolean isEmpty = arrayDeque2.isEmpty();
            arrayDeque2.addAll(arrayDeque);
            arrayDeque.clear();
            if (isEmpty) {
                while (!arrayDeque2.isEmpty()) {
                    ((Runnable) arrayDeque2.peekFirst()).run();
                    arrayDeque2.removeFirst();
                }
            }
        }
    }

    public final void c(int i, yj6 yj6Var) {
        boolean z;
        if (this.j) {
            if (Thread.currentThread() == this.b) {
                z = true;
            } else {
                z = false;
            }
            nif.q(z);
        }
        this.g.add(new rh5(new CopyOnWriteArraySet(this.e), i, yj6Var, (byte) 5));
    }

    public final void d() {
        boolean z;
        if (this.j) {
            if (Thread.currentThread() == this.b) {
                z = true;
            } else {
                z = false;
            }
            nif.q(z);
        }
        synchronized (this.h) {
            this.i = true;
        }
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ak6 ak6Var = (ak6) it.next();
            zj6 zj6Var = this.d;
            ak6Var.d = true;
            if (zj6Var != null && ak6Var.c) {
                ak6Var.c = false;
                zj6Var.d(ak6Var.a, ak6Var.b.f());
            }
        }
        this.e.clear();
    }

    public final void e(int i, yj6 yj6Var) {
        c(i, yj6Var);
        b();
    }

    public bk6(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }

    public bk6(Looper looper) {
        this(looper.getThread());
    }
}
