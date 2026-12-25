package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
public final class il6 {
    public final yzb a;
    public final Thread b;
    public final a0c c;
    public final gl6 d;
    public final CopyOnWriteArraySet e;
    public final ArrayDeque f;
    public final ArrayDeque g;
    public final Object h;
    public boolean i;
    public final boolean j;

    public il6(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, yzb yzbVar, gl6 gl6Var, boolean z) {
        this.a = yzbVar;
        this.b = thread;
        this.e = copyOnWriteArraySet;
        this.d = gl6Var;
        this.h = new Object();
        this.f = new ArrayDeque();
        this.g = new ArrayDeque();
        if (looper != null && yzbVar != null && gl6Var != null) {
            this.c = yzbVar.a(looper, new kv3(this, (byte) 1));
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
            this.e.add(new hl6(obj));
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
            tjf.q(z);
        }
        ArrayDeque arrayDeque = this.g;
        if (!arrayDeque.isEmpty()) {
            if (this.d != null) {
                a0c a0cVar = this.c;
                a0cVar.getClass();
                Handler handler = a0cVar.a;
                if (!handler.hasMessages(1)) {
                    zzb a = a0cVar.a(1);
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

    public final void c(int i, fl6 fl6Var) {
        boolean z;
        if (this.j) {
            if (Thread.currentThread() == this.b) {
                z = true;
            } else {
                z = false;
            }
            tjf.q(z);
        }
        this.g.add(new tf5(new CopyOnWriteArraySet(this.e), i, fl6Var, (byte) 6));
    }

    public final void d() {
        boolean z;
        if (this.j) {
            if (Thread.currentThread() == this.b) {
                z = true;
            } else {
                z = false;
            }
            tjf.q(z);
        }
        synchronized (this.h) {
            this.i = true;
        }
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            hl6 hl6Var = (hl6) it.next();
            gl6 gl6Var = this.d;
            hl6Var.d = true;
            if (gl6Var != null && hl6Var.c) {
                hl6Var.c = false;
                gl6Var.d(hl6Var.a, hl6Var.b.f());
            }
        }
        this.e.clear();
    }

    public final void e(int i, fl6 fl6Var) {
        c(i, fl6Var);
        b();
    }

    public il6(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }

    public il6(Looper looper) {
        this(looper.getThread());
    }
}
