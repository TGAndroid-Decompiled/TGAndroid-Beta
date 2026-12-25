package defpackage;

import android.widget.SeekBar;
public final class q87 implements SeekBar.OnSeekBarChangeListener {
    public final r87 a;

    public q87(r87 r87Var) {
        this.a = r87Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        boolean z2;
        if (z) {
            e97 e97Var = (e97) seekBar.getTag();
            j87 j87Var = (j87) this.a.P.get(e97Var.c);
            if (j87Var != null) {
                if (i == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                j87Var.u(z2);
            }
            e97Var.j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        r87 r87Var = this.a;
        if (r87Var.Q != null) {
            r87Var.L.removeMessages(2);
        }
        r87Var.Q = (e97) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.L.sendEmptyMessageDelayed(2, 500L);
    }
}
