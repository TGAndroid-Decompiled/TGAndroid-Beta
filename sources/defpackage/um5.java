package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class um5 extends FrameLayout implements rle {
    public final sn H;
    public boolean I;
    public final sn J;
    public long K;
    public int L;
    public gv8 M;
    public Drawable N;
    public final cg0 a;
    public final yb b;
    public final sd0 c;
    public int d;
    public k2d e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final b03 s;
    public final ki2 w;
    public final boolean x;
    public boolean y;

    public um5(ule uleVar, Context context, boolean z) {
        super(context);
        this.c = new sd0((ule) null);
        this.h = t9f.w0;
        i63 i63Var = i63.h;
        this.H = new sn(this, 0L, 350L, i63Var);
        this.J = new sn(this, 0L, 350L, i63Var);
        this.L = yle.X5;
        this.x = z;
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(27.0f));
        addView(cg0Var, euh.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        yb ybVar = new yb(context, (byte) 25);
        this.b = ybVar;
        ex7.i(ybVar);
        ane.X(ybVar, yle.A6, uleVar);
        ybVar.setTextSize(1, 12.0f);
        ybVar.setMaxLines(1);
        ybVar.setGravity(49);
        ybVar.setLines(1);
        ybVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(ybVar, euh.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        b03 b03Var = new b03(context, uleVar);
        this.s = b03Var;
        addView(b03Var, euh.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = yle.Q8;
        int i2 = yle.O8;
        a03 a03Var = b03Var.a;
        a03Var.u = i;
        a03Var.v = i2;
        b03Var.setGravity(5);
        if (z) {
            ki2 ki2Var = new ki2(21, uleVar, context);
            this.w = ki2Var;
            ki2Var.b(yle.v5, yle.b5, yle.w5);
            ki2Var.setDrawUnchecked(false);
            ki2Var.setDrawBackgroundAsArc(4);
            ki2Var.setProgressDelegate(new t15(this, (byte) 14));
            addView(ki2Var, euh.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            ki2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = gj3.D(j);
        cg0 cg0Var = this.a;
        int i = this.h;
        sd0 sd0Var = this.c;
        yb ybVar = this.b;
        if (D) {
            k2d b2 = mk7.w1(i).b2(Long.valueOf(j));
            this.e = b2;
            if (charSequence != null) {
                ybVar.setText(charSequence);
            } else if (b2 != null) {
                ybVar.setText(faf.k(b2, true));
            } else {
                ybVar.setText("");
            }
            sd0Var.p(this.e);
            cg0Var.g(this.e, sd0Var);
        } else {
            bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
            if (charSequence != null) {
                ybVar.setText(charSequence);
            } else if (O0 != null) {
                ybVar.setText(O0.title);
            } else {
                ybVar.setText("");
            }
            sd0Var.o(O0);
            this.e = null;
            cg0Var.g(O0, sd0Var);
        }
        c(false);
        b(0);
    }

    public final void b(int i) {
        int i2;
        int i3 = mk7.A5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = mk7.w1(i5).b2(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i == 0 || (i & 256) != 0 || (i & 2048) != 0) {
            g0c g0cVar = (g0c) mk7.w1(i5).W.f(this.f);
            b03 b03Var = this.s;
            if (g0cVar != null && (i2 = g0cVar.unread_count) != 0) {
                if (this.d != i2) {
                    this.d = i2;
                    b03Var.a.c(i2, this.r);
                    return;
                }
                return;
            }
            this.d = 0;
            b03Var.a.c(0, this.r);
        }
    }

    public final void c(boolean z) {
        koc kocVar;
        boolean z2;
        if (this.y && this.e != null) {
            kocVar = mk7.w1(this.h).R2(this.e.id);
        } else {
            kocVar = null;
        }
        boolean z3 = kocVar instanceof noc;
        if (this.I == z3 && this.K == gj3.j(kocVar)) {
            return;
        }
        this.I = z3;
        this.K = gj3.j(kocVar);
        if (!z) {
            this.H.g(this.I, true);
            if (this.K > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.J.g(z2, true);
        }
        invalidate();
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r20, android.view.View r21, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.um5.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public long getDialogId() {
        return this.f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            cg0 cg0Var = this.a;
            int measuredWidth = (cg0Var.getMeasuredWidth() / 2) + cg0Var.getLeft();
            int measuredHeight = (cg0Var.getMeasuredHeight() / 2) + cg0Var.getTop();
            yle.l0.setColor(yle.v0(null, yle.v5, false));
            yle.l0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, nm.M(28.0f), yle.l0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(86.0f), 1073741824));
        this.s.a.C = nm.M(13.0f);
    }

    @Override
    public final void updateColors() {
        try {
            b03 b03Var = this.s;
            if (b03Var != null) {
                b03Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
