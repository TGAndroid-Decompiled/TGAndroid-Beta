package defpackage;
public final class obd extends nbd {
    @Override
    public final boolean b() {
        if ((this.a.getSystemBarsAppearance() & 16) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean c() {
        if ((this.a.getSystemBarsAppearance() & 8) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void f() {
        this.a.setSystemBarsBehavior(2);
    }
}
