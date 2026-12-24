package defpackage;

import android.net.Uri;
public final class et3 implements cqc {
    public final byte a;
    public final it3 b;

    public et3(it3 it3Var, byte b) {
        this.a = b;
        this.b = it3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        it3 it3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                ht3 ht3Var = it3Var.n;
                if (ht3Var != null) {
                    ht3Var.setProgress(f.floatValue());
                    return;
                }
                return;
            case 1:
                Uri uri = (Uri) obj;
                if (it3Var.c && it3Var.r != null) {
                    it3Var.n.b(2131624058, 3500, wi6.N0("VideoSavedHint"));
                    it3Var.c = false;
                    it3Var.d();
                    it3Var.w = uri;
                    return;
                }
                return;
            default:
                Uri uri2 = (Uri) obj;
                it3Var.c = false;
                it3Var.d();
                ht3 ht3Var2 = it3Var.n;
                if (ht3Var2 != null) {
                    ht3Var2.a();
                    it3Var.n = null;
                }
                ht3 ht3Var3 = new ht3(it3Var.getContext());
                it3Var.n = ht3Var3;
                ht3Var3.b(2131624058, 2500, wi6.N0("PhotoSavedHint"));
                it3Var.b.addView(it3Var.n);
                it3Var.w = uri2;
                return;
        }
    }
}
