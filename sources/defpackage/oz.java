package defpackage;
public final class oz implements el3 {
    public final char a;

    public oz(byte b) {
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
    public final void a(a5c a5cVar, a5c a5cVar2, int i) {
        q94 q94Var;
        String.valueOf(this.a);
        if (i == 1) {
            q94Var = new q94((byte) 0);
        } else {
            q94Var = new q94((byte) 3);
        }
        for (lw6 lw6Var = (lw6) a5cVar.f; lw6Var != null && lw6Var != a5cVar2; lw6Var = (lw6) lw6Var.f) {
            q94Var.b(lw6Var);
        }
        q94Var.g();
        lw6 lw6Var2 = (lw6) a5cVar.f;
        q94Var.f = lw6Var2;
        if (lw6Var2 != null) {
            lw6Var2.e = q94Var;
        }
        q94Var.e = a5cVar;
        a5cVar.f = q94Var;
        lw6 lw6Var3 = (lw6) a5cVar.b;
        q94Var.b = lw6Var3;
        if (((lw6) q94Var.f) == null) {
            lw6Var3.d = q94Var;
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
    public final int d(dl3 dl3Var, dl3 dl3Var2) {
        if (dl3Var.d || dl3Var2.c) {
            int i = dl3Var2.h;
            if (i % 3 != 0 && (dl3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        if (dl3Var.g >= 2 && dl3Var2.g >= 2) {
            return 2;
        }
        return 1;
    }

    @Override
    public final char e() {
        return this.a;
    }

    public oz(char c) {
        this.a = c;
    }
}
