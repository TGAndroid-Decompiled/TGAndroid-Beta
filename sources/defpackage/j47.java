package defpackage;
public final class j47 implements t47 {
    public final byte a;
    public final u47 b;
    public final int c;

    public j47(u47 u47Var, int i, byte b) {
        this.a = b;
        this.b = u47Var;
        this.c = i;
    }

    @Override
    public final void a(a37 a37Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        u47 u47Var = this.b;
        switch (b) {
            case 0:
                d47 d47Var = u47Var.j;
                d47Var.t();
                ip8 ip8Var = d47Var.t;
                int i3 = c96.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2 && i2 != 3) {
                            jqd.f("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                        } else {
                            i = 2;
                        }
                    } else {
                        i = 1;
                    }
                }
                ip8Var.n0(i);
                return;
            default:
                d47 d47Var2 = u47Var.j;
                d47Var2.t();
                ip8 ip8Var2 = d47Var2.t;
                int i4 = c96.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        gi6.j(ps9.j(i2, "Unrecognized ShuffleMode: "));
                        return;
                    }
                    z = true;
                }
                ip8Var2.v(z);
                return;
        }
    }
}
