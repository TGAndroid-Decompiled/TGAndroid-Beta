package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class cy8 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final int c;
    public final FrameLayout d;

    public cy8(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                bla blaVar = (bla) frameLayout;
                if (blaVar.e.h() && blaVar.h.getCurrentPosition() != 0) {
                    blaVar.a();
                    return;
                }
                int i = this.c;
                if (z) {
                    n05 n05Var = new n05(blaVar.getContext(), i, blaVar.c, null, null);
                    n05Var.V0(ak0.a(i).c(blaVar.c));
                    n05Var.show();
                    return;
                }
                qz4.a1(false, ak0.a(i).b());
                return;
            default:
                eoa eoaVar = (eoa) frameLayout;
                e eVar = eoaVar.y1;
                if (z) {
                    eoaVar.U0(this.c, eoaVar.m1, eVar);
                    return;
                }
                eVar.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                ugb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
