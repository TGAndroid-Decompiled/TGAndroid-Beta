package defpackage;

import android.widget.SeekBar;
public final class u77 implements SeekBar.OnSeekBarChangeListener {
    public final x04 a = new x04(this, (byte) 28);
    public final w77 b;

    public u77(w77 w77Var) {
        this.b = w77Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            short s = w77.J0;
            ((e97) seekBar.getTag()).j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        w77 w77Var = this.b;
        if (w77Var.g0 != null) {
            w77Var.e0.removeCallbacks(this.a);
        }
        w77Var.g0 = (e97) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.e0.postDelayed(this.a, 500L);
    }
}
