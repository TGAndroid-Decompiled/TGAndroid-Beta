package defpackage;

import java.util.ArrayDeque;
public abstract class re1 implements mjb {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public pe1 d;
    public long e;
    public long f;
    public long g;

    public re1() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new rjb());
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
        y1f.p(z);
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
        rjb rjbVar = (rjb) obj;
        if (rjbVar == this.d) {
            z = true;
        } else {
            z = false;
        }
        y1f.f(z);
        pe1 pe1Var = (pe1) rjbVar;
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

    public abstract l25 f();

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
            String str = mhc.a;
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
    public sjb c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (!arrayDeque2.isEmpty()) {
                String str = mhc.a;
                if (((pe1) arrayDeque2.peek()).e <= this.e) {
                    pe1 pe1Var = (pe1) arrayDeque2.poll();
                    boolean isEndOfStream = pe1Var.isEndOfStream();
                    ArrayDeque arrayDeque3 = this.a;
                    if (isEndOfStream) {
                        sjb sjbVar = (sjb) arrayDeque.pollFirst();
                        sjbVar.addFlag(4);
                        pe1Var.clear();
                        arrayDeque3.add(pe1Var);
                        return sjbVar;
                    }
                    g(pe1Var);
                    if (i()) {
                        l25 f = f();
                        sjb sjbVar2 = (sjb) arrayDeque.pollFirst();
                        long j = pe1Var.e;
                        sjbVar2.timeUs = j;
                        sjbVar2.a = f;
                        sjbVar2.b = j;
                        pe1Var.clear();
                        arrayDeque3.add(pe1Var);
                        return sjbVar2;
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
