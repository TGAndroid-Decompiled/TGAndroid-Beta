package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class m09 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final int c;
    public final FrameLayout d;

    public m09(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                mna mnaVar = (mna) frameLayout;
                if (mnaVar.e.h() && mnaVar.h.getCurrentPosition() != 0) {
                    mnaVar.a();
                    return;
                }
                int i = this.c;
                if (z) {
                    w15 w15Var = new w15(mnaVar.getContext(), i, mnaVar.c, null, null);
                    w15Var.V0(tk0.a(i).c(mnaVar.c));
                    w15Var.show();
                    return;
                }
                z05.a1(false, tk0.a(i).b());
                return;
            default:
                oqa oqaVar = (oqa) frameLayout;
                e eVar = oqaVar.y1;
                if (z) {
                    oqaVar.Y0(this.c, oqaVar.m1, eVar);
                    return;
                }
                eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                kjb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
