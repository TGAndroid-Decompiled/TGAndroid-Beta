package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class b8a implements ye9 {
    public final int a;
    public final Context b;
    public final iwb c;
    public final Integer d;
    public final m9a e;

    public b8a(m9a m9aVar, int i, Context context, iwb iwbVar, Integer num) {
        this.e = m9aVar;
        this.a = i;
        this.b = context;
        this.c = iwbVar;
        this.d = num;
    }

    @Override
    public final boolean mo0c(float f, float f2, int i, View view) {
        m9a m9aVar = this.e;
        int i2 = m9aVar.W;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && m9aVar.i1 && (view instanceof u8a)) {
            if (i3 != 1 && i3 != 8) {
                u8a u8aVar = (u8a) view;
                if (u8aVar.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = u8aVar.w;
                    a8a a8aVar = new a8a(this, this.b, m9aVar.V1, m9aVar, u8aVar, this.c, view, tL_starGiftUnique);
                    m9aVar.Y0 = a8aVar;
                    a8aVar.show();
                    try {
                        view.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    return true;
                }
            } else {
                m9aVar.k();
                try {
                    m9aVar.performHapticFeedback(0);
                } catch (Exception unused2) {
                }
                u8a u8aVar2 = (u8a) view;
                if (!u8aVar2.s && !njc.h(i2).p()) {
                    bn bnVar = u8aVar2.e;
                    TLRPC.Document document = bnVar.document;
                    if (document == null) {
                        document = qm.e(i2, bnVar.documentId);
                    }
                    m9aVar.o(u8aVar2, Long.valueOf(u8aVar2.e.documentId), document, u8aVar2.w, null);
                    return true;
                }
                m9aVar.T0 = u8aVar2;
                m9aVar.V0 = 0.0f;
                m9aVar.U0 = false;
                if (u8aVar2.s) {
                    m9a.c(m9aVar, null);
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) dy6.d0(i2).r.get(m9aVar.T0.y.f);
                    if (tL_availableReaction != null) {
                        m9aVar.W0.Z(ws5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", m9aVar.T0.y, 0);
                    }
                } else {
                    m9a.c(m9aVar, new qm(4, i2, m9aVar.T0.e.documentId));
                }
                m9aVar.i0.invalidate();
                m9aVar.l();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void j() {
        m9a m9aVar = this.e;
        if (m9aVar.T0 != null) {
            m9aVar.U0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(m9aVar.V0, 0.0f);
            ofFloat.addUpdateListener(new f09(this, (byte) 29));
            ofFloat.addListener(new h39(this, (byte) 14));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(t63.f);
            ofFloat.start();
        }
    }

    @Override
    public final void o(float f) {
    }
}
