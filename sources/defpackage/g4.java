package defpackage;
public final class g4 implements z14 {
    public final byte a;
    public final xg1 b;
    public final te8 c;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public z5e h;
    public byte i;
    public int j;
    public boolean k;
    public long l;
    public cx4 m;
    public int n;
    public long o;

    public g4(String str, int i, String str2, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                xg1 xg1Var = new xg1(16, new byte[16]);
                this.b = xg1Var;
                this.c = new te8(xg1Var.b);
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                return;
            default:
                xg1 xg1Var2 = new xg1(128, new byte[128]);
                this.b = xg1Var2;
                this.c = new te8(xg1Var2.b);
                this.i = (byte) 0;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                return;
        }
    }

    @Override
    public final void a(defpackage.te8 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g4.a(te8):void");
    }

    @Override
    public final void c() {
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
    public final void d() {
        byte b = this.a;
    }

    @Override
    public final void e() {
        byte b = this.a;
    }

    @Override
    public final void f(int i, long j) {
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
    public final void g(of4 of4Var, vae vaeVar) {
        switch (this.a) {
            case 0:
                vaeVar.a();
                vaeVar.b();
                this.g = vaeVar.e;
                vaeVar.b();
                this.h = of4Var.E0(vaeVar.d, 1);
                return;
            default:
                vaeVar.a();
                vaeVar.b();
                this.g = vaeVar.e;
                vaeVar.b();
                this.h = of4Var.E0(vaeVar.d, 1);
                return;
        }
    }

    private final void b() {
    }

    private final void h() {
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
