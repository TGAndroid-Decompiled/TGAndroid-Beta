package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class hr8 extends FrameLayout implements i18 {
    public final nvb a;
    public final ArrayList b;
    public final gr8 c;
    public final gr8 d;
    public final gr8 e;
    public final boolean f;

    public hr8(Context context, nvb nvbVar) {
        super(context);
        s66[] values;
        this.b = new ArrayList();
        this.a = nvbVar;
        for (s66 s66Var : s66.values()) {
            if (s66Var.e) {
                this.b.add(s66Var);
            }
            if (this.b.size() == 3) {
                break;
            }
        }
        if (this.b.size() < 3) {
            if4.g(new IllegalArgumentException("There should be at least 3 premium icons!"), true);
            this.f = true;
            return;
        }
        this.c = a(context, 0);
        this.d = a(context, 1);
        this.e = a(context, 2);
        setClipChildren(false);
    }

    public final gr8 a(Context context, int i) {
        s66 s66Var = (s66) this.b.get(i);
        ?? esVar = new es(context);
        s2b s2bVar = new s2b(20);
        esVar.e = s2bVar;
        Paint paint = new Paint(1);
        esVar.f = paint;
        s2bVar.r = (byte) 12;
        s2bVar.s = (byte) 8;
        s2bVar.t = (byte) 6;
        if (i == 1) {
            s2bVar.N = 1001;
        }
        if (i == 0) {
            s2bVar.N = 1002;
        }
        s2bVar.O = this.a;
        s2bVar.P = svb.Ok;
        s2bVar.c();
        paint.setColor(-1);
        esVar.setLayoutParams(n0f.d(-2, -2.0f, 17, 0.0f, 52.0f, 0.0f, 0.0f));
        esVar.setForeground(s66Var.c);
        esVar.setBackgroundResource(s66Var.b);
        esVar.setPadding(ul.M(8.0f));
        esVar.setBackgroundOuterPadding(ul.M(32.0f));
        addView(esVar);
        return esVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f) {
            return;
        }
        int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int M = ul.M(76.0f);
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
        float interpolation = n63.i.getInterpolation(abs);
        int right = getRight();
        gr8 gr8Var = this.e;
        gr8Var.setTranslationX(((gr8Var.getWidth() * 1.5f) + (right - gr8Var.getRight()) + ul.M(32.0f)) * interpolation);
        gr8Var.setTranslationY(ul.M(16.0f) * interpolation);
        float f2 = 1.0f;
        float i = Utilities.i(ul.T1(1.0f, 1.5f, interpolation), 1.0f, 0.0f);
        gr8Var.setScaleX(i);
        gr8Var.setScaleY(i);
        int top = getTop();
        gr8 gr8Var2 = this.c;
        gr8Var2.setTranslationY((((top - gr8Var2.getTop()) - (gr8Var2.getHeight() * 1.8f)) - ul.M(32.0f)) * abs);
        gr8Var2.setTranslationX(ul.M(16.0f) * abs);
        float i2 = Utilities.i(ul.T1(1.0f, 1.8f, abs), 1.0f, 0.0f);
        gr8Var2.setScaleX(i2);
        gr8Var2.setScaleY(i2);
        float interpolation2 = n63.g.getInterpolation(abs);
        int left = getLeft();
        gr8 gr8Var3 = this.d;
        gr8Var3.setTranslationX((((left - gr8Var3.getLeft()) - (gr8Var3.getWidth() * 2.5f)) + ul.M(32.0f)) * interpolation2);
        gr8Var3.setTranslationY(((gr8Var3.getHeight() * 2.5f) + (getBottom() - gr8Var3.getBottom()) + ul.M(32.0f)) * interpolation2);
        float i3 = Utilities.i(ul.T1(1.0f, 2.5f, abs), 1.0f, 0.0f);
        gr8Var3.setScaleX(i3);
        gr8Var3.setScaleY(i3);
        if (abs < 0.4f) {
            f2 = abs / 0.4f;
        }
        gr8Var.h = f2;
        gr8Var2.h = f2;
        gr8Var3.h = f2;
    }
}
