package defpackage;
public final class gb7 implements rb7 {
    public final byte a;
    public final sb7 b;
    public final int c;

    public gb7(sb7 sb7Var, int i, byte b) {
        this.a = b;
        this.b = sb7Var;
        this.c = i;
    }

    @Override
    public final void a(z97 z97Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        sb7 sb7Var = this.b;
        switch (b) {
            case 0:
                ab7 ab7Var = sb7Var.j;
                ab7Var.t();
                kx8 kx8Var = ab7Var.t;
                int i3 = kf6.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2 && i2 != 3) {
                            rmf.g("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                        } else {
                            i = 2;
                        }
                    } else {
                        i = 1;
                    }
                }
                kx8Var.n0(i);
                return;
            default:
                ab7 ab7Var2 = sb7Var.j;
                ab7Var2.t();
                kx8 kx8Var2 = ab7Var2.t;
                int i4 = kf6.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        po6.j(ayb.i(i2, "Unrecognized ShuffleMode: "));
                        return;
                    }
                    z = true;
                }
                kx8Var2.v(z);
                return;
        }
    }
}
