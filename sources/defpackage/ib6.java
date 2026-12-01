package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
public final class ib6 {
    public final Thread a;
    public final wlb b;
    public final gb6 c;
    public final CopyOnWriteArraySet d;
    public final ArrayDeque e;
    public final ArrayDeque f;
    public final Object g;
    public boolean h;
    public final boolean i;

    public ib6(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, ulb ulbVar, gb6 gb6Var, boolean z) {
        this.a = thread;
        this.d = copyOnWriteArraySet;
        this.c = gb6Var;
        this.g = new Object();
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        if (looper != null && ulbVar != null && gb6Var != null) {
            this.b = ulbVar.a(looper, new wp3(this, (byte) 1));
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
            this.d.add(new hb6(obj));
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
            u1f.p(z);
        }
        ArrayDeque arrayDeque = this.f;
        if (!arrayDeque.isEmpty()) {
            if (this.c != null) {
                wlb wlbVar = this.b;
                wlbVar.getClass();
                Handler handler = wlbVar.a;
                if (!handler.hasMessages(1)) {
                    vlb a = wlbVar.a(1);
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

    public final void c(int i, fb6 fb6Var) {
        boolean z;
        if (this.i) {
            if (Thread.currentThread() == this.a) {
                z = true;
            } else {
                z = false;
            }
            u1f.p(z);
        }
        this.f.add(new j95(new CopyOnWriteArraySet(this.d), i, fb6Var, (byte) 5));
    }

    public final void d() {
        boolean z;
        if (this.i) {
            if (Thread.currentThread() == this.a) {
                z = true;
            } else {
                z = false;
            }
            u1f.p(z);
        }
        synchronized (this.g) {
            this.h = true;
        }
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            hb6 hb6Var = (hb6) it.next();
            gb6 gb6Var = this.c;
            hb6Var.d = true;
            if (gb6Var != null && hb6Var.c) {
                hb6Var.c = false;
                gb6Var.e(hb6Var.a, hb6Var.b.f());
            }
        }
        this.d.clear();
    }

    public final void e(int i, fb6 fb6Var) {
        c(i, fb6Var);
        b();
    }

    public ib6(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }
}
