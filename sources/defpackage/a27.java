package defpackage;

import android.widget.SeekBar;
public final class a27 implements SeekBar.OnSeekBarChangeListener {
    public final b27 a;

    public a27(b27 b27Var) {
        this.a = b27Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        boolean z2;
        if (z) {
            n27 n27Var = (n27) seekBar.getTag();
            t17 t17Var = (t17) this.a.M.get(n27Var.c);
            if (t17Var != null) {
                if (i == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                t17Var.u(z2);
            }
            n27Var.j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        b27 b27Var = this.a;
        if (b27Var.N != null) {
            b27Var.I.removeMessages(2);
        }
        b27Var.N = (n27) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
