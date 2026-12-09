package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class pcb implements o7, kl7 {
    public final fdb a;

    public pcb(fdb fdbVar) {
        this.a = fdbVar;
    }

    @Override
    public final void a(String str) {
        fdb fdbVar = this.a;
        new ru5(fdbVar.getContext(), fdbVar.e2, null, fdbVar.H0).show();
    }

    @Override
    public final void k(int i) {
        String str;
        fdb fdbVar = this.a;
        e eVar = fdbVar.B1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = fdbVar.I1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + xi7.s1(fdbVar.a).P2 + "/addemoji/" + fdbVar.I1.set.short_name;
            } else {
                str = "https://" + xi7.s1(fdbVar.a).P2 + "/addstickers/" + fdbVar.I1.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                Context context = fdbVar.D1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = fdbVar.getContext();
                }
                scb scbVar = new scb(fdbVar, context, str2, str2, fdbVar.H0);
                if (eVar != null) {
                    eVar.showDialog(scbVar);
                    if (eVar instanceof kw1) {
                        boolean X7 = ((kw1) eVar).X7();
                        scbVar.g0 = X7;
                        scbVar.h = X7;
                        return;
                    }
                    return;
                }
                scbVar.show();
            } else if (i == 2) {
                try {
                    bm.g(str2);
                    new m41((FrameLayout) fdbVar.b, fdbVar.H0).k(false).j();
                } catch (Exception e) {
                    mf4.g(e, true);
                }
            } else if (i == 3) {
                if (fdbVar.H1) {
                    fdbVar.A0();
                } else {
                    fdbVar.C0();
                }
            } else if (i == 4) {
                kdb.c(fdbVar.I1.set, fdbVar.H0, fdbVar.getContext(), new u7b(fdbVar, (byte) 1));
            } else if (i == 5) {
                kdb.b(fdbVar.I1.set, fdbVar.H0, fdbVar.getContext(), new qcb(fdbVar, (byte) 2));
            }
        }
    }
}
