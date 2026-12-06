package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class t97 extends FrameLayout implements kvb {
    public final nvb a;
    public final zn b;
    public final zn c;

    public t97(Context context, nvb nvbVar) {
        super(context);
        this.a = nvbVar;
        zn znVar = new zn(true, true, true);
        this.b = znVar;
        n63 n63Var = n63.h;
        znVar.n(0.3f, 430L, n63Var);
        znVar.x(ul.o());
        znVar.u(svb.w0(svb.A8, nvbVar));
        znVar.w(ul.M(18.0f));
        znVar.q(!fg6.a0);
        znVar.setCallback(this);
        Point point = ul.q;
        znVar.N = point.x;
        zn znVar2 = new zn(true, true, true);
        this.c = znVar2;
        znVar2.n(0.3f, 430L, n63Var);
        znVar2.u(svb.w0(svb.B8, nvbVar));
        znVar2.w(ul.M(14.0f));
        znVar2.q(!fg6.a0);
        znVar2.setCallback(this);
        znVar2.N = point.x;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        if (z && !fg6.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c.t(charSequence, z2, true);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.B8));
    }

    public final void b(CharSequence charSequence, boolean z) {
        boolean z2;
        if (z && !fg6.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b.t(charSequence, z2, true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = ul.M(29.0f);
        int M2 = ul.M(18.83f);
        zn znVar = this.c;
        int paddingLeft = getPaddingLeft();
        int M3 = r0 - ul.M(32.0f);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int M4 = ul.M(32.0f) + r0;
        zn znVar2 = this.b;
        znVar2.setBounds(paddingLeft, M3, measuredWidth, M4);
        znVar2.draw(canvas);
        znVar.setBounds(getPaddingLeft(), r0 - ul.M(32.0f), getMeasuredWidth() - getPaddingRight(), ul.M(32.0f) + r0);
        znVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(56.0f), 1073741824));
        setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
    }

    @Override
    public final void updateColors() {
        try {
            zn znVar = this.b;
            nvb nvbVar = this.a;
            if (znVar != null) {
                znVar.u(svb.w0(svb.A8, nvbVar));
            }
            zn znVar2 = this.c;
            if (znVar2 != null) {
                znVar2.u(svb.w0(svb.B8, nvbVar));
            }
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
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
