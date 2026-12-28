package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class db7 extends FrameLayout implements tie {
    public final wie a;
    public final uo b;
    public final uo c;

    public db7(Context context, wie wieVar) {
        super(context);
        this.a = wieVar;
        uo uoVar = new uo(true, true, true);
        this.b = uoVar;
        h63 h63Var = h63.h;
        uoVar.n(0.3f, 430L, h63Var);
        uoVar.x(nm.o());
        uoVar.u(aje.u0(aje.u8, wieVar));
        uoVar.w(nm.M(18.0f));
        uoVar.q(!ki6.a0);
        uoVar.setCallback(this);
        Point point = nm.q;
        uoVar.N = point.x;
        uo uoVar2 = new uo(true, true, true);
        this.c = uoVar2;
        uoVar2.n(0.3f, 430L, h63Var);
        uoVar2.u(aje.u0(aje.v8, wieVar));
        uoVar2.w(nm.M(14.0f));
        uoVar2.q(!ki6.a0);
        uoVar2.setCallback(this);
        uoVar2.N = point.x;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        if (z && !ki6.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c.t(charSequence, z2, true);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.v8));
    }

    public final void b(CharSequence charSequence, boolean z) {
        boolean z2;
        if (z && !ki6.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b.t(charSequence, z2, true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = nm.M(29.0f);
        int M2 = nm.M(18.83f);
        uo uoVar = this.c;
        int paddingLeft = getPaddingLeft();
        int M3 = r0 - nm.M(32.0f);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int M4 = nm.M(32.0f) + r0;
        uo uoVar2 = this.b;
        uoVar2.setBounds(paddingLeft, M3, measuredWidth, M4);
        uoVar2.draw(canvas);
        uoVar.setBounds(getPaddingLeft(), r0 - nm.M(32.0f), getMeasuredWidth() - getPaddingRight(), nm.M(32.0f) + r0);
        uoVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(56.0f), 1073741824));
        setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
    }

    @Override
    public final void updateColors() {
        try {
            uo uoVar = this.b;
            wie wieVar = this.a;
            if (uoVar != null) {
                uoVar.u(aje.u0(aje.u8, wieVar));
            }
            uo uoVar2 = this.c;
            if (uoVar2 != null) {
                uoVar2.u(aje.u0(aje.v8, wieVar));
            }
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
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
