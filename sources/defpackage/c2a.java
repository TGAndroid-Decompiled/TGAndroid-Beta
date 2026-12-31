package defpackage;

import org.telegram.messenger.MediaController;
public final class c2a implements Runnable {
    public final byte a;
    public final i2a b;

    public c2a(i2a i2aVar, byte b) {
        this.a = b;
        this.b = i2aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i2a i2aVar = this.b;
        switch (b) {
            case 0:
                c2a c2aVar = i2aVar.e0;
                bof bofVar = i2aVar.x;
                if (bofVar != null) {
                    i2aVar.f0 = ((float) bofVar.S()) / ((float) i2aVar.x.U());
                    h2a h2aVar = i2aVar.R;
                    if (h2aVar != null) {
                        h2aVar.nd = (i2aVar.x.U() - i2aVar.x.S()) / 1000;
                        i2aVar.R.s4();
                        y2a seekBarWaveform = i2aVar.R.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = i2aVar.f0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            hc2 hc2Var = seekBarWaveform.n;
                            if (hc2Var != null) {
                                hc2Var.invalidate();
                            }
                        }
                    }
                    if (i2aVar.x.c0()) {
                        pm.r(c2aVar);
                        pm.i3(c2aVar, 16L);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                i2aVar.c();
                return;
            case 2:
                i2aVar.b();
                return;
            default:
                if (i2aVar.d == null) {
                    pm.h3(new c2a(i2aVar, (byte) 2));
                    hc2 hc2Var2 = i2aVar.S;
                    if (hc2Var2 != null) {
                        hc2Var2.setVisibility(0);
                        i2aVar.S.invalidate();
                    }
                }
                MediaController.x().D0();
                return;
        }
    }
}
