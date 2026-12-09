package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public abstract class uh0 extends FrameLayout implements n28 {
    public final iwb a;
    public final hf9 b;
    public final ra6 c;

    public uh0(Context context, iwb iwbVar) {
        super(context);
        this.a = iwbVar;
        hf9 hf9Var = new hf9(context, iwbVar);
        this.b = hf9Var;
        hf9Var.setNestedScrollingEnabled(true);
        hf9Var.setAdapter(a());
        ra6 ra6Var = new ra6(1, false);
        this.c = ra6Var;
        hf9Var.setLayoutManager(ra6Var);
        hf9Var.setClipToPadding(false);
        addView(hf9Var, k1f.c(-1.0f, -1));
    }

    public mf9 a() {
        return new wy0(this, (byte) 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Paint V0 = nwb.V0("paintDivider", this.a);
        if (V0 == null) {
            V0 = nwb.j0;
        }
        canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, V0);
    }

    @Override
    public void setOffset(float f) {
        if (Math.abs(f / getMeasuredWidth()) == 1.0f) {
            hf9 hf9Var = this.b;
            if (hf9Var.L(0) == null || hf9Var.L(0).a.getTop() != hf9Var.getPaddingTop()) {
                hf9Var.z0(0);
            }
        }
    }

    public void setTopOffset(int i) {
        this.b.setPadding(0, i, 0, 0);
    }
}
