package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class r29 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final int c;
    public final FrameLayout d;

    public r29(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                mpa mpaVar = (mpa) frameLayout;
                if (mpaVar.e.h() && mpaVar.h.getCurrentPosition() != 0) {
                    mpaVar.a();
                    return;
                }
                int i = this.c;
                if (z) {
                    q35 q35Var = new q35(mpaVar.getContext(), i, mpaVar.c, null, null);
                    q35Var.V0(zk0.a(i).c(mpaVar.c));
                    q35Var.show();
                    return;
                }
                u25.a1(false, zk0.a(i).b());
                return;
            default:
                rsa rsaVar = (rsa) frameLayout;
                e eVar = rsaVar.y1;
                if (z) {
                    rsaVar.Y0(this.c, rsaVar.m1, eVar);
                    return;
                }
                eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                xlb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
