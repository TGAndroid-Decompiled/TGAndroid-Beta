package defpackage;

import android.widget.SeekBar;
public final class u77 implements SeekBar.OnSeekBarChangeListener {
    public final v77 a;

    public u77(v77 v77Var) {
        this.a = v77Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        boolean z2;
        if (z) {
            h87 h87Var = (h87) seekBar.getTag();
            n77 n77Var = (n77) this.a.P.get(h87Var.c);
            if (n77Var != null) {
                if (i == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                n77Var.u(z2);
            }
            h87Var.j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        v77 v77Var = this.a;
        if (v77Var.Q != null) {
            v77Var.L.removeMessages(2);
        }
        v77Var.Q = (h87) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.L.sendEmptyMessageDelayed(2, 500L);
    }
}
