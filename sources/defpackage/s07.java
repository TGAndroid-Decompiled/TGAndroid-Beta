package defpackage;

import android.widget.SeekBar;
public final class s07 implements SeekBar.OnSeekBarChangeListener {
    public final qw3 a = new qw3(this, (byte) 29);
    public final u07 b;

    public s07(u07 u07Var) {
        this.b = u07Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            short s = u07.G0;
            ((b27) seekBar.getTag()).j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        u07 u07Var = this.b;
        if (u07Var.d0 != null) {
            u07Var.b0.removeCallbacks(this.a);
        }
        u07Var.d0 = (b27) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
