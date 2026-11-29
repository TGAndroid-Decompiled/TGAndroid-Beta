package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class a7b implements m7, lh7 {
    public final p7b a;

    public a7b(p7b p7bVar) {
        this.a = p7bVar;
    }

    @Override
    public final void a(String str) {
        p7b p7bVar = this.a;
        new zq5(p7bVar.getContext(), p7bVar.i2, null, p7bVar.J0).show();
    }

    @Override
    public final void j(int i) {
        String str;
        p7b p7bVar = this.a;
        e eVar = p7bVar.F1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = p7bVar.M1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + ye7.t1(p7bVar.a).N2 + "/addemoji/" + p7bVar.M1.set.short_name;
            } else {
                str = "https://" + ye7.t1(p7bVar.a).N2 + "/addstickers/" + p7bVar.M1.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                Context context = p7bVar.H1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = p7bVar.getContext();
                }
                d7b d7bVar = new d7b(p7bVar, context, str2, str2, p7bVar.J0);
                if (eVar != null) {
                    eVar.showDialog(d7bVar);
                    if (eVar instanceof zv1) {
                        boolean Y7 = ((zv1) eVar).Y7();
                        d7bVar.i0 = Y7;
                        d7bVar.n = Y7;
                        return;
                    }
                    return;
                }
                d7bVar.show();
            } else if (i == 2) {
                try {
                    hm.g(str2);
                    new d41((FrameLayout) p7bVar.b, p7bVar.J0).k(false).j();
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            } else if (i == 3) {
                if (p7bVar.L1) {
                    p7bVar.G0();
                } else {
                    p7bVar.I0();
                }
            } else if (i == 4) {
                u7b.c(p7bVar.M1.set, p7bVar.J0, p7bVar.getContext(), new tl8(p7bVar, (byte) 29));
            } else if (i == 5) {
                u7b.b(p7bVar.M1.set, p7bVar.J0, p7bVar.getContext(), new b7b(p7bVar, (byte) 2));
            }
        }
    }
}
