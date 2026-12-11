package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class cs8 extends FrameLayout implements c28 {
    public final ewb a;
    public final ArrayList b;
    public final bs8 c;
    public final bs8 d;
    public final bs8 e;
    public final boolean f;

    public cs8(Context context, ewb ewbVar) {
        super(context);
        x76[] values;
        this.b = new ArrayList();
        this.a = ewbVar;
        for (x76 x76Var : x76.values()) {
            if (x76Var.e) {
                this.b.add(x76Var);
            }
            if (this.b.size() == 3) {
                break;
            }
        }
        if (this.b.size() < 3) {
            lf4.g(new IllegalArgumentException("There should be at least 3 premium icons!"), true);
            this.f = true;
            return;
        }
        this.c = a(context, 0);
        this.d = a(context, 1);
        this.e = a(context, 2);
        setClipChildren(false);
    }

    public final bs8 a(Context context, int i) {
        x76 x76Var = (x76) this.b.get(i);
        ?? lsVar = new ls(context);
        j3b j3bVar = new j3b(20);
        lsVar.e = j3bVar;
        Paint paint = new Paint(1);
        lsVar.f = paint;
        j3bVar.r = (byte) 12;
        j3bVar.s = (byte) 8;
        j3bVar.t = (byte) 6;
        if (i == 1) {
            j3bVar.N = 1001;
        }
        if (i == 0) {
            j3bVar.N = 1002;
        }
        j3bVar.O = this.a;
        j3bVar.P = jwb.Ok;
        j3bVar.c();
        paint.setColor(-1);
        lsVar.setLayoutParams(b1f.d(-2, -2.0f, 17, 0.0f, 52.0f, 0.0f, 0.0f));
        lsVar.setForeground(x76Var.c);
        lsVar.setBackgroundResource(x76Var.b);
        lsVar.setPadding(am.M(8.0f));
        lsVar.setBackgroundOuterPadding(am.M(32.0f));
        addView(lsVar);
        return lsVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f) {
            return;
        }
        int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int M = am.M(76.0f);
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
        float interpolation = r63.i.getInterpolation(abs);
        int right = getRight();
        bs8 bs8Var = this.e;
        bs8Var.setTranslationX(((bs8Var.getWidth() * 1.5f) + (right - bs8Var.getRight()) + am.M(32.0f)) * interpolation);
        bs8Var.setTranslationY(am.M(16.0f) * interpolation);
        float f2 = 1.0f;
        float i = Utilities.i(am.U1(1.0f, 1.5f, interpolation), 1.0f, 0.0f);
        bs8Var.setScaleX(i);
        bs8Var.setScaleY(i);
        int top = getTop();
        bs8 bs8Var2 = this.c;
        bs8Var2.setTranslationY((((top - bs8Var2.getTop()) - (bs8Var2.getHeight() * 1.8f)) - am.M(32.0f)) * abs);
        bs8Var2.setTranslationX(am.M(16.0f) * abs);
        float i2 = Utilities.i(am.U1(1.0f, 1.8f, abs), 1.0f, 0.0f);
        bs8Var2.setScaleX(i2);
        bs8Var2.setScaleY(i2);
        float interpolation2 = r63.g.getInterpolation(abs);
        int left = getLeft();
        bs8 bs8Var3 = this.d;
        bs8Var3.setTranslationX((((left - bs8Var3.getLeft()) - (bs8Var3.getWidth() * 2.5f)) + am.M(32.0f)) * interpolation2);
        bs8Var3.setTranslationY(((bs8Var3.getHeight() * 2.5f) + (getBottom() - bs8Var3.getBottom()) + am.M(32.0f)) * interpolation2);
        float i3 = Utilities.i(am.U1(1.0f, 2.5f, abs), 1.0f, 0.0f);
        bs8Var3.setScaleX(i3);
        bs8Var3.setScaleY(i3);
        if (abs < 0.4f) {
            f2 = abs / 0.4f;
        }
        bs8Var.h = f2;
        bs8Var2.h = f2;
        bs8Var3.h = f2;
    }
}
