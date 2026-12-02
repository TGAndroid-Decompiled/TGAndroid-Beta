package defpackage;
public final class t3c extends psa {
    public boolean q0;

    @Override
    public final void onMeasure(int i, int i2) {
        R();
        if (getKeyboardHeight() == 0 && !this.q0) {
            int i3 = zg7.d1().getInt("kbd_height", ol.M(200.0f));
            this.f = i3;
            setPadding(0, 0, 0, i3);
        } else {
            this.q0 = true;
            setPadding(0, 0, 0, 0);
        }
        super.onMeasure(i, i2);
    }
}
