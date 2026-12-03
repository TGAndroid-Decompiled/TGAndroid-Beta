package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
public final class qj4 implements qka {
    public final rj4 a;

    public qj4(rj4 rj4Var) {
        this.a = rj4Var;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, u87 u87Var) {
        uj4 uj4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = uj4.t0;
        mx3.D0(uj4Var.M, u87Var, uj4Var.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.w.p0.x0();
    }

    @Override
    public final void c(String str, boolean z) {
        uj4 uj4Var = this.a.w;
        if (z) {
            ly0 i = op8.i(uj4Var.L, false, 1, null);
            i.O = str;
            i.P = false;
            wh whVar = new wh(this, str, (byte) 5);
            i.L = new CharSequence[]{qf6.M0(2131747531, null), qf6.M0(2131751724, null)};
            i.K = whVar;
            uj4Var.M.showDialog(i);
            return;
        }
        SpannableStringBuilder[] spannableStringBuilderArr = uj4.t0;
        uj4Var.g(str);
    }
}
