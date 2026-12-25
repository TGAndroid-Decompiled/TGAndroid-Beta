package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
public final class qp4 implements bxa {
    public final rp4 a;

    public qp4(rp4 rp4Var) {
        this.a = rp4Var;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, qh7 qh7Var) {
        vp4 vp4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = vp4.w0;
        l24.E0(vp4Var.P, qh7Var, vp4Var.k0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.w.s0.r();
    }

    @Override
    public final void c(String str, boolean z) {
        vp4 vp4Var = this.a.w;
        if (z) {
            h01 j = k09.j(vp4Var.O, false, 1, null);
            j.R = str;
            j.S = false;
            jj jjVar = new jj(this, str, (byte) 5);
            j.O = new CharSequence[]{uo6.M0(2131747382, null), uo6.M0(2131751690, null)};
            j.N = jjVar;
            vp4Var.P.showDialog(j);
            return;
        }
        SpannableStringBuilder[] spannableStringBuilderArr = vp4.w0;
        vp4Var.g(str);
    }
}
