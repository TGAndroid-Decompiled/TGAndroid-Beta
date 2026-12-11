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
public final class gw extends View implements bwb {
    public final byte a = 0;
    public Object b;
    public Drawable c;

    public gw(Activity activity, jo5 jo5Var) {
        super(activity);
        this.b = jo5Var;
        zo2 zo2Var = new zo2(new ColorDrawable(jwb.x0(null, jwb.Fl, false)), jwb.W0(activity, 2131231236, -16777216));
        this.c = zo2Var;
        zo2Var.x = true;
        setBackgroundDrawable(zo2Var);
        setImportantForAccessibility(2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(jwb.Fl));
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
                ss8.d().f(-am.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - am.M(2.0f), ss8.d().e());
                float M = am.M(18.0f) / 2.0f;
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), am.M(12.0f));
                int i3 = jwb.Fl;
                ((o) ((jo5) this.b)).getClass();
                jwb.B1((zo2) this.c, jwb.v0(i3), false);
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
                    zo2 zo2Var = (zo2) this.c;
                    if (zo2Var != null && ((jo5) this.b) != null) {
                        jwb.B1(zo2Var, jwb.x0(null, jwb.Fl, false), false);
                        invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            default:
                ((Paint) this.b).setColor(jwb.x0(null, jwb.h5, false));
                invalidate();
                return;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public gw(Context context) {
        super(context);
    }
}
