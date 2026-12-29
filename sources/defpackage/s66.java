package defpackage;
public final class s66 implements zy3 {
    public final String a;
    public final int b;
    public final r88 c;
    public final pf1 d;
    public e0f e;
    public String f;
    public et4 g;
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

    public s66(String str, int i) {
        this.a = str;
        this.b = i;
        r88 r88Var = new r88(1024);
        this.c = r88Var;
        byte[] bArr = r88Var.a;
        this.d = new pf1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    @Override
    public final void e(defpackage.r88 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s66.e(r88):void");
    }

    @Override
    public final void g() {
        this.h = (byte) 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    @Override
    public final void j(int i, long j) {
        this.l = j;
    }

    @Override
    public final void k(zb4 zb4Var, g5f g5fVar) {
        g5fVar.a();
        g5fVar.b();
        this.e = zb4Var.Z0(g5fVar.d, 1);
        g5fVar.b();
        this.f = g5fVar.e;
    }

    @Override
    public final void h() {
    }

    @Override
    public final void i() {
    }
}
