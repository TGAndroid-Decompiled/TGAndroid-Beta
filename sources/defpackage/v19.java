package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class v19 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final int c;
    public final FrameLayout d;

    public v19(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                goa goaVar = (goa) frameLayout;
                if (goaVar.e.h() && goaVar.h.getCurrentPosition() != 0) {
                    goaVar.a();
                    return;
                }
                int i = this.c;
                if (z) {
                    a35 a35Var = new a35(goaVar.getContext(), i, goaVar.c, null, null);
                    a35Var.V0(yk0.a(i).c(goaVar.c));
                    a35Var.show();
                    return;
                }
                d25.a1(false, yk0.a(i).b());
                return;
            default:
                kra kraVar = (kra) frameLayout;
                e eVar = kraVar.y1;
                if (z) {
                    kraVar.Y0(this.c, kraVar.m1, eVar);
                    return;
                }
                eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                gkb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
