package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class oia implements lo9 {
    public final int a;
    public final Context b;
    public final h8c c;
    public final Integer d;
    public final xja e;

    public oia(xja xjaVar, int i, Context context, h8c h8cVar, Integer num) {
        this.e = xjaVar;
        this.a = i;
        this.b = context;
        this.c = h8cVar;
        this.d = num;
    }

    @Override
    public final void e() {
        xja xjaVar = this.e;
        if (xjaVar.W0 != null) {
            xjaVar.X0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(xjaVar.Y0, 0.0f);
            ofFloat.addUpdateListener(new mia(this, (byte) 0));
            ofFloat.addListener(new j59(this, (byte) 17));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(m93.f);
            ofFloat.start();
        }
    }

    @Override
    public final boolean mo4f(float f, float f2, int i, View view) {
        xja xjaVar = this.e;
        int i2 = xjaVar.c0;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && xjaVar.l1 && (view instanceof hja)) {
            if (i3 != 1 && i3 != 8) {
                hja hjaVar = (hja) view;
                if (hjaVar.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = hjaVar.s;
                    nia niaVar = new nia(this, this.b, xjaVar.Y1, xjaVar, hjaVar, this.c, view, tL_starGiftUnique);
                    xjaVar.b1 = niaVar;
                    niaVar.show();
                    try {
                        view.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    return true;
                }
            } else {
                xjaVar.j();
                try {
                    xjaVar.performHapticFeedback(0);
                } catch (Exception unused2) {
                }
                hja hjaVar2 = (hja) view;
                if (!hjaVar2.r && !hwc.h(i2).p()) {
                    co coVar = hjaVar2.e;
                    TLRPC.Document document = coVar.document;
                    if (document == null) {
                        document = rn.e(i2, coVar.documentId);
                    }
                    xjaVar.n(hjaVar2, Long.valueOf(hjaVar2.e.documentId), document, hjaVar2.s, null);
                    return true;
                }
                xjaVar.W0 = hjaVar2;
                xjaVar.Y0 = 0.0f;
                xjaVar.X0 = false;
                if (hjaVar2.r) {
                    xja.c(xjaVar, null);
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) x57.e0(i2).r.get(xjaVar.W0.x.f);
                    if (tL_availableReaction != null) {
                        xjaVar.Z0.Y(xz5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", xjaVar.W0.x, 0);
                    }
                } else {
                    xja.c(xjaVar, new rn(4, i2, xjaVar.W0.e.documentId));
                }
                xjaVar.l0.invalidate();
                xjaVar.k();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void j(float f) {
    }
}
