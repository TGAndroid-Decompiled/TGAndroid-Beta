package defpackage;

import android.widget.SeekBar;
public final class c17 implements SeekBar.OnSeekBarChangeListener {
    public final d17 a;

    public c17(d17 d17Var) {
        this.a = d17Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        boolean z2;
        if (z) {
            p17 p17Var = (p17) seekBar.getTag();
            v07 v07Var = (v07) this.a.M.get(p17Var.c);
            if (v07Var != null) {
                if (i == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                v07Var.u(z2);
            }
            p17Var.j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        d17 d17Var = this.a;
        if (d17Var.N != null) {
            d17Var.I.removeMessages(2);
        }
        d17Var.N = (p17) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
