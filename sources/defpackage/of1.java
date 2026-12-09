package defpackage;

import java.util.ArrayDeque;
public abstract class of1 implements wmb {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public mf1 d;
    public long e;
    public long f;
    public long g;

    public of1() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new bnb());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            cf1 cf1Var = new cf1(this, (byte) 1);
            ?? obj = new Object();
            obj.c = cf1Var;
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
        p5f.p(z);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        mf1 mf1Var = (mf1) arrayDeque.pollFirst();
        this.d = mf1Var;
        return mf1Var;
    }

    @Override
    public final void e(Object obj) {
        boolean z;
        bnb bnbVar = (bnb) obj;
        if (bnbVar == this.d) {
            z = true;
        } else {
            z = false;
        }
        p5f.f(z);
        mf1 mf1Var = (mf1) bnbVar;
        if (!mf1Var.isEndOfStream()) {
            long j = mf1Var.e;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 != -9223372036854775807L && j < j2) {
                    mf1Var.clear();
                    this.a.add(mf1Var);
                    this.d = null;
                }
            }
        }
        long j3 = this.f;
        this.f = 1 + j3;
        mf1Var.s = j3;
        this.c.add(mf1Var);
        this.d = null;
    }

    public abstract xu9 f();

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
            mf1 mf1Var = (mf1) arrayDeque2.poll();
            String str = wkc.a;
            mf1Var.clear();
            arrayDeque.add(mf1Var);
        }
        mf1 mf1Var2 = this.d;
        if (mf1Var2 != null) {
            mf1Var2.clear();
            arrayDeque.add(mf1Var2);
            this.d = null;
        }
    }

    public abstract void g(mf1 mf1Var);

    @Override
    public cnb c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (!arrayDeque2.isEmpty()) {
                String str = wkc.a;
                if (((mf1) arrayDeque2.peek()).e <= this.e) {
                    mf1 mf1Var = (mf1) arrayDeque2.poll();
                    boolean isEndOfStream = mf1Var.isEndOfStream();
                    ArrayDeque arrayDeque3 = this.a;
                    if (isEndOfStream) {
                        cnb cnbVar = (cnb) arrayDeque.pollFirst();
                        cnbVar.addFlag(4);
                        mf1Var.clear();
                        arrayDeque3.add(mf1Var);
                        return cnbVar;
                    }
                    g(mf1Var);
                    if (i()) {
                        xu9 f = f();
                        cnb cnbVar2 = (cnb) arrayDeque.pollFirst();
                        long j = mf1Var.e;
                        cnbVar2.timeUs = j;
                        cnbVar2.a = f;
                        cnbVar2.b = j;
                        mf1Var.clear();
                        arrayDeque3.add(mf1Var);
                        return cnbVar2;
                    }
                    mf1Var.clear();
                    arrayDeque3.add(mf1Var);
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
