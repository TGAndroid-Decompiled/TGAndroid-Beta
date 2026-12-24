package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
public final class sp4 implements cya {
    public final tp4 a;

    public sp4(tp4 tp4Var) {
        this.a = tp4Var;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, fi7 fi7Var) {
        xp4 xp4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = xp4.w0;
        n24.E0(xp4Var.P, fi7Var, xp4Var.k0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.w.s0.r();
    }

    @Override
    public final void c(String str, boolean z) {
        xp4 xp4Var = this.a.w;
        if (z) {
            i01 j = j19.j(xp4Var.O, false, 1, null);
            j.R = str;
            j.S = false;
            jj jjVar = new jj(this, str, (byte) 5);
            j.O = new CharSequence[]{xo6.M0(2131747379, null), xo6.M0(2131751690, null)};
            j.N = jjVar;
            xp4Var.P.showDialog(j);
            return;
        }
        SpannableStringBuilder[] spannableStringBuilderArr = xp4.w0;
        xp4Var.g(str);
    }
}
