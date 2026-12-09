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
public final class sl5 extends FrameLayout implements fwb {
    public final gn E;
    public boolean F;
    public final gn G;
    public long H;
    public int I;
    public bt8 J;
    public Drawable K;
    public final lf0 a;
    public final ac b;
    public final zc0 c;
    public int d;
    public TLRPC.User e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final l03 s;
    public final mi2 w;
    public final boolean x;
    public boolean y;

    public sl5(iwb iwbVar, Context context, boolean z) {
        super(context);
        this.c = new zc0((iwb) null);
        this.h = njc.t0;
        t63 t63Var = t63.h;
        this.E = new gn(this, 0L, 350L, t63Var);
        this.G = new gn(this, 0L, 350L, t63Var);
        this.I = nwb.d6;
        this.x = z;
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        lf0Var.setRoundRadius(bm.M(27.0f));
        addView(lf0Var, k1f.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        ac acVar = new ac(context, (byte) 21);
        this.b = acVar;
        dv7.i(acVar);
        lxb.X(acVar, nwb.G6, iwbVar);
        acVar.setTextSize(1, 12.0f);
        acVar.setMaxLines(1);
        acVar.setGravity(49);
        acVar.setLines(1);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(acVar, k1f.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        l03 l03Var = new l03(context, iwbVar);
        this.s = l03Var;
        addView(l03Var, k1f.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = nwb.W8;
        int i2 = nwb.U8;
        k03 k03Var = l03Var.a;
        k03Var.v = i;
        k03Var.w = i2;
        l03Var.setGravity(5);
        if (z) {
            mi2 mi2Var = new mi2(21, iwbVar, context);
            this.w = mi2Var;
            mi2Var.b(nwb.B5, nwb.h5, nwb.C5);
            mi2Var.setDrawUnchecked(false);
            mi2Var.setDrawBackgroundAsArc(4);
            mi2Var.setProgressDelegate(new c35(this, (byte) 11));
            addView(mi2Var, k1f.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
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
        boolean D = gi3.D(j);
        lf0 lf0Var = this.a;
        int i = this.h;
        zc0 zc0Var = this.c;
        ac acVar = this.b;
        if (D) {
            TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(j));
            this.e = X1;
            if (charSequence != null) {
                acVar.setText(charSequence);
            } else if (X1 != null) {
                acVar.setText(bkc.k(X1, true));
            } else {
                acVar.setText("");
            }
            zc0Var.q(this.e);
            lf0Var.g(this.e, zc0Var);
        } else {
            TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-j));
            if (charSequence != null) {
                acVar.setText(charSequence);
            } else if (M0 != null) {
                acVar.setText(M0.title);
            } else {
                acVar.setText("");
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
        int i3 = xi7.w5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = xi7.s1(i5).X1(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i == 0 || (i & 256) != 0 || (i & 2048) != 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) xi7.s1(i5).T.f(this.f);
            l03 l03Var = this.s;
            if (dialog != null && (i2 = dialog.unread_count) != 0) {
                if (this.d != i2) {
                    this.d = i2;
                    l03Var.a.c(i2, this.r);
                    return;
                }
                return;
            }
            this.d = 0;
            l03Var.a.c(0, this.r);
        }
    }

    public final void c(boolean z) {
        TL_account.RequirementToContact requirementToContact;
        boolean z2;
        if (this.y && this.e != null) {
            requirementToContact = xi7.s1(this.h).P2(this.e.id);
        } else {
            requirementToContact = null;
        }
        boolean z3 = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.F == z3 && this.H == gi3.j(requirementToContact)) {
            return;
        }
        this.F = z3;
        this.H = gi3.j(requirementToContact);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sl5.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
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
            nwb.n0.setColor(nwb.x0(null, nwb.B5, false));
            nwb.n0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, bm.M(28.0f), nwb.n0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(86.0f), 1073741824));
        this.s.a.D = bm.M(13.0f);
    }

    @Override
    public final void updateColors() {
        try {
            l03 l03Var = this.s;
            if (l03Var != null) {
                l03Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
