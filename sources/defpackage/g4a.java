package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class g4a implements ib9 {
    public final int a;
    public final Context b;
    public final wue c;
    public final Integer d;
    public final q5a e;

    public g4a(q5a q5aVar, int i, Context context, wue wueVar, Integer num) {
        this.e = q5aVar;
        this.a = i;
        this.b = context;
        this.c = wueVar;
        this.d = num;
    }

    @Override
    public final boolean mo11e(float f, float f2, int i, View view) {
        q5a q5aVar = this.e;
        int i2 = q5aVar.c0;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && q5aVar.l1 && (view instanceof z4a)) {
            if (i3 != 1 && i3 != 8) {
                z4a z4aVar = (z4a) view;
                if (z4aVar.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                    nxc nxcVar = z4aVar.s;
                    f4a f4aVar = new f4a(this, this.b, q5aVar.Y1, q5aVar, z4aVar, this.c, view, nxcVar);
                    q5aVar.b1 = f4aVar;
                    f4aVar.show();
                    try {
                        view.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    return true;
                }
            } else {
                q5aVar.j();
                try {
                    q5aVar.performHapticFeedback(0);
                } catch (Exception unused2) {
                }
                z4a z4aVar2 = (z4a) view;
                if (!z4aVar2.r && !zhf.h(i2).p()) {
                    pn pnVar = z4aVar2.e;
                    TLRPC.Document document = pnVar.document;
                    if (document == null) {
                        document = en.e(i2, pnVar.documentId);
                    }
                    q5aVar.n(z4aVar2, Long.valueOf(z4aVar2.e.documentId), document, z4aVar2.s, null);
                    return true;
                }
                q5aVar.W0 = z4aVar2;
                q5aVar.Y0 = 0.0f;
                q5aVar.X0 = false;
                if (z4aVar2.r) {
                    q5a.c(q5aVar, null);
                    blb blbVar = (blb) cw6.e0(i2).r.get(q5aVar.W0.x.f);
                    if (blbVar != null) {
                        q5aVar.Z0.X(tq5.c(blbVar.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", q5aVar.W0.x, 0);
                    }
                } else {
                    q5a.c(q5aVar, new en(4, i2, q5aVar.W0.e.documentId));
                }
                q5aVar.l0.invalidate();
                q5aVar.k();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void g() {
        q5a q5aVar = this.e;
        if (q5aVar.W0 != null) {
            q5aVar.X0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(q5aVar.Y0, 0.0f);
            ofFloat.addUpdateListener(new f2a(this, (byte) 1));
            ofFloat.addListener(new bt8(this, (byte) 19));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(t43.f);
            ofFloat.start();
        }
    }

    @Override
    public final void h(float f) {
    }
}
