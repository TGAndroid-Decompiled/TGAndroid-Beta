package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
public final class lo4 implements lwa {
    public final mo4 a;

    public lo4(mo4 mo4Var) {
        this.a = mo4Var;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, ug7 ug7Var) {
        po4 po4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = po4.w0;
        f14.D0(po4Var.P, ug7Var, po4Var.k0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.w.s0.k();
    }

    @Override
    public final void c(String str, boolean z) {
        po4 po4Var = this.a.w;
        if (z) {
            jz0 i = wz8.i(po4Var.O, false, 1, null);
            i.R = str;
            i.S = false;
            ji jiVar = new ji(this, str, (byte) 5);
            i.O = new CharSequence[]{on6.M0(2131747423, null), on6.M0(2131751726, null)};
            i.N = jiVar;
            po4Var.P.showDialog(i);
            return;
        }
        SpannableStringBuilder[] spannableStringBuilderArr = po4.w0;
        po4Var.g(str);
    }
}
