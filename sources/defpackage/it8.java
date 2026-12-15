package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class it8 extends FrameLayout implements l38 {
    public final cyb a;
    public final ArrayList b;
    public final ht8 c;
    public final ht8 d;
    public final ht8 e;
    public final boolean f;

    public it8(Context context, cyb cybVar) {
        super(context);
        y86[] values;
        this.b = new ArrayList();
        this.a = cybVar;
        for (y86 y86Var : y86.values()) {
            if (y86Var.e) {
                this.b.add(y86Var);
            }
            if (this.b.size() == 3) {
                break;
            }
        }
        if (this.b.size() < 3) {
            cg4.g(new IllegalArgumentException("There should be at least 3 premium icons!"), true);
            this.f = true;
            return;
        }
        this.c = a(context, 0);
        this.d = a(context, 1);
        this.e = a(context, 2);
        setClipChildren(false);
    }

    public final ht8 a(Context context, int i) {
        y86 y86Var = (y86) this.b.get(i);
        ?? msVar = new ms(context);
        b5b b5bVar = new b5b(20);
        msVar.e = b5bVar;
        Paint paint = new Paint(1);
        msVar.f = paint;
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
        b5bVar.P = gyb.Ik;
        b5bVar.c();
        paint.setColor(-1);
        msVar.setLayoutParams(l3f.d(-2, -2.0f, 17, 0.0f, 52.0f, 0.0f, 0.0f));
        msVar.setForeground(y86Var.c);
        msVar.setBackgroundResource(y86Var.b);
        msVar.setPadding(bm.M(8.0f));
        msVar.setBackgroundOuterPadding(bm.M(32.0f));
        addView(msVar);
        return msVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f) {
            return;
        }
        int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int M = bm.M(76.0f);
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
        float interpolation = f73.i.getInterpolation(abs);
        int right = getRight();
        ht8 ht8Var = this.e;
        ht8Var.setTranslationX(((ht8Var.getWidth() * 1.5f) + (right - ht8Var.getRight()) + bm.M(32.0f)) * interpolation);
        ht8Var.setTranslationY(bm.M(16.0f) * interpolation);
        float f2 = 1.0f;
        float i = Utilities.i(bm.U1(1.0f, 1.5f, interpolation), 1.0f, 0.0f);
        ht8Var.setScaleX(i);
        ht8Var.setScaleY(i);
        int top = getTop();
        ht8 ht8Var2 = this.c;
        ht8Var2.setTranslationY((((top - ht8Var2.getTop()) - (ht8Var2.getHeight() * 1.8f)) - bm.M(32.0f)) * abs);
        ht8Var2.setTranslationX(bm.M(16.0f) * abs);
        float i2 = Utilities.i(bm.U1(1.0f, 1.8f, abs), 1.0f, 0.0f);
        ht8Var2.setScaleX(i2);
        ht8Var2.setScaleY(i2);
        float interpolation2 = f73.g.getInterpolation(abs);
        int left = getLeft();
        ht8 ht8Var3 = this.d;
        ht8Var3.setTranslationX((((left - ht8Var3.getLeft()) - (ht8Var3.getWidth() * 2.5f)) + bm.M(32.0f)) * interpolation2);
        ht8Var3.setTranslationY(((ht8Var3.getHeight() * 2.5f) + (getBottom() - ht8Var3.getBottom()) + bm.M(32.0f)) * interpolation2);
        float i3 = Utilities.i(bm.U1(1.0f, 2.5f, abs), 1.0f, 0.0f);
        ht8Var3.setScaleX(i3);
        ht8Var3.setScaleY(i3);
        if (abs < 0.4f) {
            f2 = abs / 0.4f;
        }
        ht8Var.h = f2;
        ht8Var2.h = f2;
        ht8Var3.h = f2;
    }
}
