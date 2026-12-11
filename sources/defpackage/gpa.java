package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gpa implements yma {
    public final era a;

    public gpa(era eraVar) {
        this.a = eraVar;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, ca7 ca7Var) {
        era eraVar = this.a;
        tx3.D0(eraVar.y1, ca7Var, eraVar.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.F1;
    }

    @Override
    public final void c(String str, boolean z) {
        era eraVar = this.a;
        e eVar = eraVar.y1;
        if (z) {
            vy0 i = zr8.i(eVar.getParentActivity(), false, 1, null);
            i.O = str;
            i.P = false;
            CharSequence[] charSequenceArr = {jh6.M0(2131747475, "Open"), jh6.M0(2131751726, "Copy")};
            hi hiVar = new hi(this, str, (byte) 13);
            i.L = charSequenceArr;
            i.K = hiVar;
            eVar.showDialog(i);
            return;
        }
        eraVar.c1(str);
    }
}
