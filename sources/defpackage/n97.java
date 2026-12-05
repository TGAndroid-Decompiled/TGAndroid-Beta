package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class n97 extends FrameLayout implements evb {
    public final hvb a;
    public final un b;
    public final un c;

    public n97(Context context, hvb hvbVar) {
        super(context);
        this.a = hvbVar;
        un unVar = new un(true, true, true);
        this.b = unVar;
        j63 j63Var = j63.h;
        unVar.n(0.3f, 430L, j63Var);
        unVar.x(pl.o());
        unVar.u(lvb.v0(lvb.A8, hvbVar));
        unVar.w(pl.M(18.0f));
        unVar.q(!ag6.a0);
        unVar.setCallback(this);
        Point point = pl.q;
        unVar.N = point.x;
        un unVar2 = new un(true, true, true);
        this.c = unVar2;
        unVar2.n(0.3f, 430L, j63Var);
        unVar2.u(lvb.v0(lvb.B8, hvbVar));
        unVar2.w(pl.M(14.0f));
        unVar2.q(!ag6.a0);
        unVar2.setCallback(this);
        unVar2.N = point.x;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        if (z && !ag6.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c.t(charSequence, z2, true);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.B8));
    }

    public final void b(CharSequence charSequence, boolean z) {
        boolean z2;
        if (z && !ag6.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b.t(charSequence, z2, true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = pl.M(29.0f);
        int M2 = pl.M(18.83f);
        un unVar = this.c;
        int paddingLeft = getPaddingLeft();
        int M3 = r0 - pl.M(32.0f);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int M4 = pl.M(32.0f) + r0;
        un unVar2 = this.b;
        unVar2.setBounds(paddingLeft, M3, measuredWidth, M4);
        unVar2.draw(canvas);
        unVar.setBounds(getPaddingLeft(), r0 - pl.M(32.0f), getMeasuredWidth() - getPaddingRight(), pl.M(32.0f) + r0);
        unVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(56.0f), 1073741824));
        setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
    }

    @Override
    public final void updateColors() {
        try {
            un unVar = this.b;
            hvb hvbVar = this.a;
            if (unVar != null) {
                unVar.u(lvb.v0(lvb.A8, hvbVar));
            }
            un unVar2 = this.c;
            if (unVar2 != null) {
                unVar2.u(lvb.v0(lvb.B8, hvbVar));
            }
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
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
