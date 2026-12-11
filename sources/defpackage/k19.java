package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class k19 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final int c;
    public final FrameLayout d;

    public k19(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                aoa aoaVar = (aoa) frameLayout;
                if (aoaVar.e.h() && aoaVar.h.getCurrentPosition() != 0) {
                    aoaVar.a();
                    return;
                }
                int i = this.c;
                if (z) {
                    a35 a35Var = new a35(aoaVar.getContext(), i, aoaVar.c, null, null);
                    a35Var.V0(zk0.a(i).c(aoaVar.c));
                    a35Var.show();
                    return;
                }
                d25.a1(false, zk0.a(i).b());
                return;
            default:
                era eraVar = (era) frameLayout;
                e eVar = eraVar.y1;
                if (z) {
                    eraVar.Y0(this.c, eraVar.m1, eVar);
                    return;
                }
                eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                bkb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
