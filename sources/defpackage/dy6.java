package defpackage;

import android.widget.SeekBar;
public final class dy6 implements SeekBar.OnSeekBarChangeListener {
    public final mv3 a = new mv3(this, (byte) 29);
    public final fy6 b;

    public dy6(fy6 fy6Var) {
        this.b = fy6Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            short s = fy6.G0;
            ((nz6) seekBar.getTag()).j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        fy6 fy6Var = this.b;
        if (fy6Var.d0 != null) {
            fy6Var.b0.removeCallbacks(this.a);
        }
        fy6Var.d0 = (nz6) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
