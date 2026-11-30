package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
public final class jl1 implements Runnable {
    public final byte a;
    public final cv1 b;
    public final String c;

    public jl1(cv1 cv1Var, String str, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                cv1 cv1Var = this.b;
                String str = this.c;
                cv1Var.getClass();
                if (str != null && str.length() != 0) {
                    cv1Var.getMessagesController().M4(str, cv1Var.f);
                    return;
                } else {
                    cv1Var.getSendMessagesHelper().q0(iba.b("/start", cv1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    return;
                }
            case 1:
                this.b.Aa(this.c);
                return;
            case 2:
                this.b.U8(this.c);
                return;
            case 3:
                this.b.ra(this.c, false);
                return;
            case 4:
                cv1 cv1Var2 = this.b;
                String str2 = this.c;
                cv1Var2.getClass();
                cv1Var2.presentFragment(new kyc(str2));
                return;
            case 5:
                cv1 cv1Var3 = this.b;
                String str3 = this.c;
                String str4 = cv1Var3.getMessagesController().l4.P1.f;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                Activity parentActivity = cv1Var3.getParentActivity();
                n01.w(parentActivity, str4 + Uri.encode(str3), false);
                return;
            case 6:
                n01.u(this.b.getParentActivity(), "tel:".concat(this.c));
                return;
            case 7:
                cv1 cv1Var4 = this.b;
                hl.g(this.c);
                e31.b0(cv1Var4).i(xd6.M0(2131747014, null)).j();
                return;
            case 8:
                this.b.V8(this.c);
                return;
            case 9:
                n01.u(this.b.getParentActivity(), "tel:".concat(this.c));
                return;
            case 10:
                cv1 cv1Var5 = this.b;
                hl.g(this.c);
                e31.b0(cv1Var5).i(xd6.M0(2131747014, null)).j();
                return;
            default:
                n01.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
        }
    }
}
