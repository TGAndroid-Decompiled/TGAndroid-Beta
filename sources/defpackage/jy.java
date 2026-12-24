package defpackage;
public final class jy implements hh3 {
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
    public final void a(exb exbVar, exb exbVar2, int i) {
        o54 o54Var;
        String.valueOf(this.a);
        if (i == 1) {
            o54Var = new o54((byte) 0);
        } else {
            o54Var = new o54((byte) 3);
        }
        for (jq6 jq6Var = (jq6) exbVar.f; jq6Var != null && jq6Var != exbVar2; jq6Var = (jq6) jq6Var.f) {
            o54Var.b(jq6Var);
        }
        o54Var.g();
        jq6 jq6Var2 = (jq6) exbVar.f;
        o54Var.f = jq6Var2;
        if (jq6Var2 != null) {
            jq6Var2.e = o54Var;
        }
        o54Var.e = exbVar;
        exbVar.f = o54Var;
        jq6 jq6Var3 = (jq6) exbVar.b;
        o54Var.b = jq6Var3;
        if (((jq6) o54Var.f) == null) {
            jq6Var3.d = o54Var;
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
    public final int d(gh3 gh3Var, gh3 gh3Var2) {
        if (gh3Var.d || gh3Var2.c) {
            int i = gh3Var2.h;
            if (i % 3 != 0 && (gh3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        if (gh3Var.g >= 2 && gh3Var2.g >= 2) {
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
