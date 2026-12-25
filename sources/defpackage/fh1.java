package defpackage;

import java.util.ArrayDeque;
public abstract class fh1 implements lxb {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public dh1 d;
    public long e;
    public long f;
    public long g;

    public fh1() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new qxb());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            ye1 ye1Var = new ye1(this, (byte) 3);
            ?? obj = new Object();
            obj.c = ye1Var;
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
        tjf.q(z);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        dh1 dh1Var = (dh1) arrayDeque.pollFirst();
        this.d = dh1Var;
        return dh1Var;
    }

    @Override
    public final void e(Object obj) {
        boolean z;
        qxb qxbVar = (qxb) obj;
        if (qxbVar == this.d) {
            z = true;
        } else {
            z = false;
        }
        tjf.f(z);
        dh1 dh1Var = (dh1) qxbVar;
        if (!dh1Var.isEndOfStream()) {
            long j = dh1Var.e;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 != -9223372036854775807L && j < j2) {
                    dh1Var.clear();
                    this.a.add(dh1Var);
                    this.d = null;
                }
            }
        }
        long j3 = this.f;
        this.f = 1 + j3;
        dh1Var.s = j3;
        this.c.add(dh1Var);
        this.d = null;
    }

    public abstract ob5 f();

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
            dh1 dh1Var = (dh1) arrayDeque2.poll();
            String str = swc.a;
            dh1Var.clear();
            arrayDeque.add(dh1Var);
        }
        dh1 dh1Var2 = this.d;
        if (dh1Var2 != null) {
            dh1Var2.clear();
            arrayDeque.add(dh1Var2);
            this.d = null;
        }
    }

    public abstract void g(dh1 dh1Var);

    @Override
    public rxb c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (!arrayDeque2.isEmpty()) {
                String str = swc.a;
                if (((dh1) arrayDeque2.peek()).e <= this.e) {
                    dh1 dh1Var = (dh1) arrayDeque2.poll();
                    boolean isEndOfStream = dh1Var.isEndOfStream();
                    ArrayDeque arrayDeque3 = this.a;
                    if (isEndOfStream) {
                        rxb rxbVar = (rxb) arrayDeque.pollFirst();
                        rxbVar.addFlag(4);
                        dh1Var.clear();
                        arrayDeque3.add(dh1Var);
                        return rxbVar;
                    }
                    g(dh1Var);
                    if (i()) {
                        ob5 f = f();
                        rxb rxbVar2 = (rxb) arrayDeque.pollFirst();
                        long j = dh1Var.e;
                        rxbVar2.timeUs = j;
                        rxbVar2.a = f;
                        rxbVar2.b = j;
                        dh1Var.clear();
                        arrayDeque3.add(dh1Var);
                        return rxbVar2;
                    }
                    dh1Var.clear();
                    arrayDeque3.add(dh1Var);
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
