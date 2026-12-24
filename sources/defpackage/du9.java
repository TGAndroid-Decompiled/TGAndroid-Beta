package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Wallet.c;
public final class du9 extends FrameLayout implements f38, s4b {
    public final int a;
    public final LinearLayout b;
    public final kp c;
    public final kp d;
    public final pr2[] e;
    public final pr2[] f;
    public SpannableString h;
    public long n;
    public long r;
    public long s;
    public boolean w;

    public du9(int i, h8c h8cVar, Context context) {
        super(context);
        this.e = new pr2[1];
        this.f = new pr2[1];
        this.n = -1L;
        this.a = i;
        int M = cn.M(6.0f);
        setPadding(M, M, M, M);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(cn.M(13.0f), 0, cn.M(14.0f), 0);
        addView(linearLayout, mgf.c(-1.0f, -2));
        kp a = a(context, h8cVar);
        this.c = a;
        linearLayout.addView(a, mgf.r(-2, 18, 5));
        kp a2 = a(context, h8cVar);
        this.d = a2;
        linearLayout.addView(a2, mgf.r(-2, 18, 5));
        b(false);
    }

    public static kp a(Context context, h8c h8cVar) {
        kp kpVar = new kp(context, false, true, false);
        kpVar.n = true;
        kpVar.setOnWidthUpdatedListener(new bp(kpVar, (byte) 1));
        kpVar.setTypeface(cn.o());
        kpVar.setTextSize(cn.M(14.0f));
        kpVar.setGravity(5);
        n9c.U(kpVar, l8c.A6, h8cVar);
        return kpVar;
    }

    public final void b(boolean z) {
        ygb ygbVar;
        jl jlVar;
        boolean z2;
        boolean z3;
        int i = this.a;
        ygb v = ygb.v(i, false);
        ygb v2 = ygb.v(i, true);
        long j = v.m().amount;
        jl p = v2.p();
        long j2 = 0;
        if (ud5.c(i)) {
            ygbVar = v2;
            jlVar = jl.j(Math.max(0L, c.F(i).C()) + p.b, kl.b);
        } else {
            ygbVar = v2;
            jlVar = p;
        }
        boolean z4 = v.e;
        kp kpVar = this.d;
        kp kpVar2 = this.c;
        if (z4 && ygbVar.e) {
            this.r = Math.max(0L, p.b);
            if (ud5.c(i)) {
                j2 = Math.max(0L, c.F(i).C());
            }
            this.s = j2;
            kpVar2.c(djb.j1(false, "⭐️".concat(xo6.E(j, ' ')), 0.7f, this.e), z, true);
            if (jlVar.l()) {
                kpVar.setVisibility(8);
            } else {
                kpVar.setVisibility(0);
                String concat = "⭐️".concat(jlVar.o(2).d());
                pr2[] pr2VarArr = this.f;
                kpVar.c(djb.j1(true, concat, 0.7f, pr2VarArr), z, true);
                pr2 pr2Var = pr2VarArr[0];
                if (pr2Var != null) {
                    pr2Var.a(l8c.Rl);
                }
            }
            this.n = j;
            return;
        }
        if (this.h == null) {
            SpannableString spannableString = new SpannableString("x");
            this.h = spannableString;
            z2 = false;
            z3 = true;
            spannableString.setSpan(new go6(cn.M(48.0f), kpVar2), 0, 1, 33);
        } else {
            z2 = false;
            z3 = true;
        }
        kpVar2.c(this.h, z2, z3);
        kpVar.setVisibility(8);
        this.n = -1L;
        this.s = 0L;
        this.r = 0L;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != j38.E3 && i != j38.i4) {
            return;
        }
        b(true);
    }

    public View getContent() {
        return this.b;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b(false);
        int i = this.a;
        j38.f(i).a(this, j38.E3);
        j38.f(i).a(this, j38.i4);
        if (ud5.c(i) && c.F(i).A() == null) {
            c.F(i).O();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        j38.f(i).n(this, j38.E3);
        j38.f(i).n(this, j38.i4);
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
        if (this.w != z && getBackground() != null) {
            this.w = z;
            Drawable background = getBackground();
            if (!z) {
                i = 255;
            }
            background.setAlpha(i);
            invalidate();
        }
    }
}
