package defpackage;
public final class u26 implements kw3 {
    public final String a;
    public final int b;
    public final m28 c;
    public final ne1 d;
    public a7c e;
    public String f;
    public kq4 g;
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

    public u26(String str, int i) {
        this.a = str;
        this.b = i;
        m28 m28Var = new m28(1024);
        this.c = m28Var;
        byte[] bArr = m28Var.a;
        this.d = new ne1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    @Override
    public final void b(defpackage.m28 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u26.b(m28):void");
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
    public final void h(n94 n94Var, nbc nbcVar) {
        nbcVar.a();
        nbcVar.b();
        this.e = n94Var.c0(nbcVar.d, 1);
        nbcVar.b();
        this.f = nbcVar.e;
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }
}
