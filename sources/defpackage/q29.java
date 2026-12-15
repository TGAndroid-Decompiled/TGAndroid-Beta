package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class q29 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final int c;
    public final FrameLayout d;

    public q29(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                lpa lpaVar = (lpa) frameLayout;
                if (lpaVar.e.h() && lpaVar.h.getCurrentPosition() != 0) {
                    lpaVar.a();
                    return;
                }
                int i = this.c;
                if (z) {
                    p35 p35Var = new p35(lpaVar.getContext(), i, lpaVar.c, null, null);
                    p35Var.V0(zk0.a(i).c(lpaVar.c));
                    p35Var.show();
                    return;
                }
                t25.a1(false, zk0.a(i).b());
                return;
            default:
                qsa qsaVar = (qsa) frameLayout;
                e eVar = qsaVar.y1;
                if (z) {
                    qsaVar.Y0(this.c, qsaVar.m1, eVar);
                    return;
                }
                eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                ulb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
