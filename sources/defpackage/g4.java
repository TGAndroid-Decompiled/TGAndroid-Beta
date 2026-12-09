package defpackage;
public final class g4 implements nx3 {
    public final byte a;
    public final kf1 b;
    public final z58 c;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public jac h;
    public byte i;
    public int j;
    public boolean k;
    public long l;
    public ur4 m;
    public int n;
    public long o;

    public g4(String str, int i, String str2, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                kf1 kf1Var = new kf1(16, new byte[16]);
                this.b = kf1Var;
                this.c = new z58(kf1Var.b);
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                return;
            default:
                kf1 kf1Var2 = new kf1(128, new byte[128]);
                this.b = kf1Var2;
                this.c = new z58(kf1Var2.b);
                this.i = (byte) 0;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                return;
        }
    }

    @Override
    public final void b(defpackage.z58 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g4.b(z58):void");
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
    public final void h(oa4 oa4Var, yec yecVar) {
        switch (this.a) {
            case 0:
                yecVar.a();
                yecVar.b();
                this.g = yecVar.e;
                yecVar.b();
                this.h = oa4Var.m0(yecVar.d, 1);
                return;
            default:
                yecVar.a();
                yecVar.b();
                this.g = yecVar.e;
                yecVar.b();
                this.h = oa4Var.m0(yecVar.d, 1);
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
