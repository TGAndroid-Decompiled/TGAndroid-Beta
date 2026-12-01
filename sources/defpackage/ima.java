package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ima implements zja {
    public final eoa a;

    public ima(eoa eoaVar) {
        this.a = eoaVar;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, a87 a87Var) {
        eoa eoaVar = this.a;
        sw3.D0(eoaVar.y1, a87Var, eoaVar.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.F1;
    }

    @Override
    public final void c(String str, boolean z) {
        eoa eoaVar = this.a;
        e eVar = eoaVar.y1;
        if (z) {
            yx0 i = yo8.i(eVar.getParentActivity(), false, 1, null);
            i.O = str;
            i.P = false;
            CharSequence[] charSequenceArr = {ve6.M0(2131747536, "Open"), ve6.M0(2131751724, "Copy")};
            nh nhVar = new nh(this, str, (byte) 13);
            i.L = charSequenceArr;
            i.K = nhVar;
            eVar.showDialog(i);
            return;
        }
        eoaVar.Y0(str);
    }
}
