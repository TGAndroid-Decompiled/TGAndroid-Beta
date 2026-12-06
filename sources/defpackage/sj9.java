package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Wallet.c;
public final class sj9 extends FrameLayout implements ut7, xsa {
    public final int a;
    public final LinearLayout b;
    public final ao c;
    public final ao d;
    public final ro2[] e;
    public final ro2[] f;
    public SpannableString h;
    public mkc n;
    public long r;
    public long s;
    public long w;
    public boolean x;

    public sj9(int i, nvb nvbVar, Context context) {
        super(context);
        this.e = new ro2[1];
        this.f = new ro2[1];
        this.r = -1L;
        this.a = i;
        int M = ul.M(6.0f);
        setPadding(M, M, M, M);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(ul.M(13.0f), 0, ul.M(14.0f), 0);
        addView(linearLayout, n0f.c(-1.0f, -2));
        ao a = a(context, nvbVar);
        this.c = a;
        linearLayout.addView(a, n0f.r(-2, 18, 5));
        ao a2 = a(context, nvbVar);
        this.d = a2;
        linearLayout.addView(a2, n0f.r(-2, 18, 5));
        c(false);
    }

    public static ao a(Context context, nvb nvbVar) {
        ao aoVar = new ao(context, false, true, false);
        aoVar.n = true;
        aoVar.setTypeface(ul.o());
        aoVar.setTextSize(ul.M(14.0f));
        aoVar.setGravity(5);
        qwb.U(aoVar, svb.G6, nvbVar);
        return aoVar;
    }

    public final void b(sy5 sy5Var, mkc mkcVar, Runnable runnable) {
        long j = this.s + this.w;
        mo0 mo0Var = new mo0(mkcVar, (byte) 12);
        si9 si9Var = new si9(this, mkcVar, (byte) 1);
        if (this.r > 0 && j > 0) {
            String M0 = fg6.M0(2131750241, null);
            String E = fg6.E(this.r, ' ');
            int i = svb.F8;
            int i2 = svb.E8;
            sy5Var.a(2131232742, null, M0, E, i, i2, mo0Var);
            sy5Var.a(2131231836, null, fg6.M0(2131750242, null), ck.j(j, dk.b).o(2).d(), i, i2, si9Var);
            runnable.run();
        } else if (j > 0) {
            si9Var.run();
        } else {
            mo0Var.run();
        }
    }

    public final void c(boolean z) {
        x4b x4bVar;
        ck ckVar;
        boolean z2;
        boolean z3;
        int i = this.a;
        x4b v = x4b.v(i, false);
        x4b v2 = x4b.v(i, true);
        long j = v.m().amount;
        ck p = v2.p();
        long j2 = 0;
        if (y55.c(i)) {
            x4bVar = v2;
            ckVar = ck.j(Math.max(0L, c.D(i).A()) + p.b, dk.b);
        } else {
            x4bVar = v2;
            ckVar = p;
        }
        boolean z4 = v.e;
        ao aoVar = this.d;
        ao aoVar2 = this.c;
        if (z4 && x4bVar.e) {
            this.s = Math.max(0L, p.b);
            if (y55.c(i)) {
                j2 = Math.max(0L, c.D(i).A());
            }
            this.w = j2;
            aoVar2.c(c7b.b1(false, "⭐️".concat(fg6.E(j, ' ')), 0.7f, this.e), z, true);
            if (ckVar.l()) {
                aoVar.setVisibility(8);
            } else {
                aoVar.setVisibility(0);
                String concat = "⭐️".concat(ckVar.o(2).d());
                ro2[] ro2VarArr = this.f;
                aoVar.c(c7b.b1(true, concat, 0.7f, ro2VarArr), z, true);
                ro2 ro2Var = ro2VarArr[0];
                if (ro2Var != null) {
                    ro2Var.a(svb.Xl);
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
            spannableString.setSpan(new of6(ul.M(48.0f), aoVar2), 0, 1, 33);
        } else {
            z2 = false;
            z3 = true;
        }
        aoVar2.c(this.h, z2, z3);
        aoVar.setVisibility(8);
        this.r = -1L;
        this.w = 0L;
        this.s = 0L;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != yt7.B3 && i != yt7.e4) {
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
        yt7.f(i).a(this, yt7.B3);
        yt7.f(i).a(this, yt7.e4);
        if (y55.c(i) && c.D(i).y() == null) {
            c.D(i).M();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        yt7.f(i).n(this, yt7.B3);
        yt7.f(i).n(this, yt7.e4);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        mkc mkcVar = this.n;
        if (mkcVar != null && i != i3) {
            mkcVar.a(Integer.valueOf(i));
        }
    }

    public void setOnWidthChanged(mkc mkcVar) {
        this.n = mkcVar;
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
