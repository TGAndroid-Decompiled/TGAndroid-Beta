package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class va9 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final int c;
    public final FrameLayout d;

    public va9(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                uya uyaVar = (uya) frameLayout;
                if (uyaVar.e.h() && uyaVar.h.getCurrentPosition() != 0) {
                    uyaVar.a();
                    return;
                }
                int i = this.c;
                if (z) {
                    x85 x85Var = new x85(uyaVar.getContext(), i, uyaVar.c, null, null);
                    x85Var.W0(hm0.a(i).c(uyaVar.c));
                    x85Var.show();
                    return;
                }
                b85.c1(false, hm0.a(i).b());
                return;
            default:
                s1b s1bVar = (s1b) frameLayout;
                e eVar = s1bVar.k1;
                if (z) {
                    s1bVar.a1(this.c, s1bVar.c1, eVar);
                    return;
                }
                eVar.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                lvb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
