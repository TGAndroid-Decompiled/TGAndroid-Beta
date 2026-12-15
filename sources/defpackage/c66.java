package defpackage;
public final class c66 implements zx3 {
    public final String a;
    public final int b;
    public final p68 c;
    public final nf1 d;
    public wbc e;
    public String f;
    public fs4 g;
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

    public c66(String str, int i) {
        this.a = str;
        this.b = i;
        p68 p68Var = new p68(1024);
        this.c = p68Var;
        byte[] bArr = p68Var.a;
        this.d = new nf1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    @Override
    public final void b(defpackage.p68 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c66.b(p68):void");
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
    public final void h(bb4 bb4Var, mgc mgcVar) {
        mgcVar.a();
        mgcVar.b();
        this.e = bb4Var.m0(mgcVar.d, 1);
        mgcVar.b();
        this.f = mgcVar.e;
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }
}
