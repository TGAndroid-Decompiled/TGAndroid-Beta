package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ar8 extends FrameLayout implements b18 {
    public final hvb a;
    public final ArrayList b;
    public final zq8 c;
    public final zq8 d;
    public final zq8 e;
    public final boolean f;

    public ar8(Context context, hvb hvbVar) {
        super(context);
        n66[] values;
        this.b = new ArrayList();
        this.a = hvbVar;
        for (n66 n66Var : n66.values()) {
            if (n66Var.e) {
                this.b.add(n66Var);
            }
            if (this.b.size() == 3) {
                break;
            }
        }
        if (this.b.size() < 3) {
            ef4.g(new IllegalArgumentException("There should be at least 3 premium icons!"), true);
            this.f = true;
            return;
        }
        this.c = a(context, 0);
        this.d = a(context, 1);
        this.e = a(context, 2);
        setClipChildren(false);
    }

    public final zq8 a(Context context, int i) {
        n66 n66Var = (n66) this.b.get(i);
        ?? zrVar = new zr(context);
        j2b j2bVar = new j2b(20);
        zrVar.e = j2bVar;
        Paint paint = new Paint(1);
        zrVar.f = paint;
        j2bVar.r = (byte) 12;
        j2bVar.s = (byte) 8;
        j2bVar.t = (byte) 6;
        if (i == 1) {
            j2bVar.N = 1001;
        }
        if (i == 0) {
            j2bVar.N = 1002;
        }
        j2bVar.O = this.a;
        j2bVar.P = lvb.Qk;
        j2bVar.c();
        paint.setColor(-1);
        zrVar.setLayoutParams(j0f.d(-2, -2.0f, 17, 0.0f, 52.0f, 0.0f, 0.0f));
        zrVar.setForeground(n66Var.c);
        zrVar.setBackgroundResource(n66Var.b);
        zrVar.setPadding(pl.M(8.0f));
        zrVar.setBackgroundOuterPadding(pl.M(32.0f));
        addView(zrVar);
        return zrVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f) {
            return;
        }
        int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int M = pl.M(76.0f);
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
        zq8 zq8Var = this.e;
        zq8Var.setTranslationX(((zq8Var.getWidth() * 1.5f) + (right - zq8Var.getRight()) + pl.M(32.0f)) * interpolation);
        zq8Var.setTranslationY(pl.M(16.0f) * interpolation);
        float f2 = 1.0f;
        float i = Utilities.i(pl.T1(1.0f, 1.5f, interpolation), 1.0f, 0.0f);
        zq8Var.setScaleX(i);
        zq8Var.setScaleY(i);
        int top = getTop();
        zq8 zq8Var2 = this.c;
        zq8Var2.setTranslationY((((top - zq8Var2.getTop()) - (zq8Var2.getHeight() * 1.8f)) - pl.M(32.0f)) * abs);
        zq8Var2.setTranslationX(pl.M(16.0f) * abs);
        float i2 = Utilities.i(pl.T1(1.0f, 1.8f, abs), 1.0f, 0.0f);
        zq8Var2.setScaleX(i2);
        zq8Var2.setScaleY(i2);
        float interpolation2 = j63.g.getInterpolation(abs);
        int left = getLeft();
        zq8 zq8Var3 = this.d;
        zq8Var3.setTranslationX((((left - zq8Var3.getLeft()) - (zq8Var3.getWidth() * 2.5f)) + pl.M(32.0f)) * interpolation2);
        zq8Var3.setTranslationY(((zq8Var3.getHeight() * 2.5f) + (getBottom() - zq8Var3.getBottom()) + pl.M(32.0f)) * interpolation2);
        float i3 = Utilities.i(pl.T1(1.0f, 2.5f, abs), 1.0f, 0.0f);
        zq8Var3.setScaleX(i3);
        zq8Var3.setScaleY(i3);
        if (abs < 0.4f) {
            f2 = abs / 0.4f;
        }
        zq8Var.h = f2;
        zq8Var2.h = f2;
        zq8Var3.h = f2;
    }
}
