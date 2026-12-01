package defpackage;

import android.widget.SeekBar;
public final class cy6 implements SeekBar.OnSeekBarChangeListener {
    public final lv3 a = new lv3(this, (byte) 29);
    public final ey6 b;

    public cy6(ey6 ey6Var) {
        this.b = ey6Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            short s = ey6.G0;
            ((mz6) seekBar.getTag()).j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        ey6 ey6Var = this.b;
        if (ey6Var.d0 != null) {
            ey6Var.b0.removeCallbacks(this.a);
        }
        ey6Var.d0 = (mz6) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
