package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class vqa implements noa {
    public final tsa a;

    public vqa(tsa tsaVar) {
        this.a = tsaVar;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, db7 db7Var) {
        tsa tsaVar = this.a;
        ky3.D0(tsaVar.y1, db7Var, tsaVar.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.F1;
    }

    @Override
    public final void c(String str, boolean z) {
        tsa tsaVar = this.a;
        e eVar = tsaVar.y1;
        if (z) {
            vy0 i = ft8.i(eVar.getParentActivity(), false, 1, null);
            i.O = str;
            i.P = false;
            CharSequence[] charSequenceArr = {ki6.M0(2131747459, "Open"), ki6.M0(2131751726, "Copy")};
            ii iiVar = new ii(this, str, (byte) 13);
            i.L = charSequenceArr;
            i.K = iiVar;
            eVar.showDialog(i);
            return;
        }
        tsaVar.c1(str);
    }
}
