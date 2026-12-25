package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class n09 extends FrameLayout implements oa8 {
    public final z6c a;
    public final ArrayList b;
    public final m09 c;
    public final m09 d;
    public final m09 e;
    public final boolean f;

    public n09(Context context, z6c z6cVar) {
        super(context);
        if6[] values;
        this.b = new ArrayList();
        this.a = z6cVar;
        for (if6 if6Var : if6.values()) {
            if (if6Var.e) {
                this.b.add(if6Var);
            }
            if (this.b.size() == 3) {
                break;
            }
        }
        if (this.b.size() < 3) {
            rk4.g(new IllegalArgumentException("There should be at least 3 premium icons!"), true);
            this.f = true;
            return;
        }
        this.c = a(context, 0);
        this.d = a(context, 1);
        this.e = a(context, 2);
        setClipChildren(false);
    }

    public final m09 a(Context context, int i) {
        if6 if6Var = (if6) this.b.get(i);
        ?? otVar = new ot(context);
        tdb tdbVar = new tdb(20);
        otVar.e = tdbVar;
        Paint paint = new Paint(1);
        otVar.f = paint;
        tdbVar.r = (byte) 12;
        tdbVar.s = (byte) 8;
        tdbVar.t = (byte) 6;
        if (i == 1) {
            tdbVar.N = 1001;
        }
        if (i == 0) {
            tdbVar.N = 1002;
        }
        tdbVar.O = this.a;
        tdbVar.P = d7c.Ik;
        tdbVar.c();
        paint.setColor(-1);
        otVar.setLayoutParams(eff.d(-2, -2.0f, 17, 0.0f, 52.0f, 0.0f, 0.0f));
        otVar.setForeground(if6Var.c);
        otVar.setBackgroundResource(if6Var.b);
        otVar.setPadding(cn.M(8.0f));
        otVar.setBackgroundOuterPadding(cn.M(32.0f));
        addView(otVar);
        return otVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f) {
            return;
        }
        int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int M = cn.M(76.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams.height = M;
        layoutParams.width = M;
        float f = M;
        layoutParams.bottomMargin = (int) ((min * 0.1f) + f);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams2.height = M;
        layoutParams2.width = M;
        int i3 = (int) (f * 0.95f);
        layoutParams2.rightMargin = i3;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.e.getLayoutParams();
        layoutParams3.height = M;
        layoutParams3.width = M;
        layoutParams3.leftMargin = i3;
    }

    @Override
    public void setOffset(float f) {
        if (this.f) {
            return;
        }
        float abs = Math.abs(f / getMeasuredWidth());
        float interpolation = k93.i.getInterpolation(abs);
        int right = getRight();
        m09 m09Var = this.e;
        m09Var.setTranslationX(((m09Var.getWidth() * 1.5f) + (right - m09Var.getRight()) + cn.M(32.0f)) * interpolation);
        m09Var.setTranslationY(cn.M(16.0f) * interpolation);
        float f2 = 1.0f;
        float i = Utilities.i(cn.V1(1.0f, 1.5f, interpolation), 1.0f, 0.0f);
        m09Var.setScaleX(i);
        m09Var.setScaleY(i);
        int top = getTop();
        m09 m09Var2 = this.c;
        m09Var2.setTranslationY((((top - m09Var2.getTop()) - (m09Var2.getHeight() * 1.8f)) - cn.M(32.0f)) * abs);
        m09Var2.setTranslationX(cn.M(16.0f) * abs);
        float i2 = Utilities.i(cn.V1(1.0f, 1.8f, abs), 1.0f, 0.0f);
        m09Var2.setScaleX(i2);
        m09Var2.setScaleY(i2);
        float interpolation2 = k93.g.getInterpolation(abs);
        int left = getLeft();
        m09 m09Var3 = this.d;
        m09Var3.setTranslationX((((left - m09Var3.getLeft()) - (m09Var3.getWidth() * 2.5f)) + cn.M(32.0f)) * interpolation2);
        m09Var3.setTranslationY(((m09Var3.getHeight() * 2.5f) + (getBottom() - m09Var3.getBottom()) + cn.M(32.0f)) * interpolation2);
        float i3 = Utilities.i(cn.V1(1.0f, 2.5f, abs), 1.0f, 0.0f);
        m09Var3.setScaleX(i3);
        m09Var3.setScaleY(i3);
        if (abs < 0.4f) {
            f2 = abs / 0.4f;
        }
        m09Var.h = f2;
        m09Var2.h = f2;
        m09Var3.h = f2;
    }
}
