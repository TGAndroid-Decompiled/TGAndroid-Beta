package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class nnb implements o7, ys7 {
    public final bob a;

    public nnb(bob bobVar) {
        this.a = bobVar;
    }

    @Override
    public final void a(String str) {
        bob bobVar = this.a;
        new i16(bobVar.getContext(), bobVar.h2, null, bobVar.K0).show();
    }

    @Override
    public final void l(int i) {
        String str;
        bob bobVar = this.a;
        e eVar = bobVar.E1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = bobVar.L1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + kq7.w1(bobVar.a).S2 + "/addemoji/" + bobVar.L1.set.short_name;
            } else {
                str = "https://" + kq7.w1(bobVar.a).S2 + "/addstickers/" + bobVar.L1.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                Context context = bobVar.G1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = bobVar.getContext();
                }
                pnb pnbVar = new pnb(bobVar, context, str2, str2, bobVar.K0);
                if (eVar != null) {
                    eVar.showDialog(pnbVar);
                    if (eVar instanceof rx1) {
                        boolean g8 = ((rx1) eVar).g8();
                        pnbVar.j0 = g8;
                        pnbVar.h = g8;
                        return;
                    }
                    return;
                }
                pnbVar.show();
            } else if (i == 2) {
                try {
                    an.g(str2);
                    new x51((FrameLayout) bobVar.b, bobVar.K0).k(false).j();
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            } else if (i == 3) {
                if (bobVar.K1) {
                    bobVar.B0();
                } else {
                    bobVar.D0();
                }
            } else if (i == 4) {
                gob.c(bobVar.L1.set, bobVar.K0, bobVar.getContext(), new sib(bobVar, (byte) 1));
            } else if (i == 5) {
                gob.b(bobVar.L1.set, bobVar.K0, bobVar.getContext(), new onb(bobVar, (byte) 2));
            }
        }
    }
}
