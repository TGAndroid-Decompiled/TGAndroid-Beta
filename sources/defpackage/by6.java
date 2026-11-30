package defpackage;

import android.widget.SeekBar;
public final class by6 implements SeekBar.OnSeekBarChangeListener {
    public final cy6 a;

    public by6(cy6 cy6Var) {
        this.a = cy6Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        boolean z2;
        if (z) {
            oy6 oy6Var = (oy6) seekBar.getTag();
            ux6 ux6Var = (ux6) this.a.M.get(oy6Var.c);
            if (ux6Var != null) {
                if (i == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ux6Var.u(z2);
            }
            oy6Var.j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        cy6 cy6Var = this.a;
        if (cy6Var.N != null) {
            cy6Var.I.removeMessages(2);
        }
        cy6Var.N = (oy6) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
