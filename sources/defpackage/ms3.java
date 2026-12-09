package defpackage;

import android.net.Uri;
public final class ms3 implements glc {
    public final byte a;
    public final qs3 b;

    public ms3(qs3 qs3Var, byte b) {
        this.a = b;
        this.b = qs3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        qs3 qs3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                ps3 ps3Var = qs3Var.n;
                if (ps3Var != null) {
                    ps3Var.setProgress(f.floatValue());
                    return;
                }
                return;
            case 1:
                Uri uri = (Uri) obj;
                if (qs3Var.c && qs3Var.r != null) {
                    qs3Var.n.b(2131624057, 3500, kh6.N0("VideoSavedHint"));
                    qs3Var.c = false;
                    qs3Var.d();
                    qs3Var.w = uri;
                    return;
                }
                return;
            default:
                Uri uri2 = (Uri) obj;
                qs3Var.c = false;
                qs3Var.d();
                ps3 ps3Var2 = qs3Var.n;
                if (ps3Var2 != null) {
                    ps3Var2.a();
                    qs3Var.n = null;
                }
                ps3 ps3Var3 = new ps3(qs3Var.getContext());
                qs3Var.n = ps3Var3;
                ps3Var3.b(2131624057, 2500, kh6.N0("PhotoSavedHint"));
                qs3Var.b.addView(qs3Var.n);
                qs3Var.w = uri2;
                return;
        }
    }
}
