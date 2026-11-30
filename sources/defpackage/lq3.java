package defpackage;

import android.net.Uri;
public final class lq3 implements gfc {
    public final byte a;
    public final pq3 b;

    public lq3(pq3 pq3Var, byte b) {
        this.a = b;
        this.b = pq3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        pq3 pq3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                oq3 oq3Var = pq3Var.n;
                if (oq3Var != null) {
                    oq3Var.setProgress(f.floatValue());
                    return;
                }
                return;
            case 1:
                Uri uri = (Uri) obj;
                if (pq3Var.c && pq3Var.r != null) {
                    pq3Var.n.b(2131624056, 3500, sc6.N0("VideoSavedHint"));
                    pq3Var.c = false;
                    pq3Var.d();
                    pq3Var.w = uri;
                    return;
                }
                return;
            default:
                Uri uri2 = (Uri) obj;
                pq3Var.c = false;
                pq3Var.d();
                oq3 oq3Var2 = pq3Var.n;
                if (oq3Var2 != null) {
                    oq3Var2.a();
                    pq3Var.n = null;
                }
                oq3 oq3Var3 = new oq3(pq3Var.getContext());
                pq3Var.n = oq3Var3;
                oq3Var3.b(2131624056, 2500, sc6.N0("PhotoSavedHint"));
                pq3Var.b.addView(pq3Var.n);
                pq3Var.w = uri2;
                return;
        }
    }
}
