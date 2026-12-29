package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class haa implements tg9 {
    public final int a;
    public final Context b;
    public final ule c;
    public final Integer d;
    public final qba e;

    public haa(qba qbaVar, int i, Context context, ule uleVar, Integer num) {
        this.e = qbaVar;
        this.a = i;
        this.b = context;
        this.c = uleVar;
        this.d = num;
    }

    @Override
    public final boolean mo5e(float f, float f2, int i, View view) {
        qba qbaVar = this.e;
        int i2 = qbaVar.c0;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && qbaVar.l1 && (view instanceof aba)) {
            if (i3 != 1 && i3 != 8) {
                aba abaVar = (aba) view;
                if (abaVar.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = abaVar.s;
                    gaa gaaVar = new gaa(this, this.b, qbaVar.Y1, qbaVar, abaVar, this.c, view, tL_starGiftUnique);
                    qbaVar.b1 = gaaVar;
                    gaaVar.show();
                    try {
                        view.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    return true;
                }
            } else {
                qbaVar.j();
                try {
                    qbaVar.performHapticFeedback(0);
                } catch (Exception unused2) {
                }
                aba abaVar2 = (aba) view;
                if (!abaVar2.r && !t9f.h(i2).p()) {
                    nn nnVar = abaVar2.e;
                    TLRPC.Document document = nnVar.document;
                    if (document == null) {
                        document = cn.e(i2, nnVar.documentId);
                    }
                    qbaVar.n(abaVar2, Long.valueOf(abaVar2.e.documentId), document, abaVar2.s, null);
                    return true;
                }
                qbaVar.W0 = abaVar2;
                qbaVar.Y0 = 0.0f;
                qbaVar.X0 = false;
                if (abaVar2.r) {
                    qba.c(qbaVar, null);
                    lsb lsbVar = (lsb) zz6.e0(i2).r.get(qbaVar.W0.x.f);
                    if (lsbVar != null) {
                        qbaVar.Z0.X(au5.b(lsbVar.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", qbaVar.W0.x, 0);
                    }
                } else {
                    qba.c(qbaVar, new cn(4, i2, qbaVar.W0.e.documentId));
                }
                qbaVar.l0.invalidate();
                qbaVar.k();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void j() {
        qba qbaVar = this.e;
        if (qbaVar.W0 != null) {
            qbaVar.X0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(qbaVar.Y0, 0.0f);
            ofFloat.addUpdateListener(new f8a(this, (byte) 1));
            ofFloat.addListener(new by8(this, (byte) 19));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(i63.f);
            ofFloat.start();
        }
    }

    @Override
    public final void p(float f) {
    }
}
