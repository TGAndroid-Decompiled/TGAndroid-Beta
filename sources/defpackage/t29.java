package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class t29 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final int c;
    public final FrameLayout d;

    public t29(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                opa opaVar = (opa) frameLayout;
                if (opaVar.e.h() && opaVar.h.getCurrentPosition() != 0) {
                    opaVar.a();
                    return;
                }
                int i = this.c;
                if (z) {
                    s35 s35Var = new s35(opaVar.getContext(), i, opaVar.c, null, null);
                    s35Var.V0(zk0.a(i).c(opaVar.c));
                    s35Var.show();
                    return;
                }
                w25.a1(false, zk0.a(i).b());
                return;
            default:
                tsa tsaVar = (tsa) frameLayout;
                e eVar = tsaVar.y1;
                if (z) {
                    tsaVar.Y0(this.c, tsaVar.m1, eVar);
                    return;
                }
                eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                zlb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
