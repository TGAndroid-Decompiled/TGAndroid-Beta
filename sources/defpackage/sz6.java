package defpackage;

import android.widget.SeekBar;
public final class sz6 implements SeekBar.OnSeekBarChangeListener {
    public final tz6 a;

    public sz6(tz6 tz6Var) {
        this.a = tz6Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        boolean z2;
        if (z) {
            g07 g07Var = (g07) seekBar.getTag();
            lz6 lz6Var = (lz6) this.a.M.get(g07Var.c);
            if (lz6Var != null) {
                if (i == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                lz6Var.u(z2);
            }
            g07Var.j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        tz6 tz6Var = this.a;
        if (tz6Var.N != null) {
            tz6Var.I.removeMessages(2);
        }
        tz6Var.N = (g07) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
