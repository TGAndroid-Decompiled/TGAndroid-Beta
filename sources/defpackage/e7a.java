package defpackage;

import org.telegram.messenger.MediaController;
public final class e7a implements Runnable {
    public final byte a;
    public final j7a b;

    public e7a(j7a j7aVar, byte b) {
        this.a = b;
        this.b = j7aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j7a j7aVar = this.b;
        switch (b) {
            case 0:
                e7a e7aVar = j7aVar.a0;
                xpc xpcVar = j7aVar.x;
                if (xpcVar != null) {
                    j7aVar.b0 = ((float) xpcVar.S()) / ((float) j7aVar.x.U());
                    i7a i7aVar = j7aVar.O;
                    if (i7aVar != null) {
                        i7aVar.Jc = (j7aVar.x.U() - j7aVar.x.S()) / 1000;
                        j7aVar.O.b4();
                        y7a seekBarWaveform = j7aVar.O.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = j7aVar.b0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            yd2 yd2Var = seekBarWaveform.n;
                            if (yd2Var != null) {
                                yd2Var.invalidate();
                            }
                        }
                    }
                    if (j7aVar.x.c0()) {
                        bm.r(e7aVar);
                        bm.g3(e7aVar, 16L);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                j7aVar.c();
                return;
            case 2:
                j7aVar.b();
                return;
            default:
                if (j7aVar.d == null) {
                    bm.f3(new e7a(j7aVar, (byte) 2));
                    yd2 yd2Var2 = j7aVar.P;
                    if (yd2Var2 != null) {
                        yd2Var2.setVisibility(0);
                        j7aVar.P.invalidate();
                    }
                }
                MediaController.y().D0();
                return;
        }
    }
}
