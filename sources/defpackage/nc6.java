package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
public final class nc6 {
    public final Thread a;
    public final gob b;
    public final lc6 c;
    public final CopyOnWriteArraySet d;
    public final ArrayDeque e;
    public final ArrayDeque f;
    public final Object g;
    public boolean h;
    public final boolean i;

    public nc6(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, eob eobVar, lc6 lc6Var, boolean z) {
        this.a = thread;
        this.d = copyOnWriteArraySet;
        this.c = lc6Var;
        this.g = new Object();
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        if (looper != null && eobVar != null && lc6Var != null) {
            this.b = eobVar.a(looper, new sq3(this, (byte) 1));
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
            this.d.add(new mc6(obj));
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
            q4f.p(z);
        }
        ArrayDeque arrayDeque = this.f;
        if (!arrayDeque.isEmpty()) {
            if (this.c != null) {
                gob gobVar = this.b;
                gobVar.getClass();
                Handler handler = gobVar.a;
                if (!handler.hasMessages(1)) {
                    fob a = gobVar.a(1);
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

    public final void c(int i, kc6 kc6Var) {
        boolean z;
        if (this.i) {
            if (Thread.currentThread() == this.a) {
                z = true;
            } else {
                z = false;
            }
            q4f.p(z);
        }
        this.f.add(new na5(new CopyOnWriteArraySet(this.d), i, kc6Var, (byte) 5));
    }

    public final void d() {
        boolean z;
        if (this.i) {
            if (Thread.currentThread() == this.a) {
                z = true;
            } else {
                z = false;
            }
            q4f.p(z);
        }
        synchronized (this.g) {
            this.h = true;
        }
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            mc6 mc6Var = (mc6) it.next();
            lc6 lc6Var = this.c;
            mc6Var.d = true;
            if (lc6Var != null && mc6Var.c) {
                mc6Var.c = false;
                lc6Var.e(mc6Var.a, mc6Var.b.f());
            }
        }
        this.d.clear();
    }

    public final void e(int i, kc6 kc6Var) {
        c(i, kc6Var);
        b();
    }

    public nc6(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }
}
