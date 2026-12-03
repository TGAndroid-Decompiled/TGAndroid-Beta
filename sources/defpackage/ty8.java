package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class ty8 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final int c;
    public final FrameLayout d;

    public ty8(FrameLayout frameLayout, boolean z, int i, byte b) {
        this.a = b;
        this.d = frameLayout;
        this.b = z;
        this.c = i;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        boolean z = this.b;
        FrameLayout frameLayout = this.d;
        switch (b) {
            case 0:
                qla qlaVar = (qla) frameLayout;
                if (qlaVar.e.h() && qlaVar.h.getCurrentPosition() != 0) {
                    qlaVar.a();
                    return;
                }
                int i = this.c;
                if (z) {
                    g15 g15Var = new g15(qlaVar.getContext(), i, qlaVar.c, null, null);
                    g15Var.V0(nk0.a(i).c(qlaVar.c));
                    g15Var.show();
                    return;
                }
                j05.a1(false, nk0.a(i).b());
                return;
            default:
                toa toaVar = (toa) frameLayout;
                e eVar = toaVar.y1;
                if (z) {
                    toaVar.U0(this.c, toaVar.m1, eVar);
                    return;
                }
                eVar.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                nhb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
