package defpackage;
public final class nc6 implements z14 {
    public final String a;
    public final int b;
    public final te8 c;
    public final xg1 d;
    public z5e e;
    public String f;
    public cx4 g;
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

    public nc6(String str, int i) {
        this.a = str;
        this.b = i;
        te8 te8Var = new te8(1024);
        this.c = te8Var;
        byte[] bArr = te8Var.a;
        this.d = new xg1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    @Override
    public final void a(defpackage.te8 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nc6.a(te8):void");
    }

    @Override
    public final void c() {
        this.h = (byte) 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    @Override
    public final void f(int i, long j) {
        this.l = j;
    }

    @Override
    public final void g(of4 of4Var, vae vaeVar) {
        vaeVar.a();
        vaeVar.b();
        this.e = of4Var.E0(vaeVar.d, 1);
        vaeVar.b();
        this.f = vaeVar.e;
    }

    @Override
    public final void d() {
    }

    @Override
    public final void e() {
    }
}
