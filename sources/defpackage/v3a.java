package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class v3a implements ia9 {
    public final int a;
    public final Context b;
    public final trb c;
    public final Integer d;
    public final f5a e;

    public v3a(f5a f5aVar, int i, Context context, trb trbVar, Integer num) {
        this.e = f5aVar;
        this.a = i;
        this.b = context;
        this.c = trbVar;
        this.d = num;
    }

    @Override
    public final void g() {
        f5a f5aVar = this.e;
        if (f5aVar.T0 != null) {
            f5aVar.U0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f5aVar.V0, 0.0f);
            ofFloat.addUpdateListener(new q79(this, (byte) 17));
            ofFloat.addListener(new gs9(this, (byte) 6));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(v43.f);
            ofFloat.start();
        }
    }

    @Override
    public final boolean mo20h(float f, float f2, int i, View view) {
        f5a f5aVar = this.e;
        int i2 = f5aVar.W;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && f5aVar.i1 && (view instanceof o4a)) {
            if (i3 != 1 && i3 != 8) {
                o4a o4aVar = (o4a) view;
                if (o4aVar.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = o4aVar.w;
                    u3a u3aVar = new u3a(this, this.b, f5aVar.V1, f5aVar, o4aVar, this.c, view, tL_starGiftUnique);
                    f5aVar.Y0 = u3aVar;
                    u3aVar.show();
                    try {
                        view.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    return true;
                }
            } else {
                f5aVar.k();
                try {
                    f5aVar.performHapticFeedback(0);
                } catch (Exception unused2) {
                }
                o4a o4aVar2 = (o4a) view;
                if (!o4aVar2.s && !wec.h(i2).p()) {
                    hm hmVar = o4aVar2.e;
                    TLRPC.Document document = hmVar.document;
                    if (document == null) {
                        document = wl.e(i2, hmVar.documentId);
                    }
                    f5aVar.o(o4aVar2, Long.valueOf(o4aVar2.e.documentId), document, o4aVar2.w, null);
                    return true;
                }
                f5aVar.T0 = o4aVar2;
                f5aVar.V0 = 0.0f;
                f5aVar.U0 = false;
                if (o4aVar2.s) {
                    f5aVar.setBigReactionAnimatedEmoji(null);
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) qu6.d0(i2).r.get(f5aVar.T0.y.f);
                    if (tL_availableReaction != null) {
                        f5aVar.W0.Z(mp5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", f5aVar.T0.y, 0);
                    }
                } else {
                    f5aVar.setBigReactionAnimatedEmoji(new wl(4, i2, f5aVar.T0.e.documentId));
                }
                f5aVar.i0.invalidate();
                f5aVar.l();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void i(float f) {
    }
}
