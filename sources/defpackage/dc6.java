package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
public final class dc6 {
    public final Thread a;
    public final tmb b;
    public final bc6 c;
    public final CopyOnWriteArraySet d;
    public final ArrayDeque e;
    public final ArrayDeque f;
    public final Object g;
    public boolean h;
    public final boolean i;

    public dc6(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, rmb rmbVar, bc6 bc6Var, boolean z) {
        this.a = thread;
        this.d = copyOnWriteArraySet;
        this.c = bc6Var;
        this.g = new Object();
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        if (looper != null && rmbVar != null && bc6Var != null) {
            this.b = rmbVar.a(looper, new sq3(this, (byte) 1));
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
            this.d.add(new cc6(obj));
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

    public final void c(int i, ac6 ac6Var) {
        boolean z;
        if (this.i) {
            if (Thread.currentThread() == this.a) {
                z = true;
            } else {
                z = false;
            }
            v2f.p(z);
        }
        this.f.add(new fa5(new CopyOnWriteArraySet(this.d), i, ac6Var, (byte) 5));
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
            cc6 cc6Var = (cc6) it.next();
            bc6 bc6Var = this.c;
            cc6Var.d = true;
            if (bc6Var != null && cc6Var.c) {
                cc6Var.c = false;
                bc6Var.b(cc6Var.a, cc6Var.b.f());
            }
        }
        this.d.clear();
    }

    public final void e(int i, ac6 ac6Var) {
        c(i, ac6Var);
        b();
    }

    public dc6(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }
}
