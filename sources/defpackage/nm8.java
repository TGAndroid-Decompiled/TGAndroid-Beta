package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class nm8 extends FrameLayout implements sw7 {
    public final kqb a;
    public final ArrayList b;
    public final mm8 c;
    public final mm8 d;
    public final mm8 e;
    public final boolean f;

    public nm8(Context context, kqb kqbVar) {
        super(context);
        i36[] values;
        this.b = new ArrayList();
        this.a = kqbVar;
        for (i36 i36Var : i36.values()) {
            if (i36Var.e) {
                this.b.add(i36Var);
            }
            if (this.b.size() == 3) {
                break;
            }
        }
        if (this.b.size() < 3) {
            yc4.g(new IllegalArgumentException("There should be at least 3 premium icons!"), true);
            this.f = true;
            return;
        }
        this.c = a(context, 0);
        this.d = a(context, 1);
        this.e = a(context, 2);
        setClipChildren(false);
    }

    public final mm8 a(Context context, int i) {
        i36 i36Var = (i36) this.b.get(i);
        ?? mrVar = new mr(context);
        rxa rxaVar = new rxa(20);
        mrVar.e = rxaVar;
        Paint paint = new Paint(1);
        mrVar.f = paint;
        rxaVar.r = (byte) 12;
        rxaVar.s = (byte) 8;
        rxaVar.t = (byte) 6;
        if (i == 1) {
            rxaVar.N = 1001;
        }
        if (i == 0) {
            rxaVar.N = 1002;
        }
        rxaVar.O = this.a;
        rxaVar.P = pqb.Qk;
        rxaVar.c();
        paint.setColor(-1);
        mrVar.setLayoutParams(que.d(-2, -2.0f, 17, 0.0f, 52.0f, 0.0f, 0.0f));
        mrVar.setForeground(i36Var.c);
        mrVar.setBackgroundResource(i36Var.b);
        mrVar.setPadding(gl.M(8.0f));
        mrVar.setBackgroundOuterPadding(gl.M(32.0f));
        addView(mrVar);
        return mrVar;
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
        float interpolation = t43.i.getInterpolation(abs);
        int right = getRight();
        mm8 mm8Var = this.e;
        mm8Var.setTranslationX(((mm8Var.getWidth() * 1.5f) + (right - mm8Var.getRight()) + gl.M(32.0f)) * interpolation);
        mm8Var.setTranslationY(gl.M(16.0f) * interpolation);
        float f2 = 1.0f;
        float i = Utilities.i(gl.S1(1.0f, 1.5f, interpolation), 1.0f, 0.0f);
        mm8Var.setScaleX(i);
        mm8Var.setScaleY(i);
        int top = getTop();
        mm8 mm8Var2 = this.c;
        mm8Var2.setTranslationY((((top - mm8Var2.getTop()) - (mm8Var2.getHeight() * 1.8f)) - gl.M(32.0f)) * abs);
        mm8Var2.setTranslationX(gl.M(16.0f) * abs);
        float i2 = Utilities.i(gl.S1(1.0f, 1.8f, abs), 1.0f, 0.0f);
        mm8Var2.setScaleX(i2);
        mm8Var2.setScaleY(i2);
        float interpolation2 = t43.g.getInterpolation(abs);
        int left = getLeft();
        mm8 mm8Var3 = this.d;
        mm8Var3.setTranslationX((((left - mm8Var3.getLeft()) - (mm8Var3.getWidth() * 2.5f)) + gl.M(32.0f)) * interpolation2);
        mm8Var3.setTranslationY(((mm8Var3.getHeight() * 2.5f) + (getBottom() - mm8Var3.getBottom()) + gl.M(32.0f)) * interpolation2);
        float i3 = Utilities.i(gl.S1(1.0f, 2.5f, abs), 1.0f, 0.0f);
        mm8Var3.setScaleX(i3);
        mm8Var3.setScaleY(i3);
        if (abs < 0.4f) {
            f2 = abs / 0.4f;
        }
        mm8Var.h = f2;
        mm8Var2.h = f2;
        mm8Var3.h = f2;
    }
}
