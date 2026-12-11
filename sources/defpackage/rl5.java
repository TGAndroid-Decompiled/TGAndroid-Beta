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
public final class rl5 extends FrameLayout implements bwb {
    public final fn E;
    public boolean F;
    public final fn G;
    public long H;
    public int I;
    public rs8 J;
    public Drawable K;
    public final lf0 a;
    public final zb b;
    public final zc0 c;
    public int d;
    public TLRPC.User e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final i03 s;
    public final mi2 w;
    public final boolean x;
    public boolean y;

    public rl5(ewb ewbVar, Context context, boolean z) {
        super(context);
        this.c = new zc0((ewb) null);
        this.h = djc.t0;
        r63 r63Var = r63.h;
        this.E = new fn(this, 0L, 350L, r63Var);
        this.G = new fn(this, 0L, 350L, r63Var);
        this.I = jwb.d6;
        this.x = z;
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        lf0Var.setRoundRadius(am.M(27.0f));
        addView(lf0Var, b1f.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        zb zbVar = new zb(context, (byte) 21);
        this.b = zbVar;
        ru7.i(zbVar);
        hxb.X(zbVar, jwb.G6, ewbVar);
        zbVar.setTextSize(1, 12.0f);
        zbVar.setMaxLines(1);
        zbVar.setGravity(49);
        zbVar.setLines(1);
        zbVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(zbVar, b1f.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        i03 i03Var = new i03(context, ewbVar);
        this.s = i03Var;
        addView(i03Var, b1f.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = jwb.W8;
        int i2 = jwb.U8;
        h03 h03Var = i03Var.a;
        h03Var.v = i;
        h03Var.w = i2;
        i03Var.setGravity(5);
        if (z) {
            mi2 mi2Var = new mi2(21, ewbVar, context);
            this.w = mi2Var;
            mi2Var.b(jwb.B5, jwb.h5, jwb.C5);
            mi2Var.setDrawUnchecked(false);
            mi2Var.setDrawBackgroundAsArc(4);
            mi2Var.setProgressDelegate(new c35(this, (byte) 11));
            addView(mi2Var, b1f.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            mi2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = fi3.D(j);
        lf0 lf0Var = this.a;
        int i = this.h;
        zc0 zc0Var = this.c;
        zb zbVar = this.b;
        if (D) {
            TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(j));
            this.e = X1;
            if (charSequence != null) {
                zbVar.setText(charSequence);
            } else if (X1 != null) {
                zbVar.setText(rjc.k(X1, true));
            } else {
                zbVar.setText("");
            }
            zc0Var.q(this.e);
            lf0Var.g(this.e, zc0Var);
        } else {
            TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-j));
            if (charSequence != null) {
                zbVar.setText(charSequence);
            } else if (M0 != null) {
                zbVar.setText(M0.title);
            } else {
                zbVar.setText("");
            }
            zc0Var.p(M0);
            this.e = null;
            lf0Var.g(M0, zc0Var);
        }
        c(false);
        b(0);
    }

    public final void b(int i) {
        int i2;
        int i3 = li7.w5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = li7.s1(i5).X1(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i == 0 || (i & 256) != 0 || (i & 2048) != 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) li7.s1(i5).T.f(this.f);
            i03 i03Var = this.s;
            if (dialog != null && (i2 = dialog.unread_count) != 0) {
                if (this.d != i2) {
                    this.d = i2;
                    i03Var.a.c(i2, this.r);
                    return;
                }
                return;
            }
            this.d = 0;
            i03Var.a.c(0, this.r);
        }
    }

    public final void c(boolean z) {
        TL_account.RequirementToContact requirementToContact;
        boolean z2;
        if (this.y && this.e != null) {
            requirementToContact = li7.s1(this.h).P2(this.e.id);
        } else {
            requirementToContact = null;
        }
        boolean z3 = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.F == z3 && this.H == fi3.j(requirementToContact)) {
            return;
        }
        this.F = z3;
        this.H = fi3.j(requirementToContact);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl5.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public long getDialogId() {
        return this.f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            lf0 lf0Var = this.a;
            int measuredWidth = (lf0Var.getMeasuredWidth() / 2) + lf0Var.getLeft();
            int measuredHeight = (lf0Var.getMeasuredHeight() / 2) + lf0Var.getTop();
            jwb.n0.setColor(jwb.x0(null, jwb.B5, false));
            jwb.n0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, am.M(28.0f), jwb.n0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(86.0f), 1073741824));
        this.s.a.D = am.M(13.0f);
    }

    @Override
    public final void updateColors() {
        try {
            i03 i03Var = this.s;
            if (i03Var != null) {
                i03Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
