package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class qu8 extends FrameLayout implements j58 {
    public final ule a;
    public final ArrayList b;
    public final pu8 c;
    public final pu8 d;
    public final pu8 e;
    public final boolean f;

    public qu8(Context context, ule uleVar) {
        super(context);
        f96[] values;
        this.b = new ArrayList();
        this.a = uleVar;
        for (f96 f96Var : f96.values()) {
            if (f96Var.e) {
                this.b.add(f96Var);
            }
            if (this.b.size() == 3) {
                break;
            }
        }
        if (this.b.size() < 3) {
            ug4.g(new IllegalArgumentException("There should be at least 3 premium icons!"), true);
            this.f = true;
            return;
        }
        this.c = a(context, 0);
        this.d = a(context, 1);
        this.e = a(context, 2);
        setClipChildren(false);
    }

    public final pu8 a(Context context, int i) {
        f96 f96Var = (f96) this.b.get(i);
        ?? ysVar = new ys(context);
        b5b b5bVar = new b5b(20);
        ysVar.e = b5bVar;
        Paint paint = new Paint(1);
        ysVar.f = paint;
        b5bVar.r = (byte) 12;
        b5bVar.s = (byte) 8;
        b5bVar.t = (byte) 6;
        if (i == 1) {
            b5bVar.N = 1001;
        }
        if (i == 0) {
            b5bVar.N = 1002;
        }
        b5bVar.O = this.a;
        b5bVar.P = yle.Ik;
        b5bVar.c();
        paint.setColor(-1);
        ysVar.setLayoutParams(euh.d(-2, -2.0f, 17, 0.0f, 52.0f, 0.0f, 0.0f));
        ysVar.setForeground(f96Var.c);
        ysVar.setBackgroundResource(f96Var.b);
        ysVar.setPadding(nm.M(8.0f));
        ysVar.setBackgroundOuterPadding(nm.M(32.0f));
        addView(ysVar);
        return ysVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f) {
            return;
        }
        int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int M = nm.M(76.0f);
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
        float interpolation = i63.i.getInterpolation(abs);
        int right = getRight();
        pu8 pu8Var = this.e;
        pu8Var.setTranslationX(((pu8Var.getWidth() * 1.5f) + (right - pu8Var.getRight()) + nm.M(32.0f)) * interpolation);
        pu8Var.setTranslationY(nm.M(16.0f) * interpolation);
        float f2 = 1.0f;
        float i = Utilities.i(nm.V1(1.0f, 1.5f, interpolation), 1.0f, 0.0f);
        pu8Var.setScaleX(i);
        pu8Var.setScaleY(i);
        int top = getTop();
        pu8 pu8Var2 = this.c;
        pu8Var2.setTranslationY((((top - pu8Var2.getTop()) - (pu8Var2.getHeight() * 1.8f)) - nm.M(32.0f)) * abs);
        pu8Var2.setTranslationX(nm.M(16.0f) * abs);
        float i2 = Utilities.i(nm.V1(1.0f, 1.8f, abs), 1.0f, 0.0f);
        pu8Var2.setScaleX(i2);
        pu8Var2.setScaleY(i2);
        float interpolation2 = i63.g.getInterpolation(abs);
        int left = getLeft();
        pu8 pu8Var3 = this.d;
        pu8Var3.setTranslationX((((left - pu8Var3.getLeft()) - (pu8Var3.getWidth() * 2.5f)) + nm.M(32.0f)) * interpolation2);
        pu8Var3.setTranslationY(((pu8Var3.getHeight() * 2.5f) + (getBottom() - pu8Var3.getBottom()) + nm.M(32.0f)) * interpolation2);
        float i3 = Utilities.i(nm.V1(1.0f, 2.5f, abs), 1.0f, 0.0f);
        pu8Var3.setScaleX(i3);
        pu8Var3.setScaleY(i3);
        if (abs < 0.4f) {
            f2 = abs / 0.4f;
        }
        pu8Var.h = f2;
        pu8Var2.h = f2;
        pu8Var3.h = f2;
    }
}
