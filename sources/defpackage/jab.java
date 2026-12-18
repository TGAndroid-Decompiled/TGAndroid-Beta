package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class jab implements Runnable {
    public final byte a;
    public final pcb b;

    public jab(pcb pcbVar, byte b) {
        this.a = b;
        this.b = pcbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                pcbVar.dismiss();
                e S = LaunchActivity.S();
                TL_stars.TL_starGiftUnique y1 = pcbVar.y1();
                if (S != null && y1 != null) {
                    bp3 bp3Var = new bp3(nk4.k(4, "onlySelect", "dialogsType", true));
                    bp3Var.H2 = new xj8(pcbVar, y1, bp3Var, (byte) 14);
                    S.presentFragment(bp3Var);
                    return;
                }
                return;
            case 1:
                pcbVar.Y1();
                return;
            case 2:
                pcbVar.onBackPressed();
                return;
            case 3:
                az0 az0Var = pcbVar.c;
                w41.a(az0Var, new vab(pcbVar, az0Var));
                w41 Q = new d51(az0Var, pcbVar.K0).Q(2131624304, 24, on6.M0(2131749684, null));
                obb.a(Q);
                Q.j();
                return;
            default:
                new pd4(pcbVar.getContext()).show();
                return;
        }
    }
}
