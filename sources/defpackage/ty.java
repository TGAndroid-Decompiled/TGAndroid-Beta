package defpackage;
public final class ty implements jg3 {
    public final char a;

    public ty(byte b) {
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
    public final void a(pre preVar, pre preVar2, int i) {
        x34 x34Var;
        String.valueOf(this.a);
        if (i == 1) {
            x34Var = new x34((byte) 0);
        } else {
            x34Var = new x34((byte) 3);
        }
        for (an6 an6Var = (an6) preVar.f; an6Var != null && an6Var != preVar2; an6Var = (an6) an6Var.f) {
            x34Var.b(an6Var);
        }
        x34Var.g();
        an6 an6Var2 = (an6) preVar.f;
        x34Var.f = an6Var2;
        if (an6Var2 != null) {
            an6Var2.e = x34Var;
        }
        x34Var.e = preVar;
        preVar.f = x34Var;
        an6 an6Var3 = (an6) preVar.b;
        x34Var.b = an6Var3;
        if (((an6) x34Var.f) == null) {
            an6Var3.d = x34Var;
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
    public final int d(ig3 ig3Var, ig3 ig3Var2) {
        if (ig3Var.d || ig3Var2.c) {
            int i = ig3Var2.h;
            if (i % 3 != 0 && (ig3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        if (ig3Var.g >= 2 && ig3Var2.g >= 2) {
            return 2;
        }
        return 1;
    }

    @Override
    public final char e() {
        return this.a;
    }

    public ty(char c) {
        this.a = c;
    }
}
