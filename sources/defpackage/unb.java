package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class unb implements o7, ct7 {
    public final iob a;

    public unb(iob iobVar) {
        this.a = iobVar;
    }

    @Override
    public final void a(String str) {
        iob iobVar = this.a;
        new q16(iobVar.getContext(), iobVar.h2, null, iobVar.K0).show();
    }

    @Override
    public final void h(int i) {
        String str;
        iob iobVar = this.a;
        e eVar = iobVar.E1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = iobVar.L1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + pq7.v1(iobVar.a).S2 + "/addemoji/" + iobVar.L1.set.short_name;
            } else {
                str = "https://" + pq7.v1(iobVar.a).S2 + "/addstickers/" + iobVar.L1.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                Context context = iobVar.G1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = iobVar.getContext();
                }
                wnb wnbVar = new wnb(iobVar, context, str2, str2, iobVar.K0);
                if (eVar != null) {
                    eVar.showDialog(wnbVar);
                    if (eVar instanceof yx1) {
                        boolean c8 = ((yx1) eVar).c8();
                        wnbVar.j0 = c8;
                        wnbVar.h = c8;
                        return;
                    }
                    return;
                }
                wnbVar.show();
            } else if (i == 2) {
                try {
                    cn.g(str2);
                    new d61((FrameLayout) iobVar.b, iobVar.K0).k(false).j();
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            } else if (i == 3) {
                if (iobVar.K1) {
                    iobVar.B0();
                } else {
                    iobVar.D0();
                }
            } else if (i == 4) {
                nob.c(iobVar.L1.set, iobVar.K0, iobVar.getContext(), new zib(iobVar, (byte) 1));
            } else if (i == 5) {
                nob.b(iobVar.L1.set, iobVar.K0, iobVar.getContext(), new vnb(iobVar, (byte) 2));
            }
        }
    }
}
