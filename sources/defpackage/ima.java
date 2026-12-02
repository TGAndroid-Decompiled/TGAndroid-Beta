package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ima implements aka {
    public final foa a;

    public ima(foa foaVar) {
        this.a = foaVar;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, z77 z77Var) {
        foa foaVar = this.a;
        rw3.D0(foaVar.y1, z77Var, foaVar.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.F1;
    }

    @Override
    public final void c(String str, boolean z) {
        foa foaVar = this.a;
        e eVar = foaVar.y1;
        if (z) {
            yx0 i = zo8.i(eVar.getParentActivity(), false, 1, null);
            i.O = str;
            i.P = false;
            CharSequence[] charSequenceArr = {ue6.M0(2131747531, "Open"), ue6.M0(2131751724, "Copy")};
            nh nhVar = new nh(this, str, (byte) 13);
            i.L = charSequenceArr;
            i.K = nhVar;
            eVar.showDialog(i);
            return;
        }
        foaVar.Y0(str);
    }
}
