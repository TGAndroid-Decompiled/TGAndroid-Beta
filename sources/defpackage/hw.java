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
public final class hw extends View implements h0c {
    public final byte a = 0;
    public Object b;
    public Drawable c;

    public hw(Activity activity, up5 up5Var) {
        super(activity);
        this.b = up5Var;
        jp2 jp2Var = new jp2(new ColorDrawable(p0c.v0(null, p0c.zl, false)), p0c.W0(activity, 2131231238, -16777216));
        this.c = jp2Var;
        jp2Var.x = true;
        setBackgroundDrawable(jp2Var);
        setImportantForAccessibility(2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(p0c.zl));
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
                pv8.d().f(-bm.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - bm.M(2.0f), pv8.d().e());
                float M = bm.M(18.0f) / 2.0f;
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(12.0f));
                int i3 = p0c.zl;
                ((o) ((up5) this.b)).getClass();
                p0c.z1((jp2) this.c, p0c.t0(i3), false);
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
                    jp2 jp2Var = (jp2) this.c;
                    if (jp2Var != null && ((up5) this.b) != null) {
                        p0c.z1(jp2Var, p0c.v0(null, p0c.zl, false), false);
                        invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            default:
                ((Paint) this.b).setColor(p0c.v0(null, p0c.b5, false));
                invalidate();
                return;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public hw(Context context) {
        super(context);
    }
}
