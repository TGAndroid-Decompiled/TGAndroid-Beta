package defpackage;

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.FragmentContextView;
public final class gu4 implements d8f {
    public final byte a;
    public final float b;
    public final uv7 c;

    public gu4(uv7 uv7Var, float f, byte b) {
        this.a = b;
        this.c = uv7Var;
        this.b = f;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        float f = this.b;
        uv7 uv7Var = this.c;
        switch (b) {
            case 0:
                FragmentContextView fragmentContextView = (FragmentContextView) uv7Var;
                float[] fArr = FragmentContextView.Z0;
                if (!((Boolean) obj).booleanValue()) {
                    fragmentContextView.l(f, MediaController.x().y(fragmentContextView.c0), false);
                    return;
                }
                return;
            default:
                ru6 ru6Var = (ru6) uv7Var;
                nm.h3(new pu6(ru6Var, (int) h50.B(((Float) obj).floatValue(), ru6Var.c.size(), 100.0f, f), (byte) 1));
                return;
        }
    }
}
