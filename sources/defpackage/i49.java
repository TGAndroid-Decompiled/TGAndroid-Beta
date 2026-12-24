package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class i49 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final int c;
    public final FrameLayout d;

    public i49(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                mra mraVar = (mra) frameLayout;
                if (mraVar.e.h() && mraVar.h.getCurrentPosition() != 0) {
                    mraVar.a();
                    return;
                }
                int i = this.c;
                if (z) {
                    a45 a45Var = new a45(mraVar.getContext(), i, mraVar.c, null, null);
                    a45Var.W0(yk0.a(i).c(mraVar.c));
                    a45Var.show();
                    return;
                }
                e35.c1(false, yk0.a(i).b());
                return;
            default:
                kua kuaVar = (kua) frameLayout;
                e eVar = kuaVar.h1;
                if (z) {
                    kuaVar.a1(this.c, kuaVar.Z0, eVar);
                    return;
                }
                eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                xnb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
