package defpackage;

import android.widget.SeekBar;
public final class l27 implements SeekBar.OnSeekBarChangeListener {
    public final hw6 a = new hw6(this, (byte) 2);
    public final n27 b;

    public l27(n27 n27Var) {
        this.b = n27Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            short s = n27.J0;
            ((v37) seekBar.getTag()).j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        n27 n27Var = this.b;
        if (n27Var.g0 != null) {
            n27Var.e0.removeCallbacks(this.a);
        }
        n27Var.g0 = (v37) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.e0.postDelayed(this.a, 500L);
    }
}
