package defpackage;

import android.widget.SeekBar;
public final class tx6 implements SeekBar.OnSeekBarChangeListener {
    public final ux6 a;

    public tx6(ux6 ux6Var) {
        this.a = ux6Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        boolean z2;
        if (z) {
            gy6 gy6Var = (gy6) seekBar.getTag();
            mx6 mx6Var = (mx6) this.a.M.get(gy6Var.c);
            if (mx6Var != null) {
                if (i == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                mx6Var.u(z2);
            }
            gy6Var.j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        ux6 ux6Var = this.a;
        if (ux6Var.N != null) {
            ux6Var.I.removeMessages(2);
        }
        ux6Var.N = (gy6) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
