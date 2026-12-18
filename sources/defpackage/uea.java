package defpackage;

import org.telegram.messenger.MediaController;
public final class uea implements Runnable {
    public final byte a;
    public final zea b;

    public uea(zea zeaVar, byte b) {
        this.a = b;
        this.b = zeaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zea zeaVar = this.b;
        switch (b) {
            case 0:
                uea ueaVar = zeaVar.e0;
                b0d b0dVar = zeaVar.x;
                if (b0dVar != null) {
                    zeaVar.f0 = ((float) b0dVar.S()) / ((float) zeaVar.x.U());
                    yea yeaVar = zeaVar.R;
                    if (yeaVar != null) {
                        yeaVar.Qc = (zeaVar.x.U() - zeaVar.x.S()) / 1000;
                        zeaVar.R.d4();
                        qfa seekBarWaveform = zeaVar.R.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = zeaVar.f0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            bf2 bf2Var = seekBarWaveform.n;
                            if (bf2Var != null) {
                                bf2Var.invalidate();
                            }
                        }
                    }
                    if (zeaVar.x.c0()) {
                        cm.r(ueaVar);
                        cm.g3(ueaVar, 16L);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                zeaVar.c();
                return;
            case 2:
                zeaVar.b();
                return;
            default:
                if (zeaVar.d == null) {
                    cm.f3(new uea(zeaVar, (byte) 2));
                    bf2 bf2Var2 = zeaVar.S;
                    if (bf2Var2 != null) {
                        bf2Var2.setVisibility(0);
                        zeaVar.S.invalidate();
                    }
                }
                MediaController.x().D0();
                return;
        }
    }
}
