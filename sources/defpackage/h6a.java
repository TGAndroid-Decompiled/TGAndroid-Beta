package defpackage;

import org.telegram.messenger.MediaController;
public final class h6a implements Runnable {
    public final byte a;
    public final n6a b;

    public h6a(n6a n6aVar, byte b) {
        this.a = b;
        this.b = n6aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n6a n6aVar = this.b;
        switch (b) {
            case 0:
                h6a h6aVar = n6aVar.e0;
                ccf ccfVar = n6aVar.x;
                if (ccfVar != null) {
                    n6aVar.f0 = ((float) ccfVar.S()) / ((float) n6aVar.x.U());
                    m6a m6aVar = n6aVar.R;
                    if (m6aVar != null) {
                        m6aVar.Zc = (n6aVar.x.U() - n6aVar.x.S()) / 1000;
                        n6aVar.R.o4();
                        d7a seekBarWaveform = n6aVar.R.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = n6aVar.f0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            od2 od2Var = seekBarWaveform.n;
                            if (od2Var != null) {
                                od2Var.invalidate();
                            }
                        }
                    }
                    if (n6aVar.x.c0()) {
                        nm.r(h6aVar);
                        nm.i3(h6aVar, 16L);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                n6aVar.c();
                return;
            case 2:
                n6aVar.b();
                return;
            default:
                if (n6aVar.d == null) {
                    nm.h3(new h6a(n6aVar, (byte) 2));
                    od2 od2Var2 = n6aVar.S;
                    if (od2Var2 != null) {
                        od2Var2.setVisibility(0);
                        n6aVar.S.invalidate();
                    }
                }
                MediaController.x().D0();
                return;
        }
    }
}
