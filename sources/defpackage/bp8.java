package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class bp8 extends FrameLayout implements dz7 {
    public final ysb a;
    public final ArrayList b;
    public final ap8 c;
    public final ap8 d;
    public final ap8 e;
    public final boolean f;

    public bp8(Context context, ysb ysbVar) {
        super(context);
        j56[] values;
        this.b = new ArrayList();
        this.a = ysbVar;
        for (j56 j56Var : j56.values()) {
            if (j56Var.e) {
                this.b.add(j56Var);
            }
            if (this.b.size() == 3) {
                break;
            }
        }
        if (this.b.size() < 3) {
            ae4.g(new IllegalArgumentException("There should be at least 3 premium icons!"), true);
            this.f = true;
            return;
        }
        this.c = a(context, 0);
        this.d = a(context, 1);
        this.e = a(context, 2);
        setClipChildren(false);
    }

    public final ap8 a(Context context, int i) {
        j56 j56Var = (j56) this.b.get(i);
        ?? lrVar = new lr(context);
        c0b c0bVar = new c0b(20);
        lrVar.e = c0bVar;
        Paint paint = new Paint(1);
        lrVar.f = paint;
        c0bVar.r = (byte) 12;
        c0bVar.s = (byte) 8;
        c0bVar.t = (byte) 6;
        if (i == 1) {
            c0bVar.N = 1001;
        }
        if (i == 0) {
            c0bVar.N = 1002;
        }
        c0bVar.O = this.a;
        c0bVar.P = ctb.Qk;
        c0bVar.c();
        paint.setColor(-1);
        lrVar.setLayoutParams(uxe.d(-2, -2.0f, 17, 0.0f, 52.0f, 0.0f, 0.0f));
        lrVar.setForeground(j56Var.c);
        lrVar.setBackgroundResource(j56Var.b);
        lrVar.setPadding(gl.M(8.0f));
        lrVar.setBackgroundOuterPadding(gl.M(32.0f));
        addView(lrVar);
        return lrVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f) {
            return;
        }
        int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int M = gl.M(76.0f);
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
        float interpolation = q53.i.getInterpolation(abs);
        int right = getRight();
        ap8 ap8Var = this.e;
        ap8Var.setTranslationX(((ap8Var.getWidth() * 1.5f) + (right - ap8Var.getRight()) + gl.M(32.0f)) * interpolation);
        ap8Var.setTranslationY(gl.M(16.0f) * interpolation);
        float f2 = 1.0f;
        float i = Utilities.i(gl.S1(1.0f, 1.5f, interpolation), 1.0f, 0.0f);
        ap8Var.setScaleX(i);
        ap8Var.setScaleY(i);
        int top = getTop();
        ap8 ap8Var2 = this.c;
        ap8Var2.setTranslationY((((top - ap8Var2.getTop()) - (ap8Var2.getHeight() * 1.8f)) - gl.M(32.0f)) * abs);
        ap8Var2.setTranslationX(gl.M(16.0f) * abs);
        float i2 = Utilities.i(gl.S1(1.0f, 1.8f, abs), 1.0f, 0.0f);
        ap8Var2.setScaleX(i2);
        ap8Var2.setScaleY(i2);
        float interpolation2 = q53.g.getInterpolation(abs);
        int left = getLeft();
        ap8 ap8Var3 = this.d;
        ap8Var3.setTranslationX((((left - ap8Var3.getLeft()) - (ap8Var3.getWidth() * 2.5f)) + gl.M(32.0f)) * interpolation2);
        ap8Var3.setTranslationY(((ap8Var3.getHeight() * 2.5f) + (getBottom() - ap8Var3.getBottom()) + gl.M(32.0f)) * interpolation2);
        float i3 = Utilities.i(gl.S1(1.0f, 2.5f, abs), 1.0f, 0.0f);
        ap8Var3.setScaleX(i3);
        ap8Var3.setScaleY(i3);
        if (abs < 0.4f) {
            f2 = abs / 0.4f;
        }
        ap8Var.h = f2;
        ap8Var2.h = f2;
        ap8Var3.h = f2;
    }
}
