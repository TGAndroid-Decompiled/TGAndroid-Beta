package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class j19 extends FrameLayout implements jb8 {
    public final krd a;
    public final ArrayList b;
    public final i19 c;
    public final i19 d;
    public final i19 e;
    public final boolean f;

    public j19(Context context, krd krdVar) {
        super(context);
        df6[] values;
        this.b = new ArrayList();
        this.a = krdVar;
        for (df6 df6Var : df6.values()) {
            if (df6Var.e) {
                this.b.add(df6Var);
            }
            if (this.b.size() == 3) {
                break;
            }
        }
        if (this.b.size() < 3) {
            mk4.g(new IllegalArgumentException("There should be at least 3 premium icons!"), true);
            this.f = true;
            return;
        }
        this.c = a(context, 0);
        this.d = a(context, 1);
        this.e = a(context, 2);
        setClipChildren(false);
    }

    public final i19 a(Context context, int i) {
        df6 df6Var = (df6) this.b.get(i);
        ?? mtVar = new mt(context);
        meb mebVar = new meb(20);
        mtVar.e = mebVar;
        Paint paint = new Paint(1);
        mtVar.f = paint;
        mebVar.r = (byte) 12;
        mebVar.s = (byte) 8;
        mebVar.t = (byte) 6;
        if (i == 1) {
            mebVar.N = 1001;
        }
        if (i == 0) {
            mebVar.N = 1002;
        }
        mebVar.O = this.a;
        mebVar.P = ord.Ik;
        mebVar.c();
        paint.setColor(-1);
        mtVar.setLayoutParams(tzg.d(-2, -2.0f, 17, 0.0f, 52.0f, 0.0f, 0.0f));
        mtVar.setForeground(df6Var.c);
        mtVar.setBackgroundResource(df6Var.b);
        mtVar.setPadding(an.M(8.0f));
        mtVar.setBackgroundOuterPadding(an.M(32.0f));
        addView(mtVar);
        return mtVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f) {
            return;
        }
        int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int M = an.M(76.0f);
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
        float interpolation = d93.i.getInterpolation(abs);
        int right = getRight();
        i19 i19Var = this.e;
        i19Var.setTranslationX(((i19Var.getWidth() * 1.5f) + (right - i19Var.getRight()) + an.M(32.0f)) * interpolation);
        i19Var.setTranslationY(an.M(16.0f) * interpolation);
        float f2 = 1.0f;
        float i = Utilities.i(an.V1(1.0f, 1.5f, interpolation), 1.0f, 0.0f);
        i19Var.setScaleX(i);
        i19Var.setScaleY(i);
        int top = getTop();
        i19 i19Var2 = this.c;
        i19Var2.setTranslationY((((top - i19Var2.getTop()) - (i19Var2.getHeight() * 1.8f)) - an.M(32.0f)) * abs);
        i19Var2.setTranslationX(an.M(16.0f) * abs);
        float i2 = Utilities.i(an.V1(1.0f, 1.8f, abs), 1.0f, 0.0f);
        i19Var2.setScaleX(i2);
        i19Var2.setScaleY(i2);
        float interpolation2 = d93.g.getInterpolation(abs);
        int left = getLeft();
        i19 i19Var3 = this.d;
        i19Var3.setTranslationX((((left - i19Var3.getLeft()) - (i19Var3.getWidth() * 2.5f)) + an.M(32.0f)) * interpolation2);
        i19Var3.setTranslationY(((i19Var3.getHeight() * 2.5f) + (getBottom() - i19Var3.getBottom()) + an.M(32.0f)) * interpolation2);
        float i3 = Utilities.i(an.V1(1.0f, 2.5f, abs), 1.0f, 0.0f);
        i19Var3.setScaleX(i3);
        i19Var3.setScaleY(i3);
        if (abs < 0.4f) {
            f2 = abs / 0.4f;
        }
        i19Var.h = f2;
        i19Var2.h = f2;
        i19Var3.h = f2;
    }
}
