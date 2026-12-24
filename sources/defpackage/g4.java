package defpackage;
public final class g4 implements e24 {
    public final byte a;
    public final dh1 b;
    public final ye8 c;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public vmc h;
    public byte i;
    public int j;
    public boolean k;
    public long l;
    public ix4 m;
    public int n;
    public long o;

    public g4(String str, int i, String str2, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                dh1 dh1Var = new dh1(16, new byte[16]);
                this.b = dh1Var;
                this.c = new ye8(dh1Var.b);
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                return;
            default:
                dh1 dh1Var2 = new dh1(128, new byte[128]);
                this.b = dh1Var2;
                this.c = new ye8(dh1Var2.b);
                this.i = (byte) 0;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                return;
        }
    }

    @Override
    public final void a(defpackage.ye8 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g4.a(ye8):void");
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
    public final void g(vf4 vf4Var, rrc rrcVar) {
        switch (this.a) {
            case 0:
                rrcVar.a();
                rrcVar.b();
                this.g = rrcVar.e;
                rrcVar.b();
                this.h = vf4Var.n1(rrcVar.d, 1);
                return;
            default:
                rrcVar.a();
                rrcVar.b();
                this.g = rrcVar.e;
                rrcVar.b();
                this.h = vf4Var.n1(rrcVar.d, 1);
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
