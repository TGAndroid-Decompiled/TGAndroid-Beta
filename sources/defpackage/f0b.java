package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class f0b implements cya {
    public final a2b a;

    public f0b(a2b a2bVar) {
        this.a = a2bVar;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, fi7 fi7Var) {
        a2b a2bVar = this.a;
        n24.E0(a2bVar.k1, fi7Var, a2bVar.g1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.r1;
    }

    @Override
    public final void c(String str, boolean z) {
        a2b a2bVar = this.a;
        e eVar = a2bVar.k1;
        if (z) {
            i01 j = j19.j(eVar.getParentActivity(), false, 1, null);
            j.R = str;
            j.S = false;
            CharSequence[] charSequenceArr = {xo6.M0(2131747379, "Open"), xo6.M0(2131751690, "Copy")};
            jj jjVar = new jj(this, str, (byte) 13);
            j.O = charSequenceArr;
            j.N = jjVar;
            eVar.showDialog(j);
            return;
        }
        a2bVar.e1(str);
    }
}
