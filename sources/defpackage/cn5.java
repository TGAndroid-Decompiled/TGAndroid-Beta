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
public final class cn5 extends FrameLayout implements h0c {
    public final gn E;
    public boolean F;
    public final gn G;
    public long H;
    public int I;
    public ov8 J;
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
    public final s03 s;
    public final yi2 w;
    public final boolean x;
    public boolean y;

    public cn5(k0c k0cVar, Context context, boolean z) {
        super(context);
        this.c = new ad0((k0c) null);
        this.h = znc.t0;
        a73 a73Var = a73.h;
        this.E = new gn(this, 0L, 350L, a73Var);
        this.G = new gn(this, 0L, 350L, a73Var);
        this.I = p0c.X5;
        this.x = z;
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(27.0f));
        addView(mf0Var, o6f.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        ac acVar = new ac(context, (byte) 21);
        this.b = acVar;
        xw7.i(acVar);
        r1c.X(acVar, p0c.A6, k0cVar);
        acVar.setTextSize(1, 12.0f);
        acVar.setMaxLines(1);
        acVar.setGravity(49);
        acVar.setLines(1);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(acVar, o6f.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        s03 s03Var = new s03(context, k0cVar);
        this.s = s03Var;
        addView(s03Var, o6f.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = p0c.Q8;
        int i2 = p0c.O8;
        r03 r03Var = s03Var.a;
        r03Var.u = i;
        r03Var.v = i2;
        s03Var.setGravity(5);
        if (z) {
            yi2 yi2Var = new yi2(21, k0cVar, context);
            this.w = yi2Var;
            yi2Var.b(p0c.v5, p0c.b5, p0c.w5);
            yi2Var.setDrawUnchecked(false);
            yi2Var.setDrawBackgroundAsArc(4);
            yi2Var.setProgressDelegate(new c45(this, (byte) 11));
            addView(yi2Var, o6f.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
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
        boolean D = qi3.D(j);
        mf0 mf0Var = this.a;
        int i = this.h;
        ad0 ad0Var = this.c;
        ac acVar = this.b;
        if (D) {
            TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(j));
            this.e = Z1;
            if (charSequence != null) {
                acVar.setText(charSequence);
            } else if (Z1 != null) {
                acVar.setText(moc.k(Z1, true));
            } else {
                acVar.setText("");
            }
            ad0Var.q(this.e);
            mf0Var.g(this.e, ad0Var);
        } else {
            TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-j));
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
        int i3 = pk7.w5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = pk7.u1(i5).Z1(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i == 0 || (i & 256) != 0 || (i & 2048) != 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) pk7.u1(i5).T.f(this.f);
            s03 s03Var = this.s;
            if (dialog != null && (i2 = dialog.unread_count) != 0) {
                if (this.d != i2) {
                    this.d = i2;
                    s03Var.a.c(i2, this.r);
                    return;
                }
                return;
            }
            this.d = 0;
            s03Var.a.c(0, this.r);
        }
    }

    public final void c(boolean z) {
        TL_account.RequirementToContact requirementToContact;
        boolean z2;
        if (this.y && this.e != null) {
            requirementToContact = pk7.u1(this.h).Q2(this.e.id);
        } else {
            requirementToContact = null;
        }
        boolean z3 = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.F == z3 && this.H == qi3.j(requirementToContact)) {
            return;
        }
        this.F = z3;
        this.H = qi3.j(requirementToContact);
        if (!z) {
            this.E.g(this.F, true);
            if (this.H > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.G.g(z2, true);
        }
        invalidate();
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r20, android.view.View r21, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn5.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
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
            p0c.l0.setColor(p0c.v0(null, p0c.v5, false));
            p0c.l0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, bm.M(28.0f), p0c.l0);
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
            s03 s03Var = this.s;
            if (s03Var != null) {
                s03Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
