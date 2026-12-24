package defpackage;

import android.widget.SeekBar;
public final class f37 implements SeekBar.OnSeekBarChangeListener {
    public final g37 a;

    public f37(g37 g37Var) {
        this.a = g37Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        boolean z2;
        if (z) {
            s37 s37Var = (s37) seekBar.getTag();
            y27 y27Var = (y27) this.a.M.get(s37Var.c);
            if (y27Var != null) {
                if (i == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                y27Var.u(z2);
            }
            s37Var.j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        g37 g37Var = this.a;
        if (g37Var.N != null) {
            g37Var.I.removeMessages(2);
        }
        g37Var.N = (s37) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
