package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.Components.s;
public final class ku5 extends wf0 {
    public final byte K;
    public final Object L;
    public final FrameLayout M;

    public ku5(FrameLayout frameLayout, Context context, Object obj, byte b) {
        super(context);
        this.K = b;
        this.M = frameLayout;
        this.L = obj;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float min;
        int M;
        int M2;
        switch (this.K) {
            case 0:
                super.onDraw(canvas);
                s sVar = (s) this.M;
                if (sVar.s0) {
                    if (sVar.Z1 != null) {
                        min = 0.0f;
                    } else {
                        min = Math.min(getWidth(), getHeight()) * 0.5f;
                    }
                    RectF rectF = pm.P;
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    canvas.drawRoundRect(rectF, min, min, (Paint) this.L);
                    return;
                }
                return;
            case 1:
                nn6 nn6Var = (nn6) this.M;
                f9b f9bVar = nn6Var.R;
                if (nn6Var.r != null) {
                    float M3 = pm.M(1.0f);
                    f9bVar.F.set(M3, M3, getMeasuredWidth() - M, getMeasuredHeight() - M);
                    f9bVar.a = false;
                    f9bVar.b = false;
                    f9bVar.v = true;
                    f9bVar.o = false;
                    f9bVar.J = (wue) this.L;
                    e0d e0dVar = nn6Var.r;
                    f9bVar.d = e0dVar;
                    h9b.h(e0dVar.dialogId, canvas, this.a, f9bVar);
                    return;
                }
                super.onDraw(canvas);
                return;
            default:
                u4b u4bVar = (u4b) this.M;
                f9b f9bVar2 = u4bVar.r;
                r4b r4bVar = u4bVar.w;
                if (r4bVar != null && (r4bVar.a instanceof ppc)) {
                    float M4 = pm.M(1.0f);
                    f9bVar2.F.set(M4, M4, getMeasuredWidth() - M2, getMeasuredHeight() - M2);
                    f9bVar2.a = false;
                    f9bVar2.b = false;
                    f9bVar2.v = true;
                    f9bVar2.o = false;
                    f9bVar2.z = 1;
                    f9bVar2.J = (wue) this.L;
                    h9b.h(0L, canvas, this.a, f9bVar2);
                    return;
                }
                super.onDraw(canvas);
                return;
        }
    }
}
