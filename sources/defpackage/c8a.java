package defpackage;

import org.telegram.messenger.MediaController;
public final class c8a implements Runnable {
    public final byte a;
    public final i8a b;

    public c8a(i8a i8aVar, byte b) {
        this.a = b;
        this.b = i8aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i8a i8aVar = this.b;
        switch (b) {
            case 0:
                c8a c8aVar = i8aVar.e0;
                yff yffVar = i8aVar.x;
                if (yffVar != null) {
                    i8aVar.f0 = ((float) yffVar.S()) / ((float) i8aVar.x.U());
                    h8a h8aVar = i8aVar.R;
                    if (h8aVar != null) {
                        h8aVar.nd = (i8aVar.x.U() - i8aVar.x.S()) / 1000;
                        i8aVar.R.s4();
                        z8a seekBarWaveform = i8aVar.R.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = i8aVar.f0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            pd2 pd2Var = seekBarWaveform.n;
                            if (pd2Var != null) {
                                pd2Var.invalidate();
                            }
                        }
                    }
                    if (i8aVar.x.c0()) {
                        nm.r(c8aVar);
                        nm.i3(c8aVar, 16L);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                i8aVar.c();
                return;
            case 2:
                i8aVar.b();
                return;
            default:
                if (i8aVar.d == null) {
                    nm.h3(new c8a(i8aVar, (byte) 2));
                    pd2 pd2Var2 = i8aVar.S;
                    if (pd2Var2 != null) {
                        pd2Var2.setVisibility(0);
                        i8aVar.S.invalidate();
                    }
                }
                MediaController.x().D0();
                return;
        }
    }
}
