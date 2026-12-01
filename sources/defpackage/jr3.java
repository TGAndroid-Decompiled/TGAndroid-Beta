package defpackage;

import android.net.Uri;
public final class jr3 implements shc {
    public final byte a;
    public final nr3 b;

    public jr3(nr3 nr3Var, byte b) {
        this.a = b;
        this.b = nr3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        nr3 nr3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                mr3 mr3Var = nr3Var.n;
                if (mr3Var != null) {
                    mr3Var.setProgress(f.floatValue());
                    return;
                }
                return;
            case 1:
                Uri uri = (Uri) obj;
                if (nr3Var.c && nr3Var.r != null) {
                    nr3Var.n.b(2131624056, 3500, ve6.N0("VideoSavedHint"));
                    nr3Var.c = false;
                    nr3Var.d();
                    nr3Var.w = uri;
                    return;
                }
                return;
            default:
                Uri uri2 = (Uri) obj;
                nr3Var.c = false;
                nr3Var.d();
                mr3 mr3Var2 = nr3Var.n;
                if (mr3Var2 != null) {
                    mr3Var2.a();
                    nr3Var.n = null;
                }
                mr3 mr3Var3 = new mr3(nr3Var.getContext());
                nr3Var.n = mr3Var3;
                mr3Var3.b(2131624056, 2500, ve6.N0("PhotoSavedHint"));
                nr3Var.b.addView(nr3Var.n);
                nr3Var.w = uri2;
                return;
        }
    }
}
