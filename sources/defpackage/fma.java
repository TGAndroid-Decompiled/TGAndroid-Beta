package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class fma implements wja {
    public final coa a;

    public fma(coa coaVar) {
        this.a = coaVar;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, z77 z77Var) {
        coa coaVar = this.a;
        rw3.D0(coaVar.y1, z77Var, coaVar.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.F1;
    }

    @Override
    public final void c(String str, boolean z) {
        coa coaVar = this.a;
        e eVar = coaVar.y1;
        if (z) {
            yx0 i = vo8.i(eVar.getParentActivity(), false, 1, null);
            i.O = str;
            i.P = false;
            CharSequence[] charSequenceArr = {ue6.M0(2131747536, "Open"), ue6.M0(2131751724, "Copy")};
            nh nhVar = new nh(this, str, (byte) 13);
            i.L = charSequenceArr;
            i.K = nhVar;
            eVar.showDialog(i);
            return;
        }
        coaVar.Y0(str);
    }
}
