package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class dka implements vha {
    public final zla a;

    public dka(zla zlaVar) {
        this.a = zlaVar;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, s67 s67Var) {
        zla zlaVar = this.a;
        nw3.J0(zlaVar.y1, s67Var, zlaVar.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.F1;
    }

    @Override
    public final void c(String str, boolean z) {
        zla zlaVar = this.a;
        e eVar = zlaVar.y1;
        if (z) {
            my0 i = um8.i(eVar.getParentActivity(), false, 1, null);
            i.P = str;
            i.Q = false;
            CharSequence[] charSequenceArr = {nd6.M0(2131747512, "Open"), nd6.M0(2131751700, "Copy")};
            oi oiVar = new oi(this, str, (byte) 13);
            i.M = charSequenceArr;
            i.L = oiVar;
            eVar.showDialog(i);
            return;
        }
        zlaVar.Y0(str);
    }
}
