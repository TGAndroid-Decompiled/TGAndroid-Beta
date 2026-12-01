package defpackage;

import android.view.ViewGroup;
import java.util.WeakHashMap;
public final class po implements Runnable {
    public final byte a;
    public final ap b;

    public po(ap apVar, byte b) {
        this.a = b;
        this.b = apVar;
    }

    @Override
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        ap apVar = this.b;
        switch (b) {
            case 0:
                if ((apVar.j0 & 1) != 0) {
                    apVar.j(0);
                }
                if ((apVar.j0 & 4096) != 0) {
                    apVar.j(108);
                }
                apVar.i0 = false;
                apVar.j0 = 0;
                return;
            default:
                apVar.F.showAtLocation(apVar.E, 55, 0, 0);
                coc cocVar = apVar.H;
                if (cocVar != null) {
                    cocVar.b();
                }
                if (apVar.J && (viewGroup = apVar.K) != null) {
                    WeakHashMap weakHashMap = lmc.a;
                    if (viewGroup.isLaidOut()) {
                        apVar.E.setAlpha(0.0f);
                        coc a = lmc.a(apVar.E);
                        a.a(1.0f);
                        apVar.H = a;
                        a.d(new qo(this, (byte) 0));
                        return;
                    }
                }
                apVar.E.setAlpha(1.0f);
                apVar.E.setVisibility(0);
                return;
        }
    }
}
