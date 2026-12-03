package defpackage;
public final class p36 implements ex3 {
    public final String a;
    public final int b;
    public final d38 c;
    public final af1 d;
    public v7c e;
    public String f;
    public er4 g;
    public byte h;
    public int i;
    public int j;
    public short k;
    public long l;
    public boolean m;
    public int n;
    public int o;
    public int p;
    public boolean q;
    public long r;
    public int s;
    public long t;
    public int u;
    public String v;

    public p36(String str, int i) {
        this.a = str;
        this.b = i;
        d38 d38Var = new d38(1024);
        this.c = d38Var;
        byte[] bArr = d38Var.a;
        this.d = new af1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    @Override
    public final void b(defpackage.d38 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p36.b(d38):void");
    }

    @Override
    public final void d() {
        this.h = (byte) 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    @Override
    public final void g(int i, long j) {
        this.l = j;
    }

    @Override
    public final void h(ha4 ha4Var, jcc jccVar) {
        jccVar.a();
        jccVar.b();
        this.e = ha4Var.e0(jccVar.d, 1);
        jccVar.b();
        this.f = jccVar.e;
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }
}
