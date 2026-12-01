package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class b9b implements m7, si7 {
    public final q9b a;

    public b9b(q9b q9bVar) {
        this.a = q9bVar;
    }

    @Override
    public final void a(String str) {
        q9b q9bVar = this.a;
        new ds5(q9bVar.getContext(), q9bVar.e2, null, q9bVar.H0).show();
    }

    @Override
    public final void m(int i) {
        String str;
        q9b q9bVar = this.a;
        e eVar = q9bVar.B1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q9bVar.I1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + fg7.s1(q9bVar.a).N2 + "/addemoji/" + q9bVar.I1.set.short_name;
            } else {
                str = "https://" + fg7.s1(q9bVar.a).N2 + "/addstickers/" + q9bVar.I1.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                Context context = q9bVar.D1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = q9bVar.getContext();
                }
                e9b e9bVar = new e9b(q9bVar, context, str2, str2, q9bVar.H0);
                if (eVar != null) {
                    eVar.showDialog(e9bVar);
                    if (eVar instanceof ov1) {
                        boolean W7 = ((ov1) eVar).W7();
                        e9bVar.g0 = W7;
                        e9bVar.h = W7;
                        return;
                    }
                    return;
                }
                e9bVar.show();
            } else if (i == 2) {
                try {
                    gl.g(str2);
                    new p31((FrameLayout) q9bVar.b, q9bVar.H0).k(false).j();
                } catch (Exception e) {
                    zd4.g(e, true);
                }
            } else if (i == 3) {
                if (q9bVar.H1) {
                    q9bVar.A0();
                } else {
                    q9bVar.C0();
                }
            } else if (i == 4) {
                v9b.c(q9bVar.I1.set, q9bVar.H0, q9bVar.getContext(), new d9b(q9bVar, (byte) 0));
            } else if (i == 5) {
                v9b.b(q9bVar.I1.set, q9bVar.H0, q9bVar.getContext(), new c9b(q9bVar, (byte) 2));
            }
        }
    }
}
