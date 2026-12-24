package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
public final class nhd extends d6 {
    public final byte a;
    public final e b;

    public nhd(e eVar, byte b) {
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
                thd thdVar = (thd) eVar;
                if (i == -1) {
                    thdVar.finishFragment();
                    return;
                } else if (i == 2) {
                    Activity parentActivity = thdVar.getParentActivity();
                    i2 = ((e) thdVar).currentAccount;
                    ied.W0(i2, thdVar.getResourceProvider(), parentActivity);
                    return;
                } else if (i == 3) {
                    thdVar.B0();
                    return;
                } else {
                    return;
                }
            default:
                qk2 qk2Var = (qk2) eVar;
                if (i == -1) {
                    if (qk2Var.o0(true)) {
                        qk2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    qk2Var.G0();
                    return;
                } else {
                    return;
                }
        }
    }
}
