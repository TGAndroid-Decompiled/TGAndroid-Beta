package defpackage;

import android.widget.SeekBar;
public final class hz6 implements SeekBar.OnSeekBarChangeListener {
    public final hw3 a = new hw3(this, (byte) 29);
    public final jz6 b;

    public hz6(jz6 jz6Var) {
        this.b = jz6Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            short s = jz6.G0;
            ((r07) seekBar.getTag()).j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        jz6 jz6Var = this.b;
        if (jz6Var.d0 != null) {
            jz6Var.b0.removeCallbacks(this.a);
        }
        jz6Var.d0 = (r07) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
