package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Wallet.c;
public final class jn9 extends FrameLayout implements tw7, axa {
    public final int a;
    public final LinearLayout b;
    public final jo c;
    public final jo d;
    public final gp2[] e;
    public final gp2[] f;
    public SpannableString h;
    public long n;
    public long r;
    public long s;
    public boolean w;

    public jn9(int i, k0c k0cVar, Context context) {
        super(context);
        this.e = new gp2[1];
        this.f = new gp2[1];
        this.n = -1L;
        this.a = i;
        int M = bm.M(6.0f);
        setPadding(M, M, M, M);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(bm.M(13.0f), 0, bm.M(14.0f), 0);
        addView(linearLayout, o6f.c(-1.0f, -2));
        jo a = a(context, k0cVar);
        this.c = a;
        linearLayout.addView(a, o6f.r(-2, 18, 5));
        jo a2 = a(context, k0cVar);
        this.d = a2;
        linearLayout.addView(a2, o6f.r(-2, 18, 5));
        b(false);
    }

    public static jo a(Context context, k0c k0cVar) {
        jo joVar = new jo(context, false, true, false);
        joVar.n = true;
        joVar.setOnWidthUpdatedListener(new zn(joVar, (byte) 1));
        joVar.setTypeface(bm.o());
        joVar.setTextSize(bm.M(14.0f));
        joVar.setGravity(5);
        r1c.U(joVar, p0c.A6, k0cVar);
        return joVar;
    }

    public final void b(boolean z) {
        a9b a9bVar;
        ik ikVar;
        boolean z2;
        boolean z3;
        int i = this.a;
        a9b v = a9b.v(i, false);
        a9b v2 = a9b.v(i, true);
        long j = v.m().amount;
        ik p = v2.p();
        long j2 = 0;
        if (f85.c(i)) {
            a9bVar = v2;
            ikVar = ik.j(Math.max(0L, c.F(i).C()) + p.b, jk.b);
        } else {
            a9bVar = v2;
            ikVar = p;
        }
        boolean z4 = v.e;
        jo joVar = this.d;
        jo joVar2 = this.c;
        if (z4 && a9bVar.e) {
            this.r = Math.max(0L, p.b);
            if (f85.c(i)) {
                j2 = Math.max(0L, c.F(i).C());
            }
            this.s = j2;
            joVar2.c(fbb.c1(false, "⭐️".concat(wi6.E(j, ' ')), 0.7f, this.e), z, true);
            if (ikVar.l()) {
                joVar.setVisibility(8);
            } else {
                joVar.setVisibility(0);
                String concat = "⭐️".concat(ikVar.o(2).d());
                gp2[] gp2VarArr = this.f;
                joVar.c(fbb.c1(true, concat, 0.7f, gp2VarArr), z, true);
                gp2 gp2Var = gp2VarArr[0];
                if (gp2Var != null) {
                    gp2Var.a(p0c.Rl);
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
            spannableString.setSpan(new fi6(bm.M(48.0f), joVar2), 0, 1, 33);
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
        if (i != xw7.E3 && i != xw7.h4) {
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
        xw7.f(i).a(this, xw7.E3);
        xw7.f(i).a(this, xw7.h4);
        if (f85.c(i) && c.F(i).A() == null) {
            c.F(i).O();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        xw7.f(i).n(this, xw7.E3);
        xw7.f(i).n(this, xw7.h4);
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
