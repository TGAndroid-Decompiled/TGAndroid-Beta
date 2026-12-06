package defpackage;

import android.widget.SeekBar;
public final class nz6 implements SeekBar.OnSeekBarChangeListener {
    public final lw3 a = new lw3(this, (byte) 29);
    public final pz6 b;

    public nz6(pz6 pz6Var) {
        this.b = pz6Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            short s = pz6.G0;
            ((x07) seekBar.getTag()).j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        pz6 pz6Var = this.b;
        if (pz6Var.d0 != null) {
            pz6Var.b0.removeCallbacks(this.a);
        }
        pz6Var.d0 = (x07) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
