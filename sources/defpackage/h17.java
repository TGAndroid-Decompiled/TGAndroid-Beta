package defpackage;
public final class h17 implements s17 {
    public final byte a;
    public final t17 b;
    public final int c;

    public h17(t17 t17Var, int i, byte b) {
        this.a = b;
        this.b = t17Var;
        this.c = i;
    }

    @Override
    public final void a(a07 a07Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        t17 t17Var = this.b;
        switch (b) {
            case 0:
                b17 b17Var = t17Var.j;
                b17Var.t();
                el8 el8Var = b17Var.t;
                int i3 = p56.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2 && i2 != 3) {
                            bld.f("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                        } else {
                            i = 2;
                        }
                    } else {
                        i = 1;
                    }
                }
                el8Var.n0(i);
                return;
            default:
                b17 b17Var2 = t17Var.j;
                b17Var2.t();
                el8 el8Var2 = b17Var2.t;
                int i4 = p56.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        te6.i(nm9.j(i2, "Unrecognized ShuffleMode: "));
                        return;
                    }
                    z = true;
                }
                el8Var2.v(z);
                return;
        }
    }
}
