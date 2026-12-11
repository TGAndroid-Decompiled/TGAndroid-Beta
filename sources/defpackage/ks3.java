package defpackage;

import android.net.Uri;
public final class ks3 implements xkc {
    public final byte a;
    public final os3 b;

    public ks3(os3 os3Var, byte b) {
        this.a = b;
        this.b = os3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        os3 os3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                ns3 ns3Var = os3Var.n;
                if (ns3Var != null) {
                    ns3Var.setProgress(f.floatValue());
                    return;
                }
                return;
            case 1:
                Uri uri = (Uri) obj;
                if (os3Var.c && os3Var.r != null) {
                    os3Var.n.b(2131624057, 3500, jh6.N0("VideoSavedHint"));
                    os3Var.c = false;
                    os3Var.d();
                    os3Var.w = uri;
                    return;
                }
                return;
            default:
                Uri uri2 = (Uri) obj;
                os3Var.c = false;
                os3Var.d();
                ns3 ns3Var2 = os3Var.n;
                if (ns3Var2 != null) {
                    ns3Var2.a();
                    os3Var.n = null;
                }
                ns3 ns3Var3 = new ns3(os3Var.getContext());
                os3Var.n = ns3Var3;
                ns3Var3.b(2131624057, 2500, jh6.N0("PhotoSavedHint"));
                os3Var.b.addView(os3Var.n);
                os3Var.w = uri2;
                return;
        }
    }
}
