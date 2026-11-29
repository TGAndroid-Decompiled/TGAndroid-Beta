package defpackage;

import java.util.ArrayDeque;
public abstract class df1 implements jhb {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public bf1 d;
    public long e;
    public long f;
    public long g;

    public df1() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new ohb());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            yc1 yc1Var = new yc1(this, (byte) 3);
            ?? obj = new Object();
            obj.c = yc1Var;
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
        kze.p(z);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        bf1 bf1Var = (bf1) arrayDeque.pollFirst();
        this.d = bf1Var;
        return bf1Var;
    }

    @Override
    public final void e(Object obj) {
        boolean z;
        ohb ohbVar = (ohb) obj;
        if (ohbVar == this.d) {
            z = true;
        } else {
            z = false;
        }
        kze.f(z);
        bf1 bf1Var = (bf1) ohbVar;
        if (!bf1Var.isEndOfStream()) {
            long j = bf1Var.e;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 != -9223372036854775807L && j < j2) {
                    bf1Var.clear();
                    this.a.add(bf1Var);
                    this.d = null;
                }
            }
        }
        long j3 = this.f;
        this.f = 1 + j3;
        bf1Var.s = j3;
        this.c.add(bf1Var);
        this.d = null;
    }

    public abstract p15 f();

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
            bf1 bf1Var = (bf1) arrayDeque2.poll();
            String str = ifc.a;
            bf1Var.clear();
            arrayDeque.add(bf1Var);
        }
        bf1 bf1Var2 = this.d;
        if (bf1Var2 != null) {
            bf1Var2.clear();
            arrayDeque.add(bf1Var2);
            this.d = null;
        }
    }

    public abstract void g(bf1 bf1Var);

    @Override
    public phb c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (!arrayDeque2.isEmpty()) {
                String str = ifc.a;
                if (((bf1) arrayDeque2.peek()).e <= this.e) {
                    bf1 bf1Var = (bf1) arrayDeque2.poll();
                    boolean isEndOfStream = bf1Var.isEndOfStream();
                    ArrayDeque arrayDeque3 = this.a;
                    if (isEndOfStream) {
                        phb phbVar = (phb) arrayDeque.pollFirst();
                        phbVar.addFlag(4);
                        bf1Var.clear();
                        arrayDeque3.add(bf1Var);
                        return phbVar;
                    }
                    g(bf1Var);
                    if (i()) {
                        p15 f = f();
                        phb phbVar2 = (phb) arrayDeque.pollFirst();
                        long j = bf1Var.e;
                        phbVar2.timeUs = j;
                        phbVar2.a = f;
                        phbVar2.b = j;
                        bf1Var.clear();
                        arrayDeque3.add(bf1Var);
                        return phbVar2;
                    }
                    bf1Var.clear();
                    arrayDeque3.add(bf1Var);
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
