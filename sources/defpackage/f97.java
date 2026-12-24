package defpackage;

import android.widget.SeekBar;
public final class f97 implements SeekBar.OnSeekBarChangeListener {
    public final g97 a;

    public f97(g97 g97Var) {
        this.a = g97Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        boolean z2;
        if (z) {
            t97 t97Var = (t97) seekBar.getTag();
            y87 y87Var = (y87) this.a.P.get(t97Var.c);
            if (y87Var != null) {
                if (i == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                y87Var.u(z2);
            }
            t97Var.j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        g97 g97Var = this.a;
        if (g97Var.Q != null) {
            g97Var.L.removeMessages(2);
        }
        g97Var.Q = (t97) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.L.sendEmptyMessageDelayed(2, 500L);
    }
}
