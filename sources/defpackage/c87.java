package defpackage;

import android.widget.SeekBar;
public final class c87 implements SeekBar.OnSeekBarChangeListener {
    public final u04 a = new u04(this, (byte) 28);
    public final e87 b;

    public c87(e87 e87Var) {
        this.b = e87Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            short s = e87.J0;
            ((l97) seekBar.getTag()).j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        e87 e87Var = this.b;
        if (e87Var.g0 != null) {
            e87Var.e0.removeCallbacks(this.a);
        }
        e87Var.g0 = (l97) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.e0.postDelayed(this.a, 500L);
    }
}
