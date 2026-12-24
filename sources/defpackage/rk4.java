package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
public final class rk4 implements lqa {
    public final sk4 a;

    public rk4(sk4 sk4Var) {
        this.a = sk4Var;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, fc7 fc7Var) {
        vk4 vk4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = vk4.t0;
        ly3.E0(vk4Var.M, fc7Var, vk4Var.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.w.p0.m();
    }

    @Override
    public final void c(String str, boolean z) {
        vk4 vk4Var = this.a.w;
        if (z) {
            ry0 j = vu8.j(vk4Var.L, false, 1, null);
            j.O = str;
            j.P = false;
            ii iiVar = new ii(this, str, (byte) 5);
            j.L = new CharSequence[]{wi6.M0(2131747410, null), wi6.M0(2131751723, null)};
            j.K = iiVar;
            vk4Var.M.showDialog(j);
            return;
        }
        SpannableStringBuilder[] spannableStringBuilderArr = vk4.t0;
        vk4Var.g(str);
    }
}
