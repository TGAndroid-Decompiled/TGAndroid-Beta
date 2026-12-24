package defpackage;

import org.telegram.messenger.MediaController;
public final class kga implements Runnable {
    public final byte a;
    public final pga b;

    public kga(pga pgaVar, byte b) {
        this.a = b;
        this.b = pgaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pga pgaVar = this.b;
        switch (b) {
            case 0:
                kga kgaVar = pgaVar.e0;
                m2d m2dVar = pgaVar.x;
                if (m2dVar != null) {
                    pgaVar.f0 = ((float) m2dVar.S()) / ((float) pgaVar.x.U());
                    oga ogaVar = pgaVar.R;
                    if (ogaVar != null) {
                        ogaVar.Zc = (pgaVar.x.U() - pgaVar.x.S()) / 1000;
                        pgaVar.R.n4();
                        gha seekBarWaveform = pgaVar.R.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = pgaVar.f0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            eg2 eg2Var = seekBarWaveform.n;
                            if (eg2Var != null) {
                                eg2Var.invalidate();
                            }
                        }
                    }
                    if (pgaVar.x.c0()) {
                        cn.r(kgaVar);
                        cn.h3(kgaVar, 16L);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                pgaVar.c();
                return;
            case 2:
                pgaVar.b();
                return;
            default:
                if (pgaVar.d == null) {
                    cn.g3(new kga(pgaVar, (byte) 2));
                    eg2 eg2Var2 = pgaVar.S;
                    if (eg2Var2 != null) {
                        eg2Var2.setVisibility(0);
                        pgaVar.S.invalidate();
                    }
                }
                MediaController.x().D0();
                return;
        }
    }
}
