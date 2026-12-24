package defpackage;

import android.widget.SeekBar;
public final class j27 implements SeekBar.OnSeekBarChangeListener {
    public final gx3 a = new gx3(this, (byte) 28);
    public final l27 b;

    public j27(l27 l27Var) {
        this.b = l27Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            short s = l27.G0;
            ((s37) seekBar.getTag()).j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        l27 l27Var = this.b;
        if (l27Var.d0 != null) {
            l27Var.b0.removeCallbacks(this.a);
        }
        l27Var.d0 = (s37) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
