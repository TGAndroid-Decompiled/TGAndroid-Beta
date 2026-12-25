package defpackage;

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.FragmentContextView;
public final class jy4 implements cxc {
    public final byte a;
    public final float b;
    public final r28 c;

    public jy4(r28 r28Var, float f, byte b) {
        this.a = b;
        this.c = r28Var;
        this.b = f;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        float f = this.b;
        r28 r28Var = this.c;
        switch (b) {
            case 0:
                FragmentContextView fragmentContextView = (FragmentContextView) r28Var;
                float[] fArr = FragmentContextView.Z0;
                if (!((Boolean) obj).booleanValue()) {
                    fragmentContextView.l(f, MediaController.x().y(fragmentContextView.c0), false);
                    return;
                }
                return;
            default:
                h17 h17Var = (h17) r28Var;
                cn.g3(new f17(h17Var, (int) y50.B(((Float) obj).floatValue(), h17Var.c.size(), 100.0f, f), (byte) 1));
                return;
        }
    }
}
