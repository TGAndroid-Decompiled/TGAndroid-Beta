package defpackage;

import android.net.Uri;
public final class sw3 implements qhe {
    public final byte a;
    public final ww3 b;

    public sw3(ww3 ww3Var, byte b) {
        this.a = b;
        this.b = ww3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ww3 ww3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                vw3 vw3Var = ww3Var.n;
                if (vw3Var != null) {
                    vw3Var.setProgress(f.floatValue());
                    return;
                }
                return;
            case 1:
                Uri uri = (Uri) obj;
                if (ww3Var.c && ww3Var.r != null) {
                    ww3Var.n.b(2131624072, 3500, qo6.N0("VideoSavedHint"));
                    ww3Var.c = false;
                    ww3Var.d();
                    ww3Var.w = uri;
                    return;
                }
                return;
            default:
                Uri uri2 = (Uri) obj;
                ww3Var.c = false;
                ww3Var.d();
                vw3 vw3Var2 = ww3Var.n;
                if (vw3Var2 != null) {
                    vw3Var2.a();
                    ww3Var.n = null;
                }
                vw3 vw3Var3 = new vw3(ww3Var.getContext());
                ww3Var.n = vw3Var3;
                vw3Var3.b(2131624072, 2500, qo6.N0("PhotoSavedHint"));
                ww3Var.b.addView(ww3Var.n);
                ww3Var.w = uri2;
                return;
        }
    }
}
