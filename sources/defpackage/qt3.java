package defpackage;

import android.net.Uri;
public final class qt3 implements d8f {
    public final byte a;
    public final ut3 b;

    public qt3(ut3 ut3Var, byte b) {
        this.a = b;
        this.b = ut3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ut3 ut3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                tt3 tt3Var = ut3Var.n;
                if (tt3Var != null) {
                    tt3Var.setProgress(f.floatValue());
                    return;
                }
                return;
            case 1:
                Uri uri = (Uri) obj;
                if (ut3Var.c && ut3Var.r != null) {
                    ut3Var.n.b(2131624072, 3500, ki6.N0("VideoSavedHint"));
                    ut3Var.c = false;
                    ut3Var.d();
                    ut3Var.w = uri;
                    return;
                }
                return;
            default:
                Uri uri2 = (Uri) obj;
                ut3Var.c = false;
                ut3Var.d();
                tt3 tt3Var2 = ut3Var.n;
                if (tt3Var2 != null) {
                    tt3Var2.a();
                    ut3Var.n = null;
                }
                tt3 tt3Var3 = new tt3(ut3Var.getContext());
                ut3Var.n = tt3Var3;
                tt3Var3.b(2131624072, 2500, ki6.N0("PhotoSavedHint"));
                ut3Var.b.addView(ut3Var.n);
                ut3Var.w = uri2;
                return;
        }
    }
}
