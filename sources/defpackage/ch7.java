package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class ch7 extends FrameLayout implements c6c {
    public final f6c a;
    public final jo b;
    public final jo c;

    public ch7(Context context, f6c f6cVar) {
        super(context);
        this.a = f6cVar;
        jo joVar = new jo(true, true, true);
        this.b = joVar;
        i83 i83Var = i83.h;
        joVar.n(0.3f, 430L, i83Var);
        joVar.x(cm.o());
        joVar.u(j6c.u0(j6c.u8, f6cVar));
        joVar.w(cm.M(18.0f));
        joVar.q(!on6.a0);
        joVar.setCallback(this);
        Point point = cm.q;
        joVar.N = point.x;
        jo joVar2 = new jo(true, true, true);
        this.c = joVar2;
        joVar2.n(0.3f, 430L, i83Var);
        joVar2.u(j6c.u0(j6c.v8, f6cVar));
        joVar2.w(cm.M(14.0f));
        joVar2.q(!on6.a0);
        joVar2.setCallback(this);
        joVar2.N = point.x;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        if (z && !on6.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c.t(charSequence, z2, true);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.v8));
    }

    public final void b(CharSequence charSequence, boolean z) {
        boolean z2;
        if (z && !on6.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b.t(charSequence, z2, true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = cm.M(29.0f);
        int M2 = cm.M(18.83f);
        jo joVar = this.c;
        int paddingLeft = getPaddingLeft();
        int M3 = r0 - cm.M(32.0f);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int M4 = cm.M(32.0f) + r0;
        jo joVar2 = this.b;
        joVar2.setBounds(paddingLeft, M3, measuredWidth, M4);
        joVar2.draw(canvas);
        joVar.setBounds(getPaddingLeft(), r0 - cm.M(32.0f), getMeasuredWidth() - getPaddingRight(), cm.M(32.0f) + r0);
        joVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(56.0f), 1073741824));
        setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
    }

    @Override
    public final void updateColors() {
        try {
            jo joVar = this.b;
            f6c f6cVar = this.a;
            if (joVar != null) {
                joVar.u(j6c.u0(j6c.u8, f6cVar));
            }
            jo joVar2 = this.c;
            if (joVar2 != null) {
                joVar2.u(j6c.u0(j6c.v8, f6cVar));
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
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
