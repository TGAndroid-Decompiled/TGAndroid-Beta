package defpackage;
public final class g4 implements zx3 {
    public final byte a;
    public final nf1 b;
    public final p68 c;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public wbc h;
    public byte i;
    public int j;
    public boolean k;
    public long l;
    public fs4 m;
    public int n;
    public long o;

    public g4(String str, int i, String str2, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                nf1 nf1Var = new nf1(16, new byte[16]);
                this.b = nf1Var;
                this.c = new p68(nf1Var.b);
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                return;
            default:
                nf1 nf1Var2 = new nf1(128, new byte[128]);
                this.b = nf1Var2;
                this.c = new p68(nf1Var2.b);
                this.i = (byte) 0;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                return;
        }
    }

    @Override
    public final void b(defpackage.p68 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g4.b(p68):void");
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
    public final void h(bb4 bb4Var, mgc mgcVar) {
        switch (this.a) {
            case 0:
                mgcVar.a();
                mgcVar.b();
                this.g = mgcVar.e;
                mgcVar.b();
                this.h = bb4Var.m0(mgcVar.d, 1);
                return;
            default:
                mgcVar.a();
                mgcVar.b();
                this.g = mgcVar.e;
                mgcVar.b();
                this.h = bb4Var.m0(mgcVar.d, 1);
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
