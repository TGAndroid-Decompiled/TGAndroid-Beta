package defpackage;
public final class g4 implements jw3 {
    public final byte a;
    public final ne1 b;
    public final n28 c;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public c7c h;
    public byte i;
    public int j;
    public boolean k;
    public long l;
    public jq4 m;
    public int n;
    public long o;

    public g4(String str, int i, String str2, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                ne1 ne1Var = new ne1(16, new byte[16]);
                this.b = ne1Var;
                this.c = new n28(ne1Var.b);
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                return;
            default:
                ne1 ne1Var2 = new ne1(128, new byte[128]);
                this.b = ne1Var2;
                this.c = new n28(ne1Var2.b);
                this.i = (byte) 0;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                return;
        }
    }

    @Override
    public final void b(defpackage.n28 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g4.b(n28):void");
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 0:
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                return;
            default:
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                return;
        }
    }

    @Override
    public final void e() {
        byte b = this.a;
    }

    @Override
    public final void f() {
        byte b = this.a;
    }

    @Override
    public final void g(int i, long j) {
        switch (this.a) {
            case 0:
                this.o = j;
                return;
            default:
                this.o = j;
                return;
        }
    }

    @Override
    public final void h(m94 m94Var, qbc qbcVar) {
        switch (this.a) {
            case 0:
                qbcVar.a();
                qbcVar.b();
                this.g = qbcVar.e;
                qbcVar.b();
                this.h = m94Var.c0(qbcVar.d, 1);
                return;
            default:
                qbcVar.a();
                qbcVar.b();
                this.g = qbcVar.e;
                qbcVar.b();
                this.h = m94Var.c0(qbcVar.d, 1);
                return;
        }
    }

    private final void a() {
    }

    private final void c() {
    }

    private final void i() {
    }

    private final void j() {
    }

    public g4(String str) {
        this(null, 0, str, (byte) 0);
        this.a = (byte) 0;
    }
}
