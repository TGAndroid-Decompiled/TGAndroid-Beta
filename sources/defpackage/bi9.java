package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Wallet.c;
public final class bi9 extends FrameLayout implements as7, yqa {
    public final int a;
    public final LinearLayout b;
    public final vn c;
    public final vn d;
    public final no2[] e;
    public final no2[] f;
    public SpannableString h;
    public qic n;
    public long r;
    public long s;
    public long w;
    public boolean x;

    public bi9(int i, stb stbVar, Context context) {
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
        addView(linearLayout, sye.c(-1.0f, -2));
        vn a = a(context, stbVar);
        this.c = a;
        linearLayout.addView(a, sye.r(-2, 18, 5));
        vn a2 = a(context, stbVar);
        this.d = a2;
        linearLayout.addView(a2, sye.r(-2, 18, 5));
        c(false);
    }

    public static vn a(Context context, stb stbVar) {
        vn vnVar = new vn(context, false, true, false);
        vnVar.n = true;
        vnVar.setTypeface(pl.o());
        vnVar.setTextSize(pl.M(14.0f));
        vnVar.setGravity(5);
        uub.U(vnVar, wtb.G6, stbVar);
        return vnVar;
    }

    public final void b(dy5 dy5Var, qic qicVar, Runnable runnable) {
        long j = this.s + this.w;
        ho0 ho0Var = new ho0(qicVar, (byte) 12);
        s49 s49Var = new s49(this, qicVar, (byte) 21);
        if (this.r > 0 && j > 0) {
            String M0 = qf6.M0(2131750240, null);
            String E = qf6.E(this.r, ' ');
            int i = wtb.F8;
            int i2 = wtb.E8;
            dy5Var.a(2131232738, null, M0, E, i, i2, ho0Var);
            dy5Var.a(2131231836, null, qf6.M0(2131750241, null), wj.j(j, xj.b).o(2).d(), i, i2, s49Var);
            runnable.run();
        } else if (j > 0) {
            s49Var.run();
        } else {
            ho0Var.run();
        }
    }

    public final void c(boolean z) {
        c3b c3bVar;
        wj wjVar;
        boolean z2;
        boolean z3;
        int i = this.a;
        c3b v = c3b.v(i, false);
        c3b v2 = c3b.v(i, true);
        long j = v.m().amount;
        wj p = v2.p();
        long j2 = 0;
        if (k55.c(i)) {
            c3bVar = v2;
            wjVar = wj.j(Math.max(0L, c.D(i).A()) + p.b, xj.b);
        } else {
            c3bVar = v2;
            wjVar = p;
        }
        boolean z4 = v.e;
        vn vnVar = this.d;
        vn vnVar2 = this.c;
        if (z4 && c3bVar.e) {
            this.s = Math.max(0L, p.b);
            if (k55.c(i)) {
                j2 = Math.max(0L, c.D(i).A());
            }
            this.w = j2;
            vnVar2.c(f5b.b1(false, "⭐️".concat(qf6.E(j, ' ')), 0.7f, this.e), z, true);
            if (wjVar.l()) {
                vnVar.setVisibility(8);
            } else {
                vnVar.setVisibility(0);
                String concat = "⭐️".concat(wjVar.o(2).d());
                no2[] no2VarArr = this.f;
                vnVar.c(f5b.b1(true, concat, 0.7f, no2VarArr), z, true);
                no2 no2Var = no2VarArr[0];
                if (no2Var != null) {
                    no2Var.a(wtb.Zl);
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
            spannableString.setSpan(new ze6(pl.M(48.0f), vnVar2), 0, 1, 33);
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
        if (i != es7.z3 && i != es7.c4) {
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
        es7.f(i).a(this, es7.z3);
        es7.f(i).a(this, es7.c4);
        if (k55.c(i) && c.D(i).y() == null) {
            c.D(i).M();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        es7.f(i).n(this, es7.z3);
        es7.f(i).n(this, es7.c4);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        qic qicVar = this.n;
        if (qicVar != null && i != i3) {
            qicVar.a(Integer.valueOf(i));
        }
    }

    public void setOnWidthChanged(qic qicVar) {
        this.n = qicVar;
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
