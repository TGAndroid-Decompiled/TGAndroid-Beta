package defpackage;
public final class g4 implements lx3 {
    public final byte a;
    public final jf1 b;
    public final o58 c;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public dac h;
    public byte i;
    public int j;
    public boolean k;
    public long l;
    public sr4 m;
    public int n;
    public long o;

    public g4(String str, int i, String str2, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                jf1 jf1Var = new jf1(16, new byte[16]);
                this.b = jf1Var;
                this.c = new o58(jf1Var.b);
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                return;
            default:
                jf1 jf1Var2 = new jf1(128, new byte[128]);
                this.b = jf1Var2;
                this.c = new o58(jf1Var2.b);
                this.i = (byte) 0;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                return;
        }
    }

    @Override
    public final void b(defpackage.o58 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g4.b(o58):void");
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
    public final void h(na4 na4Var, tec tecVar) {
        switch (this.a) {
            case 0:
                tecVar.a();
                tecVar.b();
                this.g = tecVar.e;
                tecVar.b();
                this.h = na4Var.o0(tecVar.d, 1);
                return;
            default:
                tecVar.a();
                tecVar.b();
                this.g = tecVar.e;
                tecVar.b();
                this.h = na4Var.o0(tecVar.d, 1);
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
