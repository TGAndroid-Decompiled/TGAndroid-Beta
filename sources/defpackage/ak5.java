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
public final class ak5 extends FrameLayout implements ptb {
    public final um E;
    public boolean F;
    public final um G;
    public long H;
    public int I;
    public gq8 J;
    public Drawable K;
    public final bf0 a;
    public final xb b;
    public final pc0 c;
    public int d;
    public TLRPC.User e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final c03 s;
    public final ei2 w;
    public final boolean x;
    public boolean y;

    public ak5(stb stbVar, Context context, boolean z) {
        super(context);
        this.c = new pc0((stb) null);
        this.h = ygc.t0;
        k63 k63Var = k63.h;
        this.E = new um(this, 0L, 350L, k63Var);
        this.G = new um(this, 0L, 350L, k63Var);
        this.I = wtb.d6;
        this.x = z;
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        bf0Var.setRoundRadius(pl.M(27.0f));
        addView(bf0Var, sye.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        xb xbVar = new xb(context, (byte) 21);
        this.b = xbVar;
        es7.i(xbVar);
        uub.X(xbVar, wtb.G6, stbVar);
        xbVar.setTextSize(1, 12.0f);
        xbVar.setMaxLines(1);
        xbVar.setGravity(49);
        xbVar.setLines(1);
        xbVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(xbVar, sye.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        c03 c03Var = new c03(context, stbVar);
        this.s = c03Var;
        addView(c03Var, sye.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = wtb.W8;
        int i2 = wtb.U8;
        b03 b03Var = c03Var.a;
        b03Var.v = i;
        b03Var.w = i2;
        c03Var.setGravity(5);
        if (z) {
            ei2 ei2Var = new ei2(21, stbVar, context);
            this.w = ei2Var;
            ei2Var.b(wtb.B5, wtb.h5, wtb.C5);
            ei2Var.setDrawUnchecked(false);
            ei2Var.setDrawBackgroundAsArc(4);
            ei2Var.setProgressDelegate(new p35(this, (byte) 10));
            addView(ei2Var, sye.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            ei2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = vh3.D(j);
        bf0 bf0Var = this.a;
        int i = this.h;
        pc0 pc0Var = this.c;
        xb xbVar = this.b;
        if (D) {
            TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(j));
            this.e = X1;
            if (charSequence != null) {
                xbVar.setText(charSequence);
            } else if (X1 != null) {
                xbVar.setText(mhc.k(X1, true));
            } else {
                xbVar.setText("");
            }
            pc0Var.q(this.e);
            bf0Var.g(this.e, pc0Var);
        } else {
            TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(-j));
            if (charSequence != null) {
                xbVar.setText(charSequence);
            } else if (M0 != null) {
                xbVar.setText(M0.title);
            } else {
                xbVar.setText("");
            }
            pc0Var.p(M0);
            this.e = null;
            bf0Var.g(M0, pc0Var);
        }
        c(false);
        b(0);
    }

    public final void b(int i) {
        int i2;
        int i3 = ah7.u5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = ah7.s1(i5).X1(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i == 0 || (i & 256) != 0 || (i & 2048) != 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) ah7.s1(i5).T.f(this.f);
            c03 c03Var = this.s;
            if (dialog != null && (i2 = dialog.unread_count) != 0) {
                if (this.d != i2) {
                    this.d = i2;
                    c03Var.a.c(i2, this.r);
                    return;
                }
                return;
            }
            this.d = 0;
            c03Var.a.c(0, this.r);
        }
    }

    public final void c(boolean z) {
        TL_account.RequirementToContact requirementToContact;
        boolean z2;
        if (this.y && this.e != null) {
            requirementToContact = ah7.s1(this.h).P2(this.e.id);
        } else {
            requirementToContact = null;
        }
        boolean z3 = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.F == z3 && this.H == vh3.j(requirementToContact)) {
            return;
        }
        this.F = z3;
        this.H = vh3.j(requirementToContact);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ak5.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public long getDialogId() {
        return this.f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            bf0 bf0Var = this.a;
            int measuredWidth = (bf0Var.getMeasuredWidth() / 2) + bf0Var.getLeft();
            int measuredHeight = (bf0Var.getMeasuredHeight() / 2) + bf0Var.getTop();
            wtb.n0.setColor(wtb.w0(null, wtb.B5, false));
            wtb.n0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, pl.M(28.0f), wtb.n0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(86.0f), 1073741824));
        this.s.a.D = pl.M(13.0f);
    }

    @Override
    public final void updateColors() {
        try {
            c03 c03Var = this.s;
            if (c03Var != null) {
                c03Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
