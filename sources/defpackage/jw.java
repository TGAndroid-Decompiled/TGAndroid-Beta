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
public final class jw extends View implements c6c {
    public final byte a = 0;
    public Object b;
    public Drawable c;

    public jw(Activity activity, bu5 bu5Var) {
        super(activity);
        this.b = bu5Var;
        pq2 pq2Var = new pq2(new ColorDrawable(j6c.v0(null, j6c.zl, false)), j6c.V0(activity, 2131231238, -16777216));
        this.c = pq2Var;
        pq2Var.x = true;
        setBackgroundDrawable(pq2Var);
        setImportantForAccessibility(2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(j6c.zl));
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
                q09.d().f(-cm.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - cm.M(2.0f), q09.d().e());
                float M = cm.M(18.0f) / 2.0f;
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), cm.M(12.0f));
                int i3 = j6c.zl;
                ((o) ((bu5) this.b)).getClass();
                j6c.z1((pq2) this.c, j6c.t0(i3), false);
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
                    pq2 pq2Var = (pq2) this.c;
                    if (pq2Var != null && ((bu5) this.b) != null) {
                        j6c.z1(pq2Var, j6c.v0(null, j6c.zl, false), false);
                        invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            default:
                ((Paint) this.b).setColor(j6c.v0(null, j6c.b5, false));
                invalidate();
                return;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public jw(Context context) {
        super(context);
    }
}
