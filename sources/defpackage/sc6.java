package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
public final class sc6 {
    public final Thread a;
    public final oob b;
    public final qc6 c;
    public final CopyOnWriteArraySet d;
    public final ArrayDeque e;
    public final ArrayDeque f;
    public final Object g;
    public boolean h;
    public final boolean i;

    public sc6(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, mob mobVar, qc6 qc6Var, boolean z) {
        this.a = thread;
        this.d = copyOnWriteArraySet;
        this.c = qc6Var;
        this.g = new Object();
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        if (looper != null && mobVar != null && qc6Var != null) {
            this.b = mobVar.a(looper, new xq3(this, (byte) 1));
        } else {
            this.b = null;
        }
        this.i = z;
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            this.d.add(new rc6(obj));
        }
    }

    public final void b() {
        boolean z;
        if (this.i) {
            if (Thread.currentThread() == this.a) {
                z = true;
            } else {
                z = false;
            }
            u4f.p(z);
        }
        ArrayDeque arrayDeque = this.f;
        if (!arrayDeque.isEmpty()) {
            if (this.c != null) {
                oob oobVar = this.b;
                oobVar.getClass();
                Handler handler = oobVar.a;
                if (!handler.hasMessages(1)) {
                    nob a = oobVar.a(1);
                    Message message = a.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    a.a();
                }
            }
            ArrayDeque arrayDeque2 = this.e;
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

    public final void c(int i, pc6 pc6Var) {
        boolean z;
        if (this.i) {
            if (Thread.currentThread() == this.a) {
                z = true;
            } else {
                z = false;
            }
            u4f.p(z);
        }
        this.f.add(new ta5(new CopyOnWriteArraySet(this.d), i, pc6Var, (byte) 5));
    }

    public final void d() {
        boolean z;
        if (this.i) {
            if (Thread.currentThread() == this.a) {
                z = true;
            } else {
                z = false;
            }
            u4f.p(z);
        }
        synchronized (this.g) {
            this.h = true;
        }
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            rc6 rc6Var = (rc6) it.next();
            qc6 qc6Var = this.c;
            rc6Var.d = true;
            if (qc6Var != null && rc6Var.c) {
                rc6Var.c = false;
                qc6Var.f(rc6Var.a, rc6Var.b.g());
            }
        }
        this.d.clear();
    }

    public final void e(int i, pc6 pc6Var) {
        c(i, pc6Var);
        b();
    }

    public sc6(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }
}
