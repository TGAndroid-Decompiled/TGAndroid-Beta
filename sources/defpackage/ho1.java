package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
public final class ho1 implements Runnable {
    public final byte a;
    public final wx1 b;
    public final String c;

    public ho1(wx1 wx1Var, String str, byte b) {
        this.a = b;
        this.b = wx1Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                wx1 wx1Var = this.b;
                String str = this.c;
                wx1Var.getClass();
                if (str != null && str.length() != 0) {
                    wx1Var.getMessagesController().S4(str, wx1Var.f);
                    return;
                } else {
                    wx1Var.getSendMessagesHelper().q0(cpa.b("/start", wx1Var.p6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    return;
                }
            case 1:
                this.b.Ja(this.c);
                return;
            case 2:
                this.b.d9(this.c);
                return;
            case 3:
                this.b.Aa(this.c, false);
                return;
            case 4:
                wx1 wx1Var2 = this.b;
                String str2 = this.c;
                wx1Var2.getClass();
                wx1Var2.presentFragment(new kgd(str2));
                return;
            case 5:
                wx1 wx1Var3 = this.b;
                String str3 = this.c;
                String str4 = wx1Var3.getMessagesController().r4.V1.f;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                Activity parentActivity = wx1Var3.getParentActivity();
                k31.w(parentActivity, str4 + Uri.encode(str3), false);
                return;
            case 6:
                k31.u(this.b.getParentActivity(), "tel:".concat(this.c));
                return;
            case 7:
                wx1 wx1Var4 = this.b;
                cn.g(this.c);
                b61.b0(wx1Var4).i(uo6.M0(2131746860, null)).j();
                return;
            case 8:
                this.b.e9(this.c);
                return;
            case 9:
                k31.u(this.b.getParentActivity(), "tel:".concat(this.c));
                return;
            case 10:
                wx1 wx1Var5 = this.b;
                cn.g(this.c);
                b61.b0(wx1Var5).i(uo6.M0(2131746860, null)).j();
                return;
            default:
                k31.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
        }
    }
}
