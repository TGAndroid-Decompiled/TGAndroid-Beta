package defpackage;

import java.util.ArrayDeque;
public abstract class rf1 implements kob {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public pf1 d;
    public long e;
    public long f;
    public long g;

    public rf1() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new pob());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            ff1 ff1Var = new ff1(this, (byte) 1);
            ?? obj = new Object();
            obj.c = ff1Var;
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
        k7f.p(z);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        pf1 pf1Var = (pf1) arrayDeque.pollFirst();
        this.d = pf1Var;
        return pf1Var;
    }

    @Override
    public final void e(Object obj) {
        boolean z;
        pob pobVar = (pob) obj;
        if (pobVar == this.d) {
            z = true;
        } else {
            z = false;
        }
        k7f.f(z);
        pf1 pf1Var = (pf1) pobVar;
        if (!pf1Var.isEndOfStream()) {
            long j = pf1Var.e;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 != -9223372036854775807L && j < j2) {
                    pf1Var.clear();
                    this.a.add(pf1Var);
                    this.d = null;
                }
            }
        }
        long j3 = this.f;
        this.f = 1 + j3;
        pf1Var.s = j3;
        this.c.add(pf1Var);
        this.d = null;
    }

    public abstract pv2 f();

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
            pf1 pf1Var = (pf1) arrayDeque2.poll();
            String str = nmc.a;
            pf1Var.clear();
            arrayDeque.add(pf1Var);
        }
        pf1 pf1Var2 = this.d;
        if (pf1Var2 != null) {
            pf1Var2.clear();
            arrayDeque.add(pf1Var2);
            this.d = null;
        }
    }

    public abstract void g(pf1 pf1Var);

    @Override
    public qob c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (!arrayDeque2.isEmpty()) {
                String str = nmc.a;
                if (((pf1) arrayDeque2.peek()).e <= this.e) {
                    pf1 pf1Var = (pf1) arrayDeque2.poll();
                    boolean isEndOfStream = pf1Var.isEndOfStream();
                    ArrayDeque arrayDeque3 = this.a;
                    if (isEndOfStream) {
                        qob qobVar = (qob) arrayDeque.pollFirst();
                        qobVar.addFlag(4);
                        pf1Var.clear();
                        arrayDeque3.add(pf1Var);
                        return qobVar;
                    }
                    g(pf1Var);
                    if (i()) {
                        pv2 f = f();
                        qob qobVar2 = (qob) arrayDeque.pollFirst();
                        long j = pf1Var.e;
                        qobVar2.timeUs = j;
                        qobVar2.a = f;
                        qobVar2.b = j;
                        pf1Var.clear();
                        arrayDeque3.add(pf1Var);
                        return qobVar2;
                    }
                    pf1Var.clear();
                    arrayDeque3.add(pf1Var);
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
