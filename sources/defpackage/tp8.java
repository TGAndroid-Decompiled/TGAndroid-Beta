package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class tp8 extends FrameLayout implements z08 {
    public final wue a;
    public final ArrayList b;
    public final sp8 c;
    public final sp8 d;
    public final sp8 e;
    public final boolean f;

    public tp8(Context context, wue wueVar) {
        super(context);
        u56[] values;
        this.b = new ArrayList();
        this.a = wueVar;
        for (u56 u56Var : u56.values()) {
            if (u56Var.e) {
                this.b.add(u56Var);
            }
            if (this.b.size() == 3) {
                break;
            }
        }
        if (this.b.size() < 3) {
            qe4.g(new IllegalArgumentException("There should be at least 3 premium icons!"), true);
            this.f = true;
            return;
        }
        this.c = a(context, 0);
        this.d = a(context, 1);
        this.e = a(context, 2);
        setClipChildren(false);
    }

    public final sp8 a(Context context, int i) {
        u56 u56Var = (u56) this.b.get(i);
        ?? atVar = new at(context);
        fya fyaVar = new fya(20);
        atVar.e = fyaVar;
        Paint paint = new Paint(1);
        atVar.f = paint;
        fyaVar.r = (byte) 12;
        fyaVar.s = (byte) 8;
        fyaVar.t = (byte) 6;
        if (i == 1) {
            fyaVar.N = 1001;
        }
        if (i == 0) {
            fyaVar.N = 1002;
        }
        fyaVar.O = this.a;
        fyaVar.P = ave.Ik;
        fyaVar.c();
        paint.setColor(-1);
        atVar.setLayoutParams(g2i.d(-2, -2.0f, 17, 0.0f, 52.0f, 0.0f, 0.0f));
        atVar.setForeground(u56Var.c);
        atVar.setBackgroundResource(u56Var.b);
        atVar.setPadding(pm.M(8.0f));
        atVar.setBackgroundOuterPadding(pm.M(32.0f));
        addView(atVar);
        return atVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f) {
            return;
        }
        int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int M = pm.M(76.0f);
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
        float interpolation = t43.i.getInterpolation(abs);
        int right = getRight();
        sp8 sp8Var = this.e;
        sp8Var.setTranslationX(((sp8Var.getWidth() * 1.5f) + (right - sp8Var.getRight()) + pm.M(32.0f)) * interpolation);
        sp8Var.setTranslationY(pm.M(16.0f) * interpolation);
        float f2 = 1.0f;
        float i = Utilities.i(pm.V1(1.0f, 1.5f, interpolation), 1.0f, 0.0f);
        sp8Var.setScaleX(i);
        sp8Var.setScaleY(i);
        int top = getTop();
        sp8 sp8Var2 = this.c;
        sp8Var2.setTranslationY((((top - sp8Var2.getTop()) - (sp8Var2.getHeight() * 1.8f)) - pm.M(32.0f)) * abs);
        sp8Var2.setTranslationX(pm.M(16.0f) * abs);
        float i2 = Utilities.i(pm.V1(1.0f, 1.8f, abs), 1.0f, 0.0f);
        sp8Var2.setScaleX(i2);
        sp8Var2.setScaleY(i2);
        float interpolation2 = t43.g.getInterpolation(abs);
        int left = getLeft();
        sp8 sp8Var3 = this.d;
        sp8Var3.setTranslationX((((left - sp8Var3.getLeft()) - (sp8Var3.getWidth() * 2.5f)) + pm.M(32.0f)) * interpolation2);
        sp8Var3.setTranslationY(((sp8Var3.getHeight() * 2.5f) + (getBottom() - sp8Var3.getBottom()) + pm.M(32.0f)) * interpolation2);
        float i3 = Utilities.i(pm.V1(1.0f, 2.5f, abs), 1.0f, 0.0f);
        sp8Var3.setScaleX(i3);
        sp8Var3.setScaleY(i3);
        if (abs < 0.4f) {
            f2 = abs / 0.4f;
        }
        sp8Var.h = f2;
        sp8Var2.h = f2;
        sp8Var3.h = f2;
    }
}
