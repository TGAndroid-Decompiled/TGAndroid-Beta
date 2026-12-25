package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class nha implements ln9 {
    public final int a;
    public final Context b;
    public final z6c c;
    public final Integer d;
    public final xia e;

    public nha(xia xiaVar, int i, Context context, z6c z6cVar, Integer num) {
        this.e = xiaVar;
        this.a = i;
        this.b = context;
        this.c = z6cVar;
        this.d = num;
    }

    @Override
    public final void e() {
        xia xiaVar = this.e;
        if (xiaVar.W0 != null) {
            xiaVar.X0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(xiaVar.Y0, 0.0f);
            ofFloat.addUpdateListener(new nfa(this, (byte) 1));
            ofFloat.addListener(new k49(this, (byte) 17));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(k93.f);
            ofFloat.start();
        }
    }

    @Override
    public final boolean mo10f(float f, float f2, int i, View view) {
        xia xiaVar = this.e;
        int i2 = xiaVar.c0;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && xiaVar.l1 && (view instanceof gia)) {
            if (i3 != 1 && i3 != 8) {
                gia giaVar = (gia) view;
                if (giaVar.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = giaVar.s;
                    mha mhaVar = new mha(this, this.b, xiaVar.Y1, xiaVar, giaVar, this.c, view, tL_starGiftUnique);
                    xiaVar.b1 = mhaVar;
                    mhaVar.show();
                    try {
                        view.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    return true;
                }
            } else {
                xiaVar.j();
                try {
                    xiaVar.performHapticFeedback(0);
                } catch (Exception unused2) {
                }
                gia giaVar2 = (gia) view;
                if (!giaVar2.r && !yuc.h(i2).p()) {
                    co coVar = giaVar2.e;
                    TLRPC.Document document = coVar.document;
                    if (document == null) {
                        document = rn.e(i2, coVar.documentId);
                    }
                    xiaVar.n(giaVar2, Long.valueOf(giaVar2.e.documentId), document, giaVar2.s, null);
                    return true;
                }
                xiaVar.W0 = giaVar2;
                xiaVar.Y0 = 0.0f;
                xiaVar.X0 = false;
                if (giaVar2.r) {
                    xia.c(xiaVar, null);
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) i57.e0(i2).r.get(xiaVar.W0.x.f);
                    if (tL_availableReaction != null) {
                        xiaVar.Z0.Y(tz5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", xiaVar.W0.x, 0);
                    }
                } else {
                    xia.c(xiaVar, new rn(4, i2, xiaVar.W0.e.documentId));
                }
                xiaVar.l0.invalidate();
                xiaVar.k();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void j(float f) {
    }
}
