package defpackage;
public final class ob7 implements zb7 {
    public final byte a;
    public final ac7 b;
    public final int c;

    public ob7(ac7 ac7Var, int i, byte b) {
        this.a = b;
        this.b = ac7Var;
        this.c = i;
    }

    @Override
    public final void a(ha7 ha7Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        ac7 ac7Var = this.b;
        switch (b) {
            case 0:
                ib7 ib7Var = ac7Var.j;
                ib7Var.t();
                px8 px8Var = ib7Var.t;
                int i3 = sf6.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2 && i2 != 3) {
                            j3e.g("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                        } else {
                            i = 2;
                        }
                    } else {
                        i = 1;
                    }
                }
                px8Var.n0(i);
                return;
            default:
                ib7 ib7Var2 = ac7Var.j;
                ib7Var2.t();
                px8 px8Var2 = ib7Var2.t;
                int i4 = sf6.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        wo6.j(dg9.m(i2, "Unrecognized ShuffleMode: "));
                        return;
                    }
                    z = true;
                }
                px8Var2.v(z);
                return;
        }
    }
}
