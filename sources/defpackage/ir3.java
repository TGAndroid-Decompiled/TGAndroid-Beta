package defpackage;

import android.net.Uri;
public final class ir3 implements phc {
    public final byte a;
    public final mr3 b;

    public ir3(mr3 mr3Var, byte b) {
        this.a = b;
        this.b = mr3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        mr3 mr3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                lr3 lr3Var = mr3Var.n;
                if (lr3Var != null) {
                    lr3Var.setProgress(f.floatValue());
                    return;
                }
                return;
            case 1:
                Uri uri = (Uri) obj;
                if (mr3Var.c && mr3Var.r != null) {
                    mr3Var.n.b(2131624056, 3500, ue6.N0("VideoSavedHint"));
                    mr3Var.c = false;
                    mr3Var.d();
                    mr3Var.w = uri;
                    return;
                }
                return;
            default:
                Uri uri2 = (Uri) obj;
                mr3Var.c = false;
                mr3Var.d();
                lr3 lr3Var2 = mr3Var.n;
                if (lr3Var2 != null) {
                    lr3Var2.a();
                    mr3Var.n = null;
                }
                lr3 lr3Var3 = new lr3(mr3Var.getContext());
                mr3Var.n = lr3Var3;
                lr3Var3.b(2131624056, 2500, ue6.N0("PhotoSavedHint"));
                mr3Var.b.addView(mr3Var.n);
                mr3Var.w = uri2;
                return;
        }
    }
}
