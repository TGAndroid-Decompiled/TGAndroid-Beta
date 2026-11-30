package defpackage;

import android.widget.SeekBar;
public final class dw6 implements SeekBar.OnSeekBarChangeListener {
    public final i04 a = new i04(this, (byte) 27);
    public final fw6 b;

    public dw6(fw6 fw6Var) {
        this.b = fw6Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            short s = fw6.G0;
            ((nx6) seekBar.getTag()).j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        fw6 fw6Var = this.b;
        if (fw6Var.d0 != null) {
            fw6Var.b0.removeCallbacks(this.a);
        }
        fw6Var.d0 = (nx6) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
