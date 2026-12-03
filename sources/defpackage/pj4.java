package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
public final class pj4 implements pka {
    public final qj4 a;

    public pj4(qj4 qj4Var) {
        this.a = qj4Var;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, s87 s87Var) {
        tj4 tj4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = tj4.t0;
        lx3.D0(tj4Var.M, s87Var, tj4Var.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.w.p0.x0();
    }

    @Override
    public final void c(String str, boolean z) {
        tj4 tj4Var = this.a.w;
        if (z) {
            ky0 i = np8.i(tj4Var.L, false, 1, null);
            i.O = str;
            i.P = false;
            vh vhVar = new vh(this, str, (byte) 5);
            i.L = new CharSequence[]{of6.M0(2131747531, null), of6.M0(2131751724, null)};
            i.K = vhVar;
            tj4Var.M.showDialog(i);
            return;
        }
        SpannableStringBuilder[] spannableStringBuilderArr = tj4.t0;
        tj4Var.g(str);
    }
}
