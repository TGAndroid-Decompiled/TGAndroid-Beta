package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
public final class gk4 implements fna {
    public final hk4 a;

    public gk4(hk4 hk4Var) {
        this.a = hk4Var;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, pa7 pa7Var) {
        kk4 kk4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = kk4.t0;
        wx3.D0(kk4Var.M, pa7Var, kk4Var.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.w.p0.x();
    }

    @Override
    public final void c(String str, boolean z) {
        kk4 kk4Var = this.a.w;
        if (z) {
            vy0 i = js8.i(kk4Var.L, false, 1, null);
            i.O = str;
            i.P = false;
            ii iiVar = new ii(this, str, (byte) 5);
            i.L = new CharSequence[]{kh6.M0(2131747483, null), kh6.M0(2131751725, null)};
            i.K = iiVar;
            kk4Var.M.showDialog(i);
            return;
        }
        SpannableStringBuilder[] spannableStringBuilderArr = kk4.t0;
        kk4Var.g(str);
    }
}
