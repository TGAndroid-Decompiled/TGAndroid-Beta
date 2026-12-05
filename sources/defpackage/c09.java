package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class c09 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final int c;
    public final FrameLayout d;

    public c09(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                ana anaVar = (ana) frameLayout;
                if (anaVar.e.h() && anaVar.h.getCurrentPosition() != 0) {
                    anaVar.a();
                    return;
                }
                int i = this.c;
                if (z) {
                    q15 q15Var = new q15(anaVar.getContext(), i, anaVar.c, null, null);
                    q15Var.V0(ok0.a(i).c(anaVar.c));
                    q15Var.show();
                    return;
                }
                t05.a1(false, ok0.a(i).b());
                return;
            default:
                bqa bqaVar = (bqa) frameLayout;
                e eVar = bqaVar.y1;
                if (z) {
                    bqaVar.Y0(this.c, bqaVar.m1, eVar);
                    return;
                }
                eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                bjb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
