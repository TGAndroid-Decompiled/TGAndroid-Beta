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
            o27 o27Var = (o27) seekBar.getTag();
            t17 t17Var = (t17) this.a.P.get(o27Var.c);
            if (t17Var != null) {
                if (i == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                t17Var.u(z2);
            }
            o27Var.j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        b27 b27Var = this.a;
        if (b27Var.Q != null) {
            b27Var.L.removeMessages(2);
        }
        b27Var.Q = (o27) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.L.sendEmptyMessageDelayed(2, 500L);
    }
}
