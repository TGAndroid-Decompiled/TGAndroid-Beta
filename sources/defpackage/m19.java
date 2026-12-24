package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class m19 extends FrameLayout implements nb8 {
    public final h8c a;
    public final ArrayList b;
    public final l19 c;
    public final l19 d;
    public final l19 e;
    public final boolean f;

    public m19(Context context, h8c h8cVar) {
        super(context);
        lf6[] values;
        this.b = new ArrayList();
        this.a = h8cVar;
        for (lf6 lf6Var : lf6.values()) {
            if (lf6Var.e) {
                this.b.add(lf6Var);
            }
            if (this.b.size() == 3) {
                break;
            }
        }
        if (this.b.size() < 3) {
            tk4.g(new IllegalArgumentException("There should be at least 3 premium icons!"), true);
            this.f = true;
            return;
        }
        this.c = a(context, 0);
        this.d = a(context, 1);
        this.e = a(context, 2);
        setClipChildren(false);
    }

    public final l19 a(Context context, int i) {
        lf6 lf6Var = (lf6) this.b.get(i);
        ?? otVar = new ot(context);
        seb sebVar = new seb(20);
        otVar.e = sebVar;
        Paint paint = new Paint(1);
        otVar.f = paint;
        sebVar.r = (byte) 12;
        sebVar.s = (byte) 8;
        sebVar.t = (byte) 6;
        if (i == 1) {
            sebVar.N = 1001;
        }
        if (i == 0) {
            sebVar.N = 1002;
        }
        sebVar.O = this.a;
        sebVar.P = l8c.Ik;
        sebVar.c();
        paint.setColor(-1);
        otVar.setLayoutParams(mgf.d(-2, -2.0f, 17, 0.0f, 52.0f, 0.0f, 0.0f));
        otVar.setForeground(lf6Var.c);
        otVar.setBackgroundResource(lf6Var.b);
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
        float interpolation = m93.i.getInterpolation(abs);
        int right = getRight();
        l19 l19Var = this.e;
        l19Var.setTranslationX(((l19Var.getWidth() * 1.5f) + (right - l19Var.getRight()) + cn.M(32.0f)) * interpolation);
        l19Var.setTranslationY(cn.M(16.0f) * interpolation);
        float f2 = 1.0f;
        float i = Utilities.i(cn.V1(1.0f, 1.5f, interpolation), 1.0f, 0.0f);
        l19Var.setScaleX(i);
        l19Var.setScaleY(i);
        int top = getTop();
        l19 l19Var2 = this.c;
        l19Var2.setTranslationY((((top - l19Var2.getTop()) - (l19Var2.getHeight() * 1.8f)) - cn.M(32.0f)) * abs);
        l19Var2.setTranslationX(cn.M(16.0f) * abs);
        float i2 = Utilities.i(cn.V1(1.0f, 1.8f, abs), 1.0f, 0.0f);
        l19Var2.setScaleX(i2);
        l19Var2.setScaleY(i2);
        float interpolation2 = m93.g.getInterpolation(abs);
        int left = getLeft();
        l19 l19Var3 = this.d;
        l19Var3.setTranslationX((((left - l19Var3.getLeft()) - (l19Var3.getWidth() * 2.5f)) + cn.M(32.0f)) * interpolation2);
        l19Var3.setTranslationY(((l19Var3.getHeight() * 2.5f) + (getBottom() - l19Var3.getBottom()) + cn.M(32.0f)) * interpolation2);
        float i3 = Utilities.i(cn.V1(1.0f, 2.5f, abs), 1.0f, 0.0f);
        l19Var3.setScaleX(i3);
        l19Var3.setScaleY(i3);
        if (abs < 0.4f) {
            f2 = abs / 0.4f;
        }
        l19Var.h = f2;
        l19Var2.h = f2;
        l19Var3.h = f2;
    }
}
