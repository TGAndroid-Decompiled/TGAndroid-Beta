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
public final class jr5 extends FrameLayout implements c6c {
    public final hn H;
    public boolean I;
    public final hn J;
    public long K;
    public int L;
    public p09 M;
    public Drawable N;
    public final xf0 a;
    public final ac b;
    public final ld0 c;
    public int d;
    public TLRPC.User e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final a23 s;
    public final ck2 w;
    public final boolean x;
    public boolean y;

    public jr5(f6c f6cVar, Context context, boolean z) {
        super(context);
        this.c = new ld0((f6c) null);
        this.h = ztc.w0;
        i83 i83Var = i83.h;
        this.H = new hn(this, 0L, 350L, i83Var);
        this.J = new hn(this, 0L, 350L, i83Var);
        this.L = j6c.X5;
        this.x = z;
        xf0 xf0Var = new xf0(context);
        this.a = xf0Var;
        xf0Var.setRoundRadius(cm.M(27.0f));
        addView(xf0Var, zdf.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        ac acVar = new ac(context, (byte) 21);
        this.b = acVar;
        v18.i(acVar);
        m7c.X(acVar, j6c.A6, f6cVar);
        acVar.setTextSize(1, 12.0f);
        acVar.setMaxLines(1);
        acVar.setGravity(49);
        acVar.setLines(1);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(acVar, zdf.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        a23 a23Var = new a23(context, f6cVar);
        this.s = a23Var;
        addView(a23Var, zdf.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = j6c.Q8;
        int i2 = j6c.O8;
        z13 z13Var = a23Var.a;
        z13Var.u = i;
        z13Var.v = i2;
        a23Var.setGravity(5);
        if (z) {
            ck2 ck2Var = new ck2(21, f6cVar, context);
            this.w = ck2Var;
            ck2Var.b(j6c.v5, j6c.b5, j6c.w5);
            ck2Var.setDrawUnchecked(false);
            ck2Var.setDrawBackgroundAsArc(4);
            ck2Var.setProgressDelegate(new qa5(this, (byte) 10));
            addView(ck2Var, zdf.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            ck2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = gl3.D(j);
        xf0 xf0Var = this.a;
        int i = this.h;
        ld0 ld0Var = this.c;
        ac acVar = this.b;
        if (D) {
            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(j));
            this.e = X1;
            if (charSequence != null) {
                acVar.setText(charSequence);
            } else if (X1 != null) {
                acVar.setText(muc.k(X1, true));
            } else {
                acVar.setText("");
            }
            ld0Var.q(this.e);
            xf0Var.g(this.e, ld0Var);
        } else {
            TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-j));
            if (charSequence != null) {
                acVar.setText(charSequence);
            } else if (M0 != null) {
                acVar.setText(M0.title);
            } else {
                acVar.setText("");
            }
            ld0Var.p(M0);
            this.e = null;
            xf0Var.g(M0, ld0Var);
        }
        c(false);
        b(0);
    }

    public final void b(int i) {
        int i2;
        int i3 = ep7.z5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = ep7.s1(i5).X1(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i == 0 || (i & 256) != 0 || (i & 2048) != 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) ep7.s1(i5).W.f(this.f);
            a23 a23Var = this.s;
            if (dialog != null && (i2 = dialog.unread_count) != 0) {
                if (this.d != i2) {
                    this.d = i2;
                    a23Var.a.c(i2, this.r);
                    return;
                }
                return;
            }
            this.d = 0;
            a23Var.a.c(0, this.r);
        }
    }

    public final void c(boolean z) {
        TL_account.RequirementToContact requirementToContact;
        boolean z2;
        if (this.y && this.e != null) {
            requirementToContact = ep7.s1(this.h).P2(this.e.id);
        } else {
            requirementToContact = null;
        }
        boolean z3 = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.I == z3 && this.K == gl3.j(requirementToContact)) {
            return;
        }
        this.I = z3;
        this.K = gl3.j(requirementToContact);
        if (!z) {
            this.H.f(this.I, true);
            if (this.K > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.J.f(z2, true);
        }
        invalidate();
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r20, android.view.View r21, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jr5.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public long getDialogId() {
        return this.f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            xf0 xf0Var = this.a;
            int measuredWidth = (xf0Var.getMeasuredWidth() / 2) + xf0Var.getLeft();
            int measuredHeight = (xf0Var.getMeasuredHeight() / 2) + xf0Var.getTop();
            j6c.l0.setColor(j6c.v0(null, j6c.v5, false));
            j6c.l0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, cm.M(28.0f), j6c.l0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(86.0f), 1073741824));
        this.s.a.C = cm.M(13.0f);
    }

    @Override
    public final void updateColors() {
        try {
            a23 a23Var = this.s;
            if (a23Var != null) {
                a23Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
