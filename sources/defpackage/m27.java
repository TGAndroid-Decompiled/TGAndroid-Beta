package defpackage;
public final class m27 implements x27 {
    public final byte a;
    public final y27 b;
    public final int c;

    public m27(y27 y27Var, int i, byte b) {
        this.a = b;
        this.b = y27Var;
        this.c = i;
    }

    @Override
    public final void a(f17 f17Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        y27 y27Var = this.b;
        switch (b) {
            case 0:
                g27 g27Var = y27Var.j;
                g27Var.t();
                bn8 bn8Var = g27Var.t;
                int i3 = u66.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2 && i2 != 3) {
                            qnd.f("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                        } else {
                            i = 2;
                        }
                    } else {
                        i = 1;
                    }
                }
                bn8Var.n0(i);
                return;
            default:
                g27 g27Var2 = y27Var.j;
                g27Var2.t();
                bn8 bn8Var2 = g27Var2.t;
                int i4 = u66.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        zf6.i(io9.j(i2, "Unrecognized ShuffleMode: "));
                        return;
                    }
                    z = true;
                }
                bn8Var2.v(z);
                return;
        }
    }
}
