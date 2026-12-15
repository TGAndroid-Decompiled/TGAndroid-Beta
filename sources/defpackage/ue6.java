package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
public final class ue6 {
    public final Thread a;
    public final yqb b;
    public final se6 c;
    public final CopyOnWriteArraySet d;
    public final ArrayDeque e;
    public final ArrayDeque f;
    public final Object g;
    public boolean h;
    public final boolean i;

    public ue6(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, wqb wqbVar, se6 se6Var, boolean z) {
        this.a = thread;
        this.d = copyOnWriteArraySet;
        this.c = se6Var;
        this.g = new Object();
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        if (looper != null && wqbVar != null && se6Var != null) {
            this.b = wqbVar.a(looper, new pr3(this, (byte) 1));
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
            this.d.add(new te6(obj));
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
            k7f.p(z);
        }
        ArrayDeque arrayDeque = this.f;
        if (!arrayDeque.isEmpty()) {
            if (this.c != null) {
                yqb yqbVar = this.b;
                yqbVar.getClass();
                Handler handler = yqbVar.a;
                if (!handler.hasMessages(1)) {
                    xqb a = yqbVar.a(1);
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

    public final void c(int i, re6 re6Var) {
        boolean z;
        if (this.i) {
            if (Thread.currentThread() == this.a) {
                z = true;
            } else {
                z = false;
            }
            k7f.p(z);
        }
        this.f.add(new vc5(new CopyOnWriteArraySet(this.d), i, re6Var, (byte) 5));
    }

    public final void d() {
        boolean z;
        if (this.i) {
            if (Thread.currentThread() == this.a) {
                z = true;
            } else {
                z = false;
            }
            k7f.p(z);
        }
        synchronized (this.g) {
            this.h = true;
        }
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            te6 te6Var = (te6) it.next();
            se6 se6Var = this.c;
            te6Var.d = true;
            if (se6Var != null && te6Var.c) {
                te6Var.c = false;
                se6Var.e(te6Var.a, te6Var.b.f());
            }
        }
        this.d.clear();
    }

    public final void e(int i, re6 re6Var) {
        c(i, re6Var);
        b();
    }

    public ue6(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }
}
