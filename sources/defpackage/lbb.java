package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class lbb implements n7, yj7 {
    public final zbb a;

    public lbb(zbb zbbVar) {
        this.a = zbbVar;
    }

    @Override
    public final void a(String str) {
        zbb zbbVar = this.a;
        new gt5(zbbVar.getContext(), zbbVar.e2, null, zbbVar.H0).show();
    }

    @Override
    public final void h(int i) {
        String str;
        zbb zbbVar = this.a;
        e eVar = zbbVar.B1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = zbbVar.I1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + kh7.s1(zbbVar.a).P2 + "/addemoji/" + zbbVar.I1.set.short_name;
            } else {
                str = "https://" + kh7.s1(zbbVar.a).P2 + "/addstickers/" + zbbVar.I1.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                Context context = zbbVar.D1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = zbbVar.getContext();
                }
                nbb nbbVar = new nbb(zbbVar, context, str2, str2, zbbVar.H0);
                if (eVar != null) {
                    eVar.showDialog(nbbVar);
                    if (eVar instanceof bw1) {
                        boolean X7 = ((bw1) eVar).X7();
                        nbbVar.g0 = X7;
                        nbbVar.h = X7;
                        return;
                    }
                    return;
                }
                nbbVar.show();
            } else if (i == 2) {
                try {
                    pl.g(str2);
                    new c41((FrameLayout) zbbVar.b, zbbVar.H0).k(false).j();
                } catch (Exception e) {
                    ef4.g(e, true);
                }
            } else if (i == 3) {
                if (zbbVar.H1) {
                    zbbVar.A0();
                } else {
                    zbbVar.C0();
                }
            } else if (i == 4) {
                ecb.c(zbbVar.I1.set, zbbVar.H0, zbbVar.getContext(), new o6b(zbbVar, (byte) 1));
            } else if (i == 5) {
                ecb.b(zbbVar.I1.set, zbbVar.H0, zbbVar.getContext(), new mbb(zbbVar, (byte) 2));
            }
        }
    }
}
