package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
public final class bc6 {
    public final Thread a;
    public final smb b;
    public final zb6 c;
    public final CopyOnWriteArraySet d;
    public final ArrayDeque e;
    public final ArrayDeque f;
    public final Object g;
    public boolean h;
    public final boolean i;

    public bc6(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, qmb qmbVar, zb6 zb6Var, boolean z) {
        this.a = thread;
        this.d = copyOnWriteArraySet;
        this.c = zb6Var;
        this.g = new Object();
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        if (looper != null && qmbVar != null && zb6Var != null) {
            this.b = qmbVar.a(looper, new rq3(this, (byte) 1));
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
            this.d.add(new ac6(obj));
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
            v2f.p(z);
        }
        ArrayDeque arrayDeque = this.f;
        if (!arrayDeque.isEmpty()) {
            if (this.c != null) {
                smb smbVar = this.b;
                smbVar.getClass();
                Handler handler = smbVar.a;
                if (!handler.hasMessages(1)) {
                    rmb a = smbVar.a(1);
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

    public final void c(int i, yb6 yb6Var) {
        boolean z;
        if (this.i) {
            if (Thread.currentThread() == this.a) {
                z = true;
            } else {
                z = false;
            }
            v2f.p(z);
        }
        this.f.add(new da5(new CopyOnWriteArraySet(this.d), i, yb6Var, (byte) 5));
    }

    public final void d() {
        boolean z;
        if (this.i) {
            if (Thread.currentThread() == this.a) {
                z = true;
            } else {
                z = false;
            }
            v2f.p(z);
        }
        synchronized (this.g) {
            this.h = true;
        }
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ac6 ac6Var = (ac6) it.next();
            zb6 zb6Var = this.c;
            ac6Var.d = true;
            if (zb6Var != null && ac6Var.c) {
                ac6Var.c = false;
                zb6Var.b(ac6Var.a, ac6Var.b.f());
            }
        }
        this.d.clear();
    }

    public final void e(int i, yb6 yb6Var) {
        c(i, yb6Var);
        b();
    }

    public bc6(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }
}
