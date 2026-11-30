package defpackage;
public final class lx implements ye3 {
    public final char a;

    public lx(byte b) {
        this('*');
        switch (b) {
            case 1:
                this('_');
                return;
            default:
                return;
        }
    }

    @Override
    public final void a(fnb fnbVar, fnb fnbVar2, int i) {
        y24 y24Var;
        String.valueOf(this.a);
        if (i == 1) {
            y24Var = new y24((byte) 0);
        } else {
            y24Var = new y24((byte) 3);
        }
        for (dk6 dk6Var = (dk6) fnbVar.f; dk6Var != null && dk6Var != fnbVar2; dk6Var = (dk6) dk6Var.f) {
            y24Var.b(dk6Var);
        }
        y24Var.g();
        dk6 dk6Var2 = (dk6) fnbVar.f;
        y24Var.f = dk6Var2;
        if (dk6Var2 != null) {
            dk6Var2.e = y24Var;
        }
        y24Var.e = fnbVar;
        fnbVar.f = y24Var;
        dk6 dk6Var3 = (dk6) fnbVar.b;
        y24Var.b = dk6Var3;
        if (((dk6) y24Var.f) == null) {
            dk6Var3.d = y24Var;
        }
    }

    @Override
    public final char b() {
        return this.a;
    }

    @Override
    public final int c() {
        return 1;
    }

    @Override
    public final int d(xe3 xe3Var, xe3 xe3Var2) {
        if (xe3Var.d || xe3Var2.c) {
            int i = xe3Var2.h;
            if (i % 3 != 0 && (xe3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        if (xe3Var.g >= 2 && xe3Var2.g >= 2) {
            return 2;
        }
        return 1;
    }

    @Override
    public final char e() {
        return this.a;
    }

    public lx(char c) {
        this.a = c;
    }
}
