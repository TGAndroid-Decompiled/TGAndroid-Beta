package defpackage;
public final class ca7 implements ma7 {
    public final byte a;
    public final na7 b;
    public final int c;

    public ca7(na7 na7Var, int i, byte b) {
        this.a = b;
        this.b = na7Var;
        this.c = i;
    }

    @Override
    public final void a(v87 v87Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        na7 na7Var = this.b;
        switch (b) {
            case 0:
                w97 w97Var = na7Var.j;
                w97Var.t();
                cw8 cw8Var = w97Var.t;
                int i3 = je6.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2 && i2 != 3) {
                            v0e.g("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                        } else {
                            i = 2;
                        }
                    } else {
                        i = 1;
                    }
                }
                cw8Var.n0(i);
                return;
            default:
                w97 w97Var2 = na7Var.j;
                w97Var2.t();
                cw8 cw8Var2 = w97Var2.t;
                int i4 = je6.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        nn6.k(le9.l(i2, "Unrecognized ShuffleMode: "));
                        return;
                    }
                    z = true;
                }
                cw8Var2.v(z);
                return;
        }
    }
}
