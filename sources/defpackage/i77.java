package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class i77 extends FrameLayout implements qrb {
    public final trb a;
    public final hn b;
    public final hn c;

    public i77(Context context, trb trbVar) {
        super(context);
        this.a = trbVar;
        hn hnVar = new hn(true, true, true);
        this.b = hnVar;
        v43 v43Var = v43.h;
        hnVar.n(0.3f, 430L, v43Var);
        hnVar.x(hl.o());
        hnVar.u(xrb.v0(xrb.A8, trbVar));
        hnVar.w(hl.M(18.0f));
        hnVar.q(!xd6.a0);
        hnVar.setCallback(this);
        Point point = hl.q;
        hnVar.N = point.x;
        hn hnVar2 = new hn(true, true, true);
        this.c = hnVar2;
        hnVar2.n(0.3f, 430L, v43Var);
        hnVar2.u(xrb.v0(xrb.B8, trbVar));
        hnVar2.w(hl.M(14.0f));
        hnVar2.q(!xd6.a0);
        hnVar2.setCallback(this);
        hnVar2.N = point.x;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        if (z && !xd6.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c.t(charSequence, z2, true);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.B8));
    }

    public final void b(CharSequence charSequence, boolean z) {
        boolean z2;
        if (z && !xd6.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b.t(charSequence, z2, true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = hl.M(29.0f);
        int M2 = hl.M(18.83f);
        hn hnVar = this.c;
        int paddingLeft = getPaddingLeft();
        int M3 = r0 - hl.M(32.0f);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int M4 = hl.M(32.0f) + r0;
        hn hnVar2 = this.b;
        hnVar2.setBounds(paddingLeft, M3, measuredWidth, M4);
        hnVar2.draw(canvas);
        hnVar.setBounds(getPaddingLeft(), r0 - hl.M(32.0f), getMeasuredWidth() - getPaddingRight(), hl.M(32.0f) + r0);
        hnVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(56.0f), 1073741824));
        setPadding(hl.M(18.0f), 0, hl.M(18.0f), 0);
    }

    @Override
    public final void updateColors() {
        try {
            hn hnVar = this.b;
            trb trbVar = this.a;
            if (hnVar != null) {
                hnVar.u(xrb.v0(xrb.A8, trbVar));
            }
            hn hnVar2 = this.c;
            if (hnVar2 != null) {
                hnVar2.u(xrb.v0(xrb.B8, trbVar));
            }
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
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
