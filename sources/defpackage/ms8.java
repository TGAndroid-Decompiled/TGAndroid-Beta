package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ms8 extends FrameLayout implements n28 {
    public final iwb a;
    public final ArrayList b;
    public final ls8 c;
    public final ls8 d;
    public final ls8 e;
    public final boolean f;

    public ms8(Context context, iwb iwbVar) {
        super(context);
        z76[] values;
        this.b = new ArrayList();
        this.a = iwbVar;
        for (z76 z76Var : z76.values()) {
            if (z76Var.e) {
                this.b.add(z76Var);
            }
            if (this.b.size() == 3) {
                break;
            }
        }
        if (this.b.size() < 3) {
            mf4.g(new IllegalArgumentException("There should be at least 3 premium icons!"), true);
            this.f = true;
            return;
        }
        this.c = a(context, 0);
        this.d = a(context, 1);
        this.e = a(context, 2);
        setClipChildren(false);
    }

    public final ls8 a(Context context, int i) {
        z76 z76Var = (z76) this.b.get(i);
        ?? lsVar = new ls(context);
        n3b n3bVar = new n3b(20);
        lsVar.e = n3bVar;
        Paint paint = new Paint(1);
        lsVar.f = paint;
        n3bVar.r = (byte) 12;
        n3bVar.s = (byte) 8;
        n3bVar.t = (byte) 6;
        if (i == 1) {
            n3bVar.N = 1001;
        }
        if (i == 0) {
            n3bVar.N = 1002;
        }
        n3bVar.O = this.a;
        n3bVar.P = nwb.Ok;
        n3bVar.c();
        paint.setColor(-1);
        lsVar.setLayoutParams(k1f.d(-2, -2.0f, 17, 0.0f, 52.0f, 0.0f, 0.0f));
        lsVar.setForeground(z76Var.c);
        lsVar.setBackgroundResource(z76Var.b);
        lsVar.setPadding(bm.M(8.0f));
        lsVar.setBackgroundOuterPadding(bm.M(32.0f));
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
        int M = bm.M(76.0f);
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
        float interpolation = t63.i.getInterpolation(abs);
        int right = getRight();
        ls8 ls8Var = this.e;
        ls8Var.setTranslationX(((ls8Var.getWidth() * 1.5f) + (right - ls8Var.getRight()) + bm.M(32.0f)) * interpolation);
        ls8Var.setTranslationY(bm.M(16.0f) * interpolation);
        float f2 = 1.0f;
        float i = Utilities.i(bm.U1(1.0f, 1.5f, interpolation), 1.0f, 0.0f);
        ls8Var.setScaleX(i);
        ls8Var.setScaleY(i);
        int top = getTop();
        ls8 ls8Var2 = this.c;
        ls8Var2.setTranslationY((((top - ls8Var2.getTop()) - (ls8Var2.getHeight() * 1.8f)) - bm.M(32.0f)) * abs);
        ls8Var2.setTranslationX(bm.M(16.0f) * abs);
        float i2 = Utilities.i(bm.U1(1.0f, 1.8f, abs), 1.0f, 0.0f);
        ls8Var2.setScaleX(i2);
        ls8Var2.setScaleY(i2);
        float interpolation2 = t63.g.getInterpolation(abs);
        int left = getLeft();
        ls8 ls8Var3 = this.d;
        ls8Var3.setTranslationX((((left - ls8Var3.getLeft()) - (ls8Var3.getWidth() * 2.5f)) + bm.M(32.0f)) * interpolation2);
        ls8Var3.setTranslationY(((ls8Var3.getHeight() * 2.5f) + (getBottom() - ls8Var3.getBottom()) + bm.M(32.0f)) * interpolation2);
        float i3 = Utilities.i(bm.U1(1.0f, 2.5f, abs), 1.0f, 0.0f);
        ls8Var3.setScaleX(i3);
        ls8Var3.setScaleY(i3);
        if (abs < 0.4f) {
            f2 = abs / 0.4f;
        }
        ls8Var.h = f2;
        ls8Var2.h = f2;
        ls8Var3.h = f2;
    }
}
