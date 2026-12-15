package defpackage;
public final class g8c extends pwa {
    public boolean U;

    @Override
    public final void onMeasure(int i, int i2) {
        J();
        if (getKeyboardHeight() == 0 && !this.U) {
            int i3 = oj7.d1().getInt("kbd_height", bm.M(200.0f));
            this.f = i3;
            setPadding(0, 0, 0, i3);
        } else {
            this.U = true;
            setPadding(0, 0, 0, 0);
        }
        super.onMeasure(i, i2);
    }
}
