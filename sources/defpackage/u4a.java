package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class u4a implements hb9 {
    public final int a;
    public final Context b;
    public final vsb c;
    public final Integer d;
    public final e6a e;

    public u4a(e6a e6aVar, int i, Context context, vsb vsbVar, Integer num) {
        this.e = e6aVar;
        this.a = i;
        this.b = context;
        this.c = vsbVar;
        this.d = num;
    }

    @Override
    public final void g() {
        e6a e6aVar = this.e;
        if (e6aVar.T0 != null) {
            e6aVar.U0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(e6aVar.V0, 0.0f);
            ofFloat.addUpdateListener(new t79(this, (byte) 21));
            ofFloat.addListener(new va9(this, (byte) 8));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(q53.f);
            ofFloat.start();
        }
    }

    @Override
    public final boolean mo21h(float f, float f2, int i, View view) {
        e6a e6aVar = this.e;
        int i2 = e6aVar.W;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && e6aVar.i1 && (view instanceof n5a)) {
            if (i3 != 1 && i3 != 8) {
                n5a n5aVar = (n5a) view;
                if (n5aVar.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = n5aVar.w;
                    t4a t4aVar = new t4a(this, this.b, e6aVar.V1, e6aVar, n5aVar, this.c, view, tL_starGiftUnique);
                    e6aVar.Y0 = t4aVar;
                    t4aVar.show();
                    try {
                        view.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    return true;
                }
            } else {
                e6aVar.k();
                try {
                    e6aVar.performHapticFeedback(0);
                } catch (Exception unused2) {
                }
                n5a n5aVar2 = (n5a) view;
                if (!n5aVar2.s && !yfc.h(i2).p()) {
                    gm gmVar = n5aVar2.e;
                    TLRPC.Document document = gmVar.document;
                    if (document == null) {
                        document = vl.e(i2, gmVar.documentId);
                    }
                    e6aVar.o(n5aVar2, Long.valueOf(n5aVar2.e.documentId), document, n5aVar2.w, null);
                    return true;
                }
                e6aVar.T0 = n5aVar2;
                e6aVar.V0 = 0.0f;
                e6aVar.U0 = false;
                if (n5aVar2.s) {
                    e6aVar.setBigReactionAnimatedEmoji(null);
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) nv6.d0(i2).r.get(e6aVar.T0.y.f);
                    if (tL_availableReaction != null) {
                        e6aVar.W0.Z(iq5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", e6aVar.T0.y, 0);
                    }
                } else {
                    e6aVar.setBigReactionAnimatedEmoji(new vl(4, i2, e6aVar.T0.e.documentId));
                }
                e6aVar.i0.invalidate();
                e6aVar.l();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void l(float f) {
    }
}
