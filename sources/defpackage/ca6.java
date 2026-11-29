package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
public final class ca6 {
    public final Thread a;
    public final xjb b;
    public final aa6 c;
    public final CopyOnWriteArraySet d;
    public final ArrayDeque e;
    public final ArrayDeque f;
    public final Object g;
    public boolean h;
    public final boolean i;

    public ca6(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, vjb vjbVar, aa6 aa6Var, boolean z) {
        this.a = thread;
        this.d = copyOnWriteArraySet;
        this.c = aa6Var;
        this.g = new Object();
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        if (looper != null && vjbVar != null && aa6Var != null) {
            this.b = vjbVar.a(looper, new xp3(this, (byte) 1));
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
            this.d.add(new ba6(obj));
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
            kze.p(z);
        }
        ArrayDeque arrayDeque = this.f;
        if (!arrayDeque.isEmpty()) {
            if (this.c != null) {
                xjb xjbVar = this.b;
                xjbVar.getClass();
                Handler handler = xjbVar.a;
                if (!handler.hasMessages(1)) {
                    wjb a = xjbVar.a(1);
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

    public final void c(int i, z96 z96Var) {
        boolean z;
        if (this.i) {
            if (Thread.currentThread() == this.a) {
                z = true;
            } else {
                z = false;
            }
            kze.p(z);
        }
        this.f.add(new d85(new CopyOnWriteArraySet(this.d), i, z96Var, (byte) 5));
    }

    public final void d() {
        boolean z;
        if (this.i) {
            if (Thread.currentThread() == this.a) {
                z = true;
            } else {
                z = false;
            }
            kze.p(z);
        }
        synchronized (this.g) {
            this.h = true;
        }
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ba6 ba6Var = (ba6) it.next();
            aa6 aa6Var = this.c;
            ba6Var.d = true;
            if (aa6Var != null && ba6Var.c) {
                ba6Var.c = false;
                aa6Var.e(ba6Var.a, ba6Var.b.g());
            }
        }
        this.d.clear();
    }

    public final void e(int i, z96 z96Var) {
        c(i, z96Var);
        b();
    }

    public ca6(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }
}
