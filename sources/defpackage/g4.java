package defpackage;
public final class g4 implements fw3 {
    public final byte a;
    public final ze1 b;
    public final n08 c;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public y4c h;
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
                ze1 ze1Var = new ze1(16, new byte[16]);
                this.b = ze1Var;
                this.c = new n08(ze1Var.b);
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                return;
            default:
                ze1 ze1Var2 = new ze1(128, new byte[128]);
                this.b = ze1Var2;
                this.c = new n08(ze1Var2.b);
                this.i = (byte) 0;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                return;
        }
    }

    @Override
    public final void b(defpackage.n08 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g4.b(n08):void");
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
    public final void h(j94 j94Var, m9c m9cVar) {
        switch (this.a) {
            case 0:
                m9cVar.a();
                m9cVar.b();
                this.g = m9cVar.e;
                m9cVar.b();
                this.h = j94Var.e0(m9cVar.d, 1);
                return;
            default:
                m9cVar.a();
                m9cVar.b();
                this.g = m9cVar.e;
                m9cVar.b();
                this.h = j94Var.e0(m9cVar.d, 1);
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
