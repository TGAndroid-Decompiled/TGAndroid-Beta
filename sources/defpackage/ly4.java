package defpackage;

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.FragmentContextView;
public final class ly4 implements kyc {
    public final byte a;
    public final float b;
    public final f38 c;

    public ly4(f38 f38Var, float f, byte b) {
        this.a = b;
        this.c = f38Var;
        this.b = f;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        float f = this.b;
        f38 f38Var = this.c;
        switch (b) {
            case 0:
                FragmentContextView fragmentContextView = (FragmentContextView) f38Var;
                float[] fArr = FragmentContextView.Z0;
                if (!((Boolean) obj).booleanValue()) {
                    fragmentContextView.l(f, MediaController.x().y(fragmentContextView.c0), false);
                    return;
                }
                return;
            default:
                w17 w17Var = (w17) f38Var;
                cn.g3(new u17(w17Var, (int) y50.B(((Float) obj).floatValue(), w17Var.c.size(), 100.0f, f), (byte) 1));
                return;
        }
    }
}
