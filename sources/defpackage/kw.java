package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.o;
public final class kw extends View implements tqb {
    public final byte a = 0;
    public Object b;
    public Drawable c;

    public kw(Activity activity, rk5 rk5Var) {
        super(activity);
        this.b = rk5Var;
        go2 go2Var = new go2(new ColorDrawable(brb.w0(null, brb.Hl, false)), brb.V0(activity, 2131231234, -16777216));
        this.c = go2Var;
        go2Var.x = true;
        setBackgroundDrawable(go2Var);
        setImportantForAccessibility(2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(brb.Hl));
                return;
            default:
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                float measuredWidth = getMeasuredWidth() / 2.0f;
                float measuredHeight = getMeasuredHeight() / 2.0f;
                canvas.drawCircle(measuredWidth, measuredHeight, getMeasuredWidth() / 2.0f, (Paint) this.b);
                nn8.d().f(-hm.L(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - hm.L(2.0f), nn8.d().e());
                float L = hm.L(18.0f) / 2.0f;
                Drawable drawable = this.c;
                drawable.setBounds((int) (measuredWidth - L), (int) (measuredHeight - L), (int) (measuredWidth + L), (int) (measuredHeight + L));
                drawable.draw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                setMeasuredDimension(View.MeasureSpec.getSize(i), hm.L(12.0f));
                int i3 = brb.Hl;
                ((o) ((rk5) this.b)).getClass();
                brb.z1((go2) this.c, brb.u0(i3), false);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void updateColors() {
        switch (this.a) {
            case 0:
                try {
                    go2 go2Var = (go2) this.c;
                    if (go2Var != null && ((rk5) this.b) != null) {
                        brb.z1(go2Var, brb.w0(null, brb.Hl, false), false);
                        invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            default:
                ((Paint) this.b).setColor(brb.w0(null, brb.h5, false));
                invalidate();
                return;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public kw(Context context) {
        super(context);
    }
}
