package defpackage;

import java.util.ArrayDeque;
public abstract class ig1 implements pwb {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public gg1 d;
    public long e;
    public long f;
    public long g;

    public ig1() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new uwb());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            wf1 wf1Var = new wf1(this, (byte) 1);
            ?? obj = new Object();
            obj.c = wf1Var;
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
        nif.q(z);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        gg1 gg1Var = (gg1) arrayDeque.pollFirst();
        this.d = gg1Var;
        return gg1Var;
    }

    @Override
    public final void e(Object obj) {
        boolean z;
        uwb uwbVar = (uwb) obj;
        if (uwbVar == this.d) {
            z = true;
        } else {
            z = false;
        }
        nif.f(z);
        gg1 gg1Var = (gg1) uwbVar;
        if (!gg1Var.isEndOfStream()) {
            long j = gg1Var.e;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 != -9223372036854775807L && j < j2) {
                    gg1Var.clear();
                    this.a.add(gg1Var);
                    this.d = null;
                }
            }
        }
        long j3 = this.f;
        this.f = 1 + j3;
        gg1Var.s = j3;
        this.c.add(gg1Var);
        this.d = null;
    }

    public abstract jg1 f();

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
            gg1 gg1Var = (gg1) arrayDeque2.poll();
            String str = ovc.a;
            gg1Var.clear();
            arrayDeque.add(gg1Var);
        }
        gg1 gg1Var2 = this.d;
        if (gg1Var2 != null) {
            gg1Var2.clear();
            arrayDeque.add(gg1Var2);
            this.d = null;
        }
    }

    public abstract void g(gg1 gg1Var);

    @Override
    public vwb c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (!arrayDeque2.isEmpty()) {
                String str = ovc.a;
                if (((gg1) arrayDeque2.peek()).e <= this.e) {
                    gg1 gg1Var = (gg1) arrayDeque2.poll();
                    boolean isEndOfStream = gg1Var.isEndOfStream();
                    ArrayDeque arrayDeque3 = this.a;
                    if (isEndOfStream) {
                        vwb vwbVar = (vwb) arrayDeque.pollFirst();
                        vwbVar.addFlag(4);
                        gg1Var.clear();
                        arrayDeque3.add(gg1Var);
                        return vwbVar;
                    }
                    g(gg1Var);
                    if (i()) {
                        jg1 f = f();
                        vwb vwbVar2 = (vwb) arrayDeque.pollFirst();
                        long j = gg1Var.e;
                        vwbVar2.timeUs = j;
                        vwbVar2.a = f;
                        vwbVar2.b = j;
                        gg1Var.clear();
                        arrayDeque3.add(gg1Var);
                        return vwbVar2;
                    }
                    gg1Var.clear();
                    arrayDeque3.add(gg1Var);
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
