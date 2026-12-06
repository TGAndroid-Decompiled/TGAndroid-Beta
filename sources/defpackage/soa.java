package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class soa implements jma {
    public final oqa a;

    public soa(oqa oqaVar) {
        this.a = oqaVar;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, k97 k97Var) {
        oqa oqaVar = this.a;
        rx3.D0(oqaVar.y1, k97Var, oqaVar.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.F1;
    }

    @Override
    public final void c(String str, boolean z) {
        oqa oqaVar = this.a;
        e eVar = oqaVar.y1;
        if (z) {
            qy0 i = er8.i(eVar.getParentActivity(), false, 1, null);
            i.O = str;
            i.P = false;
            CharSequence[] charSequenceArr = {fg6.M0(2131747492, "Open"), fg6.M0(2131751725, "Copy")};
            ci ciVar = new ci(this, str, (byte) 13);
            i.L = charSequenceArr;
            i.K = ciVar;
            eVar.showDialog(i);
            return;
        }
        oqaVar.c1(str);
    }
}
