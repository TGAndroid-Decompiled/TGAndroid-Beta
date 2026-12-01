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
public final class jv extends View implements xsb {
    public final byte a = 0;
    public Object b;
    public Drawable c;

    public jv(Activity activity, xl5 xl5Var) {
        super(activity);
        this.b = xl5Var;
        co2 co2Var = new co2(new ColorDrawable(etb.w0(null, etb.Hl, false)), etb.V0(activity, 2131231236, -16777216));
        this.c = co2Var;
        co2Var.x = true;
        setBackgroundDrawable(co2Var);
        setImportantForAccessibility(2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(etb.Hl));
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
                sp8.d().f(-gl.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - gl.M(2.0f), sp8.d().e());
                float M = gl.M(18.0f) / 2.0f;
                Drawable drawable = this.c;
                drawable.setBounds((int) (measuredWidth - M), (int) (measuredHeight - M), (int) (measuredWidth + M), (int) (measuredHeight + M));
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(12.0f));
                int i3 = etb.Hl;
                ((o) ((xl5) this.b)).getClass();
                etb.z1((co2) this.c, etb.u0(i3), false);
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
                    co2 co2Var = (co2) this.c;
                    if (co2Var != null && ((xl5) this.b) != null) {
                        etb.z1(co2Var, etb.w0(null, etb.Hl, false), false);
                        invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            default:
                ((Paint) this.b).setColor(etb.w0(null, etb.h5, false));
                invalidate();
                return;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public jv(Context context) {
        super(context);
    }
}
