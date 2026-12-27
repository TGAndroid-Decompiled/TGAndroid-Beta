package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
public final class el6 {
    public final y0c a;
    public final Thread b;
    public final a1c c;
    public final cl6 d;
    public final CopyOnWriteArraySet e;
    public final ArrayDeque f;
    public final ArrayDeque g;
    public final Object h;
    public boolean i;
    public final boolean j;

    public el6(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, y0c y0cVar, cl6 cl6Var, boolean z) {
        this.a = y0cVar;
        this.b = thread;
        this.e = copyOnWriteArraySet;
        this.d = cl6Var;
        this.h = new Object();
        this.f = new ArrayDeque();
        this.g = new ArrayDeque();
        if (looper != null && y0cVar != null && cl6Var != null) {
            this.c = y0cVar.a(looper, new gv3(this, (byte) 1));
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
            this.e.add(new dl6(obj));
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
            i4h.q(z);
        }
        ArrayDeque arrayDeque = this.g;
        if (!arrayDeque.isEmpty()) {
            if (this.d != null) {
                a1c a1cVar = this.c;
                a1cVar.getClass();
                Handler handler = a1cVar.a;
                if (!handler.hasMessages(1)) {
                    z0c a = a1cVar.a(1);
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

    public final void c(int i, bl6 bl6Var) {
        boolean z;
        if (this.j) {
            if (Thread.currentThread() == this.b) {
                z = true;
            } else {
                z = false;
            }
            i4h.q(z);
        }
        this.g.add(new pf5(new CopyOnWriteArraySet(this.e), i, bl6Var, (byte) 6));
    }

    public final void d() {
        boolean z;
        if (this.j) {
            if (Thread.currentThread() == this.b) {
                z = true;
            } else {
                z = false;
            }
            i4h.q(z);
        }
        synchronized (this.h) {
            this.i = true;
        }
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            dl6 dl6Var = (dl6) it.next();
            cl6 cl6Var = this.d;
            dl6Var.d = true;
            if (cl6Var != null && dl6Var.c) {
                dl6Var.c = false;
                cl6Var.g(dl6Var.a, dl6Var.b.f());
            }
        }
        this.e.clear();
    }

    public final void e(int i, bl6 bl6Var) {
        c(i, bl6Var);
        b();
    }

    public el6(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }

    public el6(Looper looper) {
        this(looper.getThread());
    }
}
