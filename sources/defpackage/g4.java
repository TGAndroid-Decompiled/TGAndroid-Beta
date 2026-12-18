package defpackage;
public final class g4 implements x04 {
    public final byte a;
    public final eg1 b;
    public final jd8 c;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public rkc h;
    public byte i;
    public int j;
    public boolean k;
    public long l;
    public ew4 m;
    public int n;
    public long o;

    public g4(String str, int i, String str2, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                eg1 eg1Var = new eg1(16, new byte[16]);
                this.b = eg1Var;
                this.c = new jd8(eg1Var.b);
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                return;
            default:
                eg1 eg1Var2 = new eg1(128, new byte[128]);
                this.b = eg1Var2;
                this.c = new jd8(eg1Var2.b);
                this.i = (byte) 0;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                return;
        }
    }

    @Override
    public final void b(defpackage.jd8 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g4.b(jd8):void");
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
    public final void h(re4 re4Var, mpc mpcVar) {
        switch (this.a) {
            case 0:
                mpcVar.a();
                mpcVar.b();
                this.g = mpcVar.e;
                mpcVar.b();
                this.h = re4Var.I1(mpcVar.d, 1);
                return;
            default:
                mpcVar.a();
                mpcVar.b();
                this.g = mpcVar.e;
                mpcVar.b();
                this.h = re4Var.I1(mpcVar.d, 1);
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
