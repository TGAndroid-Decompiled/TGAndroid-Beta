package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class b97 extends FrameLayout implements otb {
    public final rtb a;
    public final tn b;
    public final tn c;

    public b97(Context context, rtb rtbVar) {
        super(context);
        this.a = rtbVar;
        tn tnVar = new tn(true, true, true);
        this.b = tnVar;
        j63 j63Var = j63.h;
        tnVar.n(0.3f, 430L, j63Var);
        tnVar.x(ol.o());
        tnVar.u(wtb.v0(wtb.A8, rtbVar));
        tnVar.w(ol.M(18.0f));
        tnVar.q(!of6.a0);
        tnVar.setCallback(this);
        Point point = ol.q;
        tnVar.N = point.x;
        tn tnVar2 = new tn(true, true, true);
        this.c = tnVar2;
        tnVar2.n(0.3f, 430L, j63Var);
        tnVar2.u(wtb.v0(wtb.B8, rtbVar));
        tnVar2.w(ol.M(14.0f));
        tnVar2.q(!of6.a0);
        tnVar2.setCallback(this);
        tnVar2.N = point.x;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        if (z && !of6.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c.t(charSequence, z2, true);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.B8));
    }

    public final void b(CharSequence charSequence, boolean z) {
        boolean z2;
        if (z && !of6.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b.t(charSequence, z2, true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = ol.M(29.0f);
        int M2 = ol.M(18.83f);
        tn tnVar = this.c;
        int paddingLeft = getPaddingLeft();
        int M3 = r0 - ol.M(32.0f);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int M4 = ol.M(32.0f) + r0;
        tn tnVar2 = this.b;
        tnVar2.setBounds(paddingLeft, M3, measuredWidth, M4);
        tnVar2.draw(canvas);
        tnVar.setBounds(getPaddingLeft(), r0 - ol.M(32.0f), getMeasuredWidth() - getPaddingRight(), ol.M(32.0f) + r0);
        tnVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(56.0f), 1073741824));
        setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
    }

    @Override
    public final void updateColors() {
        try {
            tn tnVar = this.b;
            rtb rtbVar = this.a;
            if (tnVar != null) {
                tnVar.u(wtb.v0(wtb.A8, rtbVar));
            }
            tn tnVar2 = this.c;
            if (tnVar2 != null) {
                tnVar2.u(wtb.v0(wtb.B8, rtbVar));
            }
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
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
