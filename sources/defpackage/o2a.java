package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class o2a implements c99 {
    public final int a;
    public final Context b;
    public final kqb c;
    public final Integer d;
    public final y3a e;

    public o2a(y3a y3aVar, int i, Context context, kqb kqbVar, Integer num) {
        this.e = y3aVar;
        this.a = i;
        this.b = context;
        this.c = kqbVar;
        this.d = num;
    }

    @Override
    public final boolean mo8d(float f, float f2, int i, View view) {
        y3a y3aVar = this.e;
        int i2 = y3aVar.W;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && y3aVar.i1 && (view instanceof h3a)) {
            if (i3 != 1 && i3 != 8) {
                h3a h3aVar = (h3a) view;
                if (h3aVar.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = h3aVar.w;
                    n2a n2aVar = new n2a(this, this.b, y3aVar.V1, y3aVar, h3aVar, this.c, view, tL_starGiftUnique);
                    y3aVar.Y0 = n2aVar;
                    n2aVar.show();
                    try {
                        view.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    return true;
                }
            } else {
                y3aVar.k();
                try {
                    y3aVar.performHapticFeedback(0);
                } catch (Exception unused2) {
                }
                h3a h3aVar2 = (h3a) view;
                if (!h3aVar2.s && !pdc.h(i2).p()) {
                    gm gmVar = h3aVar2.e;
                    TLRPC.Document document = gmVar.document;
                    if (document == null) {
                        document = vl.e(i2, gmVar.documentId);
                    }
                    y3aVar.o(h3aVar2, Long.valueOf(h3aVar2.e.documentId), document, h3aVar2.w, null);
                    return true;
                }
                y3aVar.T0 = h3aVar2;
                y3aVar.V0 = 0.0f;
                y3aVar.U0 = false;
                if (h3aVar2.s) {
                    y3a.c(y3aVar, null);
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ot6.d0(i2).r.get(y3aVar.T0.y.f);
                    if (tL_availableReaction != null) {
                        y3aVar.W0.Z(io5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", y3aVar.T0.y, 0);
                    }
                } else {
                    y3a.c(y3aVar, new vl(4, i2, y3aVar.T0.e.documentId));
                }
                y3aVar.i0.invalidate();
                y3aVar.l();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void f() {
        y3a y3aVar = this.e;
        if (y3aVar.T0 != null) {
            y3aVar.U0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(y3aVar.V0, 0.0f);
            ofFloat.addUpdateListener(new k69(this, (byte) 17));
            ofFloat.addListener(new zq9(this, (byte) 6));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(t43.f);
            ofFloat.start();
        }
    }

    @Override
    public final void h(float f) {
    }
}
