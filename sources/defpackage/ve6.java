package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
public final class ve6 {
    public final Thread a;
    public final crb b;
    public final te6 c;
    public final CopyOnWriteArraySet d;
    public final ArrayDeque e;
    public final ArrayDeque f;
    public final Object g;
    public boolean h;
    public final boolean i;

    public ve6(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, arb arbVar, te6 te6Var, boolean z) {
        this.a = thread;
        this.d = copyOnWriteArraySet;
        this.c = te6Var;
        this.g = new Object();
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        if (looper != null && arbVar != null && te6Var != null) {
            this.b = arbVar.a(looper, new qr3(this, (byte) 1));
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
            this.d.add(new ue6(obj));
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
            m7f.p(z);
        }
        ArrayDeque arrayDeque = this.f;
        if (!arrayDeque.isEmpty()) {
            if (this.c != null) {
                crb crbVar = this.b;
                crbVar.getClass();
                Handler handler = crbVar.a;
                if (!handler.hasMessages(1)) {
                    brb a = crbVar.a(1);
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

    public final void c(int i, se6 se6Var) {
        boolean z;
        if (this.i) {
            if (Thread.currentThread() == this.a) {
                z = true;
            } else {
                z = false;
            }
            m7f.p(z);
        }
        this.f.add(new wc5(new CopyOnWriteArraySet(this.d), i, se6Var, (byte) 5));
    }

    public final void d() {
        boolean z;
        if (this.i) {
            if (Thread.currentThread() == this.a) {
                z = true;
            } else {
                z = false;
            }
            m7f.p(z);
        }
        synchronized (this.g) {
            this.h = true;
        }
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ue6 ue6Var = (ue6) it.next();
            te6 te6Var = this.c;
            ue6Var.d = true;
            if (te6Var != null && ue6Var.c) {
                ue6Var.c = false;
                te6Var.e(ue6Var.a, ue6Var.b.f());
            }
        }
        this.d.clear();
    }

    public final void e(int i, se6 se6Var) {
        c(i, se6Var);
        b();
    }

    public ve6(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }
}
