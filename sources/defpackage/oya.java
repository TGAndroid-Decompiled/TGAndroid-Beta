package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class oya implements lwa {
    public final m0b a;

    public oya(m0b m0bVar) {
        this.a = m0bVar;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, ug7 ug7Var) {
        m0b m0bVar = this.a;
        f14.D0(m0bVar.i1, ug7Var, m0bVar.e1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.p1;
    }

    @Override
    public final void c(String str, boolean z) {
        m0b m0bVar = this.a;
        e eVar = m0bVar.i1;
        if (z) {
            jz0 i = wz8.i(eVar.getParentActivity(), false, 1, null);
            i.R = str;
            i.S = false;
            CharSequence[] charSequenceArr = {on6.M0(2131747423, "Open"), on6.M0(2131751726, "Copy")};
            ji jiVar = new ji(this, str, (byte) 13);
            i.O = charSequenceArr;
            i.N = jiVar;
            eVar.showDialog(i);
            return;
        }
        m0bVar.d1(str);
    }
}
