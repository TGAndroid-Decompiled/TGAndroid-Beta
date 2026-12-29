package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class t39 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final int c;
    public final FrameLayout d;

    public t39(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                eqa eqaVar = (eqa) frameLayout;
                if (eqaVar.e.h() && eqaVar.h.getCurrentPosition() != 0) {
                    eqaVar.a();
                    return;
                }
                int i = this.c;
                if (z) {
                    x45 x45Var = new x45(eqaVar.getContext(), i, eqaVar.c, null, null);
                    x45Var.W0(ml0.a(i).c(eqaVar.c));
                    x45Var.show();
                    return;
                }
                a45.c1(false, ml0.a(i).b());
                return;
            default:
                nsa nsaVar = (nsa) frameLayout;
                e eVar = nsaVar.k1;
                if (z) {
                    nsaVar.b1(this.c, nsaVar.c1, eVar);
                    return;
                }
                eVar.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                rlb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
