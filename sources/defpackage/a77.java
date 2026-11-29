package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class a77 extends FrameLayout implements tqb {
    public final wqb a;
    public final io b;
    public final io c;

    public a77(Context context, wqb wqbVar) {
        super(context);
        this.a = wqbVar;
        io ioVar = new io(true, true, true);
        this.b = ioVar;
        r53 r53Var = r53.h;
        ioVar.n(0.3f, 430L, r53Var);
        ioVar.x(hm.o());
        ioVar.u(brb.v0(brb.A8, wqbVar));
        ioVar.w(hm.L(18.0f));
        ioVar.q(!nd6.a0);
        ioVar.setCallback(this);
        Point point = hm.q;
        ioVar.N = point.x;
        io ioVar2 = new io(true, true, true);
        this.c = ioVar2;
        ioVar2.n(0.3f, 430L, r53Var);
        ioVar2.u(brb.v0(brb.B8, wqbVar));
        ioVar2.w(hm.L(14.0f));
        ioVar2.q(!nd6.a0);
        ioVar2.setCallback(this);
        ioVar2.N = point.x;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        if (z && !nd6.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c.t(charSequence, z2, true);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.B8));
    }

    public final void b(CharSequence charSequence, boolean z) {
        boolean z2;
        if (z && !nd6.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b.t(charSequence, z2, true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int L = hm.L(29.0f);
        int L2 = hm.L(18.83f);
        io ioVar = this.c;
        int paddingLeft = getPaddingLeft();
        int L3 = r0 - hm.L(32.0f);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int L4 = hm.L(32.0f) + r0;
        io ioVar2 = this.b;
        ioVar2.setBounds(paddingLeft, L3, measuredWidth, L4);
        ioVar2.draw(canvas);
        ioVar.setBounds(getPaddingLeft(), r0 - hm.L(32.0f), getMeasuredWidth() - getPaddingRight(), hm.L(32.0f) + r0);
        ioVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(56.0f), 1073741824));
        setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
    }

    @Override
    public final void updateColors() {
        try {
            io ioVar = this.b;
            wqb wqbVar = this.a;
            if (ioVar != null) {
                ioVar.u(brb.v0(brb.A8, wqbVar));
            }
            io ioVar2 = this.c;
            if (ioVar2 != null) {
                ioVar2.u(brb.v0(brb.B8, wqbVar));
            }
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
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
