package defpackage;

import android.net.Uri;
public final class at3 implements xmc {
    public final byte a;
    public final et3 b;

    public at3(et3 et3Var, byte b) {
        this.a = b;
        this.b = et3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        et3 et3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                dt3 dt3Var = et3Var.n;
                if (dt3Var != null) {
                    dt3Var.setProgress(f.floatValue());
                    return;
                }
                return;
            case 1:
                Uri uri = (Uri) obj;
                if (et3Var.c && et3Var.r != null) {
                    et3Var.n.b(2131624057, 3500, hi6.N0("VideoSavedHint"));
                    et3Var.c = false;
                    et3Var.d();
                    et3Var.w = uri;
                    return;
                }
                return;
            default:
                Uri uri2 = (Uri) obj;
                et3Var.c = false;
                et3Var.d();
                dt3 dt3Var2 = et3Var.n;
                if (dt3Var2 != null) {
                    dt3Var2.a();
                    et3Var.n = null;
                }
                dt3 dt3Var3 = new dt3(et3Var.getContext());
                et3Var.n = dt3Var3;
                dt3Var3.b(2131624057, 2500, hi6.N0("PhotoSavedHint"));
                et3Var.b.addView(et3Var.n);
                et3Var.w = uri2;
                return;
        }
    }
}
