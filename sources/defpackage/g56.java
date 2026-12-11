package defpackage;
public final class g56 implements lx3 {
    public final String a;
    public final int b;
    public final o58 c;
    public final jf1 d;
    public dac e;
    public String f;
    public sr4 g;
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

    public g56(String str, int i) {
        this.a = str;
        this.b = i;
        o58 o58Var = new o58(1024);
        this.c = o58Var;
        byte[] bArr = o58Var.a;
        this.d = new jf1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    @Override
    public final void b(defpackage.o58 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g56.b(o58):void");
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
    public final void h(na4 na4Var, tec tecVar) {
        tecVar.a();
        tecVar.b();
        this.e = na4Var.o0(tecVar.d, 1);
        tecVar.b();
        this.f = tecVar.e;
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }
}
