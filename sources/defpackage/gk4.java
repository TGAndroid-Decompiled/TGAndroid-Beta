package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
public final class gk4 implements yma {
    public final hk4 a;

    public gk4(hk4 hk4Var) {
        this.a = hk4Var;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, ca7 ca7Var) {
        kk4 kk4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = kk4.t0;
        tx3.D0(kk4Var.M, ca7Var, kk4Var.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.w.p0.U();
    }

    @Override
    public final void c(String str, boolean z) {
        kk4 kk4Var = this.a.w;
        if (z) {
            vy0 i = zr8.i(kk4Var.L, false, 1, null);
            i.O = str;
            i.P = false;
            hi hiVar = new hi(this, str, (byte) 5);
            i.L = new CharSequence[]{jh6.M0(2131747475, null), jh6.M0(2131751726, null)};
            i.K = hiVar;
            kk4Var.M.showDialog(i);
            return;
        }
        SpannableStringBuilder[] spannableStringBuilderArr = kk4.t0;
        kk4Var.g(str);
    }
}
