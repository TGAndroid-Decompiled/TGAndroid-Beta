package defpackage;
public final class c27 implements n27 {
    public final byte a;
    public final o27 b;
    public final int c;

    public c27(o27 o27Var, int i, byte b) {
        this.a = b;
        this.b = o27Var;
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
        o27 o27Var = this.b;
        switch (b) {
            case 0:
                w17 w17Var = o27Var.j;
                w17Var.t();
                ul8 ul8Var = w17Var.t;
                int i3 = l66.a;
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
                ul8Var.n0(i);
                return;
            default:
                w17 w17Var2 = o27Var.j;
                w17Var2.t();
                ul8 ul8Var2 = w17Var2.t;
                int i4 = l66.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        pf6.i(ep9.j(i2, "Unrecognized ShuffleMode: "));
                        return;
                    }
                    z = true;
                }
                ul8Var2.v(z);
                return;
        }
    }
}
