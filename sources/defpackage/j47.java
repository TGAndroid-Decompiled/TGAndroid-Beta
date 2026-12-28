package defpackage;
public final class j47 implements u47 {
    public final byte a;
    public final v47 b;
    public final int c;

    public j47(v47 v47Var, int i, byte b) {
        this.a = b;
        this.b = v47Var;
        this.c = i;
    }

    @Override
    public final void a(c37 c37Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        v47 v47Var = this.b;
        switch (b) {
            case 0:
                d47 d47Var = v47Var.j;
                d47Var.t();
                ap8 ap8Var = d47Var.t;
                int i3 = i96.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2 && i2 != 3) {
                            cdg.g("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                        } else {
                            i = 2;
                        }
                    } else {
                        i = 1;
                    }
                }
                ap8Var.n0(i);
                return;
            default:
                d47 d47Var2 = v47Var.j;
                d47Var2.t();
                ap8 ap8Var2 = d47Var2.t;
                int i4 = i96.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        ji6.l(emb.j(i2, "Unrecognized ShuffleMode: "));
                        return;
                    }
                    z = true;
                }
                ap8Var2.v(z);
                return;
        }
    }
}
