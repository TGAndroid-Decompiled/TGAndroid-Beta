package defpackage;

import android.widget.SeekBar;
public final class g07 implements SeekBar.OnSeekBarChangeListener {
    public final ow3 a = new ow3(this, (byte) 28);
    public final i07 b;

    public g07(i07 i07Var) {
        this.b = i07Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            short s = i07.G0;
            ((p17) seekBar.getTag()).j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        i07 i07Var = this.b;
        if (i07Var.d0 != null) {
            i07Var.b0.removeCallbacks(this.a);
        }
        i07Var.d0 = (p17) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
