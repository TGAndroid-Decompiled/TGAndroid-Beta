package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
public final class jf6 {
    public final Thread a;
    public final ktb b;
    public final hf6 c;
    public final CopyOnWriteArraySet d;
    public final ArrayDeque e;
    public final ArrayDeque f;
    public final Object g;
    public boolean h;
    public final boolean i;

    public jf6(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, itb itbVar, hf6 hf6Var, boolean z) {
        this.a = thread;
        this.d = copyOnWriteArraySet;
        this.c = hf6Var;
        this.g = new Object();
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        if (looper != null && itbVar != null && hf6Var != null) {
            this.b = itbVar.a(looper, new tr3(this, (byte) 1));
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
            this.d.add(new if6(obj));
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
            uaf.p(z);
        }
        ArrayDeque arrayDeque = this.f;
        if (!arrayDeque.isEmpty()) {
            if (this.c != null) {
                ktb ktbVar = this.b;
                ktbVar.getClass();
                Handler handler = ktbVar.a;
                if (!handler.hasMessages(1)) {
                    jtb a = ktbVar.a(1);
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

    public final void c(int i, gf6 gf6Var) {
        boolean z;
        if (this.i) {
            if (Thread.currentThread() == this.a) {
                z = true;
            } else {
                z = false;
            }
            uaf.p(z);
        }
        this.f.add(new ga5(new CopyOnWriteArraySet(this.d), i, gf6Var, (byte) 6));
    }

    public final void d() {
        boolean z;
        if (this.i) {
            if (Thread.currentThread() == this.a) {
                z = true;
            } else {
                z = false;
            }
            uaf.p(z);
        }
        synchronized (this.g) {
            this.h = true;
        }
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            if6 if6Var = (if6) it.next();
            hf6 hf6Var = this.c;
            if6Var.d = true;
            if (hf6Var != null && if6Var.c) {
                if6Var.c = false;
                hf6Var.c(if6Var.a, if6Var.b.f());
            }
        }
        this.d.clear();
    }

    public final void e(int i, gf6 gf6Var) {
        c(i, gf6Var);
        b();
    }

    public jf6(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }
}
