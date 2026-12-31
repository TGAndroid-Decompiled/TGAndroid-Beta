package defpackage;

import android.view.View;
public final class oi1 implements yjf {
    public final byte a;
    public final ri1 b;

    public oi1(ri1 ri1Var, byte b) {
        this.a = b;
        this.b = ri1Var;
    }

    @Override
    public final void a(Object obj) {
        ibd ibdVar;
        byte b = this.a;
        ri1 ri1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof vxe) {
                    view.setBackgroundColor(ave.u0(ave.c5, ri1Var.b));
                    return;
                }
                return;
            default:
                if (view instanceof vxe) {
                    vxe vxeVar = (vxe) view;
                    if (vxeVar.K.a.b) {
                        ibdVar = null;
                    } else {
                        ibdVar = ri1Var.w;
                    }
                    vxeVar.setFallbackWallpaper(ibdVar);
                    return;
                }
                return;
        }
    }
}
