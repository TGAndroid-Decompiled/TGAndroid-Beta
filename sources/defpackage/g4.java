package defpackage;
public final class g4 implements d24 {
    public final byte a;
    public final bh1 b;
    public final yd8 c;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public llc h;
    public byte i;
    public int j;
    public boolean k;
    public long l;
    public gx4 m;
    public int n;
    public long o;

    public g4(String str, int i, String str2, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                bh1 bh1Var = new bh1(16, new byte[16]);
                this.b = bh1Var;
                this.c = new yd8(bh1Var.b);
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                return;
            default:
                bh1 bh1Var2 = new bh1(128, new byte[128]);
                this.b = bh1Var2;
                this.c = new yd8(bh1Var2.b);
                this.i = (byte) 0;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                return;
        }
    }

    @Override
    public final void a(defpackage.yd8 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g4.a(yd8):void");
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
    public final void g(tf4 tf4Var, iqc iqcVar) {
        switch (this.a) {
            case 0:
                iqcVar.a();
                iqcVar.b();
                this.g = iqcVar.e;
                iqcVar.b();
                this.h = tf4Var.m1(iqcVar.d, 1);
                return;
            default:
                iqcVar.a();
                iqcVar.b();
                this.g = iqcVar.e;
                iqcVar.b();
                this.h = tf4Var.m1(iqcVar.d, 1);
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
