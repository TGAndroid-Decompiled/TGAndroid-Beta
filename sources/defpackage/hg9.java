package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Wallet.c;
public final class hg9 extends FrameLayout implements hq7, apa {
    public final int a;
    public final LinearLayout b;
    public final in c;
    public final in d;
    public final gn2[] e;
    public final gn2[] f;
    public SpannableString h;
    public ngc n;
    public long r;
    public long s;
    public long w;
    public boolean x;

    public hg9(int i, trb trbVar, Context context) {
        super(context);
        this.e = new gn2[1];
        this.f = new gn2[1];
        this.r = -1L;
        this.a = i;
        int M = hl.M(6.0f);
        setPadding(M, M, M, M);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(hl.M(13.0f), 0, hl.M(14.0f), 0);
        addView(linearLayout, rwe.c(-1.0f, -2));
        in a = a(context, trbVar);
        this.c = a;
        linearLayout.addView(a, rwe.r(-2, 18, 5));
        in a2 = a(context, trbVar);
        this.d = a2;
        linearLayout.addView(a2, rwe.r(-2, 18, 5));
        c(false);
    }

    public static in a(Context context, trb trbVar) {
        in inVar = new in(context, false, true, false);
        inVar.n = true;
        inVar.setTypeface(hl.o());
        inVar.setTextSize(hl.M(14.0f));
        inVar.setGravity(5);
        vsb.U(inVar, xrb.G6, trbVar);
        return inVar;
    }

    public final void b(jw5 jw5Var, ngc ngcVar, Runnable runnable) {
        long j = this.s + this.w;
        jn0 jn0Var = new jn0(ngcVar, (byte) 12);
        c39 c39Var = new c39(this, ngcVar, (byte) 20);
        if (this.r > 0 && j > 0) {
            String M0 = xd6.M0(2131750240, null);
            String E = xd6.E(this.r, ' ');
            int i = xrb.F8;
            int i2 = xrb.E8;
            jw5Var.a(2131232737, null, M0, E, i, i2, jn0Var);
            jw5Var.a(2131231836, null, xd6.M0(2131750241, null), oj.j(j, pj.b).o(2).d(), i, i2, c39Var);
            runnable.run();
        } else if (j > 0) {
            c39Var.run();
        } else {
            jn0Var.run();
        }
    }

    public final void c(boolean z) {
        e1b e1bVar;
        oj ojVar;
        boolean z2;
        boolean z3;
        int i = this.a;
        e1b v = e1b.v(i, false);
        e1b v2 = e1b.v(i, true);
        long j = v.m().amount;
        oj p = v2.p();
        long j2 = 0;
        if (r35.c(i)) {
            e1bVar = v2;
            ojVar = oj.j(Math.max(0L, c.D(i).A()) + p.b, pj.b);
        } else {
            e1bVar = v2;
            ojVar = p;
        }
        boolean z4 = v.e;
        in inVar = this.d;
        in inVar2 = this.c;
        if (z4 && e1bVar.e) {
            this.s = Math.max(0L, p.b);
            if (r35.c(i)) {
                j2 = Math.max(0L, c.D(i).A());
            }
            this.w = j2;
            inVar2.c(h3b.a1(false, "⭐️".concat(xd6.E(j, ' ')), 0.7f, this.e), z, true);
            if (ojVar.l()) {
                inVar.setVisibility(8);
            } else {
                inVar.setVisibility(0);
                String concat = "⭐️".concat(ojVar.o(2).d());
                gn2[] gn2VarArr = this.f;
                inVar.c(h3b.a1(true, concat, 0.7f, gn2VarArr), z, true);
                gn2 gn2Var = gn2VarArr[0];
                if (gn2Var != null) {
                    gn2Var.a(xrb.Zl);
                }
            }
            this.r = j;
            return;
        }
        if (this.h == null) {
            SpannableString spannableString = new SpannableString("x");
            this.h = spannableString;
            z2 = false;
            z3 = true;
            spannableString.setSpan(new gd6(hl.M(48.0f), inVar2), 0, 1, 33);
        } else {
            z2 = false;
            z3 = true;
        }
        inVar2.c(this.h, z2, z3);
        inVar.setVisibility(8);
        this.r = -1L;
        this.w = 0L;
        this.s = 0L;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != lq7.z3 && i != lq7.c4) {
            return;
        }
        c(true);
    }

    public View getContent() {
        return this.b;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c(false);
        int i = this.a;
        lq7.f(i).a(this, lq7.z3);
        lq7.f(i).a(this, lq7.c4);
        if (r35.c(i) && c.D(i).y() == null) {
            c.D(i).M();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        lq7.f(i).n(this, lq7.z3);
        lq7.f(i).n(this, lq7.c4);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ngc ngcVar = this.n;
        if (ngcVar != null && i != i3) {
            ngcVar.a(Integer.valueOf(i));
        }
    }

    public void setOnWidthChanged(ngc ngcVar) {
        this.n = ngcVar;
    }

    public void setSearchCloseMorph(float f) {
        boolean z;
        this.b.setAlpha(1.0f - Utilities.l(2.0f * f));
        int i = 0;
        if (f > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (this.x != z && getBackground() != null) {
            this.x = z;
            Drawable background = getBackground();
            if (!z) {
                i = 255;
            }
            background.setAlpha(i);
            invalidate();
        }
    }
}
