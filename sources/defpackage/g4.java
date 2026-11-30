package defpackage;
public final class g4 implements mv3 {
    public final byte a;
    public final ae1 b;
    public final i18 c;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public v5c h;
    public byte i;
    public int j;
    public boolean k;
    public long l;
    public np4 m;
    public int n;
    public long o;

    public g4(String str, int i, String str2, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                ae1 ae1Var = new ae1(16, new byte[16]);
                this.b = ae1Var;
                this.c = new i18(ae1Var.b);
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                return;
            default:
                ae1 ae1Var2 = new ae1(128, new byte[128]);
                this.b = ae1Var2;
                this.c = new i18(ae1Var2.b);
                this.i = (byte) 0;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                return;
        }
    }

    @Override
    public final void b(defpackage.i18 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g4.b(i18):void");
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
    public final void h(r84 r84Var, iac iacVar) {
        switch (this.a) {
            case 0:
                iacVar.a();
                iacVar.b();
                this.g = iacVar.e;
                iacVar.b();
                this.h = r84Var.e0(iacVar.d, 1);
                return;
            default:
                iacVar.a();
                iacVar.b();
                this.g = iacVar.e;
                iacVar.b();
                this.h = r84Var.e0(iacVar.d, 1);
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
