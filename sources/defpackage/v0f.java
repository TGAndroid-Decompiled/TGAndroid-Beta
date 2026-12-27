package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
public final class v0f extends d6 {
    public final byte a;
    public final e b;

    public v0f(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final void b(int i) {
        int i2;
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                c1f c1fVar = (c1f) eVar;
                if (i == -1) {
                    c1fVar.finishFragment();
                    return;
                } else if (i == 2) {
                    Activity parentActivity = c1fVar.getParentActivity();
                    i2 = ((e) c1fVar).currentAccount;
                    pxe.Y0(i2, c1fVar.getResourceProvider(), parentActivity);
                    return;
                } else if (i == 3) {
                    c1fVar.B0();
                    return;
                } else {
                    return;
                }
            default:
                hk2 hk2Var = (hk2) eVar;
                if (i == -1) {
                    if (hk2Var.p0(true)) {
                        hk2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    hk2Var.G0();
                    return;
                } else {
                    return;
                }
        }
    }
}
