package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
public final class vk4 implements noa {
    public final wk4 a;

    public vk4(wk4 wk4Var) {
        this.a = wk4Var;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, db7 db7Var) {
        zk4 zk4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = zk4.t0;
        ky3.D0(zk4Var.M, db7Var, zk4Var.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.w.p0.u();
    }

    @Override
    public final void c(String str, boolean z) {
        zk4 zk4Var = this.a.w;
        if (z) {
            vy0 i = ft8.i(zk4Var.L, false, 1, null);
            i.O = str;
            i.P = false;
            ii iiVar = new ii(this, str, (byte) 5);
            i.L = new CharSequence[]{ki6.M0(2131747459, null), ki6.M0(2131751726, null)};
            i.K = iiVar;
            zk4Var.M.showDialog(i);
            return;
        }
        SpannableStringBuilder[] spannableStringBuilderArr = zk4.t0;
        zk4Var.g(str);
    }
}
