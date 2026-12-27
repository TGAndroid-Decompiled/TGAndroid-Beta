package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
public final class kp4 implements txa {
    public final lp4 a;

    public kp4(lp4 lp4Var) {
        this.a = lp4Var;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, vh7 vh7Var) {
        op4 op4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = op4.w0;
        i24.E0(op4Var.P, vh7Var, op4Var.k0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.w.s0.z();
    }

    @Override
    public final void c(String str, boolean z) {
        op4 op4Var = this.a.w;
        if (z) {
            d01 j = g19.j(op4Var.O, false, 1, null);
            j.R = str;
            j.S = false;
            ij ijVar = new ij(this, str, (byte) 5);
            j.O = new CharSequence[]{qo6.M0(2131747382, null), qo6.M0(2131751690, null)};
            j.N = ijVar;
            op4Var.P.showDialog(j);
            return;
        }
        SpannableStringBuilder[] spannableStringBuilderArr = op4.w0;
        op4Var.g(str);
    }
}
