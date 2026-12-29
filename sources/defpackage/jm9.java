package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Wallet.c;
public final class jm9 extends FrameLayout implements ax7, dva {
    public final int a;
    public final LinearLayout b;
    public final vo c;
    public final vo d;
    public final to2[] e;
    public final to2[] f;
    public SpannableString h;
    public long n;
    public long r;
    public long s;
    public boolean w;

    public jm9(int i, ule uleVar, Context context) {
        super(context);
        this.e = new to2[1];
        this.f = new to2[1];
        this.n = -1L;
        this.a = i;
        int M = nm.M(6.0f);
        setPadding(M, M, M, M);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(nm.M(13.0f), 0, nm.M(14.0f), 0);
        addView(linearLayout, euh.c(-1.0f, -2));
        vo a = a(context, uleVar);
        this.c = a;
        linearLayout.addView(a, euh.r(-2, 18, 5));
        vo a2 = a(context, uleVar);
        this.d = a2;
        linearLayout.addView(a2, euh.r(-2, 18, 5));
        b(false);
    }

    public static vo a(Context context, ule uleVar) {
        vo voVar = new vo(context, false, true, false);
        voVar.n = true;
        voVar.setOnWidthUpdatedListener(new mo(voVar, (byte) 1));
        voVar.setTypeface(nm.o());
        voVar.setTextSize(nm.M(14.0f));
        voVar.setGravity(5);
        ane.U(voVar, yle.A6, uleVar);
        return voVar;
    }

    public final void b(boolean z) {
        h7b h7bVar;
        uk ukVar;
        boolean z2;
        boolean z3;
        int i = this.a;
        h7b v = h7b.v(i, false);
        h7b v2 = h7b.v(i, true);
        long j = v.m().amount;
        uk p = v2.p();
        long j2 = 0;
        if (l95.c(i)) {
            h7bVar = v2;
            ukVar = uk.j(Math.max(0L, c.F(i).C()) + p.b, vk.b);
        } else {
            h7bVar = v2;
            ukVar = p;
        }
        boolean z4 = v.e;
        vo voVar = this.d;
        vo voVar2 = this.c;
        if (z4 && h7bVar.e) {
            this.r = Math.max(0L, p.b);
            if (l95.c(i)) {
                j2 = Math.max(0L, c.F(i).C());
            }
            this.s = j2;
            voVar2.c(l9b.j1(false, "⭐️".concat(fj6.E(j, ' ')), 0.7f, this.e), z, true);
            if (ukVar.l()) {
                voVar.setVisibility(8);
            } else {
                voVar.setVisibility(0);
                String concat = "⭐️".concat(ukVar.o(2).d());
                to2[] to2VarArr = this.f;
                voVar.c(l9b.j1(true, concat, 0.7f, to2VarArr), z, true);
                to2 to2Var = to2VarArr[0];
                if (to2Var != null) {
                    to2Var.a(yle.Rl);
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
            spannableString.setSpan(new xh6(nm.M(48.0f), voVar2), 0, 1, 33);
        } else {
            z2 = false;
            z3 = true;
        }
        voVar2.c(this.h, z2, z3);
        voVar.setVisibility(8);
        this.n = -1L;
        this.s = 0L;
        this.r = 0L;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ex7.E3 && i != ex7.i4) {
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
        ex7.f(i).a(this, ex7.E3);
        ex7.f(i).a(this, ex7.i4);
        if (l95.c(i) && c.F(i).A() == null) {
            c.F(i).O();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ex7.f(i).n(this, ex7.E3);
        ex7.f(i).n(this, ex7.i4);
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
