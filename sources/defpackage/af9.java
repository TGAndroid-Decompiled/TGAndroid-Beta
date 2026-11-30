package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Wallet.c;
public final class af9 extends FrameLayout implements ap7, tna {
    public final int a;
    public final LinearLayout b;
    public final hn c;
    public final hn d;
    public final fn2[] e;
    public final fn2[] f;
    public SpannableString h;
    public gfc n;
    public long r;
    public long s;
    public long w;
    public boolean x;

    public af9(int i, kqb kqbVar, Context context) {
        super(context);
        this.e = new fn2[1];
        this.f = new fn2[1];
        this.r = -1L;
        this.a = i;
        int M = gl.M(6.0f);
        setPadding(M, M, M, M);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(gl.M(13.0f), 0, gl.M(14.0f), 0);
        addView(linearLayout, que.c(-1.0f, -2));
        hn a = a(context, kqbVar);
        this.c = a;
        linearLayout.addView(a, que.r(-2, 18, 5));
        hn a2 = a(context, kqbVar);
        this.d = a2;
        linearLayout.addView(a2, que.r(-2, 18, 5));
        c(false);
    }

    public static hn a(Context context, kqb kqbVar) {
        hn hnVar = new hn(context, false, true, false);
        hnVar.n = true;
        hnVar.setTypeface(gl.o());
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setGravity(5);
        nrb.U(hnVar, pqb.G6, kqbVar);
        return hnVar;
    }

    public final void b(gv5 gv5Var, gfc gfcVar, Runnable runnable) {
        long j = this.s + this.w;
        jn0 jn0Var = new jn0(gfcVar, (byte) 12);
        v19 v19Var = new v19(this, gfcVar, (byte) 19);
        if (this.r > 0 && j > 0) {
            String M0 = sc6.M0(2131750240, null);
            String E = sc6.E(this.r, ' ');
            int i = pqb.F8;
            int i2 = pqb.E8;
            gv5Var.a(2131232737, null, M0, E, i, i2, jn0Var);
            gv5Var.a(2131231836, null, sc6.M0(2131750241, null), nj.j(j, oj.b).o(2).d(), i, i2, v19Var);
            runnable.run();
        } else if (j > 0) {
            v19Var.run();
        } else {
            jn0Var.run();
        }
    }

    public final void c(boolean z) {
        wza wzaVar;
        nj njVar;
        boolean z2;
        boolean z3;
        int i = this.a;
        wza v = wza.v(i, false);
        wza v2 = wza.v(i, true);
        long j = v.m().amount;
        nj p = v2.p();
        long j2 = 0;
        if (w25.c(i)) {
            wzaVar = v2;
            njVar = nj.j(Math.max(0L, c.C(i).z()) + p.b, oj.b);
        } else {
            wzaVar = v2;
            njVar = p;
        }
        boolean z4 = v.e;
        hn hnVar = this.d;
        hn hnVar2 = this.c;
        if (z4 && wzaVar.e) {
            this.s = Math.max(0L, p.b);
            if (w25.c(i)) {
                j2 = Math.max(0L, c.C(i).z());
            }
            this.w = j2;
            hnVar2.c(b2b.a1(false, "⭐️".concat(sc6.E(j, ' ')), 0.7f, this.e), z, true);
            if (njVar.l()) {
                hnVar.setVisibility(8);
            } else {
                hnVar.setVisibility(0);
                String concat = "⭐️".concat(njVar.o(2).d());
                fn2[] fn2VarArr = this.f;
                hnVar.c(b2b.a1(true, concat, 0.7f, fn2VarArr), z, true);
                fn2 fn2Var = fn2VarArr[0];
                if (fn2Var != null) {
                    fn2Var.a(pqb.Zl);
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
            spannableString.setSpan(new cc6(gl.M(48.0f), hnVar2), 0, 1, 33);
        } else {
            z2 = false;
            z3 = true;
        }
        hnVar2.c(this.h, z2, z3);
        hnVar.setVisibility(8);
        this.r = -1L;
        this.w = 0L;
        this.s = 0L;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ep7.A3 && i != ep7.d4) {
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
        ep7.f(i).a(this, ep7.A3);
        ep7.f(i).a(this, ep7.d4);
        if (w25.c(i) && c.C(i).x() == null) {
            c.C(i).J();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ep7.f(i).n(this, ep7.A3);
        ep7.f(i).n(this, ep7.d4);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        gfc gfcVar = this.n;
        if (gfcVar != null && i != i3) {
            gfcVar.a(Integer.valueOf(i));
        }
    }

    public void setOnWidthChanged(gfc gfcVar) {
        this.n = gfcVar;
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
