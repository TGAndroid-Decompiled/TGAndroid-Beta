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
public final class kv extends View implements qrb {
    public final byte a = 0;
    public Object b;
    public Drawable c;

    public kv(Activity activity, al5 al5Var) {
        super(activity);
        this.b = al5Var;
        jn2 jn2Var = new jn2(new ColorDrawable(xrb.w0(null, xrb.Hl, false)), xrb.V0(activity, 2131231236, -16777216));
        this.c = jn2Var;
        jn2Var.x = true;
        setBackgroundDrawable(jn2Var);
        setImportantForAccessibility(2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(xrb.Hl));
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
                mo8.d().f(-hl.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - hl.M(2.0f), mo8.d().e());
                float M = hl.M(18.0f) / 2.0f;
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), hl.M(12.0f));
                int i3 = xrb.Hl;
                ((o) ((al5) this.b)).getClass();
                xrb.z1((jn2) this.c, xrb.u0(i3), false);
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
                    jn2 jn2Var = (jn2) this.c;
                    if (jn2Var != null && ((al5) this.b) != null) {
                        xrb.z1(jn2Var, xrb.w0(null, xrb.Hl, false), false);
                        invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            default:
                ((Paint) this.b).setColor(xrb.w0(null, xrb.h5, false));
                invalidate();
                return;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public kv(Context context) {
        super(context);
    }
}
