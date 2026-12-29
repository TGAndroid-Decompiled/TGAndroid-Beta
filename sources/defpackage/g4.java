package defpackage;
public final class g4 implements zy3 {
    public final byte a;
    public final pf1 b;
    public final r88 c;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public e0f h;
    public byte i;
    public int j;
    public boolean k;
    public long l;
    public et4 m;
    public int n;
    public long o;

    public g4(String str, int i, String str2, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                pf1 pf1Var = new pf1(16, new byte[16]);
                this.b = pf1Var;
                this.c = new r88(pf1Var.b);
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                return;
            default:
                pf1 pf1Var2 = new pf1(128, new byte[128]);
                this.b = pf1Var2;
                this.c = new r88(pf1Var2.b);
                this.i = (byte) 0;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                return;
        }
    }

    @Override
    public final void e(defpackage.r88 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g4.e(r88):void");
    }

    @Override
    public final void g() {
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
    public final void h() {
        byte b = this.a;
    }

    @Override
    public final void i() {
        byte b = this.a;
    }

    @Override
    public final void j(int i, long j) {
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
    public final void k(zb4 zb4Var, g5f g5fVar) {
        switch (this.a) {
            case 0:
                g5fVar.a();
                g5fVar.b();
                this.g = g5fVar.e;
                g5fVar.b();
                this.h = zb4Var.Z0(g5fVar.d, 1);
                return;
            default:
                g5fVar.a();
                g5fVar.b();
                this.g = g5fVar.e;
                g5fVar.b();
                this.h = zb4Var.Z0(g5fVar.d, 1);
                return;
        }
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void d() {
    }

    public g4(String str) {
        this(null, 0, str, (byte) 0);
        this.a = (byte) 0;
    }
}
