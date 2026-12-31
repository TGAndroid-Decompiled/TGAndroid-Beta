package defpackage;

import java.util.ArrayDeque;
public abstract class ef1 implements lhb {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public cf1 d;
    public long e;
    public long f;
    public long g;

    public ef1() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new qhb());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            xc1 xc1Var = new xc1(this, (byte) 3);
            ?? obj = new Object();
            obj.c = xc1Var;
            arrayDeque.add(obj);
        }
        this.c = new ArrayDeque();
        this.g = -9223372036854775807L;
    }

    @Override
    public final void a(long j) {
        this.g = j;
    }

    @Override
    public final void b(long j) {
        this.e = j;
    }

    @Override
    public final Object d() {
        boolean z;
        if (this.d == null) {
            z = true;
        } else {
            z = false;
        }
        a7i.q(z);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        cf1 cf1Var = (cf1) arrayDeque.pollFirst();
        this.d = cf1Var;
        return cf1Var;
    }

    @Override
    public final void e(Object obj) {
        boolean z;
        qhb qhbVar = (qhb) obj;
        if (qhbVar == this.d) {
            z = true;
        } else {
            z = false;
        }
        a7i.f(z);
        cf1 cf1Var = (cf1) qhbVar;
        if (!cf1Var.isEndOfStream()) {
            long j = cf1Var.e;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 != -9223372036854775807L && j < j2) {
                    cf1Var.clear();
                    this.a.add(cf1Var);
                    this.d = null;
                }
            }
        }
        long j3 = this.f;
        this.f = 1 + j3;
        cf1Var.s = j3;
        this.c.add(cf1Var);
        this.d = null;
    }

    public abstract dig f();

    @Override
    public void flush() {
        ArrayDeque arrayDeque;
        this.f = 0L;
        this.e = 0L;
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            boolean isEmpty = arrayDeque2.isEmpty();
            arrayDeque = this.a;
            if (isEmpty) {
                break;
            }
            cf1 cf1Var = (cf1) arrayDeque2.poll();
            String str = pjf.a;
            cf1Var.clear();
            arrayDeque.add(cf1Var);
        }
        cf1 cf1Var2 = this.d;
        if (cf1Var2 != null) {
            cf1Var2.clear();
            arrayDeque.add(cf1Var2);
            this.d = null;
        }
    }

    public abstract void g(cf1 cf1Var);

    @Override
    public rhb c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (!arrayDeque2.isEmpty()) {
                String str = pjf.a;
                if (((cf1) arrayDeque2.peek()).e <= this.e) {
                    cf1 cf1Var = (cf1) arrayDeque2.poll();
                    boolean isEndOfStream = cf1Var.isEndOfStream();
                    ArrayDeque arrayDeque3 = this.a;
                    if (isEndOfStream) {
                        rhb rhbVar = (rhb) arrayDeque.pollFirst();
                        rhbVar.addFlag(4);
                        cf1Var.clear();
                        arrayDeque3.add(cf1Var);
                        return rhbVar;
                    }
                    g(cf1Var);
                    if (i()) {
                        dig f = f();
                        rhb rhbVar2 = (rhb) arrayDeque.pollFirst();
                        long j = cf1Var.e;
                        rhbVar2.timeUs = j;
                        rhbVar2.a = f;
                        rhbVar2.b = j;
                        cf1Var.clear();
                        arrayDeque3.add(cf1Var);
                        return rhbVar2;
                    }
                    cf1Var.clear();
                    arrayDeque3.add(cf1Var);
                } else {
                    return null;
                }
            } else {
                return null;
            }
        }
    }

    public abstract boolean i();

    @Override
    public void release() {
    }
}
