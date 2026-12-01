package defpackage;

import java.util.ArrayDeque;
public abstract class re1 implements ljb {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public pe1 d;
    public long e;
    public long f;
    public long g;

    public re1() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new qjb());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            fe1 fe1Var = new fe1(this, (byte) 1);
            ?? obj = new Object();
            obj.c = fe1Var;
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
        x1f.p(z);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        pe1 pe1Var = (pe1) arrayDeque.pollFirst();
        this.d = pe1Var;
        return pe1Var;
    }

    @Override
    public final void e(Object obj) {
        boolean z;
        qjb qjbVar = (qjb) obj;
        if (qjbVar == this.d) {
            z = true;
        } else {
            z = false;
        }
        x1f.f(z);
        pe1 pe1Var = (pe1) qjbVar;
        if (!pe1Var.isEndOfStream()) {
            long j = pe1Var.e;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 != -9223372036854775807L && j < j2) {
                    pe1Var.clear();
                    this.a.add(pe1Var);
                    this.d = null;
                }
            }
        }
        long j3 = this.f;
        this.f = 1 + j3;
        pe1Var.s = j3;
        this.c.add(pe1Var);
        this.d = null;
    }

    public abstract m25 f();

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
            pe1 pe1Var = (pe1) arrayDeque2.poll();
            String str = jhc.a;
            pe1Var.clear();
            arrayDeque.add(pe1Var);
        }
        pe1 pe1Var2 = this.d;
        if (pe1Var2 != null) {
            pe1Var2.clear();
            arrayDeque.add(pe1Var2);
            this.d = null;
        }
    }

    public abstract void g(pe1 pe1Var);

    @Override
    public rjb c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (!arrayDeque2.isEmpty()) {
                String str = jhc.a;
                if (((pe1) arrayDeque2.peek()).e <= this.e) {
                    pe1 pe1Var = (pe1) arrayDeque2.poll();
                    boolean isEndOfStream = pe1Var.isEndOfStream();
                    ArrayDeque arrayDeque3 = this.a;
                    if (isEndOfStream) {
                        rjb rjbVar = (rjb) arrayDeque.pollFirst();
                        rjbVar.addFlag(4);
                        pe1Var.clear();
                        arrayDeque3.add(pe1Var);
                        return rjbVar;
                    }
                    g(pe1Var);
                    if (i()) {
                        m25 f = f();
                        rjb rjbVar2 = (rjb) arrayDeque.pollFirst();
                        long j = pe1Var.e;
                        rjbVar2.timeUs = j;
                        rjbVar2.a = f;
                        rjbVar2.b = j;
                        pe1Var.clear();
                        arrayDeque3.add(pe1Var);
                        return rjbVar2;
                    }
                    pe1Var.clear();
                    arrayDeque3.add(pe1Var);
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
