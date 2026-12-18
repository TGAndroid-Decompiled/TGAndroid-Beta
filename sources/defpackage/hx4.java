package defpackage;

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.FragmentContextView;
public final class hx4 implements yvc {
    public final byte a;
    public final float b;
    public final r18 c;

    public hx4(r18 r18Var, float f, byte b) {
        this.a = b;
        this.c = r18Var;
        this.b = f;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        float f = this.b;
        r18 r18Var = this.c;
        switch (b) {
            case 0:
                FragmentContextView fragmentContextView = (FragmentContextView) r18Var;
                float[] fArr = FragmentContextView.Z0;
                if (!((Boolean) obj).booleanValue()) {
                    fragmentContextView.l(f, MediaController.x().y(fragmentContextView.c0), false);
                    return;
                }
                return;
            default:
                l07 l07Var = (l07) r18Var;
                cm.f3(new j07(l07Var, (int) y40.B(((Float) obj).floatValue(), l07Var.c.size(), 100.0f, f), (byte) 1));
                return;
        }
    }
}
