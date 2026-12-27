package defpackage;

import org.telegram.messenger.MediaController;
public final class cga implements Runnable {
    public final byte a;
    public final iga b;

    public cga(iga igaVar, byte b) {
        this.a = b;
        this.b = igaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iga igaVar = this.b;
        switch (b) {
            case 0:
                cga cgaVar = igaVar.e0;
                rle rleVar = igaVar.x;
                if (rleVar != null) {
                    igaVar.f0 = ((float) rleVar.S()) / ((float) igaVar.x.U());
                    hga hgaVar = igaVar.R;
                    if (hgaVar != null) {
                        hgaVar.Zc = (igaVar.x.U() - igaVar.x.S()) / 1000;
                        igaVar.R.o4();
                        yga seekBarWaveform = igaVar.R.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = igaVar.f0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            wf2 wf2Var = seekBarWaveform.n;
                            if (wf2Var != null) {
                                wf2Var.invalidate();
                            }
                        }
                    }
                    if (igaVar.x.c0()) {
                        an.r(cgaVar);
                        an.i3(cgaVar, 16L);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                igaVar.c();
                return;
            case 2:
                igaVar.b();
                return;
            default:
                if (igaVar.d == null) {
                    an.h3(new cga(igaVar, (byte) 2));
                    wf2 wf2Var2 = igaVar.S;
                    if (wf2Var2 != null) {
                        wf2Var2.setVisibility(0);
                        igaVar.S.invalidate();
                    }
                }
                MediaController.x().D0();
                return;
        }
    }
}
