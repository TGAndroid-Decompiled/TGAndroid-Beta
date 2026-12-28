package defpackage;
public final class g4 implements yy3 {
    public final byte a;
    public final of1 b;
    public final z68 c;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public axe h;
    public byte i;
    public int j;
    public boolean k;
    public long l;
    public dt4 m;
    public int n;
    public long o;

    public g4(String str, int i, String str2, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                of1 of1Var = new of1(16, new byte[16]);
                this.b = of1Var;
                this.c = new z68(of1Var.b);
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                return;
            default:
                of1 of1Var2 = new of1(128, new byte[128]);
                this.b = of1Var2;
                this.c = new z68(of1Var2.b);
                this.i = (byte) 0;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                return;
        }
    }

    @Override
    public final void e(defpackage.z68 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g4.e(z68):void");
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
    public final void k(yb4 yb4Var, o1f o1fVar) {
        switch (this.a) {
            case 0:
                o1fVar.a();
                o1fVar.b();
                this.g = o1fVar.e;
                o1fVar.b();
                this.h = yb4Var.X0(o1fVar.d, 1);
                return;
            default:
                o1fVar.a();
                o1fVar.b();
                this.g = o1fVar.e;
                o1fVar.b();
                this.h = yb4Var.X0(o1fVar.d, 1);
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
