package defpackage;

import org.telegram.messenger.MediaController;
public final class a3a implements Runnable {
    public final byte a;
    public final f3a b;

    public a3a(f3a f3aVar, byte b) {
        this.a = b;
        this.b = f3aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f3a f3aVar = this.b;
        switch (b) {
            case 0:
                a3a a3aVar = f3aVar.a0;
                rkc rkcVar = f3aVar.x;
                if (rkcVar != null) {
                    f3aVar.b0 = ((float) rkcVar.S()) / ((float) f3aVar.x.U());
                    e3a e3aVar = f3aVar.O;
                    if (e3aVar != null) {
                        e3aVar.Cc = (f3aVar.x.U() - f3aVar.x.S()) / 1000;
                        f3aVar.O.W3();
                        s3a seekBarWaveform = f3aVar.O.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = f3aVar.b0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            yc2 yc2Var = seekBarWaveform.n;
                            if (yc2Var != null) {
                                yc2Var.invalidate();
                            }
                        }
                    }
                    if (f3aVar.x.c0()) {
                        gl.r(a3aVar);
                        gl.e3(a3aVar, 16L);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                f3aVar.c();
                return;
            case 2:
                f3aVar.b();
                return;
            default:
                if (f3aVar.d == null) {
                    gl.d3(new a3a(f3aVar, (byte) 2));
                    yc2 yc2Var2 = f3aVar.P;
                    if (yc2Var2 != null) {
                        yc2Var2.setVisibility(0);
                        f3aVar.P.invalidate();
                    }
                }
                MediaController.z().J0();
                return;
        }
    }
}
