package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class rp8 extends FrameLayout implements uz7 {
    public final stb a;
    public final ArrayList b;
    public final qp8 c;
    public final qp8 d;
    public final qp8 e;
    public final boolean f;

    public rp8(Context context, stb stbVar) {
        super(context);
        d66[] values;
        this.b = new ArrayList();
        this.a = stbVar;
        for (d66 d66Var : d66.values()) {
            if (d66Var.e) {
                this.b.add(d66Var);
            }
            if (this.b.size() == 3) {
                break;
            }
        }
        if (this.b.size() < 3) {
            ve4.g(new IllegalArgumentException("There should be at least 3 premium icons!"), true);
            this.f = true;
            return;
        }
        this.c = a(context, 0);
        this.d = a(context, 1);
        this.e = a(context, 2);
        setClipChildren(false);
    }

    public final qp8 a(Context context, int i) {
        d66 d66Var = (d66) this.b.get(i);
        ?? yrVar = new yr(context);
        w0b w0bVar = new w0b(20);
        yrVar.e = w0bVar;
        Paint paint = new Paint(1);
        yrVar.f = paint;
        w0bVar.r = (byte) 12;
        w0bVar.s = (byte) 8;
        w0bVar.t = (byte) 6;
        if (i == 1) {
            w0bVar.N = 1001;
        }
        if (i == 0) {
            w0bVar.N = 1002;
        }
        w0bVar.O = this.a;
        w0bVar.P = xtb.Qk;
        w0bVar.c();
        paint.setColor(-1);
        yrVar.setLayoutParams(tye.d(-2, -2.0f, 17, 0.0f, 52.0f, 0.0f, 0.0f));
        yrVar.setForeground(d66Var.c);
        yrVar.setBackgroundResource(d66Var.b);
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
        qp8 qp8Var = this.e;
        qp8Var.setTranslationX(((qp8Var.getWidth() * 1.5f) + (right - qp8Var.getRight()) + ol.M(32.0f)) * interpolation);
        qp8Var.setTranslationY(ol.M(16.0f) * interpolation);
        float f2 = 1.0f;
        float i = Utilities.i(ol.S1(1.0f, 1.5f, interpolation), 1.0f, 0.0f);
        qp8Var.setScaleX(i);
        qp8Var.setScaleY(i);
        int top = getTop();
        qp8 qp8Var2 = this.c;
        qp8Var2.setTranslationY((((top - qp8Var2.getTop()) - (qp8Var2.getHeight() * 1.8f)) - ol.M(32.0f)) * abs);
        qp8Var2.setTranslationX(ol.M(16.0f) * abs);
        float i2 = Utilities.i(ol.S1(1.0f, 1.8f, abs), 1.0f, 0.0f);
        qp8Var2.setScaleX(i2);
        qp8Var2.setScaleY(i2);
        float interpolation2 = j63.g.getInterpolation(abs);
        int left = getLeft();
        qp8 qp8Var3 = this.d;
        qp8Var3.setTranslationX((((left - qp8Var3.getLeft()) - (qp8Var3.getWidth() * 2.5f)) + ol.M(32.0f)) * interpolation2);
        qp8Var3.setTranslationY(((qp8Var3.getHeight() * 2.5f) + (getBottom() - qp8Var3.getBottom()) + ol.M(32.0f)) * interpolation2);
        float i3 = Utilities.i(ol.S1(1.0f, 2.5f, abs), 1.0f, 0.0f);
        qp8Var3.setScaleX(i3);
        qp8Var3.setScaleY(i3);
        if (abs < 0.4f) {
            f2 = abs / 0.4f;
        }
        qp8Var.h = f2;
        qp8Var2.h = f2;
        qp8Var3.h = f2;
    }
}
