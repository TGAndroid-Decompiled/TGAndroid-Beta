package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class f87 extends FrameLayout implements tue {
    public final wue a;
    public final wo b;
    public final wo c;

    public f87(Context context, wue wueVar) {
        super(context);
        this.a = wueVar;
        wo woVar = new wo(true, true, true);
        this.b = woVar;
        t43 t43Var = t43.h;
        woVar.n(0.3f, 430L, t43Var);
        woVar.x(pm.o());
        woVar.u(ave.u0(ave.u8, wueVar));
        woVar.w(pm.M(18.0f));
        woVar.q(!rf6.a0);
        woVar.setCallback(this);
        Point point = pm.q;
        woVar.N = point.x;
        wo woVar2 = new wo(true, true, true);
        this.c = woVar2;
        woVar2.n(0.3f, 430L, t43Var);
        woVar2.u(ave.u0(ave.v8, wueVar));
        woVar2.w(pm.M(14.0f));
        woVar2.q(!rf6.a0);
        woVar2.setCallback(this);
        woVar2.N = point.x;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        if (z && !rf6.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c.t(charSequence, z2, true);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.v8));
    }

    public final void b(CharSequence charSequence, boolean z) {
        boolean z2;
        if (z && !rf6.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b.t(charSequence, z2, true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = pm.M(29.0f);
        int M2 = pm.M(18.83f);
        wo woVar = this.c;
        int paddingLeft = getPaddingLeft();
        int M3 = r0 - pm.M(32.0f);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int M4 = pm.M(32.0f) + r0;
        wo woVar2 = this.b;
        woVar2.setBounds(paddingLeft, M3, measuredWidth, M4);
        woVar2.draw(canvas);
        woVar.setBounds(getPaddingLeft(), r0 - pm.M(32.0f), getMeasuredWidth() - getPaddingRight(), pm.M(32.0f) + r0);
        woVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), 1073741824));
        setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
    }

    @Override
    public final void updateColors() {
        try {
            wo woVar = this.b;
            wue wueVar = this.a;
            if (woVar != null) {
                woVar.u(ave.u0(ave.u8, wueVar));
            }
            wo woVar2 = this.c;
            if (woVar2 != null) {
                woVar2.u(ave.u0(ave.v8, wueVar));
            }
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.b != drawable && this.c != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
