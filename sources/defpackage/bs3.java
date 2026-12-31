package defpackage;

import android.net.Uri;
public final class bs3 implements yjf {
    public final byte a;
    public final fs3 b;

    public bs3(fs3 fs3Var, byte b) {
        this.a = b;
        this.b = fs3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        fs3 fs3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                es3 es3Var = fs3Var.n;
                if (es3Var != null) {
                    es3Var.setProgress(f.floatValue());
                    return;
                }
                return;
            case 1:
                Uri uri = (Uri) obj;
                if (fs3Var.c && fs3Var.r != null) {
                    fs3Var.n.b(2131624072, 3500, rf6.N0("VideoSavedHint"));
                    fs3Var.c = false;
                    fs3Var.d();
                    fs3Var.w = uri;
                    return;
                }
                return;
            default:
                Uri uri2 = (Uri) obj;
                fs3Var.c = false;
                fs3Var.d();
                es3 es3Var2 = fs3Var.n;
                if (es3Var2 != null) {
                    es3Var2.a();
                    fs3Var.n = null;
                }
                es3 es3Var3 = new es3(fs3Var.getContext());
                fs3Var.n = es3Var3;
                es3Var3.b(2131624072, 2500, rf6.N0("PhotoSavedHint"));
                fs3Var.b.addView(fs3Var.n);
                fs3Var.w = uri2;
                return;
        }
    }
}
