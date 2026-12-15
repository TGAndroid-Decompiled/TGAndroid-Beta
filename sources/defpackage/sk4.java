package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
public final class sk4 implements hoa {
    public final tk4 a;

    public sk4(tk4 tk4Var) {
        this.a = tk4Var;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, xa7 xa7Var) {
        wk4 wk4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = wk4.t0;
        hy3.D0(wk4Var.M, xa7Var, wk4Var.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.w.p0.u();
    }

    @Override
    public final void c(String str, boolean z) {
        wk4 wk4Var = this.a.w;
        if (z) {
            vy0 i = zs8.i(wk4Var.L, false, 1, null);
            i.O = str;
            i.P = false;
            ii iiVar = new ii(this, str, (byte) 5);
            i.L = new CharSequence[]{fi6.M0(2131747459, null), fi6.M0(2131751726, null)};
            i.K = iiVar;
            wk4Var.M.showDialog(i);
            return;
        }
        SpannableStringBuilder[] spannableStringBuilderArr = wk4.t0;
        wk4Var.g(str);
    }
}
