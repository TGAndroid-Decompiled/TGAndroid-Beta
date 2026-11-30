package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class dh5 extends FrameLayout implements hqb {
    public final lm E;
    public boolean F;
    public final lm G;
    public long H;
    public int I;
    public dn8 J;
    public Drawable K;
    public final de0 a;
    public final wb b;
    public final rb0 c;
    public int d;
    public TLRPC.User e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final ny2 s;
    public final xg2 w;
    public final boolean x;
    public boolean y;

    public dh5(kqb kqbVar, Context context, boolean z) {
        super(context);
        this.c = new rb0((kqb) null);
        this.h = pdc.t0;
        t43 t43Var = t43.h;
        this.E = new lm(this, 0L, 350L, t43Var);
        this.G = new lm(this, 0L, 350L, t43Var);
        this.I = pqb.d6;
        this.x = z;
        de0 de0Var = new de0(context);
        this.a = de0Var;
        de0Var.setRoundRadius(gl.M(27.0f));
        addView(de0Var, que.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        wb wbVar = new wb(context, (byte) 21);
        this.b = wbVar;
        ep7.i(wbVar);
        nrb.X(wbVar, pqb.G6, kqbVar);
        wbVar.setTextSize(1, 12.0f);
        wbVar.setMaxLines(1);
        wbVar.setGravity(49);
        wbVar.setLines(1);
        wbVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(wbVar, que.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        ny2 ny2Var = new ny2(context, kqbVar);
        this.s = ny2Var;
        addView(ny2Var, que.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = pqb.W8;
        int i2 = pqb.U8;
        my2 my2Var = ny2Var.a;
        my2Var.v = i;
        my2Var.w = i2;
        ny2Var.setGravity(5);
        if (z) {
            xg2 xg2Var = new xg2(21, kqbVar, context);
            this.w = xg2Var;
            xg2Var.b(pqb.B5, pqb.h5, pqb.C5);
            xg2Var.setDrawUnchecked(false);
            xg2Var.setDrawBackgroundAsArc(4);
            xg2Var.setProgressDelegate(new b15(this, (byte) 10));
            addView(xg2Var, que.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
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
        boolean D = fg3.D(j);
        de0 de0Var = this.a;
        int i = this.h;
        rb0 rb0Var = this.c;
        wb wbVar = this.b;
        if (D) {
            TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(j));
            this.e = X1;
            if (charSequence != null) {
                wbVar.setText(charSequence);
            } else if (X1 != null) {
                wbVar.setText(cec.k(X1, true));
            } else {
                wbVar.setText("");
            }
            rb0Var.q(this.e);
            de0Var.g(this.e, rb0Var);
        } else {
            TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-j));
            if (charSequence != null) {
                wbVar.setText(charSequence);
            } else if (M0 != null) {
                wbVar.setText(M0.title);
            } else {
                wbVar.setText("");
            }
            rb0Var.p(M0);
            this.e = null;
            de0Var.g(M0, rb0Var);
        }
        c(false);
        b(0);
    }

    public final void b(int i) {
        int i2;
        int i3 = ce7.s5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = ce7.s1(i5).X1(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i == 0 || (i & 256) != 0 || (i & 2048) != 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) ce7.s1(i5).R.f(this.f);
            ny2 ny2Var = this.s;
            if (dialog != null && (i2 = dialog.unread_count) != 0) {
                if (this.d != i2) {
                    this.d = i2;
                    ny2Var.a.c(i2, this.r);
                    return;
                }
                return;
            }
            this.d = 0;
            ny2Var.a.c(0, this.r);
        }
    }

    public final void c(boolean z) {
        TL_account.RequirementToContact requirementToContact;
        boolean z2;
        if (this.y && this.e != null) {
            requirementToContact = ce7.s1(this.h).P2(this.e.id);
        } else {
            requirementToContact = null;
        }
        boolean z3 = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.F == z3 && this.H == fg3.j(requirementToContact)) {
            return;
        }
        this.F = z3;
        this.H = fg3.j(requirementToContact);
        if (!z) {
            this.E.f(this.F, true);
            if (this.H > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.G.f(z2, true);
        }
        invalidate();
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r20, android.view.View r21, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dh5.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public long getDialogId() {
        return this.f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            de0 de0Var = this.a;
            int measuredWidth = (de0Var.getMeasuredWidth() / 2) + de0Var.getLeft();
            int measuredHeight = (de0Var.getMeasuredHeight() / 2) + de0Var.getTop();
            pqb.n0.setColor(pqb.w0(null, pqb.B5, false));
            pqb.n0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, gl.M(28.0f), pqb.n0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(86.0f), 1073741824));
        this.s.a.D = gl.M(13.0f);
    }

    @Override
    public final void updateColors() {
        try {
            ny2 ny2Var = this.s;
            if (ny2Var != null) {
                ny2Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
