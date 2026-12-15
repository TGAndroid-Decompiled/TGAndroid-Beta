package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class b9a implements uf9 {
    public final int a;
    public final Context b;
    public final yxb c;
    public final Integer d;
    public final maa e;

    public b9a(maa maaVar, int i, Context context, yxb yxbVar, Integer num) {
        this.e = maaVar;
        this.a = i;
        this.b = context;
        this.c = yxbVar;
        this.d = num;
    }

    @Override
    public final void e() {
        maa maaVar = this.e;
        if (maaVar.T0 != null) {
            maaVar.U0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(maaVar.V0, 0.0f);
            ofFloat.addUpdateListener(new e29(this, (byte) 28));
            ofFloat.addListener(new z09(this, (byte) 15));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(f73.f);
            ofFloat.start();
        }
    }

    @Override
    public final boolean mo4g(float f, float f2, int i, View view) {
        maa maaVar = this.e;
        int i2 = maaVar.W;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && maaVar.i1 && (view instanceof u9a)) {
            if (i3 != 1 && i3 != 8) {
                u9a u9aVar = (u9a) view;
                if (u9aVar.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = u9aVar.w;
                    a9a a9aVar = new a9a(this, this.b, maaVar.V1, maaVar, u9aVar, this.c, view, tL_starGiftUnique);
                    maaVar.Y0 = a9aVar;
                    a9aVar.show();
                    try {
                        view.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    return true;
                }
            } else {
                maaVar.k();
                try {
                    maaVar.performHapticFeedback(0);
                } catch (Exception unused2) {
                }
                u9a u9aVar2 = (u9a) view;
                if (!u9aVar2.s && !dlc.h(i2).p()) {
                    bn bnVar = u9aVar2.e;
                    TLRPC.Document document = bnVar.document;
                    if (document == null) {
                        document = qm.e(i2, bnVar.documentId);
                    }
                    maaVar.o(u9aVar2, Long.valueOf(u9aVar2.e.documentId), document, u9aVar2.w, null);
                    return true;
                }
                maaVar.T0 = u9aVar2;
                maaVar.V0 = 0.0f;
                maaVar.U0 = false;
                if (u9aVar2.s) {
                    maa.c(maaVar, null);
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) py6.d0(i2).r.get(maaVar.T0.y.f);
                    if (tL_availableReaction != null) {
                        maaVar.W0.Z(st5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", maaVar.T0.y, 0);
                    }
                } else {
                    maa.c(maaVar, new qm(4, i2, maaVar.T0.e.documentId));
                }
                maaVar.i0.invalidate();
                maaVar.l();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void h(float f) {
    }
}
