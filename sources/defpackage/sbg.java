package defpackage;
public final class sbg extends rbg {
    @Override
    public final boolean b() {
        if ((this.a.getDecorView().getSystemUiVisibility() & 16) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void d() {
        i(16);
    }
}
