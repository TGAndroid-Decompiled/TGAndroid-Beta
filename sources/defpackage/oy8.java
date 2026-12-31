package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class oy8 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final int c;
    public final FrameLayout d;

    public oy8(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                sja sjaVar = (sja) frameLayout;
                if (sjaVar.e.h() && sjaVar.h.getCurrentPosition() != 0) {
                    sjaVar.a();
                    return;
                }
                int i = this.c;
                if (z) {
                    d25 d25Var = new d25(sjaVar.getContext(), i, sjaVar.c, null, null);
                    d25Var.W0(gl0.a(i).c(sjaVar.c));
                    d25Var.show();
                    return;
                }
                i15.c1(false, gl0.a(i).b());
                return;
            default:
                tla tlaVar = (tla) frameLayout;
                e eVar = tlaVar.k1;
                if (z) {
                    tlaVar.b1(this.c, tlaVar.c1, eVar);
                    return;
                }
                eVar.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                neb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
