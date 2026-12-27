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
public final class hx extends View implements hrd {
    public final byte a = 0;
    public Object b;
    public Drawable c;

    public hx(Activity activity, zu5 zu5Var) {
        super(activity);
        this.b = zu5Var;
        kr2 kr2Var = new kr2(new ColorDrawable(ord.v0(null, ord.zl, false)), ord.X0(activity, 2131231239, -16777216));
        this.c = kr2Var;
        kr2Var.x = true;
        setBackgroundDrawable(kr2Var);
        setImportantForAccessibility(2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(ord.zl));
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
                a29.d().f(-an.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - an.M(2.0f), a29.d().e());
                float M = an.M(18.0f) / 2.0f;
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(12.0f));
                int i3 = ord.zl;
                ((o) ((zu5) this.b)).getClass();
                ord.A1((kr2) this.c, ord.t0(i3), false);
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
                    kr2 kr2Var = (kr2) this.c;
                    if (kr2Var != null && ((zu5) this.b) != null) {
                        ord.A1(kr2Var, ord.v0(null, ord.zl, false), false);
                        invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            default:
                ((Paint) this.b).setColor(ord.v0(null, ord.b5, false));
                invalidate();
                return;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public hx(Context context) {
        super(context);
    }
}
