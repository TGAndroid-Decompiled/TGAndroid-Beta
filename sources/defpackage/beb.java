package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class beb implements o7, xl7 {
    public final peb a;

    public beb(peb pebVar) {
        this.a = pebVar;
    }

    @Override
    public final void a(String str) {
        peb pebVar = this.a;
        new nv5(pebVar.getContext(), pebVar.e2, null, pebVar.H0).show();
    }

    @Override
    public final void l(int i) {
        String str;
        peb pebVar = this.a;
        e eVar = pebVar.B1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = pebVar.I1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + lj7.s1(pebVar.a).P2 + "/addemoji/" + pebVar.I1.set.short_name;
            } else {
                str = "https://" + lj7.s1(pebVar.a).P2 + "/addstickers/" + pebVar.I1.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                Context context = pebVar.D1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = pebVar.getContext();
                }
                deb debVar = new deb(pebVar, context, str2, str2, pebVar.H0);
                if (eVar != null) {
                    eVar.showDialog(debVar);
                    if (eVar instanceof gw1) {
                        boolean U7 = ((gw1) eVar).U7();
                        debVar.g0 = U7;
                        debVar.h = U7;
                        return;
                    }
                    return;
                }
                debVar.show();
            } else if (i == 2) {
                try {
                    bm.g(str2);
                    new m41((FrameLayout) pebVar.b, pebVar.H0).k(false).j();
                } catch (Exception e) {
                    bg4.g(e, true);
                }
            } else if (i == 3) {
                if (pebVar.H1) {
                    pebVar.A0();
                } else {
                    pebVar.C0();
                }
            } else if (i == 4) {
                veb.c(pebVar.I1.set, pebVar.H0, pebVar.getContext(), new f9b(pebVar, (byte) 1));
            } else if (i == 5) {
                veb.b(pebVar.I1.set, pebVar.H0, pebVar.getContext(), new ceb(pebVar, (byte) 2));
            }
        }
    }
}
