package defpackage;

import android.net.Uri;
public final class is3 implements mkc {
    public final byte a;
    public final ms3 b;

    public is3(ms3 ms3Var, byte b) {
        this.a = b;
        this.b = ms3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ms3 ms3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                ls3 ls3Var = ms3Var.n;
                if (ls3Var != null) {
                    ls3Var.setProgress(f.floatValue());
                    return;
                }
                return;
            case 1:
                Uri uri = (Uri) obj;
                if (ms3Var.c && ms3Var.r != null) {
                    ms3Var.n.b(2131624057, 3500, fg6.N0("VideoSavedHint"));
                    ms3Var.c = false;
                    ms3Var.d();
                    ms3Var.w = uri;
                    return;
                }
                return;
            default:
                Uri uri2 = (Uri) obj;
                ms3Var.c = false;
                ms3Var.d();
                ls3 ls3Var2 = ms3Var.n;
                if (ls3Var2 != null) {
                    ls3Var2.a();
                    ms3Var.n = null;
                }
                ls3 ls3Var3 = new ls3(ms3Var.getContext());
                ms3Var.n = ls3Var3;
                ls3Var3.b(2131624057, 2500, fg6.N0("PhotoSavedHint"));
                ms3Var.b.addView(ms3Var.n);
                ms3Var.w = uri2;
                return;
        }
    }
}
