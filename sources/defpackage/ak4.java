package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
public final class ak4 implements xla {
    public final bk4 a;

    public ak4(bk4 bk4Var) {
        this.a = bk4Var;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, e97 e97Var) {
        ek4 ek4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = ek4.t0;
        nx3.D0(ek4Var.M, e97Var, ek4Var.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.w.p0.A0();
    }

    @Override
    public final void c(String str, boolean z) {
        ek4 ek4Var = this.a.w;
        if (z) {
            ly0 i = xq8.i(ek4Var.L, false, 1, null);
            i.O = str;
            i.P = false;
            wh whVar = new wh(this, str, (byte) 5);
            i.L = new CharSequence[]{ag6.M0(2131747491, null), ag6.M0(2131751724, null)};
            i.K = whVar;
            ek4Var.M.showDialog(i);
            return;
        }
        SpannableStringBuilder[] spannableStringBuilderArr = ek4.t0;
        ek4Var.g(str);
    }
}
