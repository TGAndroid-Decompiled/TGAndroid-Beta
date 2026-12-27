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
public final class hs5 extends FrameLayout implements hrd {
    public final go H;
    public boolean I;
    public final go J;
    public long K;
    public int L;
    public z19 M;
    public Drawable N;
    public final vg0 a;
    public final ac b;
    public final je0 c;
    public int d;
    public TLRPC.User e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final u23 s;
    public final wk2 w;
    public final boolean x;
    public boolean y;

    public hs5(krd krdVar, Context context, boolean z) {
        super(context);
        this.c = new je0((krd) null);
        this.h = mfe.w0;
        d93 d93Var = d93.h;
        this.H = new go(this, 0L, 350L, d93Var);
        this.J = new go(this, 0L, 350L, d93Var);
        this.L = ord.X5;
        this.x = z;
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        vg0Var.setRoundRadius(an.M(27.0f));
        addView(vg0Var, tzg.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        ac acVar = new ac(context, (byte) 21);
        this.b = acVar;
        e38.i(acVar);
        qsd.X(acVar, ord.A6, krdVar);
        acVar.setTextSize(1, 12.0f);
        acVar.setMaxLines(1);
        acVar.setGravity(49);
        acVar.setLines(1);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(acVar, tzg.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        u23 u23Var = new u23(context, krdVar);
        this.s = u23Var;
        addView(u23Var, tzg.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = ord.Q8;
        int i2 = ord.O8;
        t23 t23Var = u23Var.a;
        t23Var.u = i;
        t23Var.v = i2;
        u23Var.setGravity(5);
        if (z) {
            wk2 wk2Var = new wk2(21, krdVar, context);
            this.w = wk2Var;
            wk2Var.b(ord.v5, ord.b5, ord.w5);
            wk2Var.setDrawUnchecked(false);
            wk2Var.setDrawBackgroundAsArc(4);
            wk2Var.setProgressDelegate(new t55(this, (byte) 14));
            addView(wk2Var, tzg.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            wk2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = dm3.D(j);
        vg0 vg0Var = this.a;
        int i = this.h;
        je0 je0Var = this.c;
        ac acVar = this.b;
        if (D) {
            TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(j));
            this.e = b2;
            if (charSequence != null) {
                acVar.setText(charSequence);
            } else if (b2 != null) {
                acVar.setText(zfe.k(b2, true));
            } else {
                acVar.setText("");
            }
            je0Var.q(this.e);
            vg0Var.g(this.e, je0Var);
        } else {
            TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-j));
            if (charSequence != null) {
                acVar.setText(charSequence);
            } else if (O0 != null) {
                acVar.setText(O0.title);
            } else {
                acVar.setText("");
            }
            je0Var.p(O0);
            this.e = null;
            vg0Var.g(O0, je0Var);
        }
        c(false);
        b(0);
    }

    public final void b(int i) {
        int i2;
        int i3 = kq7.A5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = kq7.w1(i5).b2(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i == 0 || (i & 256) != 0 || (i & 2048) != 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) kq7.w1(i5).W.f(this.f);
            u23 u23Var = this.s;
            if (dialog != null && (i2 = dialog.unread_count) != 0) {
                if (this.d != i2) {
                    this.d = i2;
                    u23Var.a.c(i2, this.r);
                    return;
                }
                return;
            }
            this.d = 0;
            u23Var.a.c(0, this.r);
        }
    }

    public final void c(boolean z) {
        TL_account.RequirementToContact requirementToContact;
        boolean z2;
        if (this.y && this.e != null) {
            requirementToContact = kq7.w1(this.h).T2(this.e.id);
        } else {
            requirementToContact = null;
        }
        boolean z3 = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.I == z3 && this.K == dm3.j(requirementToContact)) {
            return;
        }
        this.I = z3;
        this.K = dm3.j(requirementToContact);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hs5.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public long getDialogId() {
        return this.f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            vg0 vg0Var = this.a;
            int measuredWidth = (vg0Var.getMeasuredWidth() / 2) + vg0Var.getLeft();
            int measuredHeight = (vg0Var.getMeasuredHeight() / 2) + vg0Var.getTop();
            ord.l0.setColor(ord.v0(null, ord.v5, false));
            ord.l0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, an.M(28.0f), ord.l0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(86.0f), 1073741824));
        this.s.a.C = an.M(13.0f);
    }

    @Override
    public final void updateColors() {
        try {
            u23 u23Var = this.s;
            if (u23Var != null) {
                u23Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
