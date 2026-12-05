package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Wallet.c;
public final class hj9 extends FrameLayout implements nt7, ksa {
    public final int a;
    public final LinearLayout b;
    public final vn c;
    public final vn d;
    public final no2[] e;
    public final no2[] f;
    public SpannableString h;
    public fkc n;
    public long r;
    public long s;
    public long w;
    public boolean x;

    public hj9(int i, hvb hvbVar, Context context) {
        super(context);
        this.e = new no2[1];
        this.f = new no2[1];
        this.r = -1L;
        this.a = i;
        int M = pl.M(6.0f);
        setPadding(M, M, M, M);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(pl.M(13.0f), 0, pl.M(14.0f), 0);
        addView(linearLayout, j0f.c(-1.0f, -2));
        vn a = a(context, hvbVar);
        this.c = a;
        linearLayout.addView(a, j0f.r(-2, 18, 5));
        vn a2 = a(context, hvbVar);
        this.d = a2;
        linearLayout.addView(a2, j0f.r(-2, 18, 5));
        c(false);
    }

    public static vn a(Context context, hvb hvbVar) {
        vn vnVar = new vn(context, false, true, false);
        vnVar.n = true;
        vnVar.setTypeface(pl.o());
        vnVar.setTextSize(pl.M(14.0f));
        vnVar.setGravity(5);
        jwb.U(vnVar, lvb.G6, hvbVar);
        return vnVar;
    }

    public final void b(ny5 ny5Var, fkc fkcVar, Runnable runnable) {
        long j = this.s + this.w;
        ho0 ho0Var = new ho0(fkcVar, (byte) 12);
        hi9 hi9Var = new hi9(this, fkcVar, (byte) 1);
        if (this.r > 0 && j > 0) {
            String M0 = ag6.M0(2131750240, null);
            String E = ag6.E(this.r, ' ');
            int i = lvb.F8;
            int i2 = lvb.E8;
            ny5Var.a(2131232742, null, M0, E, i, i2, ho0Var);
            ny5Var.a(2131231836, null, ag6.M0(2131750241, null), wj.j(j, xj.b).o(2).d(), i, i2, hi9Var);
            runnable.run();
        } else if (j > 0) {
            hi9Var.run();
        } else {
            ho0Var.run();
        }
    }

    public final void c(boolean z) {
        o4b o4bVar;
        wj wjVar;
        boolean z2;
        boolean z3;
        int i = this.a;
        o4b v = o4b.v(i, false);
        o4b v2 = o4b.v(i, true);
        long j = v.m().amount;
        wj p = v2.p();
        long j2 = 0;
        if (s55.c(i)) {
            o4bVar = v2;
            wjVar = wj.j(Math.max(0L, c.D(i).A()) + p.b, xj.b);
        } else {
            o4bVar = v2;
            wjVar = p;
        }
        boolean z4 = v.e;
        vn vnVar = this.d;
        vn vnVar2 = this.c;
        if (z4 && o4bVar.e) {
            this.s = Math.max(0L, p.b);
            if (s55.c(i)) {
                j2 = Math.max(0L, c.D(i).A());
            }
            this.w = j2;
            vnVar2.c(t6b.b1(false, "⭐️".concat(ag6.E(j, ' ')), 0.7f, this.e), z, true);
            if (wjVar.l()) {
                vnVar.setVisibility(8);
            } else {
                vnVar.setVisibility(0);
                String concat = "⭐️".concat(wjVar.o(2).d());
                no2[] no2VarArr = this.f;
                vnVar.c(t6b.b1(true, concat, 0.7f, no2VarArr), z, true);
                no2 no2Var = no2VarArr[0];
                if (no2Var != null) {
                    no2Var.a(lvb.Zl);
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
            spannableString.setSpan(new jf6(pl.M(48.0f), vnVar2), 0, 1, 33);
        } else {
            z2 = false;
            z3 = true;
        }
        vnVar2.c(this.h, z2, z3);
        vnVar.setVisibility(8);
        this.r = -1L;
        this.w = 0L;
        this.s = 0L;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != rt7.B3 && i != rt7.e4) {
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
        rt7.f(i).a(this, rt7.B3);
        rt7.f(i).a(this, rt7.e4);
        if (s55.c(i) && c.D(i).y() == null) {
            c.D(i).M();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        rt7.f(i).n(this, rt7.B3);
        rt7.f(i).n(this, rt7.e4);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        fkc fkcVar = this.n;
        if (fkcVar != null && i != i3) {
            fkcVar.a(Integer.valueOf(i));
        }
    }

    public void setOnWidthChanged(fkc fkcVar) {
        this.n = fkcVar;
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
