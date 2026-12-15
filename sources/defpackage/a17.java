package defpackage;

import android.widget.SeekBar;
public final class a17 implements SeekBar.OnSeekBarChangeListener {
    public final bx3 a = new bx3(this, (byte) 28);
    public final c17 b;

    public a17(c17 c17Var) {
        this.b = c17Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            short s = c17.G0;
            ((j27) seekBar.getTag()).j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        c17 c17Var = this.b;
        if (c17Var.d0 != null) {
            c17Var.b0.removeCallbacks(this.a);
        }
        c17Var.d0 = (j27) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
