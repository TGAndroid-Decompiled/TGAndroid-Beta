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
public final class ok5 extends FrameLayout implements kvb {
    public final zm E;
    public boolean F;
    public final zm G;
    public long H;
    public int I;
    public wr8 J;
    public Drawable K;
    public final gf0 a;
    public final zb b;
    public final uc0 c;
    public int d;
    public TLRPC.User e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final g03 s;
    public final ii2 w;
    public final boolean x;
    public boolean y;

    public ok5(nvb nvbVar, Context context, boolean z) {
        super(context);
        this.c = new uc0((nvb) null);
        this.h = uic.t0;
        n63 n63Var = n63.h;
        this.E = new zm(this, 0L, 350L, n63Var);
        this.G = new zm(this, 0L, 350L, n63Var);
        this.I = svb.d6;
        this.x = z;
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        gf0Var.setRoundRadius(ul.M(27.0f));
        addView(gf0Var, n0f.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        zb zbVar = new zb(context, (byte) 21);
        this.b = zbVar;
        yt7.i(zbVar);
        qwb.X(zbVar, svb.G6, nvbVar);
        zbVar.setTextSize(1, 12.0f);
        zbVar.setMaxLines(1);
        zbVar.setGravity(49);
        zbVar.setLines(1);
        zbVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(zbVar, n0f.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        g03 g03Var = new g03(context, nvbVar);
        this.s = g03Var;
        addView(g03Var, n0f.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = svb.W8;
        int i2 = svb.U8;
        f03 f03Var = g03Var.a;
        f03Var.v = i;
        f03Var.w = i2;
        g03Var.setGravity(5);
        if (z) {
            ii2 ii2Var = new ii2(21, nvbVar, context);
            this.w = ii2Var;
            ii2Var.b(svb.B5, svb.h5, svb.C5);
            ii2Var.setDrawUnchecked(false);
            ii2Var.setDrawBackgroundAsArc(4);
            ii2Var.setProgressDelegate(new d45(this, (byte) 10));
            addView(ii2Var, n0f.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            ii2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = ai3.D(j);
        gf0 gf0Var = this.a;
        int i = this.h;
        uc0 uc0Var = this.c;
        zb zbVar = this.b;
        if (D) {
            TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(j));
            this.e = X1;
            if (charSequence != null) {
                zbVar.setText(charSequence);
            } else if (X1 != null) {
                zbVar.setText(ijc.k(X1, true));
            } else {
                zbVar.setText("");
            }
            uc0Var.q(this.e);
            gf0Var.g(this.e, uc0Var);
        } else {
            TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-j));
            if (charSequence != null) {
                zbVar.setText(charSequence);
            } else if (M0 != null) {
                zbVar.setText(M0.title);
            } else {
                zbVar.setText("");
            }
            uc0Var.p(M0);
            this.e = null;
            gf0Var.g(M0, uc0Var);
        }
        c(false);
        b(0);
    }

    public final void b(int i) {
        int i2;
        int i3 = qh7.w5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = qh7.s1(i5).X1(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i == 0 || (i & 256) != 0 || (i & 2048) != 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) qh7.s1(i5).T.f(this.f);
            g03 g03Var = this.s;
            if (dialog != null && (i2 = dialog.unread_count) != 0) {
                if (this.d != i2) {
                    this.d = i2;
                    g03Var.a.c(i2, this.r);
                    return;
                }
                return;
            }
            this.d = 0;
            g03Var.a.c(0, this.r);
        }
    }

    public final void c(boolean z) {
        TL_account.RequirementToContact requirementToContact;
        boolean z2;
        if (this.y && this.e != null) {
            requirementToContact = qh7.s1(this.h).P2(this.e.id);
        } else {
            requirementToContact = null;
        }
        boolean z3 = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.F == z3 && this.H == ai3.j(requirementToContact)) {
            return;
        }
        this.F = z3;
        this.H = ai3.j(requirementToContact);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ok5.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public long getDialogId() {
        return this.f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            gf0 gf0Var = this.a;
            int measuredWidth = (gf0Var.getMeasuredWidth() / 2) + gf0Var.getLeft();
            int measuredHeight = (gf0Var.getMeasuredHeight() / 2) + gf0Var.getTop();
            svb.n0.setColor(svb.x0(null, svb.B5, false));
            svb.n0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, ul.M(28.0f), svb.n0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(86.0f), 1073741824));
        this.s.a.D = ul.M(13.0f);
    }

    @Override
    public final void updateColors() {
        try {
            g03 g03Var = this.s;
            if (g03Var != null) {
                g03Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
