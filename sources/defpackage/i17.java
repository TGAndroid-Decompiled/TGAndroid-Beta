package defpackage;
public final class i17 implements t17 {
    public final byte a;
    public final u17 b;
    public final int c;

    public i17(u17 u17Var, int i, byte b) {
        this.a = b;
        this.b = u17Var;
        this.c = i;
    }

    @Override
    public final void a(b07 b07Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        u17 u17Var = this.b;
        switch (b) {
            case 0:
                c17 c17Var = u17Var.j;
                c17Var.t();
                cl8 cl8Var = c17Var.t;
                int i3 = q56.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2 && i2 != 3) {
                            ald.f("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                        } else {
                            i = 2;
                        }
                    } else {
                        i = 1;
                    }
                }
                cl8Var.n0(i);
                return;
            default:
                c17 c17Var2 = u17Var.j;
                c17Var2.t();
                cl8 cl8Var2 = c17Var2.t;
                int i4 = q56.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        ue6.j(mm9.j(i2, "Unrecognized ShuffleMode: "));
                        return;
                    }
                    z = true;
                }
                cl8Var2.v(z);
                return;
        }
    }
}
