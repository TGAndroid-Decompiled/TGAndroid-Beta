package defpackage;
public final class g47 implements q47 {
    public final byte a;
    public final r47 b;
    public final int c;

    public g47(r47 r47Var, int i, byte b) {
        this.a = b;
        this.b = r47Var;
        this.c = i;
    }

    @Override
    public final void a(x27 x27Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        r47 r47Var = this.b;
        switch (b) {
            case 0:
                a47 a47Var = r47Var.j;
                a47Var.t();
                fp8 fp8Var = a47Var.t;
                int i3 = a96.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2 && i2 != 3) {
                            zpd.f("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                        } else {
                            i = 2;
                        }
                    } else {
                        i = 1;
                    }
                }
                fp8Var.n0(i);
                return;
            default:
                a47 a47Var2 = r47Var.j;
                a47Var2.t();
                fp8 fp8Var2 = a47Var2.t;
                int i4 = a96.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        ei6.j(ms9.j(i2, "Unrecognized ShuffleMode: "));
                        return;
                    }
                    z = true;
                }
                fp8Var2.v(z);
                return;
        }
    }
}
