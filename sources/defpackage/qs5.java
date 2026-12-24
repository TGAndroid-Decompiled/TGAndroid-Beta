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
public final class qs5 extends FrameLayout implements e8c {
    public final io H;
    public boolean I;
    public final io J;
    public long K;
    public int L;
    public c29 M;
    public Drawable N;
    public final yg0 a;
    public final ac b;
    public final le0 c;
    public int d;
    public TLRPC.User e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final c33 s;
    public final fl2 w;
    public final boolean x;
    public boolean y;

    public qs5(h8c h8cVar, Context context, boolean z) {
        super(context);
        this.c = new le0((h8c) null);
        this.h = hwc.w0;
        m93 m93Var = m93.h;
        this.H = new io(this, 0L, 350L, m93Var);
        this.J = new io(this, 0L, 350L, m93Var);
        this.L = l8c.X5;
        this.x = z;
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        yg0Var.setRoundRadius(cn.M(27.0f));
        addView(yg0Var, mgf.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        ac acVar = new ac(context, (byte) 21);
        this.b = acVar;
        j38.i(acVar);
        n9c.X(acVar, l8c.A6, h8cVar);
        acVar.setTextSize(1, 12.0f);
        acVar.setMaxLines(1);
        acVar.setGravity(49);
        acVar.setLines(1);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(acVar, mgf.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        c33 c33Var = new c33(context, h8cVar);
        this.s = c33Var;
        addView(c33Var, mgf.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = l8c.Q8;
        int i2 = l8c.O8;
        b33 b33Var = c33Var.a;
        b33Var.u = i;
        b33Var.v = i2;
        c33Var.setGravity(5);
        if (z) {
            fl2 fl2Var = new fl2(21, h8cVar, context);
            this.w = fl2Var;
            fl2Var.b(l8c.v5, l8c.b5, l8c.w5);
            fl2Var.setDrawUnchecked(false);
            fl2Var.setDrawBackgroundAsArc(4);
            fl2Var.setProgressDelegate(new g75(this, (byte) 13));
            addView(fl2Var, mgf.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            fl2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = km3.D(j);
        yg0 yg0Var = this.a;
        int i = this.h;
        le0 le0Var = this.c;
        ac acVar = this.b;
        if (D) {
            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(j));
            this.e = a2;
            if (charSequence != null) {
                acVar.setText(charSequence);
            } else if (a2 != null) {
                acVar.setText(uwc.k(a2, true));
            } else {
                acVar.setText("");
            }
            le0Var.q(this.e);
            yg0Var.g(this.e, le0Var);
        } else {
            TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-j));
            if (charSequence != null) {
                acVar.setText(charSequence);
            } else if (N0 != null) {
                acVar.setText(N0.title);
            } else {
                acVar.setText("");
            }
            le0Var.p(N0);
            this.e = null;
            yg0Var.g(N0, le0Var);
        }
        c(false);
        b(0);
    }

    public final void b(int i) {
        int i2;
        int i3 = pq7.A5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = pq7.v1(i5).a2(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i == 0 || (i & 256) != 0 || (i & 2048) != 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) pq7.v1(i5).W.f(this.f);
            c33 c33Var = this.s;
            if (dialog != null && (i2 = dialog.unread_count) != 0) {
                if (this.d != i2) {
                    this.d = i2;
                    c33Var.a.c(i2, this.r);
                    return;
                }
                return;
            }
            this.d = 0;
            c33Var.a.c(0, this.r);
        }
    }

    public final void c(boolean z) {
        TL_account.RequirementToContact requirementToContact;
        boolean z2;
        if (this.y && this.e != null) {
            requirementToContact = pq7.v1(this.h).S2(this.e.id);
        } else {
            requirementToContact = null;
        }
        boolean z3 = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.I == z3 && this.K == km3.j(requirementToContact)) {
            return;
        }
        this.I = z3;
        this.K = km3.j(requirementToContact);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qs5.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public long getDialogId() {
        return this.f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            yg0 yg0Var = this.a;
            int measuredWidth = (yg0Var.getMeasuredWidth() / 2) + yg0Var.getLeft();
            int measuredHeight = (yg0Var.getMeasuredHeight() / 2) + yg0Var.getTop();
            l8c.l0.setColor(l8c.v0(null, l8c.v5, false));
            l8c.l0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, cn.M(28.0f), l8c.l0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(86.0f), 1073741824));
        this.s.a.C = cn.M(13.0f);
    }

    @Override
    public final void updateColors() {
        try {
            c33 c33Var = this.s;
            if (c33Var != null) {
                c33Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
