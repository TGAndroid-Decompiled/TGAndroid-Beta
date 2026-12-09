package defpackage;

import org.telegram.messenger.MediaController;
public final class c6a implements Runnable {
    public final byte a;
    public final h6a b;

    public c6a(h6a h6aVar, byte b) {
        this.a = b;
        this.b = h6aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h6a h6aVar = this.b;
        switch (b) {
            case 0:
                c6a c6aVar = h6aVar.a0;
                doc docVar = h6aVar.x;
                if (docVar != null) {
                    h6aVar.b0 = ((float) docVar.S()) / ((float) h6aVar.x.U());
                    g6a g6aVar = h6aVar.O;
                    if (g6aVar != null) {
                        g6aVar.Dc = (h6aVar.x.U() - h6aVar.x.S()) / 1000;
                        h6aVar.O.U3();
                        u6a seekBarWaveform = h6aVar.O.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = h6aVar.b0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            vd2 vd2Var = seekBarWaveform.n;
                            if (vd2Var != null) {
                                vd2Var.invalidate();
                            }
                        }
                    }
                    if (h6aVar.x.c0()) {
                        bm.r(c6aVar);
                        bm.g3(c6aVar, 16L);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                h6aVar.c();
                return;
            case 2:
                h6aVar.b();
                return;
            default:
                if (h6aVar.d == null) {
                    bm.f3(new c6a(h6aVar, (byte) 2));
                    vd2 vd2Var2 = h6aVar.P;
                    if (vd2Var2 != null) {
                        vd2Var2.setVisibility(0);
                        h6aVar.P.invalidate();
                    }
                }
                MediaController.z().J0();
                return;
        }
    }
}
