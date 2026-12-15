package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class fb7 extends FrameLayout implements oxb {
    public final rxb a;
    public final io b;
    public final io c;

    public fb7(Context context, rxb rxbVar) {
        super(context);
        this.a = rxbVar;
        io ioVar = new io(true, true, true);
        this.b = ioVar;
        f73 f73Var = f73.h;
        ioVar.n(0.3f, 430L, f73Var);
        ioVar.x(bm.o());
        ioVar.u(vxb.u0(vxb.u8, rxbVar));
        ioVar.w(bm.M(18.0f));
        ioVar.q(!fi6.a0);
        ioVar.setCallback(this);
        Point point = bm.q;
        ioVar.N = point.x;
        io ioVar2 = new io(true, true, true);
        this.c = ioVar2;
        ioVar2.n(0.3f, 430L, f73Var);
        ioVar2.u(vxb.u0(vxb.v8, rxbVar));
        ioVar2.w(bm.M(14.0f));
        ioVar2.q(!fi6.a0);
        ioVar2.setCallback(this);
        ioVar2.N = point.x;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        if (z && !fi6.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c.t(charSequence, z2, true);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.v8));
    }

    public final void b(CharSequence charSequence, boolean z) {
        boolean z2;
        if (z && !fi6.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b.t(charSequence, z2, true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = bm.M(29.0f);
        int M2 = bm.M(18.83f);
        io ioVar = this.c;
        int paddingLeft = getPaddingLeft();
        int M3 = r0 - bm.M(32.0f);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int M4 = bm.M(32.0f) + r0;
        io ioVar2 = this.b;
        ioVar2.setBounds(paddingLeft, M3, measuredWidth, M4);
        ioVar2.draw(canvas);
        ioVar.setBounds(getPaddingLeft(), r0 - bm.M(32.0f), getMeasuredWidth() - getPaddingRight(), bm.M(32.0f) + r0);
        ioVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), 1073741824));
        setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
    }

    @Override
    public final void updateColors() {
        try {
            io ioVar = this.b;
            rxb rxbVar = this.a;
            if (ioVar != null) {
                ioVar.u(vxb.u0(vxb.u8, rxbVar));
            }
            io ioVar2 = this.c;
            if (ioVar2 != null) {
                ioVar2.u(vxb.u0(vxb.v8, rxbVar));
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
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
