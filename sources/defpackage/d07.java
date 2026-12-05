package defpackage;

import android.widget.SeekBar;
public final class d07 implements SeekBar.OnSeekBarChangeListener {
    public final e07 a;

    public d07(e07 e07Var) {
        this.a = e07Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        boolean z2;
        if (z) {
            r07 r07Var = (r07) seekBar.getTag();
            wz6 wz6Var = (wz6) this.a.M.get(r07Var.c);
            if (wz6Var != null) {
                if (i == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                wz6Var.u(z2);
            }
            r07Var.j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        e07 e07Var = this.a;
        if (e07Var.N != null) {
            e07Var.I.removeMessages(2);
        }
        e07Var.N = (r07) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
