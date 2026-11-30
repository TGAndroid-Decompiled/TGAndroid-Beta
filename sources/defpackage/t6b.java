package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class t6b implements m7, pg7 {
    public final i7b a;

    public t6b(i7b i7bVar) {
        this.a = i7bVar;
    }

    @Override
    public final void a(String str) {
        i7b i7bVar = this.a;
        new dq5(i7bVar.getContext(), i7bVar.i2, null, i7bVar.J0).show();
    }

    @Override
    public final void g(int i) {
        String str;
        i7b i7bVar = this.a;
        e eVar = i7bVar.F1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = i7bVar.M1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + ce7.s1(i7bVar.a).N2 + "/addemoji/" + i7bVar.M1.set.short_name;
            } else {
                str = "https://" + ce7.s1(i7bVar.a).N2 + "/addstickers/" + i7bVar.M1.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                Context context = i7bVar.H1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = i7bVar.getContext();
                }
                w6b w6bVar = new w6b(i7bVar, context, str2, str2, i7bVar.J0);
                if (eVar != null) {
                    eVar.showDialog(w6bVar);
                    if (eVar instanceof cv1) {
                        boolean X7 = ((cv1) eVar).X7();
                        w6bVar.i0 = X7;
                        w6bVar.n = X7;
                        return;
                    }
                    return;
                }
                w6bVar.show();
            } else if (i == 2) {
                try {
                    gl.g(str2);
                    new e31((FrameLayout) i7bVar.b, i7bVar.J0).k(false).j();
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            } else if (i == 3) {
                if (i7bVar.L1) {
                    i7bVar.G0();
                } else {
                    i7bVar.I0();
                }
            } else if (i == 4) {
                n7b.c(i7bVar.M1.set, i7bVar.J0, i7bVar.getContext(), new jl8(i7bVar, (byte) 29));
            } else if (i == 5) {
                n7b.b(i7bVar.M1.set, i7bVar.J0, i7bVar.getContext(), new u6b(i7bVar, (byte) 2));
            }
        }
    }
}
