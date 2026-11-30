package defpackage;

import android.widget.SeekBar;
public final class fx6 implements SeekBar.OnSeekBarChangeListener {
    public final l04 a = new l04(this, (byte) 27);
    public final hx6 b;

    public fx6(hx6 hx6Var) {
        this.b = hx6Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            short s = hx6.G0;
            ((oy6) seekBar.getTag()).j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        hx6 hx6Var = this.b;
        if (hx6Var.d0 != null) {
            hx6Var.b0.removeCallbacks(this.a);
        }
        hx6Var.d0 = (oy6) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
