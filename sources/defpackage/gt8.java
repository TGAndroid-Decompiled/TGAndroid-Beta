package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class gt8 extends FrameLayout implements i38 {
    public final ayb a;
    public final ArrayList b;
    public final ft8 c;
    public final ft8 d;
    public final ft8 e;
    public final boolean f;

    public gt8(Context context, ayb aybVar) {
        super(context);
        w86[] values;
        this.b = new ArrayList();
        this.a = aybVar;
        for (w86 w86Var : w86.values()) {
            if (w86Var.e) {
                this.b.add(w86Var);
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

    public final ft8 a(Context context, int i) {
        w86 w86Var = (w86) this.b.get(i);
        ?? msVar = new ms(context);
        z4b z4bVar = new z4b(20);
        msVar.e = z4bVar;
        Paint paint = new Paint(1);
        msVar.f = paint;
        z4bVar.r = (byte) 12;
        z4bVar.s = (byte) 8;
        z4bVar.t = (byte) 6;
        if (i == 1) {
            z4bVar.N = 1001;
        }
        if (i == 0) {
            z4bVar.N = 1002;
        }
        z4bVar.O = this.a;
        z4bVar.P = eyb.Ik;
        z4bVar.c();
        paint.setColor(-1);
        msVar.setLayoutParams(j3f.d(-2, -2.0f, 17, 0.0f, 52.0f, 0.0f, 0.0f));
        msVar.setForeground(w86Var.c);
        msVar.setBackgroundResource(w86Var.b);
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
        ft8 ft8Var = this.e;
        ft8Var.setTranslationX(((ft8Var.getWidth() * 1.5f) + (right - ft8Var.getRight()) + bm.M(32.0f)) * interpolation);
        ft8Var.setTranslationY(bm.M(16.0f) * interpolation);
        float f2 = 1.0f;
        float i = Utilities.i(bm.U1(1.0f, 1.5f, interpolation), 1.0f, 0.0f);
        ft8Var.setScaleX(i);
        ft8Var.setScaleY(i);
        int top = getTop();
        ft8 ft8Var2 = this.c;
        ft8Var2.setTranslationY((((top - ft8Var2.getTop()) - (ft8Var2.getHeight() * 1.8f)) - bm.M(32.0f)) * abs);
        ft8Var2.setTranslationX(bm.M(16.0f) * abs);
        float i2 = Utilities.i(bm.U1(1.0f, 1.8f, abs), 1.0f, 0.0f);
        ft8Var2.setScaleX(i2);
        ft8Var2.setScaleY(i2);
        float interpolation2 = f73.g.getInterpolation(abs);
        int left = getLeft();
        ft8 ft8Var3 = this.d;
        ft8Var3.setTranslationX((((left - ft8Var3.getLeft()) - (ft8Var3.getWidth() * 2.5f)) + bm.M(32.0f)) * interpolation2);
        ft8Var3.setTranslationY(((ft8Var3.getHeight() * 2.5f) + (getBottom() - ft8Var3.getBottom()) + bm.M(32.0f)) * interpolation2);
        float i3 = Utilities.i(bm.U1(1.0f, 2.5f, abs), 1.0f, 0.0f);
        ft8Var3.setScaleX(i3);
        ft8Var3.setScaleY(i3);
        if (abs < 0.4f) {
            f2 = abs / 0.4f;
        }
        ft8Var.h = f2;
        ft8Var2.h = f2;
        ft8Var3.h = f2;
    }
}
