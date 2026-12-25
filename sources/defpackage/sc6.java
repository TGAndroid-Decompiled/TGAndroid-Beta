package defpackage;
public final class sc6 implements d24 {
    public final String a;
    public final int b;
    public final yd8 c;
    public final bh1 d;
    public llc e;
    public String f;
    public gx4 g;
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

    public sc6(String str, int i) {
        this.a = str;
        this.b = i;
        yd8 yd8Var = new yd8(1024);
        this.c = yd8Var;
        byte[] bArr = yd8Var.a;
        this.d = new bh1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    @Override
    public final void a(defpackage.yd8 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sc6.a(yd8):void");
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
    public final void g(tf4 tf4Var, iqc iqcVar) {
        iqcVar.a();
        iqcVar.b();
        this.e = tf4Var.m1(iqcVar.d, 1);
        iqcVar.b();
        this.f = iqcVar.e;
    }

    @Override
    public final void d() {
    }

    @Override
    public final void e() {
    }
}
