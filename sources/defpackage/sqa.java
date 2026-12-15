package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class sqa implements koa {
    public final qsa a;

    public sqa(qsa qsaVar) {
        this.a = qsaVar;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, ab7 ab7Var) {
        qsa qsaVar = this.a;
        jy3.D0(qsaVar.y1, ab7Var, qsaVar.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.F1;
    }

    @Override
    public final void c(String str, boolean z) {
        qsa qsaVar = this.a;
        e eVar = qsaVar.y1;
        if (z) {
            vy0 i = ct8.i(eVar.getParentActivity(), false, 1, null);
            i.O = str;
            i.P = false;
            CharSequence[] charSequenceArr = {hi6.M0(2131747459, "Open"), hi6.M0(2131751726, "Copy")};
            ii iiVar = new ii(this, str, (byte) 13);
            i.L = charSequenceArr;
            i.K = iiVar;
            eVar.showDialog(i);
            return;
        }
        qsaVar.c1(str);
    }
}
