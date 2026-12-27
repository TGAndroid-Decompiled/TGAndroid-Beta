package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class di7 extends FrameLayout implements hrd {
    public final krd a;
    public final hp b;
    public final hp c;

    public di7(Context context, krd krdVar) {
        super(context);
        this.a = krdVar;
        hp hpVar = new hp(true, true, true);
        this.b = hpVar;
        d93 d93Var = d93.h;
        hpVar.n(0.3f, 430L, d93Var);
        hpVar.x(an.o());
        hpVar.u(ord.u0(ord.u8, krdVar));
        hpVar.w(an.M(18.0f));
        hpVar.q(!qo6.a0);
        hpVar.setCallback(this);
        Point point = an.q;
        hpVar.N = point.x;
        hp hpVar2 = new hp(true, true, true);
        this.c = hpVar2;
        hpVar2.n(0.3f, 430L, d93Var);
        hpVar2.u(ord.u0(ord.v8, krdVar));
        hpVar2.w(an.M(14.0f));
        hpVar2.q(!qo6.a0);
        hpVar2.setCallback(this);
        hpVar2.N = point.x;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        if (z && !qo6.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c.t(charSequence, z2, true);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.v8));
    }

    public final void b(CharSequence charSequence, boolean z) {
        boolean z2;
        if (z && !qo6.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b.t(charSequence, z2, true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = an.M(29.0f);
        int M2 = an.M(18.83f);
        hp hpVar = this.c;
        int paddingLeft = getPaddingLeft();
        int M3 = r0 - an.M(32.0f);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int M4 = an.M(32.0f) + r0;
        hp hpVar2 = this.b;
        hpVar2.setBounds(paddingLeft, M3, measuredWidth, M4);
        hpVar2.draw(canvas);
        hpVar.setBounds(getPaddingLeft(), r0 - an.M(32.0f), getMeasuredWidth() - getPaddingRight(), an.M(32.0f) + r0);
        hpVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(56.0f), 1073741824));
        setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
    }

    @Override
    public final void updateColors() {
        try {
            hp hpVar = this.b;
            krd krdVar = this.a;
            if (hpVar != null) {
                hpVar.u(ord.u0(ord.u8, krdVar));
            }
            hp hpVar2 = this.c;
            if (hpVar2 != null) {
                hpVar2.u(ord.u0(ord.v8, krdVar));
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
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
