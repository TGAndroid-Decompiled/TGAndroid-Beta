package defpackage;

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.FragmentContextView;
public final class tr4 implements yjf {
    public final byte a;
    public final float b;
    public final ss7 c;

    public tr4(ss7 ss7Var, float f, byte b) {
        this.a = b;
        this.c = ss7Var;
        this.b = f;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        float f = this.b;
        ss7 ss7Var = this.c;
        switch (b) {
            case 0:
                FragmentContextView fragmentContextView = (FragmentContextView) ss7Var;
                float[] fArr = FragmentContextView.Z0;
                if (!((Boolean) obj).booleanValue()) {
                    fragmentContextView.l(f, MediaController.x().y(fragmentContextView.c0), false);
                    return;
                }
                return;
            default:
                as6 as6Var = (as6) ss7Var;
                pm.h3(new yr6(as6Var, (int) c50.B(((Float) obj).floatValue(), as6Var.c.size(), 100.0f, f), (byte) 1));
                return;
        }
    }
}
