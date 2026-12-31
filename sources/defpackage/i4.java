package defpackage;
public final class i4 implements hx3 {
    public final byte a;
    public final af1 b;
    public final h48 c;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public m8f h;
    public byte i;
    public int j;
    public boolean k;
    public long l;
    public qq4 m;
    public int n;
    public long o;

    public i4(String str, int i, String str2, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                af1 af1Var = new af1(16, new byte[16]);
                this.b = af1Var;
                this.c = new h48(af1Var.b);
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                return;
            default:
                af1 af1Var2 = new af1(128, new byte[128]);
                this.b = af1Var2;
                this.c = new h48(af1Var2.b);
                this.i = (byte) 0;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                return;
        }
    }

    @Override
    public final void c(defpackage.h48 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i4.c(h48):void");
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
    public final void h(y94 y94Var, mdf mdfVar) {
        switch (this.a) {
            case 0:
                mdfVar.a();
                mdfVar.b();
                this.g = mdfVar.e;
                mdfVar.b();
                this.h = y94Var.D1(mdfVar.d, 1);
                return;
            default:
                mdfVar.a();
                mdfVar.b();
                this.g = mdfVar.e;
                mdfVar.b();
                this.h = y94Var.D1(mdfVar.d, 1);
                return;
        }
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void i() {
    }

    private final void j() {
    }

    public i4(String str) {
        this(null, 0, str, (byte) 0);
        this.a = (byte) 0;
    }
}
