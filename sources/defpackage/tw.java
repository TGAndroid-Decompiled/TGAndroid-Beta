package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.l;
public final class tw extends View implements rle {
    public final byte a = 0;
    public Object b;
    public Drawable c;

    public tw(Activity activity, mp5 mp5Var) {
        super(activity);
        this.b = mp5Var;
        wo2 wo2Var = new wo2(new ColorDrawable(yle.v0(null, yle.zl, false)), yle.X0(activity, 2131231239, -16777216));
        this.c = wo2Var;
        wo2Var.x = true;
        setBackgroundDrawable(wo2Var);
        setImportantForAccessibility(2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(yle.zl));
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
                hv8.d().f(-nm.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - nm.M(2.0f), hv8.d().e());
                float M = nm.M(18.0f) / 2.0f;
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(12.0f));
                int i3 = yle.zl;
                ((l) ((mp5) this.b)).getClass();
                yle.A1((wo2) this.c, yle.t0(i3), false);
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
                    wo2 wo2Var = (wo2) this.c;
                    if (wo2Var != null && ((mp5) this.b) != null) {
                        yle.A1(wo2Var, yle.v0(null, yle.zl, false), false);
                        invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            default:
                ((Paint) this.b).setColor(yle.v0(null, yle.b5, false));
                invalidate();
                return;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public tw(Context context) {
        super(context);
    }
}
