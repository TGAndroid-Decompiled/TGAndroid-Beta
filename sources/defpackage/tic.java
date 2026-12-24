package defpackage;
public final class tic extends i6b {
    public boolean a0;

    @Override
    public final void onMeasure(int i, int i2) {
        J();
        if (getKeyboardHeight() == 0 && !this.a0) {
            int i3 = pq7.e1().getInt("kbd_height", cn.M(200.0f));
            this.f = i3;
            setPadding(0, 0, 0, i3);
        } else {
            this.a0 = true;
            setPadding(0, 0, 0, 0);
        }
        super.onMeasure(i, i2);
    }
}
