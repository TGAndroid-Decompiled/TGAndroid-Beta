package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class dy8 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final int c;
    public final FrameLayout d;

    public dy8(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                cla claVar = (cla) frameLayout;
                if (claVar.e.h() && claVar.h.getCurrentPosition() != 0) {
                    claVar.a();
                    return;
                }
                int i = this.c;
                if (z) {
                    m05 m05Var = new m05(claVar.getContext(), i, claVar.c, null, null);
                    m05Var.V0(ak0.a(i).c(claVar.c));
                    m05Var.show();
                    return;
                }
                pz4.a1(false, ak0.a(i).b());
                return;
            default:
                foa foaVar = (foa) frameLayout;
                e eVar = foaVar.y1;
                if (z) {
                    foaVar.U0(this.c, foaVar.m1, eVar);
                    return;
                }
                eVar.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                vgb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
