package defpackage;
public final class c6c extends bva {
    public boolean T;

    @Override
    public final void onMeasure(int i, int i2) {
        J();
        if (getKeyboardHeight() == 0 && !this.T) {
            int i3 = li7.d1().getInt("kbd_height", am.M(200.0f));
            this.f = i3;
            setPadding(0, 0, 0, i3);
        } else {
            this.T = true;
            setPadding(0, 0, 0, 0);
        }
        super.onMeasure(i, i2);
    }
}
