package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
public final class ck4 implements jma {
    public final dk4 a;

    public ck4(dk4 dk4Var) {
        this.a = dk4Var;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, k97 k97Var) {
        gk4 gk4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = gk4.t0;
        rx3.D0(gk4Var.M, k97Var, gk4Var.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.w.p0.v();
    }

    @Override
    public final void c(String str, boolean z) {
        gk4 gk4Var = this.a.w;
        if (z) {
            qy0 i = er8.i(gk4Var.L, false, 1, null);
            i.O = str;
            i.P = false;
            ci ciVar = new ci(this, str, (byte) 5);
            i.L = new CharSequence[]{fg6.M0(2131747492, null), fg6.M0(2131751725, null)};
            i.K = ciVar;
            gk4Var.M.showDialog(i);
            return;
        }
        SpannableStringBuilder[] spannableStringBuilderArr = gk4.t0;
        gk4Var.g(str);
    }
}
