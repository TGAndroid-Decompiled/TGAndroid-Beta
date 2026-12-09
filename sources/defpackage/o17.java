package defpackage;

import android.widget.SeekBar;
public final class o17 implements SeekBar.OnSeekBarChangeListener {
    public final p17 a;

    public o17(p17 p17Var) {
        this.a = p17Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        boolean z2;
        if (z) {
            b27 b27Var = (b27) seekBar.getTag();
            h17 h17Var = (h17) this.a.M.get(b27Var.c);
            if (h17Var != null) {
                if (i == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                h17Var.u(z2);
            }
            b27Var.j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        p17 p17Var = this.a;
        if (p17Var.N != null) {
            p17Var.I.removeMessages(2);
        }
        p17Var.N = (b27) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
