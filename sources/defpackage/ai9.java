package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Wallet.c;
public final class ai9 extends FrameLayout implements zr7, xqa {
    public final int a;
    public final LinearLayout b;
    public final un c;
    public final un d;
    public final mo2[] e;
    public final mo2[] f;
    public SpannableString h;
    public pic n;
    public long r;
    public long s;
    public long w;
    public boolean x;

    public ai9(int i, rtb rtbVar, Context context) {
        super(context);
        this.e = new mo2[1];
        this.f = new mo2[1];
        this.r = -1L;
        this.a = i;
        int M = ol.M(6.0f);
        setPadding(M, M, M, M);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(ol.M(13.0f), 0, ol.M(14.0f), 0);
        addView(linearLayout, sye.c(-1.0f, -2));
        un a = a(context, rtbVar);
        this.c = a;
        linearLayout.addView(a, sye.r(-2, 18, 5));
        un a2 = a(context, rtbVar);
        this.d = a2;
        linearLayout.addView(a2, sye.r(-2, 18, 5));
        c(false);
    }

    public static un a(Context context, rtb rtbVar) {
        un unVar = new un(context, false, true, false);
        unVar.n = true;
        unVar.setTypeface(ol.o());
        unVar.setTextSize(ol.M(14.0f));
        unVar.setGravity(5);
        uub.U(unVar, wtb.G6, rtbVar);
        return unVar;
    }

    public final void b(by5 by5Var, pic picVar, Runnable runnable) {
        long j = this.s + this.w;
        go0 go0Var = new go0(picVar, (byte) 12);
        r49 r49Var = new r49(this, picVar, (byte) 21);
        if (this.r > 0 && j > 0) {
            String M0 = of6.M0(2131750240, null);
            String E = of6.E(this.r, ' ');
            int i = wtb.F8;
            int i2 = wtb.E8;
            by5Var.a(2131232738, null, M0, E, i, i2, go0Var);
            by5Var.a(2131231836, null, of6.M0(2131750241, null), vj.j(j, wj.b).o(2).d(), i, i2, r49Var);
            runnable.run();
        } else if (j > 0) {
            r49Var.run();
        } else {
            go0Var.run();
        }
    }

    public final void c(boolean z) {
        b3b b3bVar;
        vj vjVar;
        boolean z2;
        boolean z3;
        int i = this.a;
        b3b v = b3b.v(i, false);
        b3b v2 = b3b.v(i, true);
        long j = v.m().amount;
        vj p = v2.p();
        long j2 = 0;
        if (i55.c(i)) {
            b3bVar = v2;
            vjVar = vj.j(Math.max(0L, c.D(i).A()) + p.b, wj.b);
        } else {
            b3bVar = v2;
            vjVar = p;
        }
        boolean z4 = v.e;
        un unVar = this.d;
        un unVar2 = this.c;
        if (z4 && b3bVar.e) {
            this.s = Math.max(0L, p.b);
            if (i55.c(i)) {
                j2 = Math.max(0L, c.D(i).A());
            }
            this.w = j2;
            unVar2.c(e5b.b1(false, "⭐️".concat(of6.E(j, ' ')), 0.7f, this.e), z, true);
            if (vjVar.l()) {
                unVar.setVisibility(8);
            } else {
                unVar.setVisibility(0);
                String concat = "⭐️".concat(vjVar.o(2).d());
                mo2[] mo2VarArr = this.f;
                unVar.c(e5b.b1(true, concat, 0.7f, mo2VarArr), z, true);
                mo2 mo2Var = mo2VarArr[0];
                if (mo2Var != null) {
                    mo2Var.a(wtb.Zl);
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
            spannableString.setSpan(new xe6(ol.M(48.0f), unVar2), 0, 1, 33);
        } else {
            z2 = false;
            z3 = true;
        }
        unVar2.c(this.h, z2, z3);
        unVar.setVisibility(8);
        this.r = -1L;
        this.w = 0L;
        this.s = 0L;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ds7.z3 && i != ds7.c4) {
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
        ds7.f(i).a(this, ds7.z3);
        ds7.f(i).a(this, ds7.c4);
        if (i55.c(i) && c.D(i).y() == null) {
            c.D(i).M();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ds7.f(i).n(this, ds7.z3);
        ds7.f(i).n(this, ds7.c4);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        pic picVar = this.n;
        if (picVar != null && i != i3) {
            picVar.a(Integer.valueOf(i));
        }
    }

    public void setOnWidthChanged(pic picVar) {
        this.n = picVar;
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
