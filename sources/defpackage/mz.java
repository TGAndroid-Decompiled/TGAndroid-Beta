package defpackage;
public final class mz implements wk3 {
    public final char a;

    public mz(byte b) {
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
    public final void a(fod fodVar, fod fodVar2, int i) {
        k94 k94Var;
        String.valueOf(this.a);
        if (i == 1) {
            k94Var = new k94((byte) 0);
        } else {
            k94Var = new k94((byte) 3);
        }
        for (ew6 ew6Var = (ew6) fodVar.f; ew6Var != null && ew6Var != fodVar2; ew6Var = (ew6) ew6Var.f) {
            k94Var.b(ew6Var);
        }
        k94Var.g();
        ew6 ew6Var2 = (ew6) fodVar.f;
        k94Var.f = ew6Var2;
        if (ew6Var2 != null) {
            ew6Var2.e = k94Var;
        }
        k94Var.e = fodVar;
        fodVar.f = k94Var;
        ew6 ew6Var3 = (ew6) fodVar.b;
        k94Var.b = ew6Var3;
        if (((ew6) k94Var.f) == null) {
            ew6Var3.d = k94Var;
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
    public final int d(vk3 vk3Var, vk3 vk3Var2) {
        if (vk3Var.d || vk3Var2.c) {
            int i = vk3Var2.h;
            if (i % 3 != 0 && (vk3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        if (vk3Var.g >= 2 && vk3Var2.g >= 2) {
            return 2;
        }
        return 1;
    }

    @Override
    public final char e() {
        return this.a;
    }

    public mz(char c) {
        this.a = c;
    }
}
