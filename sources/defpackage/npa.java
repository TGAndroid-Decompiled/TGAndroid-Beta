package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class npa implements fna {
    public final kra a;

    public npa(kra kraVar) {
        this.a = kraVar;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, pa7 pa7Var) {
        kra kraVar = this.a;
        wx3.D0(kraVar.y1, pa7Var, kraVar.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.F1;
    }

    @Override
    public final void c(String str, boolean z) {
        kra kraVar = this.a;
        e eVar = kraVar.y1;
        if (z) {
            vy0 i = js8.i(eVar.getParentActivity(), false, 1, null);
            i.O = str;
            i.P = false;
            CharSequence[] charSequenceArr = {kh6.M0(2131747483, "Open"), kh6.M0(2131751725, "Copy")};
            ii iiVar = new ii(this, str, (byte) 13);
            i.L = charSequenceArr;
            i.K = iiVar;
            eVar.showDialog(i);
            return;
        }
        kraVar.c1(str);
    }
}
