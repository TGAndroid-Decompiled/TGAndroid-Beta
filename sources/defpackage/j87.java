package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class j87 extends FrameLayout implements vsb {
    public final ysb a;
    public final gn b;
    public final gn c;

    public j87(Context context, ysb ysbVar) {
        super(context);
        this.a = ysbVar;
        gn gnVar = new gn(true, true, true);
        this.b = gnVar;
        q53 q53Var = q53.h;
        gnVar.n(0.3f, 430L, q53Var);
        gnVar.x(gl.o());
        gnVar.u(ctb.v0(ctb.A8, ysbVar));
        gnVar.w(gl.M(18.0f));
        gnVar.q(!ve6.a0);
        gnVar.setCallback(this);
        Point point = gl.q;
        gnVar.N = point.x;
        gn gnVar2 = new gn(true, true, true);
        this.c = gnVar2;
        gnVar2.n(0.3f, 430L, q53Var);
        gnVar2.u(ctb.v0(ctb.B8, ysbVar));
        gnVar2.w(gl.M(14.0f));
        gnVar2.q(!ve6.a0);
        gnVar2.setCallback(this);
        gnVar2.N = point.x;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        if (z && !ve6.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c.t(charSequence, z2, true);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.B8));
    }

    public final void b(CharSequence charSequence, boolean z) {
        boolean z2;
        if (z && !ve6.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b.t(charSequence, z2, true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = gl.M(29.0f);
        int M2 = gl.M(18.83f);
        gn gnVar = this.c;
        int paddingLeft = getPaddingLeft();
        int M3 = r0 - gl.M(32.0f);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int M4 = gl.M(32.0f) + r0;
        gn gnVar2 = this.b;
        gnVar2.setBounds(paddingLeft, M3, measuredWidth, M4);
        gnVar2.draw(canvas);
        gnVar.setBounds(getPaddingLeft(), r0 - gl.M(32.0f), getMeasuredWidth() - getPaddingRight(), gl.M(32.0f) + r0);
        gnVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), 1073741824));
        setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
    }

    @Override
    public final void updateColors() {
        try {
            gn gnVar = this.b;
            ysb ysbVar = this.a;
            if (gnVar != null) {
                gnVar.u(ctb.v0(ctb.A8, ysbVar));
            }
            gn gnVar2 = this.c;
            if (gnVar2 != null) {
                gnVar2.u(ctb.v0(ctb.B8, ysbVar));
            }
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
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
