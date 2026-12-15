package defpackage;

import android.widget.SeekBar;
public final class e17 implements SeekBar.OnSeekBarChangeListener {
    public final ex3 a = new ex3(this, (byte) 28);
    public final g17 b;

    public e17(g17 g17Var) {
        this.b = g17Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            short s = g17.G0;
            ((n27) seekBar.getTag()).j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        g17 g17Var = this.b;
        if (g17Var.d0 != null) {
            g17Var.b0.removeCallbacks(this.a);
        }
        g17Var.d0 = (n27) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
