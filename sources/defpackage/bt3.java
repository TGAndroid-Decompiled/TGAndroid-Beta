package defpackage;

import android.net.Uri;
public final class bt3 implements zmc {
    public final byte a;
    public final ft3 b;

    public bt3(ft3 ft3Var, byte b) {
        this.a = b;
        this.b = ft3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ft3 ft3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                et3 et3Var = ft3Var.n;
                if (et3Var != null) {
                    et3Var.setProgress(f.floatValue());
                    return;
                }
                return;
            case 1:
                Uri uri = (Uri) obj;
                if (ft3Var.c && ft3Var.r != null) {
                    ft3Var.n.b(2131624057, 3500, ii6.N0("VideoSavedHint"));
                    ft3Var.c = false;
                    ft3Var.d();
                    ft3Var.w = uri;
                    return;
                }
                return;
            default:
                Uri uri2 = (Uri) obj;
                ft3Var.c = false;
                ft3Var.d();
                et3 et3Var2 = ft3Var.n;
                if (et3Var2 != null) {
                    et3Var2.a();
                    ft3Var.n = null;
                }
                et3 et3Var3 = new et3(ft3Var.getContext());
                ft3Var.n = et3Var3;
                et3Var3.b(2131624057, 2500, ii6.N0("PhotoSavedHint"));
                ft3Var.b.addView(ft3Var.n);
                ft3Var.w = uri2;
                return;
        }
    }
}
