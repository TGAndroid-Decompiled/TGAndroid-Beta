package defpackage;

import java.util.ArrayDeque;
public abstract class sf1 implements omb {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public qf1 d;
    public long e;
    public long f;
    public long g;

    public sf1() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new tmb());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            ld1 ld1Var = new ld1(this, (byte) 3);
            ?? obj = new Object();
            obj.c = ld1Var;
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
        evh.q(z);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        qf1 qf1Var = (qf1) arrayDeque.pollFirst();
        this.d = qf1Var;
        return qf1Var;
    }

    @Override
    public final void e(Object obj) {
        boolean z;
        tmb tmbVar = (tmb) obj;
        if (tmbVar == this.d) {
            z = true;
        } else {
            z = false;
        }
        evh.f(z);
        qf1 qf1Var = (qf1) tmbVar;
        if (!qf1Var.isEndOfStream()) {
            long j = qf1Var.e;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 != -9223372036854775807L && j < j2) {
                    qf1Var.clear();
                    this.a.add(qf1Var);
                    this.d = null;
                }
            }
        }
        long j3 = this.f;
        this.f = 1 + j3;
        qf1Var.s = j3;
        this.c.add(qf1Var);
        this.d = null;
    }

    public abstract u6g f();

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
            qf1 qf1Var = (qf1) arrayDeque2.poll();
            String str = t7f.a;
            qf1Var.clear();
            arrayDeque.add(qf1Var);
        }
        qf1 qf1Var2 = this.d;
        if (qf1Var2 != null) {
            qf1Var2.clear();
            arrayDeque.add(qf1Var2);
            this.d = null;
        }
    }

    public abstract void g(qf1 qf1Var);

    @Override
    public umb c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (!arrayDeque2.isEmpty()) {
                String str = t7f.a;
                if (((qf1) arrayDeque2.peek()).e <= this.e) {
                    qf1 qf1Var = (qf1) arrayDeque2.poll();
                    boolean isEndOfStream = qf1Var.isEndOfStream();
                    ArrayDeque arrayDeque3 = this.a;
                    if (isEndOfStream) {
                        umb umbVar = (umb) arrayDeque.pollFirst();
                        umbVar.addFlag(4);
                        qf1Var.clear();
                        arrayDeque3.add(qf1Var);
                        return umbVar;
                    }
                    g(qf1Var);
                    if (i()) {
                        u6g f = f();
                        umb umbVar2 = (umb) arrayDeque.pollFirst();
                        long j = qf1Var.e;
                        umbVar2.timeUs = j;
                        umbVar2.a = f;
                        umbVar2.b = j;
                        qf1Var.clear();
                        arrayDeque3.add(qf1Var);
                        return umbVar2;
                    }
                    qf1Var.clear();
                    arrayDeque3.add(qf1Var);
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
