package defpackage;

import java.util.ArrayDeque;
public abstract class fe1 implements gib {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public de1 d;
    public long e;
    public long f;
    public long g;

    public fe1() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new lib());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            ce1 ce1Var = new ce1(this, (byte) 0);
            ?? obj = new Object();
            obj.c = ce1Var;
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
        u0f.p(z);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        de1 de1Var = (de1) arrayDeque.pollFirst();
        this.d = de1Var;
        return de1Var;
    }

    @Override
    public final void e(Object obj) {
        boolean z;
        lib libVar = (lib) obj;
        if (libVar == this.d) {
            z = true;
        } else {
            z = false;
        }
        u0f.f(z);
        de1 de1Var = (de1) libVar;
        if (!de1Var.isEndOfStream()) {
            long j = de1Var.e;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 != -9223372036854775807L && j < j2) {
                    de1Var.clear();
                    this.a.add(de1Var);
                    this.d = null;
                }
            }
        }
        long j3 = this.f;
        this.f = 1 + j3;
        de1Var.s = j3;
        this.c.add(de1Var);
        this.d = null;
    }

    public abstract o15 f();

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
            de1 de1Var = (de1) arrayDeque2.poll();
            String str = egc.a;
            de1Var.clear();
            arrayDeque.add(de1Var);
        }
        de1 de1Var2 = this.d;
        if (de1Var2 != null) {
            de1Var2.clear();
            arrayDeque.add(de1Var2);
            this.d = null;
        }
    }

    public abstract void g(de1 de1Var);

    @Override
    public mib c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (!arrayDeque2.isEmpty()) {
                String str = egc.a;
                if (((de1) arrayDeque2.peek()).e <= this.e) {
                    de1 de1Var = (de1) arrayDeque2.poll();
                    boolean isEndOfStream = de1Var.isEndOfStream();
                    ArrayDeque arrayDeque3 = this.a;
                    if (isEndOfStream) {
                        mib mibVar = (mib) arrayDeque.pollFirst();
                        mibVar.addFlag(4);
                        de1Var.clear();
                        arrayDeque3.add(de1Var);
                        return mibVar;
                    }
                    g(de1Var);
                    if (i()) {
                        o15 f = f();
                        mib mibVar2 = (mib) arrayDeque.pollFirst();
                        long j = de1Var.e;
                        mibVar2.timeUs = j;
                        mibVar2.a = f;
                        mibVar2.b = j;
                        de1Var.clear();
                        arrayDeque3.add(de1Var);
                        return mibVar2;
                    }
                    de1Var.clear();
                    arrayDeque3.add(de1Var);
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
