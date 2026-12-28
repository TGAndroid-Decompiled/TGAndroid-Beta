package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class sm5 extends FrameLayout implements tie {
    public final sn H;
    public boolean I;
    public final sn J;
    public long K;
    public int L;
    public ot8 M;
    public Drawable N;
    public final cg0 a;
    public final yb b;
    public final sd0 c;
    public int d;
    public qzc e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final zz2 s;
    public final ji2 w;
    public final boolean x;
    public boolean y;

    public sm5(wie wieVar, Context context, boolean z) {
        super(context);
        this.c = new sd0((wie) null);
        this.h = b6f.w0;
        h63 h63Var = h63.h;
        this.H = new sn(this, 0L, 350L, h63Var);
        this.J = new sn(this, 0L, 350L, h63Var);
        this.L = aje.X5;
        this.x = z;
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(27.0f));
        addView(cg0Var, nqh.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        yb ybVar = new yb(context, (byte) 25);
        this.b = ybVar;
        yv7.i(ybVar);
        cke.X(ybVar, aje.A6, wieVar);
        ybVar.setTextSize(1, 12.0f);
        ybVar.setMaxLines(1);
        ybVar.setGravity(49);
        ybVar.setLines(1);
        ybVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(ybVar, nqh.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        zz2 zz2Var = new zz2(context, wieVar);
        this.s = zz2Var;
        addView(zz2Var, nqh.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = aje.Q8;
        int i2 = aje.O8;
        yz2 yz2Var = zz2Var.a;
        yz2Var.u = i;
        yz2Var.v = i2;
        zz2Var.setGravity(5);
        if (z) {
            ji2 ji2Var = new ji2(21, wieVar, context);
            this.w = ji2Var;
            ji2Var.b(aje.v5, aje.b5, aje.w5);
            ji2Var.setDrawUnchecked(false);
            ji2Var.setDrawBackgroundAsArc(4);
            ji2Var.setProgressDelegate(new s15(this, (byte) 14));
            addView(ji2Var, nqh.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            ji2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = fj3.D(j);
        cg0 cg0Var = this.a;
        int i = this.h;
        sd0 sd0Var = this.c;
        yb ybVar = this.b;
        if (D) {
            qzc b2 = gj7.w1(i).b2(Long.valueOf(j));
            this.e = b2;
            if (charSequence != null) {
                ybVar.setText(charSequence);
            } else if (b2 != null) {
                ybVar.setText(n6f.k(b2, true));
            } else {
                ybVar.setText("");
            }
            sd0Var.p(this.e);
            cg0Var.g(this.e, sd0Var);
        } else {
            tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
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
        int i3 = gj7.A5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = gj7.w1(i5).b2(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i == 0 || (i & 256) != 0 || (i & 2048) != 0) {
            yxb yxbVar = (yxb) gj7.w1(i5).W.f(this.f);
            zz2 zz2Var = this.s;
            if (yxbVar != null && (i2 = yxbVar.unread_count) != 0) {
                if (this.d != i2) {
                    this.d = i2;
                    zz2Var.a.c(i2, this.r);
                    return;
                }
                return;
            }
            this.d = 0;
            zz2Var.a.c(0, this.r);
        }
    }

    public final void c(boolean z) {
        slc slcVar;
        boolean z2;
        if (this.y && this.e != null) {
            slcVar = gj7.w1(this.h).T2(this.e.id);
        } else {
            slcVar = null;
        }
        boolean z3 = slcVar instanceof vlc;
        if (this.I == z3 && this.K == fj3.j(slcVar)) {
            return;
        }
        this.I = z3;
        this.K = fj3.j(slcVar);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sm5.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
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
            aje.l0.setColor(aje.v0(null, aje.v5, false));
            aje.l0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, nm.M(28.0f), aje.l0);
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
            zz2 zz2Var = this.s;
            if (zz2Var != null) {
                zz2Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
