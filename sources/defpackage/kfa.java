package defpackage;

import org.telegram.messenger.MediaController;
public final class kfa implements Runnable {
    public final byte a;
    public final qfa b;

    public kfa(qfa qfaVar, byte b) {
        this.a = b;
        this.b = qfaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qfa qfaVar = this.b;
        switch (b) {
            case 0:
                kfa kfaVar = qfaVar.e0;
                a1d a1dVar = qfaVar.x;
                if (a1dVar != null) {
                    qfaVar.f0 = ((float) a1dVar.S()) / ((float) qfaVar.x.U());
                    pfa pfaVar = qfaVar.R;
                    if (pfaVar != null) {
                        pfaVar.Zc = (qfaVar.x.U() - qfaVar.x.S()) / 1000;
                        qfaVar.R.n4();
                        gga seekBarWaveform = qfaVar.R.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = qfaVar.f0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            dg2 dg2Var = seekBarWaveform.n;
                            if (dg2Var != null) {
                                dg2Var.invalidate();
                            }
                        }
                    }
                    if (qfaVar.x.c0()) {
                        cn.r(kfaVar);
                        cn.h3(kfaVar, 16L);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                qfaVar.c();
                return;
            case 2:
                qfaVar.b();
                return;
            default:
                if (qfaVar.d == null) {
                    cn.g3(new kfa(qfaVar, (byte) 2));
                    dg2 dg2Var2 = qfaVar.S;
                    if (dg2Var2 != null) {
                        dg2Var2.setVisibility(0);
                        qfaVar.S.invalidate();
                    }
                }
                MediaController.x().D0();
                return;
        }
    }
}
