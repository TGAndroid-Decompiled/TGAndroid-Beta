package defpackage;

import android.net.Uri;
public final class cs3 implements pic {
    public final byte a;
    public final gs3 b;

    public cs3(gs3 gs3Var, byte b) {
        this.a = b;
        this.b = gs3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        gs3 gs3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                fs3 fs3Var = gs3Var.n;
                if (fs3Var != null) {
                    fs3Var.setProgress(f.floatValue());
                    return;
                }
                return;
            case 1:
                Uri uri = (Uri) obj;
                if (gs3Var.c && gs3Var.r != null) {
                    gs3Var.n.b(2131624056, 3500, of6.N0("VideoSavedHint"));
                    gs3Var.c = false;
                    gs3Var.d();
                    gs3Var.w = uri;
                    return;
                }
                return;
            default:
                Uri uri2 = (Uri) obj;
                gs3Var.c = false;
                gs3Var.d();
                fs3 fs3Var2 = gs3Var.n;
                if (fs3Var2 != null) {
                    fs3Var2.a();
                    gs3Var.n = null;
                }
                fs3 fs3Var3 = new fs3(gs3Var.getContext());
                gs3Var.n = fs3Var3;
                fs3Var3.b(2131624056, 2500, of6.N0("PhotoSavedHint"));
                gs3Var.b.addView(gs3Var.n);
                gs3Var.w = uri2;
                return;
        }
    }
}
