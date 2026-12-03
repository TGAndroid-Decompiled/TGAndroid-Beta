package defpackage;
public final class a27 implements l27 {
    public final byte a;
    public final m27 b;
    public final int c;

    public a27(m27 m27Var, int i, byte b) {
        this.a = b;
        this.b = m27Var;
        this.c = i;
    }

    @Override
    public final void a(t07 t07Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        m27 m27Var = this.b;
        switch (b) {
            case 0:
                u17 u17Var = m27Var.j;
                u17Var.t();
                tl8 tl8Var = u17Var.t;
                int i3 = j66.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2 && i2 != 3) {
                            amd.f("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                        } else {
                            i = 2;
                        }
                    } else {
                        i = 1;
                    }
                }
                tl8Var.n0(i);
                return;
            default:
                u17 u17Var2 = m27Var.j;
                u17Var2.t();
                tl8 tl8Var2 = u17Var2.t;
                int i4 = j66.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        nf6.i(cn9.k(i2, "Unrecognized ShuffleMode: "));
                        return;
                    }
                    z = true;
                }
                tl8Var2.v(z);
                return;
        }
    }
}
