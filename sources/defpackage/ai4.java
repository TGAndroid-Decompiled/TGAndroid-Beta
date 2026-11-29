package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
public final class ai4 implements vha {
    public final bi4 a;

    public ai4(bi4 bi4Var) {
        this.a = bi4Var;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, s67 s67Var) {
        fi4 fi4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = fi4.t0;
        nw3.J0(fi4Var.M, s67Var, fi4Var.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.w.p0.u();
    }

    @Override
    public final void c(String str, boolean z) {
        fi4 fi4Var = this.a.w;
        if (z) {
            my0 i = um8.i(fi4Var.L, false, 1, null);
            i.P = str;
            i.Q = false;
            oi oiVar = new oi(this, str, (byte) 5);
            i.M = new CharSequence[]{nd6.M0(2131747512, null), nd6.M0(2131751700, null)};
            i.L = oiVar;
            fi4Var.M.showDialog(i);
            return;
        }
        SpannableStringBuilder[] spannableStringBuilderArr = fi4.t0;
        fi4Var.g(str);
    }
}
