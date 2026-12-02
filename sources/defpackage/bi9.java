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
    public final un c;
    public final un d;
    public final mo2[] e;
    public final mo2[] f;
    public SpannableString h;
    public qic n;
    public long r;
    public long s;
    public long w;
    public boolean x;

    public bi9(int i, stb stbVar, Context context) {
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
        addView(linearLayout, tye.c(-1.0f, -2));
        un a = a(context, stbVar);
        this.c = a;
        linearLayout.addView(a, tye.r(-2, 18, 5));
        un a2 = a(context, stbVar);
        this.d = a2;
        linearLayout.addView(a2, tye.r(-2, 18, 5));
        c(false);
    }

    public static un a(Context context, stb stbVar) {
        un unVar = new un(context, false, true, false);
        unVar.n = true;
        unVar.setTypeface(ol.o());
        unVar.setTextSize(ol.M(14.0f));
        unVar.setGravity(5);
        vub.U(unVar, xtb.G6, stbVar);
        return unVar;
    }

    public final void b(cy5 cy5Var, qic qicVar, Runnable runnable) {
        long j = this.s + this.w;
        go0 go0Var = new go0(qicVar, (byte) 12);
        s49 s49Var = new s49(this, qicVar, (byte) 21);
        if (this.r > 0 && j > 0) {
            String M0 = pf6.M0(2131750240, null);
            String E = pf6.E(this.r, ' ');
            int i = xtb.F8;
            int i2 = xtb.E8;
            cy5Var.a(2131232738, null, M0, E, i, i2, go0Var);
            cy5Var.a(2131231836, null, pf6.M0(2131750241, null), vj.j(j, wj.b).o(2).d(), i, i2, s49Var);
            runnable.run();
        } else if (j > 0) {
            s49Var.run();
        } else {
            go0Var.run();
        }
    }

    public final void c(boolean z) {
        c3b c3bVar;
        vj vjVar;
        boolean z2;
        boolean z3;
        int i = this.a;
        c3b v = c3b.v(i, false);
        c3b v2 = c3b.v(i, true);
        long j = v.m().amount;
        vj p = v2.p();
        long j2 = 0;
        if (j55.c(i)) {
            c3bVar = v2;
            vjVar = vj.j(Math.max(0L, c.D(i).A()) + p.b, wj.b);
        } else {
            c3bVar = v2;
            vjVar = p;
        }
        boolean z4 = v.e;
        un unVar = this.d;
        un unVar2 = this.c;
        if (z4 && c3bVar.e) {
            this.s = Math.max(0L, p.b);
            if (j55.c(i)) {
                j2 = Math.max(0L, c.D(i).A());
            }
            this.w = j2;
            unVar2.c(f5b.b1(false, "⭐️".concat(pf6.E(j, ' ')), 0.7f, this.e), z, true);
            if (vjVar.l()) {
                unVar.setVisibility(8);
            } else {
                unVar.setVisibility(0);
                String concat = "⭐️".concat(vjVar.o(2).d());
                mo2[] mo2VarArr = this.f;
                unVar.c(f5b.b1(true, concat, 0.7f, mo2VarArr), z, true);
                mo2 mo2Var = mo2VarArr[0];
                if (mo2Var != null) {
                    mo2Var.a(xtb.Zl);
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
            spannableString.setSpan(new ye6(ol.M(48.0f), unVar2), 0, 1, 33);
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
        if (j55.c(i) && c.D(i).y() == null) {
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
