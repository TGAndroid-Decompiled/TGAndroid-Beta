package defpackage;

import android.widget.SeekBar;
public final class g17 implements SeekBar.OnSeekBarChangeListener {
    public final ex3 a = new ex3(this, (byte) 28);
    public final i17 b;

    public g17(i17 i17Var) {
        this.b = i17Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            short s = i17.G0;
            ((p27) seekBar.getTag()).j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        i17 i17Var = this.b;
        if (i17Var.d0 != null) {
            i17Var.b0.removeCallbacks(this.a);
        }
        i17Var.d0 = (p27) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
