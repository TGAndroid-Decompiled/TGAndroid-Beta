package defpackage;

import android.net.Uri;
public final class oq3 implements ngc {
    public final byte a;
    public final sq3 b;

    public oq3(sq3 sq3Var, byte b) {
        this.a = b;
        this.b = sq3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        sq3 sq3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                rq3 rq3Var = sq3Var.n;
                if (rq3Var != null) {
                    rq3Var.setProgress(f.floatValue());
                    return;
                }
                return;
            case 1:
                Uri uri = (Uri) obj;
                if (sq3Var.c && sq3Var.r != null) {
                    sq3Var.n.b(2131624056, 3500, xd6.N0("VideoSavedHint"));
                    sq3Var.c = false;
                    sq3Var.d();
                    sq3Var.w = uri;
                    return;
                }
                return;
            default:
                Uri uri2 = (Uri) obj;
                sq3Var.c = false;
                sq3Var.d();
                rq3 rq3Var2 = sq3Var.n;
                if (rq3Var2 != null) {
                    rq3Var2.a();
                    sq3Var.n = null;
                }
                rq3 rq3Var3 = new rq3(sq3Var.getContext());
                sq3Var.n = rq3Var3;
                rq3Var3.b(2131624056, 2500, xd6.N0("PhotoSavedHint"));
                sq3Var.b.addView(sq3Var.n);
                sq3Var.w = uri2;
                return;
        }
    }
}
