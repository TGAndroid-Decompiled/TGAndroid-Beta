package defpackage;

import android.widget.SeekBar;
public final class c27 implements SeekBar.OnSeekBarChangeListener {
    public final d27 a;

    public c27(d27 d27Var) {
        this.a = d27Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        boolean z2;
        if (z) {
            p27 p27Var = (p27) seekBar.getTag();
            v17 v17Var = (v17) this.a.M.get(p27Var.c);
            if (v17Var != null) {
                if (i == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                v17Var.u(z2);
            }
            p27Var.j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        d27 d27Var = this.a;
        if (d27Var.N != null) {
            d27Var.I.removeMessages(2);
        }
        d27Var.N = (p27) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
