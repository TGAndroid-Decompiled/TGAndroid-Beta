package defpackage;
public final class jy implements kh3 {
    public final char a;

    public jy(byte b) {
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
    public final void a(wub wubVar, wub wubVar2, int i) {
        q54 q54Var;
        String.valueOf(this.a);
        if (i == 1) {
            q54Var = new q54((byte) 0);
        } else {
            q54Var = new q54((byte) 3);
        }
        for (sp6 sp6Var = (sp6) wubVar.f; sp6Var != null && sp6Var != wubVar2; sp6Var = (sp6) sp6Var.f) {
            q54Var.b(sp6Var);
        }
        q54Var.g();
        sp6 sp6Var2 = (sp6) wubVar.f;
        q54Var.f = sp6Var2;
        if (sp6Var2 != null) {
            sp6Var2.e = q54Var;
        }
        q54Var.e = wubVar;
        wubVar.f = q54Var;
        sp6 sp6Var3 = (sp6) wubVar.b;
        q54Var.b = sp6Var3;
        if (((sp6) q54Var.f) == null) {
            sp6Var3.d = q54Var;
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
    public final int d(jh3 jh3Var, jh3 jh3Var2) {
        if (jh3Var.d || jh3Var2.c) {
            int i = jh3Var2.h;
            if (i % 3 != 0 && (jh3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        if (jh3Var.g >= 2 && jh3Var2.g >= 2) {
            return 2;
        }
        return 1;
    }

    @Override
    public final char e() {
        return this.a;
    }

    public jy(char c) {
        this.a = c;
    }
}
