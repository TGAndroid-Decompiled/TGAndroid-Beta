package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class pqa implements hoa {
    public final nsa a;

    public pqa(nsa nsaVar) {
        this.a = nsaVar;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, xa7 xa7Var) {
        nsa nsaVar = this.a;
        hy3.D0(nsaVar.y1, xa7Var, nsaVar.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.F1;
    }

    @Override
    public final void c(String str, boolean z) {
        nsa nsaVar = this.a;
        e eVar = nsaVar.y1;
        if (z) {
            vy0 i = zs8.i(eVar.getParentActivity(), false, 1, null);
            i.O = str;
            i.P = false;
            CharSequence[] charSequenceArr = {fi6.M0(2131747459, "Open"), fi6.M0(2131751726, "Copy")};
            ii iiVar = new ii(this, str, (byte) 13);
            i.L = charSequenceArr;
            i.K = iiVar;
            eVar.showDialog(i);
            return;
        }
        nsaVar.c1(str);
    }
}
