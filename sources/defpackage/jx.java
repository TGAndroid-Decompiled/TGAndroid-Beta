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
public final class jx extends View implements e8c {
    public final byte a = 0;
    public Object b;
    public Drawable c;

    public jx(Activity activity, iv5 iv5Var) {
        super(activity);
        this.b = iv5Var;
        sr2 sr2Var = new sr2(new ColorDrawable(l8c.v0(null, l8c.zl, false)), l8c.X0(activity, 2131231239, -16777216));
        this.c = sr2Var;
        sr2Var.x = true;
        setBackgroundDrawable(sr2Var);
        setImportantForAccessibility(2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(l8c.zl));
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
                d29.d().f(-cn.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - cn.M(2.0f), d29.d().e());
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
                int i3 = l8c.zl;
                ((o) ((iv5) this.b)).getClass();
                l8c.A1((sr2) this.c, l8c.t0(i3), false);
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
                    sr2 sr2Var = (sr2) this.c;
                    if (sr2Var != null && ((iv5) this.b) != null) {
                        l8c.A1(sr2Var, l8c.v0(null, l8c.zl, false), false);
                        invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            default:
                ((Paint) this.b).setColor(l8c.v0(null, l8c.b5, false));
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
