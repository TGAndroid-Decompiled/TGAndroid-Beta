package defpackage;

import android.widget.SeekBar;
public final class j07 implements SeekBar.OnSeekBarChangeListener {
    public final k07 a;

    public j07(k07 k07Var) {
        this.a = k07Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        boolean z2;
        if (z) {
            x07 x07Var = (x07) seekBar.getTag();
            c07 c07Var = (c07) this.a.M.get(x07Var.c);
            if (c07Var != null) {
                if (i == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c07Var.u(z2);
            }
            x07Var.j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        k07 k07Var = this.a;
        if (k07Var.N != null) {
            k07Var.I.removeMessages(2);
        }
        k07Var.N = (x07) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
