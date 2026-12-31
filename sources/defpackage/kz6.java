package defpackage;

import android.widget.SeekBar;
public final class kz6 implements SeekBar.OnSeekBarChangeListener {
    public final lz6 a;

    public kz6(lz6 lz6Var) {
        this.a = lz6Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        boolean z2;
        if (z) {
            xz6 xz6Var = (xz6) seekBar.getTag();
            dz6 dz6Var = (dz6) this.a.P.get(xz6Var.c);
            if (dz6Var != null) {
                if (i == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                dz6Var.u(z2);
            }
            xz6Var.j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        lz6 lz6Var = this.a;
        if (lz6Var.Q != null) {
            lz6Var.L.removeMessages(2);
        }
        lz6Var.Q = (xz6) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.L.sendEmptyMessageDelayed(2, 500L);
    }
}
