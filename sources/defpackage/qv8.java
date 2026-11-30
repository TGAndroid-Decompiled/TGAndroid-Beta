package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class qv8 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final int c;
    public final FrameLayout d;

    public qv8(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                pia piaVar = (pia) frameLayout;
                if (piaVar.e.h() && piaVar.h.getCurrentPosition() != 0) {
                    piaVar.a();
                    return;
                }
                int i = this.c;
                if (z) {
                    vy4 vy4Var = new vy4(piaVar.getContext(), i, piaVar.c, null, null);
                    vy4Var.b1(pj0.a(i).c(piaVar.c));
                    vy4Var.show();
                    return;
                }
                yx4.g1(false, pj0.a(i).b());
                return;
            default:
                sla slaVar = (sla) frameLayout;
                e eVar = slaVar.y1;
                if (z) {
                    slaVar.U0(this.c, slaVar.m1, eVar);
                    return;
                }
                eVar.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                jeb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
