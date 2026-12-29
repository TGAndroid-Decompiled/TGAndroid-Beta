package defpackage;
public final class r57 implements c67 {
    public final byte a;
    public final d67 b;
    public final int c;

    public r57(d67 d67Var, int i, byte b) {
        this.a = b;
        this.b = d67Var;
        this.c = i;
    }

    @Override
    public final void a(j47 j47Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        d67 d67Var = this.b;
        switch (b) {
            case 0:
                l57 l57Var = d67Var.j;
                l57Var.t();
                sq8 sq8Var = l57Var.t;
                int i3 = m96.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2 && i2 != 3) {
                            tgg.g("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                        } else {
                            i = 2;
                        }
                    } else {
                        i = 1;
                    }
                }
                sq8Var.n0(i);
                return;
            default:
                l57 l57Var2 = d67Var.j;
                l57Var2.t();
                sq8 sq8Var2 = l57Var2.t;
                int i4 = m96.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        ej6.j(mob.j(i2, "Unrecognized ShuffleMode: "));
                        return;
                    }
                    z = true;
                }
                sq8Var2.v(z);
                return;
        }
    }
}
