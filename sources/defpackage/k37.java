package defpackage;
public final class k37 implements v37 {
    public final byte a;
    public final w37 b;
    public final int c;

    public k37(w37 w37Var, int i, byte b) {
        this.a = b;
        this.b = w37Var;
        this.c = i;
    }

    @Override
    public final void a(d27 d27Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        w37 w37Var = this.b;
        switch (b) {
            case 0:
                e37 e37Var = w37Var.j;
                e37Var.t();
                fo8 fo8Var = e37Var.t;
                int i3 = e86.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2 && i2 != 3) {
                            hod.f("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                        } else {
                            i = 2;
                        }
                    } else {
                        i = 1;
                    }
                }
                fo8Var.n0(i);
                return;
            default:
                e37 e37Var2 = w37Var.j;
                e37Var2.t();
                fo8 fo8Var2 = e37Var2.t;
                int i4 = e86.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        ih6.i(gp9.k(i2, "Unrecognized ShuffleMode: "));
                        return;
                    }
                    z = true;
                }
                fo8Var2.v(z);
                return;
        }
    }
}
