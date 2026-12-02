package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
public final class vi4 implements aka {
    public final wi4 a;

    public vi4(wi4 wi4Var) {
        this.a = wi4Var;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, z77 z77Var) {
        zi4 zi4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = zi4.t0;
        rw3.D0(zi4Var.M, z77Var, zi4Var.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.w.p0.j0();
    }

    @Override
    public final void c(String str, boolean z) {
        zi4 zi4Var = this.a.w;
        if (z) {
            yx0 i = zo8.i(zi4Var.L, false, 1, null);
            i.O = str;
            i.P = false;
            nh nhVar = new nh(this, str, (byte) 5);
            i.L = new CharSequence[]{ue6.M0(2131747531, null), ue6.M0(2131751724, null)};
            i.K = nhVar;
            zi4Var.M.showDialog(i);
            return;
        }
        SpannableStringBuilder[] spannableStringBuilderArr = zi4.t0;
        zi4Var.g(str);
    }
}
