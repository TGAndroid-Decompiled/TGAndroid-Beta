package defpackage;

import j$.util.Objects;
import java.util.ArrayDeque;
import java.util.LinkedHashMap;
public final class pfe extends vs2 {
    public gxe d;
    public up7 e;
    public jw4 f;
    public final f55 h;

    public pfe(f55 f55Var, qaf qafVar) {
        super(qafVar);
        this.h = f55Var;
    }

    @Override
    public final void C() {
        this.d.getClass();
        gxe gxeVar = this.d;
        Objects.requireNonNull(gxeVar);
        ((qaf) this.a).f(new rg3(gxeVar, (byte) 2), true);
    }

    @Override
    public final void I(m55 m55Var) {
        ((qaf) this.a).f(new vf1(this, m55Var, (byte) 5), true);
    }

    @Override
    public final synchronized void e() {
        gxe gxeVar = this.d;
        gxeVar.getClass();
        gxeVar.E0();
        super.e();
    }

    @Override
    public final int g() {
        int size;
        gxe gxeVar = this.d;
        gxeVar.getClass();
        synchronized (gxeVar) {
            size = ((ArrayDeque) gxeVar.f).size();
        }
        return size;
    }

    @Override
    public final void j(final int i, final long j) {
        final jw4 jw4Var = this.f;
        jw4Var.getClass();
        this.e.getClass();
        ((qaf) this.a).f(new paf() {
            @Override
            public final void run() {
                pfe pfeVar = pfe.this;
                int i2 = i;
                jw4 jw4Var2 = jw4Var;
                long j2 = j;
                dt4 dt4Var = jw4Var2.a;
                m55 m55Var = new m55(i2, -1, dt4Var.A, dt4Var.B);
                gxe gxeVar = pfeVar.d;
                gxeVar.getClass();
                gxeVar.t(m55Var, j2);
                int i3 = jw4Var2.a.A;
                LinkedHashMap linkedHashMap = mb3.a;
                synchronized (mb3.class) {
                }
            }
        }, true);
    }

    @Override
    public final void n(jw4 jw4Var, boolean z) {
        this.f = jw4Var;
    }

    @Override
    public final void p(up7 up7Var) {
        this.e = up7Var;
    }

    @Override
    public final void q(mf3 mf3Var) {
        this.d = new gxe(this.h, mf3Var, (qaf) this.a);
    }
}
