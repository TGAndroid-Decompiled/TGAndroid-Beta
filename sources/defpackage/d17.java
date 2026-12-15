package defpackage;

import android.widget.SeekBar;
public final class d17 implements SeekBar.OnSeekBarChangeListener {
    public final dx3 a = new dx3(this, (byte) 28);
    public final f17 b;

    public d17(f17 f17Var) {
        this.b = f17Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            short s = f17.G0;
            ((m27) seekBar.getTag()).j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        f17 f17Var = this.b;
        if (f17Var.d0 != null) {
            f17Var.b0.removeCallbacks(this.a);
        }
        f17Var.d0 = (m27) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
