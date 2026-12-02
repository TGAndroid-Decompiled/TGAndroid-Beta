package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
public final class qj4 implements qka {
    public final rj4 a;

    public qj4(rj4 rj4Var) {
        this.a = rj4Var;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, t87 t87Var) {
        uj4 uj4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = uj4.t0;
        lx3.D0(uj4Var.M, t87Var, uj4Var.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.w.p0.x0();
    }

    @Override
    public final void c(String str, boolean z) {
        uj4 uj4Var = this.a.w;
        if (z) {
            ky0 i = op8.i(uj4Var.L, false, 1, null);
            i.O = str;
            i.P = false;
            vh vhVar = new vh(this, str, (byte) 5);
            i.L = new CharSequence[]{pf6.M0(2131747531, null), pf6.M0(2131751724, null)};
            i.K = vhVar;
            uj4Var.M.showDialog(i);
            return;
        }
        SpannableStringBuilder[] spannableStringBuilderArr = uj4.t0;
        uj4Var.g(str);
    }
}
