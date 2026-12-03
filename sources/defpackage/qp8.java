package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class qp8 extends FrameLayout implements tz7 {
    public final rtb a;
    public final ArrayList b;
    public final pp8 c;
    public final pp8 d;
    public final pp8 e;
    public final boolean f;

    public qp8(Context context, rtb rtbVar) {
        super(context);
        c66[] values;
        this.b = new ArrayList();
        this.a = rtbVar;
        for (c66 c66Var : c66.values()) {
            if (c66Var.e) {
                this.b.add(c66Var);
            }
            if (this.b.size() == 3) {
                break;
            }
        }
        if (this.b.size() < 3) {
            ue4.g(new IllegalArgumentException("There should be at least 3 premium icons!"), true);
            this.f = true;
            return;
        }
        this.c = a(context, 0);
        this.d = a(context, 1);
        this.e = a(context, 2);
        setClipChildren(false);
    }

    public final pp8 a(Context context, int i) {
        c66 c66Var = (c66) this.b.get(i);
        ?? yrVar = new yr(context);
        v0b v0bVar = new v0b(20);
        yrVar.e = v0bVar;
        Paint paint = new Paint(1);
        yrVar.f = paint;
        v0bVar.r = (byte) 12;
        v0bVar.s = (byte) 8;
        v0bVar.t = (byte) 6;
        if (i == 1) {
            v0bVar.N = 1001;
        }
        if (i == 0) {
            v0bVar.N = 1002;
        }
        v0bVar.O = this.a;
        v0bVar.P = wtb.Qk;
        v0bVar.c();
        paint.setColor(-1);
        yrVar.setLayoutParams(sye.d(-2, -2.0f, 17, 0.0f, 52.0f, 0.0f, 0.0f));
        yrVar.setForeground(c66Var.c);
        yrVar.setBackgroundResource(c66Var.b);
        yrVar.setPadding(ol.M(8.0f));
        yrVar.setBackgroundOuterPadding(ol.M(32.0f));
        addView(yrVar);
        return yrVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f) {
            return;
        }
        int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int M = ol.M(76.0f);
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
        float interpolation = j63.i.getInterpolation(abs);
        int right = getRight();
        pp8 pp8Var = this.e;
        pp8Var.setTranslationX(((pp8Var.getWidth() * 1.5f) + (right - pp8Var.getRight()) + ol.M(32.0f)) * interpolation);
        pp8Var.setTranslationY(ol.M(16.0f) * interpolation);
        float f2 = 1.0f;
        float i = Utilities.i(ol.S1(1.0f, 1.5f, interpolation), 1.0f, 0.0f);
        pp8Var.setScaleX(i);
        pp8Var.setScaleY(i);
        int top = getTop();
        pp8 pp8Var2 = this.c;
        pp8Var2.setTranslationY((((top - pp8Var2.getTop()) - (pp8Var2.getHeight() * 1.8f)) - ol.M(32.0f)) * abs);
        pp8Var2.setTranslationX(ol.M(16.0f) * abs);
        float i2 = Utilities.i(ol.S1(1.0f, 1.8f, abs), 1.0f, 0.0f);
        pp8Var2.setScaleX(i2);
        pp8Var2.setScaleY(i2);
        float interpolation2 = j63.g.getInterpolation(abs);
        int left = getLeft();
        pp8 pp8Var3 = this.d;
        pp8Var3.setTranslationX((((left - pp8Var3.getLeft()) - (pp8Var3.getWidth() * 2.5f)) + ol.M(32.0f)) * interpolation2);
        pp8Var3.setTranslationY(((pp8Var3.getHeight() * 2.5f) + (getBottom() - pp8Var3.getBottom()) + ol.M(32.0f)) * interpolation2);
        float i3 = Utilities.i(ol.S1(1.0f, 2.5f, abs), 1.0f, 0.0f);
        pp8Var3.setScaleX(i3);
        pp8Var3.setScaleY(i3);
        if (abs < 0.4f) {
            f2 = abs / 0.4f;
        }
        pp8Var.h = f2;
        pp8Var2.h = f2;
        pp8Var3.h = f2;
    }
}
