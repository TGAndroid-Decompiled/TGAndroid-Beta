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
public final class pm5 extends FrameLayout implements xxb {
    public final gn E;
    public boolean F;
    public final gn G;
    public long H;
    public int I;
    public vt8 J;
    public Drawable K;
    public final mf0 a;
    public final ac b;
    public final ad0 c;
    public int d;
    public TLRPC.User e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final v03 s;
    public final yi2 w;
    public final boolean x;
    public boolean y;

    public pm5(ayb aybVar, Context context, boolean z) {
        super(context);
        this.c = new ad0((ayb) null);
        this.h = glc.t0;
        f73 f73Var = f73.h;
        this.E = new gn(this, 0L, 350L, f73Var);
        this.G = new gn(this, 0L, 350L, f73Var);
        this.I = eyb.X5;
        this.x = z;
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(27.0f));
        addView(mf0Var, j3f.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        ac acVar = new ac(context, (byte) 21);
        this.b = acVar;
        sv7.i(acVar);
        gzb.X(acVar, eyb.A6, aybVar);
        acVar.setTextSize(1, 12.0f);
        acVar.setMaxLines(1);
        acVar.setGravity(49);
        acVar.setLines(1);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(acVar, j3f.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        v03 v03Var = new v03(context, aybVar);
        this.s = v03Var;
        addView(v03Var, j3f.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = eyb.Q8;
        int i2 = eyb.O8;
        u03 u03Var = v03Var.a;
        u03Var.u = i;
        u03Var.v = i2;
        v03Var.setGravity(5);
        if (z) {
            yi2 yi2Var = new yi2(21, aybVar, context);
            this.w = yi2Var;
            yi2Var.b(eyb.v5, eyb.b5, eyb.w5);
            yi2Var.setDrawUnchecked(false);
            yi2Var.setDrawBackgroundAsArc(4);
            yi2Var.setProgressDelegate(new a65(this, (byte) 10));
            addView(yi2Var, j3f.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            yi2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = si3.D(j);
        mf0 mf0Var = this.a;
        int i = this.h;
        ad0 ad0Var = this.c;
        ac acVar = this.b;
        if (D) {
            TLRPC.User X1 = mj7.s1(i).X1(Long.valueOf(j));
            this.e = X1;
            if (charSequence != null) {
                acVar.setText(charSequence);
            } else if (X1 != null) {
                acVar.setText(tlc.k(X1, true));
            } else {
                acVar.setText("");
            }
            ad0Var.q(this.e);
            mf0Var.g(this.e, ad0Var);
        } else {
            TLRPC.Chat M0 = mj7.s1(i).M0(Long.valueOf(-j));
            if (charSequence != null) {
                acVar.setText(charSequence);
            } else if (M0 != null) {
                acVar.setText(M0.title);
            } else {
                acVar.setText("");
            }
            ad0Var.p(M0);
            this.e = null;
            mf0Var.g(M0, ad0Var);
        }
        c(false);
        b(0);
    }

    public final void b(int i) {
        int i2;
        int i3 = mj7.w5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = mj7.s1(i5).X1(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i == 0 || (i & 256) != 0 || (i & 2048) != 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) mj7.s1(i5).T.f(this.f);
            v03 v03Var = this.s;
            if (dialog != null && (i2 = dialog.unread_count) != 0) {
                if (this.d != i2) {
                    this.d = i2;
                    v03Var.a.c(i2, this.r);
                    return;
                }
                return;
            }
            this.d = 0;
            v03Var.a.c(0, this.r);
        }
    }

    public final void c(boolean z) {
        TL_account.RequirementToContact requirementToContact;
        boolean z2;
        if (this.y && this.e != null) {
            requirementToContact = mj7.s1(this.h).P2(this.e.id);
        } else {
            requirementToContact = null;
        }
        boolean z3 = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.F == z3 && this.H == si3.j(requirementToContact)) {
            return;
        }
        this.F = z3;
        this.H = si3.j(requirementToContact);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm5.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public long getDialogId() {
        return this.f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            mf0 mf0Var = this.a;
            int measuredWidth = (mf0Var.getMeasuredWidth() / 2) + mf0Var.getLeft();
            int measuredHeight = (mf0Var.getMeasuredHeight() / 2) + mf0Var.getTop();
            eyb.l0.setColor(eyb.v0(null, eyb.v5, false));
            eyb.l0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, bm.M(28.0f), eyb.l0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(86.0f), 1073741824));
        this.s.a.C = bm.M(13.0f);
    }

    @Override
    public final void updateColors() {
        try {
            v03 v03Var = this.s;
            if (v03Var != null) {
                v03Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
