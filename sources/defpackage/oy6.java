package defpackage;

import android.widget.SeekBar;
public final class oy6 implements SeekBar.OnSeekBarChangeListener {
    public final js6 a = new js6(this, (byte) 2);
    public final qy6 b;

    public oy6(qy6 qy6Var) {
        this.b = qy6Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            short s = qy6.J0;
            ((xz6) seekBar.getTag()).j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        qy6 qy6Var = this.b;
        if (qy6Var.g0 != null) {
            qy6Var.e0.removeCallbacks(this.a);
        }
        qy6Var.g0 = (xz6) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.e0.postDelayed(this.a, 500L);
    }
}
