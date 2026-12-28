package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class m8a implements bf9 {
    public final int a;
    public final Context b;
    public final wie c;
    public final Integer d;
    public final v9a e;

    public m8a(v9a v9aVar, int i, Context context, wie wieVar, Integer num) {
        this.e = v9aVar;
        this.a = i;
        this.b = context;
        this.c = wieVar;
        this.d = num;
    }

    @Override
    public final boolean mo11e(float f, float f2, int i, View view) {
        v9a v9aVar = this.e;
        int i2 = v9aVar.c0;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && v9aVar.l1 && (view instanceof f9a)) {
            if (i3 != 1 && i3 != 8) {
                f9a f9aVar = (f9a) view;
                if (f9aVar.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = f9aVar.s;
                    l8a l8aVar = new l8a(this, this.b, v9aVar.Y1, v9aVar, f9aVar, this.c, view, tL_starGiftUnique);
                    v9aVar.b1 = l8aVar;
                    l8aVar.show();
                    try {
                        view.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    return true;
                }
            } else {
                v9aVar.j();
                try {
                    v9aVar.performHapticFeedback(0);
                } catch (Exception unused2) {
                }
                f9a f9aVar2 = (f9a) view;
                if (!f9aVar2.r && !b6f.h(i2).p()) {
                    nn nnVar = f9aVar2.e;
                    TLRPC.Document document = nnVar.document;
                    if (document == null) {
                        document = cn.e(i2, nnVar.documentId);
                    }
                    v9aVar.n(f9aVar2, Long.valueOf(f9aVar2.e.documentId), document, f9aVar2.s, null);
                    return true;
                }
                v9aVar.W0 = f9aVar2;
                v9aVar.Y0 = 0.0f;
                v9aVar.X0 = false;
                if (f9aVar2.r) {
                    v9a.c(v9aVar, null);
                    dqb dqbVar = (dqb) sy6.e0(i2).r.get(v9aVar.W0.x.f);
                    if (dqbVar != null) {
                        v9aVar.Z0.X(yt5.b(dqbVar.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", v9aVar.W0.x, 0);
                    }
                } else {
                    v9a.c(v9aVar, new cn(4, i2, v9aVar.W0.e.documentId));
                }
                v9aVar.l0.invalidate();
                v9aVar.k();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void j() {
        v9a v9aVar = this.e;
        if (v9aVar.W0 != null) {
            v9aVar.X0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(v9aVar.Y0, 0.0f);
            ofFloat.addUpdateListener(new k6a(this, (byte) 1));
            ofFloat.addListener(new kw8(this, (byte) 19));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(h63.f);
            ofFloat.start();
        }
    }

    @Override
    public final void p(float f) {
    }
}
