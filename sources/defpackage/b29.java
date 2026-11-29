package defpackage;

import android.net.Uri;
public final class b29 implements rfc {
    public final byte a;
    public final i29 b;

    public b29(i29 i29Var, byte b) {
        this.a = b;
        this.b = i29Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        i29 i29Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (i29Var.getParentActivity() != null) {
                    m11.u(i29Var.getParentActivity(), str);
                    return;
                }
                return;
            default:
                Uri uri = (Uri) obj;
                w29 w29Var = i29Var.d;
                if (w29Var != null && !i29Var.isFinished) {
                    w29Var.d1(2131232120, nd6.M0(2131746166, null), null);
                    return;
                }
                return;
        }
    }
}
