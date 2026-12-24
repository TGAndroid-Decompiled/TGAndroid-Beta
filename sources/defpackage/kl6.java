package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
public final class kl6 {
    public final f1c a;
    public final Thread b;
    public final h1c c;
    public final il6 d;
    public final CopyOnWriteArraySet e;
    public final ArrayDeque f;
    public final ArrayDeque g;
    public final Object h;
    public boolean i;
    public final boolean j;

    public kl6(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, f1c f1cVar, il6 il6Var, boolean z) {
        this.a = f1cVar;
        this.b = thread;
        this.e = copyOnWriteArraySet;
        this.d = il6Var;
        this.h = new Object();
        this.f = new ArrayDeque();
        this.g = new ArrayDeque();
        if (looper != null && f1cVar != null && il6Var != null) {
            this.c = f1cVar.a(looper, new mv3(this, (byte) 1));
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
            this.e.add(new jl6(obj));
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
            alf.q(z);
        }
        ArrayDeque arrayDeque = this.g;
        if (!arrayDeque.isEmpty()) {
            if (this.d != null) {
                h1c h1cVar = this.c;
                h1cVar.getClass();
                Handler handler = h1cVar.a;
                if (!handler.hasMessages(1)) {
                    g1c a = h1cVar.a(1);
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

    public final void c(int i, hl6 hl6Var) {
        boolean z;
        if (this.j) {
            if (Thread.currentThread() == this.b) {
                z = true;
            } else {
                z = false;
            }
            alf.q(z);
        }
        this.g.add(new xf5(new CopyOnWriteArraySet(this.e), i, hl6Var, (byte) 6));
    }

    public final void d() {
        boolean z;
        if (this.j) {
            if (Thread.currentThread() == this.b) {
                z = true;
            } else {
                z = false;
            }
            alf.q(z);
        }
        synchronized (this.h) {
            this.i = true;
        }
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            jl6 jl6Var = (jl6) it.next();
            il6 il6Var = this.d;
            jl6Var.d = true;
            if (il6Var != null && jl6Var.c) {
                jl6Var.c = false;
                il6Var.d(jl6Var.a, jl6Var.b.f());
            }
        }
        this.e.clear();
    }

    public final void e(int i, hl6 hl6Var) {
        c(i, hl6Var);
        b();
    }

    public kl6(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }

    public kl6(Looper looper) {
        this(looper.getThread());
    }
}
