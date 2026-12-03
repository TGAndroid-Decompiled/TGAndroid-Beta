package defpackage;

import android.net.Uri;
public final class ds3 implements qic {
    public final byte a;
    public final hs3 b;

    public ds3(hs3 hs3Var, byte b) {
        this.a = b;
        this.b = hs3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        hs3 hs3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                gs3 gs3Var = hs3Var.n;
                if (gs3Var != null) {
                    gs3Var.setProgress(f.floatValue());
                    return;
                }
                return;
            case 1:
                Uri uri = (Uri) obj;
                if (hs3Var.c && hs3Var.r != null) {
                    hs3Var.n.b(2131624056, 3500, qf6.N0("VideoSavedHint"));
                    hs3Var.c = false;
                    hs3Var.d();
                    hs3Var.w = uri;
                    return;
                }
                return;
            default:
                Uri uri2 = (Uri) obj;
                hs3Var.c = false;
                hs3Var.d();
                gs3 gs3Var2 = hs3Var.n;
                if (gs3Var2 != null) {
                    gs3Var2.a();
                    hs3Var.n = null;
                }
                gs3 gs3Var3 = new gs3(hs3Var.getContext());
                hs3Var.n = gs3Var3;
                gs3Var3.b(2131624056, 2500, qf6.N0("PhotoSavedHint"));
                hs3Var.b.addView(hs3Var.n);
                hs3Var.w = uri2;
                return;
        }
    }
}
