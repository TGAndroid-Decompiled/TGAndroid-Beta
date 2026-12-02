package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class uy8 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final int c;
    public final FrameLayout d;

    public uy8(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                rla rlaVar = (rla) frameLayout;
                if (rlaVar.e.h() && rlaVar.h.getCurrentPosition() != 0) {
                    rlaVar.a();
                    return;
                }
                int i = this.c;
                if (z) {
                    h15 h15Var = new h15(rlaVar.getContext(), i, rlaVar.c, null, null);
                    h15Var.V0(nk0.a(i).c(rlaVar.c));
                    h15Var.show();
                    return;
                }
                k05.a1(false, nk0.a(i).b());
                return;
            default:
                uoa uoaVar = (uoa) frameLayout;
                e eVar = uoaVar.y1;
                if (z) {
                    uoaVar.U0(this.c, uoaVar.m1, eVar);
                    return;
                }
                eVar.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                ohb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
