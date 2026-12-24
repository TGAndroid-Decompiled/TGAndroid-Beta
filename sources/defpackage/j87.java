package defpackage;

import android.widget.SeekBar;
public final class j87 implements SeekBar.OnSeekBarChangeListener {
    public final z04 a = new z04(this, (byte) 28);
    public final l87 b;

    public j87(l87 l87Var) {
        this.b = l87Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            short s = l87.J0;
            ((t97) seekBar.getTag()).j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        l87 l87Var = this.b;
        if (l87Var.g0 != null) {
            l87Var.e0.removeCallbacks(this.a);
        }
        l87Var.g0 = (t97) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.e0.postDelayed(this.a, 500L);
    }
}
