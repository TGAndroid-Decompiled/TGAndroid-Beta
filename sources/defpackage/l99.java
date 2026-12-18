package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class l99 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final int c;
    public final FrameLayout d;

    public l99(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                mxa mxaVar = (mxa) frameLayout;
                if (mxaVar.e.h() && mxaVar.h.getCurrentPosition() != 0) {
                    mxaVar.a();
                    return;
                }
                int i = this.c;
                if (z) {
                    u75 u75Var = new u75(mxaVar.getContext(), i, mxaVar.c, null, null);
                    u75Var.V0(kl0.a(i).c(mxaVar.c));
                    u75Var.show();
                    return;
                }
                y65.b1(false, kl0.a(i).b());
                return;
            default:
                m0b m0bVar = (m0b) frameLayout;
                e eVar = m0bVar.i1;
                if (z) {
                    m0bVar.Z0(this.c, m0bVar.a1, eVar);
                    return;
                }
                eVar.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                qtb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
