package defpackage;

import java.util.ArrayDeque;
public abstract class jf1 implements amb {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public hf1 d;
    public long e;
    public long f;
    public long g;

    public jf1() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new fmb());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            gf1 gf1Var = new gf1(this, (byte) 0);
            ?? obj = new Object();
            obj.c = gf1Var;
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
        u4f.p(z);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        hf1 hf1Var = (hf1) arrayDeque.pollFirst();
        this.d = hf1Var;
        return hf1Var;
    }

    @Override
    public final void e(Object obj) {
        boolean z;
        fmb fmbVar = (fmb) obj;
        if (fmbVar == this.d) {
            z = true;
        } else {
            z = false;
        }
        u4f.f(z);
        hf1 hf1Var = (hf1) fmbVar;
        if (!hf1Var.isEndOfStream()) {
            long j = hf1Var.e;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 != -9223372036854775807L && j < j2) {
                    hf1Var.clear();
                    this.a.add(hf1Var);
                    this.d = null;
                }
            }
        }
        long j3 = this.f;
        this.f = 1 + j3;
        hf1Var.s = j3;
        this.c.add(hf1Var);
        this.d = null;
    }

    public abstract kf1 f();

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
            hf1 hf1Var = (hf1) arrayDeque2.poll();
            String str = dkc.a;
            hf1Var.clear();
            arrayDeque.add(hf1Var);
        }
        hf1 hf1Var2 = this.d;
        if (hf1Var2 != null) {
            hf1Var2.clear();
            arrayDeque.add(hf1Var2);
            this.d = null;
        }
    }

    public abstract void g(hf1 hf1Var);

    @Override
    public gmb c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (!arrayDeque2.isEmpty()) {
                String str = dkc.a;
                if (((hf1) arrayDeque2.peek()).e <= this.e) {
                    hf1 hf1Var = (hf1) arrayDeque2.poll();
                    boolean isEndOfStream = hf1Var.isEndOfStream();
                    ArrayDeque arrayDeque3 = this.a;
                    if (isEndOfStream) {
                        gmb gmbVar = (gmb) arrayDeque.pollFirst();
                        gmbVar.addFlag(4);
                        hf1Var.clear();
                        arrayDeque3.add(hf1Var);
                        return gmbVar;
                    }
                    g(hf1Var);
                    if (i()) {
                        kf1 f = f();
                        gmb gmbVar2 = (gmb) arrayDeque.pollFirst();
                        long j = hf1Var.e;
                        gmbVar2.timeUs = j;
                        gmbVar2.a = f;
                        gmbVar2.b = j;
                        hf1Var.clear();
                        arrayDeque3.add(hf1Var);
                        return gmbVar2;
                    }
                    hf1Var.clear();
                    arrayDeque3.add(hf1Var);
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
