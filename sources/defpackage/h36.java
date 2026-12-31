package defpackage;
public final class h36 implements hx3 {
    public final String a;
    public final int b;
    public final h48 c;
    public final af1 d;
    public m8f e;
    public String f;
    public qq4 g;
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

    public h36(String str, int i) {
        this.a = str;
        this.b = i;
        h48 h48Var = new h48(1024);
        this.c = h48Var;
        byte[] bArr = h48Var.a;
        this.d = new af1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    @Override
    public final void c(defpackage.h48 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h36.c(h48):void");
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
    public final void h(y94 y94Var, mdf mdfVar) {
        mdfVar.a();
        mdfVar.b();
        this.e = y94Var.D1(mdfVar.d, 1);
        mdfVar.b();
        this.f = mdfVar.e;
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }
}
