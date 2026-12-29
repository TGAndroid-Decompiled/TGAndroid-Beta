package defpackage;

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.FragmentContextView;
public final class hu4 implements ubf {
    public final byte a;
    public final float b;
    public final ax7 c;

    public hu4(ax7 ax7Var, float f, byte b) {
        this.a = b;
        this.c = ax7Var;
        this.b = f;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        float f = this.b;
        ax7 ax7Var = this.c;
        switch (b) {
            case 0:
                FragmentContextView fragmentContextView = (FragmentContextView) ax7Var;
                float[] fArr = FragmentContextView.Z0;
                if (!((Boolean) obj).booleanValue()) {
                    fragmentContextView.l(f, MediaController.x().y(fragmentContextView.c0), false);
                    return;
                }
                return;
            default:
                xv6 xv6Var = (xv6) ax7Var;
                nm.h3(new vv6(xv6Var, (int) h50.B(((Float) obj).floatValue(), xv6Var.c.size(), 100.0f, f), (byte) 1));
                return;
        }
    }
}
