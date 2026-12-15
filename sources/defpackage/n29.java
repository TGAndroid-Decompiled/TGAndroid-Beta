package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class n29 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final int c;
    public final FrameLayout d;

    public n29(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                ipa ipaVar = (ipa) frameLayout;
                if (ipaVar.e.h() && ipaVar.h.getCurrentPosition() != 0) {
                    ipaVar.a();
                    return;
                }
                int i = this.c;
                if (z) {
                    n35 n35Var = new n35(ipaVar.getContext(), i, ipaVar.c, null, null);
                    n35Var.V0(zk0.a(i).c(ipaVar.c));
                    n35Var.show();
                    return;
                }
                r25.a1(false, zk0.a(i).b());
                return;
            default:
                nsa nsaVar = (nsa) frameLayout;
                e eVar = nsaVar.y1;
                if (z) {
                    nsaVar.Y0(this.c, nsaVar.m1, eVar);
                    return;
                }
                eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                nlb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
