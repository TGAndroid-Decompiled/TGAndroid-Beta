package defpackage;
public final class nq5 implements e24 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final yha a;
    public final ye8 b;
    public final boolean[] c = new boolean[4];
    public final lq5 d;
    public final cy7 e;
    public mq5 f;
    public long g;
    public String h;
    public vmc i;
    public boolean j;
    public long k;

    public nq5(yha yhaVar) {
        this.a = yhaVar;
        ?? obj = new Object();
        obj.e = new byte[128];
        this.d = obj;
        this.k = -9223372036854775807L;
        this.e = new cy7(178);
        this.b = new ye8();
    }

    @Override
    public final void a(defpackage.ye8 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nq5.a(ye8):void");
    }

    @Override
    public final void c() {
        v3e.a(this.c);
        lq5 lq5Var = this.d;
        lq5Var.c = false;
        lq5Var.a = 0;
        lq5Var.d = (byte) 0;
        mq5 mq5Var = this.f;
        if (mq5Var != null) {
            mq5Var.b = false;
            mq5Var.c = false;
            mq5Var.d = false;
            mq5Var.e = -1;
        }
        cy7 cy7Var = this.e;
        if (cy7Var != null) {
            cy7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override
    public final void e() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        mq5 mq5Var = this.f;
        mq5Var.b = false;
        mq5Var.c = false;
        mq5Var.d = false;
        mq5Var.e = -1;
    }

    @Override
    public final void f(int i, long j) {
        this.k = j;
    }

    @Override
    public final void g(vf4 vf4Var, rrc rrcVar) {
        rrcVar.a();
        rrcVar.b();
        this.h = rrcVar.e;
        rrcVar.b();
        vmc n1 = vf4Var.n1(rrcVar.d, 2);
        this.i = n1;
        this.f = new mq5(n1);
        this.a.b(vf4Var, rrcVar);
    }

    @Override
    public final void d() {
    }
}
