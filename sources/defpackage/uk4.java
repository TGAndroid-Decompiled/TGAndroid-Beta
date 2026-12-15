package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
public final class uk4 implements koa {
    public final vk4 a;

    public uk4(vk4 vk4Var) {
        this.a = vk4Var;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, ab7 ab7Var) {
        yk4 yk4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = yk4.t0;
        jy3.D0(yk4Var.M, ab7Var, yk4Var.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.w.p0.u();
    }

    @Override
    public final void c(String str, boolean z) {
        yk4 yk4Var = this.a.w;
        if (z) {
            vy0 i = ct8.i(yk4Var.L, false, 1, null);
            i.O = str;
            i.P = false;
            ii iiVar = new ii(this, str, (byte) 5);
            i.L = new CharSequence[]{hi6.M0(2131747459, null), hi6.M0(2131751726, null)};
            i.K = iiVar;
            yk4Var.M.showDialog(i);
            return;
        }
        SpannableStringBuilder[] spannableStringBuilderArr = yk4.t0;
        yk4Var.g(str);
    }
}
