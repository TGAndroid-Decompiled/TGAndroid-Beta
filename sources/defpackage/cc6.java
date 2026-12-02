package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
public final class cc6 {
    public final Thread a;
    public final tmb b;
    public final ac6 c;
    public final CopyOnWriteArraySet d;
    public final ArrayDeque e;
    public final ArrayDeque f;
    public final Object g;
    public boolean h;
    public final boolean i;

    public cc6(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, rmb rmbVar, ac6 ac6Var, boolean z) {
        this.a = thread;
        this.d = copyOnWriteArraySet;
        this.c = ac6Var;
        this.g = new Object();
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        if (looper != null && rmbVar != null && ac6Var != null) {
            this.b = rmbVar.a(looper, new rq3(this, (byte) 1));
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
            this.d.add(new bc6(obj));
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
            w2f.p(z);
        }
        ArrayDeque arrayDeque = this.f;
        if (!arrayDeque.isEmpty()) {
            if (this.c != null) {
                tmb tmbVar = this.b;
                tmbVar.getClass();
                Handler handler = tmbVar.a;
                if (!handler.hasMessages(1)) {
                    smb a = tmbVar.a(1);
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

    public final void c(int i, zb6 zb6Var) {
        boolean z;
        if (this.i) {
            if (Thread.currentThread() == this.a) {
                z = true;
            } else {
                z = false;
            }
            w2f.p(z);
        }
        this.f.add(new ea5(new CopyOnWriteArraySet(this.d), i, zb6Var, (byte) 5));
    }

    public final void d() {
        boolean z;
        if (this.i) {
            if (Thread.currentThread() == this.a) {
                z = true;
            } else {
                z = false;
            }
            w2f.p(z);
        }
        synchronized (this.g) {
            this.h = true;
        }
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            bc6 bc6Var = (bc6) it.next();
            ac6 ac6Var = this.c;
            bc6Var.d = true;
            if (ac6Var != null && bc6Var.c) {
                bc6Var.c = false;
                ac6Var.b(bc6Var.a, bc6Var.b.f());
            }
        }
        this.d.clear();
    }

    public final void e(int i, zb6 zb6Var) {
        c(i, zb6Var);
        b();
    }

    public cc6(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }
}
