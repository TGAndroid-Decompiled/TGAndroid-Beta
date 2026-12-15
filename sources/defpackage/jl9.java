package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Wallet.c;
public final class jl9 extends FrameLayout implements kv7, vua {
    public final int a;
    public final LinearLayout b;
    public final jo c;
    public final jo d;
    public final ip2[] e;
    public final ip2[] f;
    public SpannableString h;
    public long n;
    public long r;
    public long s;
    public boolean w;

    public jl9(int i, rxb rxbVar, Context context) {
        super(context);
        this.e = new ip2[1];
        this.f = new ip2[1];
        this.n = -1L;
        this.a = i;
        int M = bm.M(6.0f);
        setPadding(M, M, M, M);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(bm.M(13.0f), 0, bm.M(14.0f), 0);
        addView(linearLayout, x2f.c(-1.0f, -2));
        jo a = a(context, rxbVar);
        this.c = a;
        linearLayout.addView(a, x2f.r(-2, 18, 5));
        jo a2 = a(context, rxbVar);
        this.d = a2;
        linearLayout.addView(a2, x2f.r(-2, 18, 5));
        b(false);
    }

    public static jo a(Context context, rxb rxbVar) {
        jo joVar = new jo(context, false, true, false);
        joVar.n = true;
        joVar.setOnWidthUpdatedListener(new zn(joVar, (byte) 1));
        joVar.setTypeface(bm.o());
        joVar.setTextSize(bm.M(14.0f));
        joVar.setGravity(5);
        xyb.U(joVar, vxb.A6, rxbVar);
        return joVar;
    }

    public final void b(boolean z) {
        a7b a7bVar;
        ik ikVar;
        boolean z2;
        boolean z3;
        int i = this.a;
        a7b v = a7b.v(i, false);
        a7b v2 = a7b.v(i, true);
        long j = v.m().amount;
        ik p = v2.p();
        long j2 = 0;
        if (s75.c(i)) {
            a7bVar = v2;
            ikVar = ik.j(Math.max(0L, c.D(i).A()) + p.b, jk.b);
        } else {
            a7bVar = v2;
            ikVar = p;
        }
        boolean z4 = v.e;
        jo joVar = this.d;
        jo joVar2 = this.c;
        if (z4 && a7bVar.e) {
            this.r = Math.max(0L, p.b);
            if (s75.c(i)) {
                j2 = Math.max(0L, c.D(i).A());
            }
            this.s = j2;
            joVar2.c(g9b.c1(false, "⭐️".concat(fi6.E(j, ' ')), 0.7f, this.e), z, true);
            if (ikVar.l()) {
                joVar.setVisibility(8);
            } else {
                joVar.setVisibility(0);
                String concat = "⭐️".concat(ikVar.o(2).d());
                ip2[] ip2VarArr = this.f;
                joVar.c(g9b.c1(true, concat, 0.7f, ip2VarArr), z, true);
                ip2 ip2Var = ip2VarArr[0];
                if (ip2Var != null) {
                    ip2Var.a(vxb.Rl);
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
            spannableString.setSpan(new oh6(bm.M(48.0f), joVar2), 0, 1, 33);
        } else {
            z2 = false;
            z3 = true;
        }
        joVar2.c(this.h, z2, z3);
        joVar.setVisibility(8);
        this.n = -1L;
        this.s = 0L;
        this.r = 0L;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ov7.B3 && i != ov7.e4) {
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
        ov7.f(i).a(this, ov7.B3);
        ov7.f(i).a(this, ov7.e4);
        if (s75.c(i) && c.D(i).y() == null) {
            c.D(i).M();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ov7.f(i).n(this, ov7.B3);
        ov7.f(i).n(this, ov7.e4);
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
