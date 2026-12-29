package defpackage;

import java.util.ArrayDeque;
public abstract class tf1 implements wob {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public rf1 d;
    public long e;
    public long f;
    public long g;

    public tf1() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new bpb());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            md1 md1Var = new md1(this, (byte) 3);
            ?? obj = new Object();
            obj.c = md1Var;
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
        wyh.q(z);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        rf1 rf1Var = (rf1) arrayDeque.pollFirst();
        this.d = rf1Var;
        return rf1Var;
    }

    @Override
    public final void e(Object obj) {
        boolean z;
        bpb bpbVar = (bpb) obj;
        if (bpbVar == this.d) {
            z = true;
        } else {
            z = false;
        }
        wyh.f(z);
        rf1 rf1Var = (rf1) bpbVar;
        if (!rf1Var.isEndOfStream()) {
            long j = rf1Var.e;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 != -9223372036854775807L && j < j2) {
                    rf1Var.clear();
                    this.a.add(rf1Var);
                    this.d = null;
                }
            }
        }
        long j3 = this.f;
        this.f = 1 + j3;
        rf1Var.s = j3;
        this.c.add(rf1Var);
        this.d = null;
    }

    public abstract oag f();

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
            rf1 rf1Var = (rf1) arrayDeque2.poll();
            String str = lbf.a;
            rf1Var.clear();
            arrayDeque.add(rf1Var);
        }
        rf1 rf1Var2 = this.d;
        if (rf1Var2 != null) {
            rf1Var2.clear();
            arrayDeque.add(rf1Var2);
            this.d = null;
        }
    }

    public abstract void g(rf1 rf1Var);

    @Override
    public cpb c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (!arrayDeque2.isEmpty()) {
                String str = lbf.a;
                if (((rf1) arrayDeque2.peek()).e <= this.e) {
                    rf1 rf1Var = (rf1) arrayDeque2.poll();
                    boolean isEndOfStream = rf1Var.isEndOfStream();
                    ArrayDeque arrayDeque3 = this.a;
                    if (isEndOfStream) {
                        cpb cpbVar = (cpb) arrayDeque.pollFirst();
                        cpbVar.addFlag(4);
                        rf1Var.clear();
                        arrayDeque3.add(rf1Var);
                        return cpbVar;
                    }
                    g(rf1Var);
                    if (i()) {
                        oag f = f();
                        cpb cpbVar2 = (cpb) arrayDeque.pollFirst();
                        long j = rf1Var.e;
                        cpbVar2.timeUs = j;
                        cpbVar2.a = f;
                        cpbVar2.b = j;
                        rf1Var.clear();
                        arrayDeque3.add(rf1Var);
                        return cpbVar2;
                    }
                    rf1Var.clear();
                    arrayDeque3.add(rf1Var);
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
