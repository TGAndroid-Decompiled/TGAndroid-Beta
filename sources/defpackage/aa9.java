package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class aa9 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final int c;
    public final FrameLayout d;

    public aa9(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                dya dyaVar = (dya) frameLayout;
                if (dyaVar.e.h() && dyaVar.h.getCurrentPosition() != 0) {
                    dyaVar.a();
                    return;
                }
                int i = this.c;
                if (z) {
                    b95 b95Var = new b95(dyaVar.getContext(), i, dyaVar.c, null, null);
                    b95Var.W0(km0.a(i).c(dyaVar.c));
                    b95Var.show();
                    return;
                }
                e85.c1(false, km0.a(i).b());
                return;
            default:
                a1b a1bVar = (a1b) frameLayout;
                e eVar = a1bVar.k1;
                if (z) {
                    a1bVar.a1(this.c, a1bVar.c1, eVar);
                    return;
                }
                eVar.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                uub.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
