package defpackage;
public final class o57 implements y57 {
    public final byte a;
    public final z57 b;
    public final int c;

    public o57(z57 z57Var, int i, byte b) {
        this.a = b;
        this.b = z57Var;
        this.c = i;
    }

    @Override
    public final void a(g47 g47Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        z57 z57Var = this.b;
        switch (b) {
            case 0:
                i57 i57Var = z57Var.j;
                i57Var.t();
                br8 br8Var = i57Var.t;
                int i3 = r96.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2 && i2 != 3) {
                            rtd.f("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                        } else {
                            i = 2;
                        }
                    } else {
                        i = 1;
                    }
                }
                br8Var.n0(i);
                return;
            default:
                i57 i57Var2 = z57Var.j;
                i57Var2.t();
                br8 br8Var2 = i57Var2.t;
                int i4 = r96.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        vi6.i(nu9.k(i2, "Unrecognized ShuffleMode: "));
                        return;
                    }
                    z = true;
                }
                br8Var2.v(z);
                return;
        }
    }
}
