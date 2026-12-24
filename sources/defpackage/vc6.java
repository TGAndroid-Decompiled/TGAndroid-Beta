package defpackage;
public final class vc6 implements e24 {
    public final String a;
    public final int b;
    public final ye8 c;
    public final dh1 d;
    public vmc e;
    public String f;
    public ix4 g;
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

    public vc6(String str, int i) {
        this.a = str;
        this.b = i;
        ye8 ye8Var = new ye8(1024);
        this.c = ye8Var;
        byte[] bArr = ye8Var.a;
        this.d = new dh1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    @Override
    public final void a(defpackage.ye8 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vc6.a(ye8):void");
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
    public final void g(vf4 vf4Var, rrc rrcVar) {
        rrcVar.a();
        rrcVar.b();
        this.e = vf4Var.n1(rrcVar.d, 1);
        rrcVar.b();
        this.f = rrcVar.e;
    }

    @Override
    public final void d() {
    }

    @Override
    public final void e() {
    }
}
