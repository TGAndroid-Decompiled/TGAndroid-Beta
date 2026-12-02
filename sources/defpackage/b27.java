package defpackage;
public final class b27 implements m27 {
    public final byte a;
    public final n27 b;
    public final int c;

    public b27(n27 n27Var, int i, byte b) {
        this.a = b;
        this.b = n27Var;
        this.c = i;
    }

    @Override
    public final void a(u07 u07Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        n27 n27Var = this.b;
        switch (b) {
            case 0:
                v17 v17Var = n27Var.j;
                v17Var.t();
                ul8 ul8Var = v17Var.t;
                int i3 = k66.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2 && i2 != 3) {
                            bmd.f("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                        } else {
                            i = 2;
                        }
                    } else {
                        i = 1;
                    }
                }
                ul8Var.n0(i);
                return;
            default:
                v17 v17Var2 = n27Var.j;
                v17Var2.t();
                ul8 ul8Var2 = v17Var2.t;
                int i4 = k66.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        of6.i(dn9.k(i2, "Unrecognized ShuffleMode: "));
                        return;
                    }
                    z = true;
                }
                ul8Var2.v(z);
                return;
        }
    }
}
