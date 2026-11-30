package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class cla implements uia {
    public final yma a;

    public cla(yma ymaVar) {
        this.a = ymaVar;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, a77 a77Var) {
        yma ymaVar = this.a;
        uv3.J0(ymaVar.y1, a77Var, ymaVar.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.F1;
    }

    @Override
    public final void c(String str, boolean z) {
        yma ymaVar = this.a;
        e eVar = ymaVar.y1;
        if (z) {
            nx0 i = tn8.i(eVar.getParentActivity(), false, 1, null);
            i.P = str;
            i.Q = false;
            CharSequence[] charSequenceArr = {xd6.M0(2131747536, "Open"), xd6.M0(2131751724, "Copy")};
            oh ohVar = new oh(this, str, (byte) 13);
            i.M = charSequenceArr;
            i.L = ohVar;
            eVar.showDialog(i);
            return;
        }
        ymaVar.Y0(str);
    }
}
