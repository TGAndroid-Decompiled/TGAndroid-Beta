package defpackage;

import android.widget.SeekBar;
public final class rz6 implements SeekBar.OnSeekBarChangeListener {
    public final sz6 a;

    public rz6(sz6 sz6Var) {
        this.a = sz6Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        boolean z2;
        if (z) {
            f07 f07Var = (f07) seekBar.getTag();
            kz6 kz6Var = (kz6) this.a.M.get(f07Var.c);
            if (kz6Var != null) {
                if (i == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                kz6Var.u(z2);
            }
            f07Var.j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        sz6 sz6Var = this.a;
        if (sz6Var.N != null) {
            sz6Var.I.removeMessages(2);
        }
        sz6Var.N = (f07) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
