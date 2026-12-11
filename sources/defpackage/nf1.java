package defpackage;

import java.util.ArrayDeque;
public abstract class nf1 implements smb {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public lf1 d;
    public long e;
    public long f;
    public long g;

    public nf1() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new xmb());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            bf1 bf1Var = new bf1(this, (byte) 1);
            ?? obj = new Object();
            obj.c = bf1Var;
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
        g5f.p(z);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        lf1 lf1Var = (lf1) arrayDeque.pollFirst();
        this.d = lf1Var;
        return lf1Var;
    }

    @Override
    public final void e(Object obj) {
        boolean z;
        xmb xmbVar = (xmb) obj;
        if (xmbVar == this.d) {
            z = true;
        } else {
            z = false;
        }
        g5f.f(z);
        lf1 lf1Var = (lf1) xmbVar;
        if (!lf1Var.isEndOfStream()) {
            long j = lf1Var.e;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 != -9223372036854775807L && j < j2) {
                    lf1Var.clear();
                    this.a.add(lf1Var);
                    this.d = null;
                }
            }
        }
        long j3 = this.f;
        this.f = 1 + j3;
        lf1Var.s = j3;
        this.c.add(lf1Var);
        this.d = null;
    }

    public abstract a55 f();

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
            lf1 lf1Var = (lf1) arrayDeque2.poll();
            String str = nkc.a;
            lf1Var.clear();
            arrayDeque.add(lf1Var);
        }
        lf1 lf1Var2 = this.d;
        if (lf1Var2 != null) {
            lf1Var2.clear();
            arrayDeque.add(lf1Var2);
            this.d = null;
        }
    }

    public abstract void g(lf1 lf1Var);

    @Override
    public ymb c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (!arrayDeque2.isEmpty()) {
                String str = nkc.a;
                if (((lf1) arrayDeque2.peek()).e <= this.e) {
                    lf1 lf1Var = (lf1) arrayDeque2.poll();
                    boolean isEndOfStream = lf1Var.isEndOfStream();
                    ArrayDeque arrayDeque3 = this.a;
                    if (isEndOfStream) {
                        ymb ymbVar = (ymb) arrayDeque.pollFirst();
                        ymbVar.addFlag(4);
                        lf1Var.clear();
                        arrayDeque3.add(lf1Var);
                        return ymbVar;
                    }
                    g(lf1Var);
                    if (i()) {
                        a55 f = f();
                        ymb ymbVar2 = (ymb) arrayDeque.pollFirst();
                        long j = lf1Var.e;
                        ymbVar2.timeUs = j;
                        ymbVar2.a = f;
                        ymbVar2.b = j;
                        lf1Var.clear();
                        arrayDeque3.add(lf1Var);
                        return ymbVar2;
                    }
                    lf1Var.clear();
                    arrayDeque3.add(lf1Var);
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
