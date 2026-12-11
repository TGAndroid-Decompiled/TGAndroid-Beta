package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class lcb implements o7, xk7 {
    public final adb a;

    public lcb(adb adbVar) {
        this.a = adbVar;
    }

    @Override
    public final void a(String str) {
        adb adbVar = this.a;
        new qu5(adbVar.getContext(), adbVar.e2, null, adbVar.H0).show();
    }

    @Override
    public final void j(int i) {
        String str;
        adb adbVar = this.a;
        e eVar = adbVar.B1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = adbVar.I1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + li7.s1(adbVar.a).P2 + "/addemoji/" + adbVar.I1.set.short_name;
            } else {
                str = "https://" + li7.s1(adbVar.a).P2 + "/addstickers/" + adbVar.I1.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                Context context = adbVar.D1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = adbVar.getContext();
                }
                ncb ncbVar = new ncb(adbVar, context, str2, str2, adbVar.H0);
                if (eVar != null) {
                    eVar.showDialog(ncbVar);
                    if (eVar instanceof hw1) {
                        boolean Y7 = ((hw1) eVar).Y7();
                        ncbVar.g0 = Y7;
                        ncbVar.h = Y7;
                        return;
                    }
                    return;
                }
                ncbVar.show();
            } else if (i == 2) {
                try {
                    am.g(str2);
                    new m41((FrameLayout) adbVar.b, adbVar.H0).k(false).j();
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            } else if (i == 3) {
                if (adbVar.H1) {
                    adbVar.A0();
                } else {
                    adbVar.C0();
                }
            } else if (i == 4) {
                fdb.c(adbVar.I1.set, adbVar.H0, adbVar.getContext(), new p7b(adbVar, (byte) 1));
            } else if (i == 5) {
                fdb.b(adbVar.I1.set, adbVar.H0, adbVar.getContext(), new mcb(adbVar, (byte) 2));
            }
        }
    }
}
