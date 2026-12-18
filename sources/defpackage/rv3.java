package defpackage;

import android.net.Uri;
public final class rv3 implements yvc {
    public final byte a;
    public final vv3 b;

    public rv3(vv3 vv3Var, byte b) {
        this.a = b;
        this.b = vv3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        vv3 vv3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                uv3 uv3Var = vv3Var.n;
                if (uv3Var != null) {
                    uv3Var.setProgress(f.floatValue());
                    return;
                }
                return;
            case 1:
                Uri uri = (Uri) obj;
                if (vv3Var.c && vv3Var.r != null) {
                    vv3Var.n.b(2131624071, 3500, on6.N0("VideoSavedHint"));
                    vv3Var.c = false;
                    vv3Var.d();
                    vv3Var.w = uri;
                    return;
                }
                return;
            default:
                Uri uri2 = (Uri) obj;
                vv3Var.c = false;
                vv3Var.d();
                uv3 uv3Var2 = vv3Var.n;
                if (uv3Var2 != null) {
                    uv3Var2.a();
                    vv3Var.n = null;
                }
                uv3 uv3Var3 = new uv3(vv3Var.getContext());
                vv3Var.n = uv3Var3;
                uv3Var3.b(2131624071, 2500, on6.N0("PhotoSavedHint"));
                vv3Var.b.addView(vv3Var.n);
                vv3Var.w = uri2;
                return;
        }
    }
}
