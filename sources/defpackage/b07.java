package defpackage;
public final class b07 implements m07 {
    public final byte a;
    public final n07 b;
    public final int c;

    public b07(n07 n07Var, int i, byte b) {
        this.a = b;
        this.b = n07Var;
        this.c = i;
    }

    @Override
    public final void a(uy6 uy6Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        n07 n07Var = this.b;
        switch (b) {
            case 0:
                vz6 vz6Var = n07Var.j;
                vz6Var.t();
                zi8 zi8Var = vz6Var.t;
                int i3 = k46.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2 && i2 != 3) {
                            rid.f("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                        } else {
                            i = 2;
                        }
                    } else {
                        i = 1;
                    }
                }
                zi8Var.n0(i);
                return;
            default:
                vz6 vz6Var2 = n07Var.j;
                vz6Var2.t();
                zi8 zi8Var2 = vz6Var2.t;
                int i4 = k46.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        no5.i(mk9.k(i2, "Unrecognized ShuffleMode: "));
                        return;
                    }
                    z = true;
                }
                zi8Var2.v(z);
                return;
        }
    }
}
