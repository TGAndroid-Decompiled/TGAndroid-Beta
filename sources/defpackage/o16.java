package defpackage;
public final class o16 implements fw3 {
    public final String a;
    public final int b;
    public final n08 c;
    public final ze1 d;
    public y4c e;
    public String f;
    public np4 g;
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

    public o16(String str, int i) {
        this.a = str;
        this.b = i;
        n08 n08Var = new n08(1024);
        this.c = n08Var;
        byte[] bArr = n08Var.a;
        this.d = new ze1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    @Override
    public final void b(defpackage.n08 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o16.b(n08):void");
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
    public final void h(j94 j94Var, m9c m9cVar) {
        m9cVar.a();
        m9cVar.b();
        this.e = j94Var.e0(m9cVar.d, 1);
        m9cVar.b();
        this.f = m9cVar.e;
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }
}
