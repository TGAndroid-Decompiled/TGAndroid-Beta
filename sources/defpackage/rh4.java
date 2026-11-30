package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
public final class rh4 implements oha {
    public final sh4 a;

    public rh4(sh4 sh4Var) {
        this.a = sh4Var;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, y57 y57Var) {
        vh4 vh4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = vh4.t0;
        rv3.J0(vh4Var.M, y57Var, vh4Var.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.w.p0.u();
    }

    @Override
    public final void c(String str, boolean z) {
        vh4 vh4Var = this.a.w;
        if (z) {
            nx0 i = km8.i(vh4Var.L, false, 1, null);
            i.P = str;
            i.Q = false;
            nh nhVar = new nh(this, str, (byte) 5);
            i.M = new CharSequence[]{sc6.M0(2131747536, null), sc6.M0(2131751724, null)};
            i.L = nhVar;
            vh4Var.M.showDialog(i);
            return;
        }
        SpannableStringBuilder[] spannableStringBuilderArr = vh4.t0;
        vh4Var.g(str);
    }
}
