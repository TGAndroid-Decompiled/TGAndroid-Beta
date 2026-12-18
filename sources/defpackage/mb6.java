package defpackage;
public final class mb6 implements x04 {
    public final String a;
    public final int b;
    public final jd8 c;
    public final eg1 d;
    public rkc e;
    public String f;
    public ew4 g;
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

    public mb6(String str, int i) {
        this.a = str;
        this.b = i;
        jd8 jd8Var = new jd8(1024);
        this.c = jd8Var;
        byte[] bArr = jd8Var.a;
        this.d = new eg1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    @Override
    public final void b(defpackage.jd8 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mb6.b(jd8):void");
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
    public final void h(re4 re4Var, mpc mpcVar) {
        mpcVar.a();
        mpcVar.b();
        this.e = re4Var.I1(mpcVar.d, 1);
        mpcVar.b();
        this.f = mpcVar.e;
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }
}
