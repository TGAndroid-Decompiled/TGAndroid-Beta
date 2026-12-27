package defpackage;

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.FragmentContextView;
public final class fy4 implements qhe {
    public final byte a;
    public final float b;
    public final a38 c;

    public fy4(a38 a38Var, float f, byte b) {
        this.a = b;
        this.c = a38Var;
        this.b = f;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        float f = this.b;
        a38 a38Var = this.c;
        switch (b) {
            case 0:
                FragmentContextView fragmentContextView = (FragmentContextView) a38Var;
                float[] fArr = FragmentContextView.Z0;
                if (!((Boolean) obj).booleanValue()) {
                    fragmentContextView.l(f, MediaController.x().y(fragmentContextView.c0), false);
                    return;
                }
                return;
            default:
                p17 p17Var = (p17) a38Var;
                an.h3(new n17(p17Var, (int) w50.B(((Float) obj).floatValue(), p17Var.c.size(), 100.0f, f), (byte) 1));
                return;
        }
    }
}
