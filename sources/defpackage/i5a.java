package defpackage;

import org.telegram.messenger.MediaController;
public final class i5a implements Runnable {
    public final byte a;
    public final n5a b;

    public i5a(n5a n5aVar, byte b) {
        this.a = b;
        this.b = n5aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n5a n5aVar = this.b;
        switch (b) {
            case 0:
                i5a i5aVar = n5aVar.a0;
                inc incVar = n5aVar.x;
                if (incVar != null) {
                    n5aVar.b0 = ((float) incVar.S()) / ((float) n5aVar.x.U());
                    m5a m5aVar = n5aVar.O;
                    if (m5aVar != null) {
                        m5aVar.Dc = (n5aVar.x.U() - n5aVar.x.S()) / 1000;
                        n5aVar.O.U3();
                        a6a seekBarWaveform = n5aVar.O.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = n5aVar.b0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            qd2 qd2Var = seekBarWaveform.n;
                            if (qd2Var != null) {
                                qd2Var.invalidate();
                            }
                        }
                    }
                    if (n5aVar.x.c0()) {
                        ul.r(i5aVar);
                        ul.f3(i5aVar, 16L);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                n5aVar.c();
                return;
            case 2:
                n5aVar.b();
                return;
            default:
                if (n5aVar.d == null) {
                    ul.e3(new i5a(n5aVar, (byte) 2));
                    qd2 qd2Var2 = n5aVar.P;
                    if (qd2Var2 != null) {
                        qd2Var2.setVisibility(0);
                        n5aVar.P.invalidate();
                    }
                }
                MediaController.z().J0();
                return;
        }
    }
}
