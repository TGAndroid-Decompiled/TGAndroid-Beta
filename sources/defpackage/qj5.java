package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class qj5 extends FrameLayout implements tue {
    public final un H;
    public boolean I;
    public final un J;
    public long K;
    public int L;
    public jq8 M;
    public Drawable N;
    public final wf0 a;
    public final ac b;
    public final nd0 c;
    public int d;
    public s8d e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final my2 s;
    public final xg2 w;
    public final boolean x;
    public boolean y;

    public qj5(wue wueVar, Context context, boolean z) {
        super(context);
        this.c = new nd0((wue) null);
        this.h = zhf.w0;
        t43 t43Var = t43.h;
        this.H = new un(this, 0L, 350L, t43Var);
        this.J = new un(this, 0L, 350L, t43Var);
        this.L = ave.X5;
        this.x = z;
        wf0 wf0Var = new wf0(context);
        this.a = wf0Var;
        wf0Var.setRoundRadius(pm.M(27.0f));
        addView(wf0Var, g2i.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        ac acVar = new ac(context, (byte) 25);
        this.b = acVar;
        ws7.i(acVar);
        bwe.X(acVar, ave.A6, wueVar);
        acVar.setTextSize(1, 12.0f);
        acVar.setMaxLines(1);
        acVar.setGravity(49);
        acVar.setLines(1);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(acVar, g2i.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        my2 my2Var = new my2(context, wueVar);
        this.s = my2Var;
        addView(my2Var, g2i.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = ave.Q8;
        int i2 = ave.O8;
        ly2 ly2Var = my2Var.a;
        ly2Var.u = i;
        ly2Var.v = i2;
        my2Var.setGravity(5);
        if (z) {
            xg2 xg2Var = new xg2(21, wueVar, context);
            this.w = xg2Var;
            xg2Var.b(ave.v5, ave.b5, ave.w5);
            xg2Var.setDrawUnchecked(false);
            xg2Var.setDrawBackgroundAsArc(4);
            xg2Var.setProgressDelegate(new dz4(this, (byte) 14));
            addView(xg2Var, g2i.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            xg2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = nth.D(j);
        wf0 wf0Var = this.a;
        int i = this.h;
        nd0 nd0Var = this.c;
        ac acVar = this.b;
        if (D) {
            s8d b2 = gg7.w1(i).b2(Long.valueOf(j));
            this.e = b2;
            if (charSequence != null) {
                acVar.setText(charSequence);
            } else if (b2 != null) {
                acVar.setText(iif.k(b2, true));
            } else {
                acVar.setText("");
            }
            nd0Var.p(this.e);
            wf0Var.g(this.e, nd0Var);
        } else {
            iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
            if (charSequence != null) {
                acVar.setText(charSequence);
            } else if (O0 != null) {
                acVar.setText(O0.title);
            } else {
                acVar.setText("");
            }
            nd0Var.o(O0);
            this.e = null;
            wf0Var.g(O0, nd0Var);
        }
        c(false);
        b(0);
    }

    public final void b(int i) {
        int i2;
        int i3 = gg7.A5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = gg7.w1(i5).b2(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i == 0 || (i & 256) != 0 || (i & 2048) != 0) {
            qub qubVar = (qub) gg7.w1(i5).W.f(this.f);
            my2 my2Var = this.s;
            if (qubVar != null && (i2 = qubVar.unread_count) != 0) {
                if (this.d != i2) {
                    this.d = i2;
                    my2Var.a.c(i2, this.r);
                    return;
                }
                return;
            }
            this.d = 0;
            my2Var.a.c(0, this.r);
        }
    }

    public final void c(boolean z) {
        nrc nrcVar;
        boolean z2;
        if (this.y && this.e != null) {
            nrcVar = gg7.w1(this.h).R2(this.e.id);
        } else {
            nrcVar = null;
        }
        boolean z3 = nrcVar instanceof qrc;
        if (this.I == z3 && this.K == nth.j(nrcVar)) {
            return;
        }
        this.I = z3;
        this.K = nth.j(nrcVar);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj5.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public long getDialogId() {
        return this.f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            wf0 wf0Var = this.a;
            int measuredWidth = (wf0Var.getMeasuredWidth() / 2) + wf0Var.getLeft();
            int measuredHeight = (wf0Var.getMeasuredHeight() / 2) + wf0Var.getTop();
            ave.l0.setColor(ave.v0(null, ave.v5, false));
            ave.l0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, pm.M(28.0f), ave.l0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(86.0f), 1073741824));
        this.s.a.C = pm.M(13.0f);
    }

    @Override
    public final void updateColors() {
        try {
            my2 my2Var = this.s;
            if (my2Var != null) {
                my2Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
