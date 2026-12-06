package defpackage;
public final class o5c extends kua {
    public boolean T;

    @Override
    public final void onMeasure(int i, int i2) {
        J();
        if (getKeyboardHeight() == 0 && !this.T) {
            int i3 = qh7.d1().getInt("kbd_height", ul.M(200.0f));
            this.f = i3;
            setPadding(0, 0, 0, i3);
        } else {
            this.T = true;
            setPadding(0, 0, 0, 0);
        }
        super.onMeasure(i, i2);
    }
}
