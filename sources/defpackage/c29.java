package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class c29 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final int c;
    public final FrameLayout d;

    public c29(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                loa loaVar = (loa) frameLayout;
                if (loaVar.e.h() && loaVar.h.getCurrentPosition() != 0) {
                    loaVar.a();
                    return;
                }
                int i = this.c;
                if (z) {
                    w45 w45Var = new w45(loaVar.getContext(), i, loaVar.c, null, null);
                    w45Var.W0(ml0.a(i).c(loaVar.c));
                    w45Var.show();
                    return;
                }
                z35.c1(false, ml0.a(i).b());
                return;
            default:
                uqa uqaVar = (uqa) frameLayout;
                e eVar = uqaVar.k1;
                if (z) {
                    uqaVar.b1(this.c, uqaVar.c1, eVar);
                    return;
                }
                eVar.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                xjb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
