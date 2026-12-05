package defpackage;

import android.net.Uri;
public final class es3 implements fkc {
    public final byte a;
    public final is3 b;

    public es3(is3 is3Var, byte b) {
        this.a = b;
        this.b = is3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        is3 is3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                hs3 hs3Var = is3Var.n;
                if (hs3Var != null) {
                    hs3Var.setProgress(f.floatValue());
                    return;
                }
                return;
            case 1:
                Uri uri = (Uri) obj;
                if (is3Var.c && is3Var.r != null) {
                    is3Var.n.b(2131624056, 3500, ag6.N0("VideoSavedHint"));
                    is3Var.c = false;
                    is3Var.d();
                    is3Var.w = uri;
                    return;
                }
                return;
            default:
                Uri uri2 = (Uri) obj;
                is3Var.c = false;
                is3Var.d();
                hs3 hs3Var2 = is3Var.n;
                if (hs3Var2 != null) {
                    hs3Var2.a();
                    is3Var.n = null;
                }
                hs3 hs3Var3 = new hs3(is3Var.getContext());
                is3Var.n = hs3Var3;
                hs3Var3.b(2131624056, 2500, ag6.N0("PhotoSavedHint"));
                is3Var.b.addView(is3Var.n);
                is3Var.w = uri2;
                return;
        }
    }
}
