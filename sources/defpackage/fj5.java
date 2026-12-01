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
public final class fj5 extends FrameLayout implements vsb {
    public final lm E;
    public boolean F;
    public final lm G;
    public long H;
    public int I;
    public qp8 J;
    public Drawable K;
    public final ne0 a;
    public final wb b;
    public final bc0 c;
    public int d;
    public TLRPC.User e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final iz2 s;
    public final qh2 w;
    public final boolean x;
    public boolean y;

    public fj5(ysb ysbVar, Context context, boolean z) {
        super(context);
        this.c = new bc0((ysb) null);
        this.h = bgc.t0;
        q53 q53Var = q53.h;
        this.E = new lm(this, 0L, 350L, q53Var);
        this.G = new lm(this, 0L, 350L, q53Var);
        this.I = ctb.d6;
        this.x = z;
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        ne0Var.setRoundRadius(gl.M(27.0f));
        addView(ne0Var, uxe.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        wb wbVar = new wb(context, (byte) 21);
        this.b = wbVar;
        nr7.i(wbVar);
        aub.X(wbVar, ctb.G6, ysbVar);
        wbVar.setTextSize(1, 12.0f);
        wbVar.setMaxLines(1);
        wbVar.setGravity(49);
        wbVar.setLines(1);
        wbVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(wbVar, uxe.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        iz2 iz2Var = new iz2(context, ysbVar);
        this.s = iz2Var;
        addView(iz2Var, uxe.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = ctb.W8;
        int i2 = ctb.U8;
        hz2 hz2Var = iz2Var.a;
        hz2Var.v = i;
        hz2Var.w = i2;
        iz2Var.setGravity(5);
        if (z) {
            qh2 qh2Var = new qh2(21, ysbVar, context);
            this.w = qh2Var;
            qh2Var.b(ctb.B5, ctb.h5, ctb.C5);
            qh2Var.setDrawUnchecked(false);
            qh2Var.setDrawBackgroundAsArc(4);
            qh2Var.setProgressDelegate(new u25(this, (byte) 10));
            addView(qh2Var, uxe.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            qh2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = bh3.D(j);
        ne0 ne0Var = this.a;
        int i = this.h;
        bc0 bc0Var = this.c;
        wb wbVar = this.b;
        if (D) {
            TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(j));
            this.e = X1;
            if (charSequence != null) {
                wbVar.setText(charSequence);
            } else if (X1 != null) {
                wbVar.setText(ogc.k(X1, true));
            } else {
                wbVar.setText("");
            }
            bc0Var.q(this.e);
            ne0Var.g(this.e, bc0Var);
        } else {
            TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-j));
            if (charSequence != null) {
                wbVar.setText(charSequence);
            } else if (M0 != null) {
                wbVar.setText(M0.title);
            } else {
                wbVar.setText("");
            }
            bc0Var.p(M0);
            this.e = null;
            ne0Var.g(M0, bc0Var);
        }
        c(false);
        b(0);
    }

    public final void b(int i) {
        int i2;
        int i3 = fg7.s5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = fg7.s1(i5).X1(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i == 0 || (i & 256) != 0 || (i & 2048) != 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) fg7.s1(i5).R.f(this.f);
            iz2 iz2Var = this.s;
            if (dialog != null && (i2 = dialog.unread_count) != 0) {
                if (this.d != i2) {
                    this.d = i2;
                    iz2Var.a.c(i2, this.r);
                    return;
                }
                return;
            }
            this.d = 0;
            iz2Var.a.c(0, this.r);
        }
    }

    public final void c(boolean z) {
        TL_account.RequirementToContact requirementToContact;
        boolean z2;
        if (this.y && this.e != null) {
            requirementToContact = fg7.s1(this.h).P2(this.e.id);
        } else {
            requirementToContact = null;
        }
        boolean z3 = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.F == z3 && this.H == bh3.j(requirementToContact)) {
            return;
        }
        this.F = z3;
        this.H = bh3.j(requirementToContact);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fj5.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public long getDialogId() {
        return this.f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            ne0 ne0Var = this.a;
            int measuredWidth = (ne0Var.getMeasuredWidth() / 2) + ne0Var.getLeft();
            int measuredHeight = (ne0Var.getMeasuredHeight() / 2) + ne0Var.getTop();
            ctb.n0.setColor(ctb.w0(null, ctb.B5, false));
            ctb.n0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, gl.M(28.0f), ctb.n0);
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
            iz2 iz2Var = this.s;
            if (iz2Var != null) {
                iz2Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
