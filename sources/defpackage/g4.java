package defpackage;
public final class g4 implements jx3 {
    public final byte a;
    public final ef1 b;
    public final r48 c;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public p9c h;
    public byte i;
    public int j;
    public boolean k;
    public long l;
    public or4 m;
    public int n;
    public long o;

    public g4(String str, int i, String str2, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                ef1 ef1Var = new ef1(16, new byte[16]);
                this.b = ef1Var;
                this.c = new r48(ef1Var.b);
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                return;
            default:
                ef1 ef1Var2 = new ef1(128, new byte[128]);
                this.b = ef1Var2;
                this.c = new r48(ef1Var2.b);
                this.i = (byte) 0;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                return;
        }
    }

    @Override
    public final void b(defpackage.r48 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g4.b(r48):void");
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
    public final void h(ka4 ka4Var, eec eecVar) {
        switch (this.a) {
            case 0:
                eecVar.a();
                eecVar.b();
                this.g = eecVar.e;
                eecVar.b();
                this.h = ka4Var.a0(eecVar.d, 1);
                return;
            default:
                eecVar.a();
                eecVar.b();
                this.g = eecVar.e;
                eecVar.b();
                this.h = ka4Var.a0(eecVar.d, 1);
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
