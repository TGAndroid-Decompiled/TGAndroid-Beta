package defpackage;

import android.widget.SeekBar;
public final class h37 implements SeekBar.OnSeekBarChangeListener {
    public final i37 a;

    public h37(i37 i37Var) {
        this.a = i37Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        boolean z2;
        if (z) {
            v37 v37Var = (v37) seekBar.getTag();
            a37 a37Var = (a37) this.a.P.get(v37Var.c);
            if (a37Var != null) {
                if (i == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                a37Var.u(z2);
            }
            v37Var.j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        i37 i37Var = this.a;
        if (i37Var.Q != null) {
            i37Var.L.removeMessages(2);
        }
        i37Var.Q = (v37) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.L.sendEmptyMessageDelayed(2, 500L);
    }
}
