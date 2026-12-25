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
public final class jx extends View implements w6c {
    public final byte a = 0;
    public Object b;
    public Drawable c;

    public jx(Activity activity, ev5 ev5Var) {
        super(activity);
        this.b = ev5Var;
        qr2 qr2Var = new qr2(new ColorDrawable(d7c.v0(null, d7c.zl, false)), d7c.X0(activity, 2131231239, -16777216));
        this.c = qr2Var;
        qr2Var.x = true;
        setBackgroundDrawable(qr2Var);
        setImportantForAccessibility(2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(d7c.zl));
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
                e19.d().f(-cn.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - cn.M(2.0f), e19.d().e());
                float M = cn.M(18.0f) / 2.0f;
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(12.0f));
                int i3 = d7c.zl;
                ((o) ((ev5) this.b)).getClass();
                d7c.A1((qr2) this.c, d7c.t0(i3), false);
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
                    qr2 qr2Var = (qr2) this.c;
                    if (qr2Var != null && ((ev5) this.b) != null) {
                        d7c.A1(qr2Var, d7c.v0(null, d7c.zl, false), false);
                        invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            default:
                ((Paint) this.b).setColor(d7c.v0(null, d7c.b5, false));
                invalidate();
                return;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public jx(Context context) {
        super(context);
    }
}
