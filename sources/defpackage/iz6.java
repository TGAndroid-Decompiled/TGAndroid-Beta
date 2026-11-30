package defpackage;
public final class iz6 implements tz6 {
    public final byte a;
    public final uz6 b;
    public final int c;

    public iz6(uz6 uz6Var, int i, byte b) {
        this.a = b;
        this.b = uz6Var;
        this.c = i;
    }

    @Override
    public final void a(by6 by6Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        uz6 uz6Var = this.b;
        switch (b) {
            case 0:
                cz6 cz6Var = uz6Var.j;
                cz6Var.t();
                qi8 qi8Var = cz6Var.t;
                int i3 = p36.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2 && i2 != 3) {
                            bid.f("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                        } else {
                            i = 2;
                        }
                    } else {
                        i = 1;
                    }
                }
                qi8Var.n0(i);
                return;
            default:
                cz6 cz6Var2 = uz6Var.j;
                cz6Var2.t();
                qi8 qi8Var2 = cz6Var2.t;
                int i4 = p36.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        kr5.i(ck9.k(i2, "Unrecognized ShuffleMode: "));
                        return;
                    }
                    z = true;
                }
                qi8Var2.v(z);
                return;
        }
    }
}
