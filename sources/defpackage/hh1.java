package defpackage;

import java.util.ArrayDeque;
public abstract class hh1 implements qyb {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public fh1 d;
    public long e;
    public long f;
    public long g;

    public hh1() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new vyb());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            af1 af1Var = new af1(this, (byte) 3);
            ?? obj = new Object();
            obj.c = af1Var;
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
        alf.q(z);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        fh1 fh1Var = (fh1) arrayDeque.pollFirst();
        this.d = fh1Var;
        return fh1Var;
    }

    @Override
    public final void e(Object obj) {
        boolean z;
        vyb vybVar = (vyb) obj;
        if (vybVar == this.d) {
            z = true;
        } else {
            z = false;
        }
        alf.f(z);
        fh1 fh1Var = (fh1) vybVar;
        if (!fh1Var.isEndOfStream()) {
            long j = fh1Var.e;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 != -9223372036854775807L && j < j2) {
                    fh1Var.clear();
                    this.a.add(fh1Var);
                    this.d = null;
                }
            }
        }
        long j3 = this.f;
        this.f = 1 + j3;
        fh1Var.s = j3;
        this.c.add(fh1Var);
        this.d = null;
    }

    public abstract qb5 f();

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
            fh1 fh1Var = (fh1) arrayDeque2.poll();
            String str = ayc.a;
            fh1Var.clear();
            arrayDeque.add(fh1Var);
        }
        fh1 fh1Var2 = this.d;
        if (fh1Var2 != null) {
            fh1Var2.clear();
            arrayDeque.add(fh1Var2);
            this.d = null;
        }
    }

    public abstract void g(fh1 fh1Var);

    @Override
    public wyb c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (!arrayDeque2.isEmpty()) {
                String str = ayc.a;
                if (((fh1) arrayDeque2.peek()).e <= this.e) {
                    fh1 fh1Var = (fh1) arrayDeque2.poll();
                    boolean isEndOfStream = fh1Var.isEndOfStream();
                    ArrayDeque arrayDeque3 = this.a;
                    if (isEndOfStream) {
                        wyb wybVar = (wyb) arrayDeque.pollFirst();
                        wybVar.addFlag(4);
                        fh1Var.clear();
                        arrayDeque3.add(fh1Var);
                        return wybVar;
                    }
                    g(fh1Var);
                    if (i()) {
                        qb5 f = f();
                        wyb wybVar2 = (wyb) arrayDeque.pollFirst();
                        long j = fh1Var.e;
                        wybVar2.timeUs = j;
                        wybVar2.a = f;
                        wybVar2.b = j;
                        fh1Var.clear();
                        arrayDeque3.add(fh1Var);
                        return wybVar2;
                    }
                    fh1Var.clear();
                    arrayDeque3.add(fh1Var);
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
