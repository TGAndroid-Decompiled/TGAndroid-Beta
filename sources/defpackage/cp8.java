package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class cp8 extends FrameLayout implements ez7 {
    public final atb a;
    public final ArrayList b;
    public final bp8 c;
    public final bp8 d;
    public final bp8 e;
    public final boolean f;

    public cp8(Context context, atb atbVar) {
        super(context);
        i56[] values;
        this.b = new ArrayList();
        this.a = atbVar;
        for (i56 i56Var : i56.values()) {
            if (i56Var.e) {
                this.b.add(i56Var);
            }
            if (this.b.size() == 3) {
                break;
            }
        }
        if (this.b.size() < 3) {
            zd4.g(new IllegalArgumentException("There should be at least 3 premium icons!"), true);
            this.f = true;
            return;
        }
        this.c = a(context, 0);
        this.d = a(context, 1);
        this.e = a(context, 2);
        setClipChildren(false);
    }

    public final bp8 a(Context context, int i) {
        i56 i56Var = (i56) this.b.get(i);
        ?? lrVar = new lr(context);
        d0b d0bVar = new d0b(20);
        lrVar.e = d0bVar;
        Paint paint = new Paint(1);
        lrVar.f = paint;
        d0bVar.r = (byte) 12;
        d0bVar.s = (byte) 8;
        d0bVar.t = (byte) 6;
        if (i == 1) {
            d0bVar.N = 1001;
        }
        if (i == 0) {
            d0bVar.N = 1002;
        }
        d0bVar.O = this.a;
        d0bVar.P = etb.Qk;
        d0bVar.c();
        paint.setColor(-1);
        lrVar.setLayoutParams(vxe.d(-2, -2.0f, 17, 0.0f, 52.0f, 0.0f, 0.0f));
        lrVar.setForeground(i56Var.c);
        lrVar.setBackgroundResource(i56Var.b);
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
        bp8 bp8Var = this.e;
        bp8Var.setTranslationX(((bp8Var.getWidth() * 1.5f) + (right - bp8Var.getRight()) + gl.M(32.0f)) * interpolation);
        bp8Var.setTranslationY(gl.M(16.0f) * interpolation);
        float f2 = 1.0f;
        float i = Utilities.i(gl.S1(1.0f, 1.5f, interpolation), 1.0f, 0.0f);
        bp8Var.setScaleX(i);
        bp8Var.setScaleY(i);
        int top = getTop();
        bp8 bp8Var2 = this.c;
        bp8Var2.setTranslationY((((top - bp8Var2.getTop()) - (bp8Var2.getHeight() * 1.8f)) - gl.M(32.0f)) * abs);
        bp8Var2.setTranslationX(gl.M(16.0f) * abs);
        float i2 = Utilities.i(gl.S1(1.0f, 1.8f, abs), 1.0f, 0.0f);
        bp8Var2.setScaleX(i2);
        bp8Var2.setScaleY(i2);
        float interpolation2 = q53.g.getInterpolation(abs);
        int left = getLeft();
        bp8 bp8Var3 = this.d;
        bp8Var3.setTranslationX((((left - bp8Var3.getLeft()) - (bp8Var3.getWidth() * 2.5f)) + gl.M(32.0f)) * interpolation2);
        bp8Var3.setTranslationY(((bp8Var3.getHeight() * 2.5f) + (getBottom() - bp8Var3.getBottom()) + gl.M(32.0f)) * interpolation2);
        float i3 = Utilities.i(gl.S1(1.0f, 2.5f, abs), 1.0f, 0.0f);
        bp8Var3.setScaleX(i3);
        bp8Var3.setScaleY(i3);
        if (abs < 0.4f) {
            f2 = abs / 0.4f;
        }
        bp8Var.h = f2;
        bp8Var2.h = f2;
        bp8Var3.h = f2;
    }
}
