package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Wallet.c;
public final class ms9 extends FrameLayout implements r18, w2b {
    public final int a;
    public final LinearLayout b;
    public final ko c;
    public final ko d;
    public final mq2[] e;
    public final mq2[] f;
    public SpannableString h;
    public long n;
    public long r;
    public long s;
    public boolean w;

    public ms9(int i, f6c f6cVar, Context context) {
        super(context);
        this.e = new mq2[1];
        this.f = new mq2[1];
        this.n = -1L;
        this.a = i;
        int M = cm.M(6.0f);
        setPadding(M, M, M, M);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(cm.M(13.0f), 0, cm.M(14.0f), 0);
        addView(linearLayout, zdf.c(-1.0f, -2));
        ko a = a(context, f6cVar);
        this.c = a;
        linearLayout.addView(a, zdf.r(-2, 18, 5));
        ko a2 = a(context, f6cVar);
        this.d = a2;
        linearLayout.addView(a2, zdf.r(-2, 18, 5));
        b(false);
    }

    public static ko a(Context context, f6c f6cVar) {
        ko koVar = new ko(context, false, true, false);
        koVar.n = true;
        koVar.setOnWidthUpdatedListener(new ao(koVar, (byte) 1));
        koVar.setTypeface(cm.o());
        koVar.setTextSize(cm.M(14.0f));
        koVar.setGravity(5);
        m7c.U(koVar, j6c.A6, f6cVar);
        return koVar;
    }

    public final void b(boolean z) {
        afb afbVar;
        jk jkVar;
        boolean z2;
        boolean z3;
        int i = this.a;
        afb v = afb.v(i, false);
        afb v2 = afb.v(i, true);
        long j = v.m().amount;
        jk p = v2.p();
        long j2 = 0;
        if (lc5.c(i)) {
            afbVar = v2;
            jkVar = jk.j(Math.max(0L, c.D(i).A()) + p.b, kk.b);
        } else {
            afbVar = v2;
            jkVar = p;
        }
        boolean z4 = v.e;
        ko koVar = this.d;
        ko koVar2 = this.c;
        if (z4 && afbVar.e) {
            this.r = Math.max(0L, p.b);
            if (lc5.c(i)) {
                j2 = Math.max(0L, c.D(i).A());
            }
            this.s = j2;
            koVar2.c(fhb.j1(false, "⭐️".concat(on6.E(j, ' ')), 0.7f, this.e), z, true);
            if (jkVar.l()) {
                koVar.setVisibility(8);
            } else {
                koVar.setVisibility(0);
                String concat = "⭐️".concat(jkVar.o(2).d());
                mq2[] mq2VarArr = this.f;
                koVar.c(fhb.j1(true, concat, 0.7f, mq2VarArr), z, true);
                mq2 mq2Var = mq2VarArr[0];
                if (mq2Var != null) {
                    mq2Var.a(j6c.Rl);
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
            spannableString.setSpan(new xm6(cm.M(48.0f), koVar2), 0, 1, 33);
        } else {
            z2 = false;
            z3 = true;
        }
        koVar2.c(this.h, z2, z3);
        koVar.setVisibility(8);
        this.n = -1L;
        this.s = 0L;
        this.r = 0L;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != v18.B3 && i != v18.e4) {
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
        v18.f(i).a(this, v18.B3);
        v18.f(i).a(this, v18.e4);
        if (lc5.c(i) && c.D(i).y() == null) {
            c.D(i).M();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        v18.f(i).n(this, v18.B3);
        v18.f(i).n(this, v18.e4);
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
