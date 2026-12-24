package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class c6 extends g6 {
    public final byte d = 0;
    public final FrameLayout e;

    public c6(vo3 vo3Var, Context context, vq4 vq4Var) {
        super(context, null, vq4Var);
        this.e = vo3Var;
    }

    @Override
    public final void e(os9 os9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.e(os9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((p40) frameLayout).J0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * cn.M(-11.0f));
                    return;
                }
                return;
            default:
                super.e(os9Var);
                ((vo3) frameLayout).invalidate();
                return;
        }
    }

    public c6(p40 p40Var, Context context, h8c h8cVar, vq4 vq4Var) {
        super(context, h8cVar, vq4Var);
        this.e = p40Var;
    }
}
