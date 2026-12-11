package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Wallet.c;
public final class hk9 extends FrameLayout implements nu7, nta {
    public final int a;
    public final LinearLayout b;
    public final io c;
    public final io d;
    public final wo2[] e;
    public final wo2[] f;
    public SpannableString h;
    public xkc n;
    public long r;
    public long s;
    public long w;
    public boolean x;

    public hk9(int i, ewb ewbVar, Context context) {
        super(context);
        this.e = new wo2[1];
        this.f = new wo2[1];
        this.r = -1L;
        this.a = i;
        int M = am.M(6.0f);
        setPadding(M, M, M, M);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(am.M(13.0f), 0, am.M(14.0f), 0);
        addView(linearLayout, b1f.c(-1.0f, -2));
        io a = a(context, ewbVar);
        this.c = a;
        linearLayout.addView(a, b1f.r(-2, 18, 5));
        io a2 = a(context, ewbVar);
        this.d = a2;
        linearLayout.addView(a2, b1f.r(-2, 18, 5));
        b(false);
    }

    public static io a(Context context, ewb ewbVar) {
        io ioVar = new io(context, false, true, false);
        ioVar.n = true;
        ioVar.setOnWidthUpdatedListener(new yn(ioVar, (byte) 1));
        ioVar.setTypeface(am.o());
        ioVar.setTextSize(am.M(14.0f));
        ioVar.setGravity(5);
        hxb.U(ioVar, jwb.G6, ewbVar);
        return ioVar;
    }

    public final void b(boolean z) {
        o5b o5bVar;
        hk hkVar;
        boolean z2;
        boolean z3;
        int i = this.a;
        o5b v = o5b.v(i, false);
        o5b v2 = o5b.v(i, true);
        long j = v.m().amount;
        hk p = v2.p();
        long j2 = 0;
        if (c75.c(i)) {
            o5bVar = v2;
            hkVar = hk.j(Math.max(0L, c.D(i).A()) + p.b, ik.b);
        } else {
            o5bVar = v2;
            hkVar = p;
        }
        boolean z4 = v.e;
        io ioVar = this.d;
        io ioVar2 = this.c;
        if (z4 && o5bVar.e) {
            this.s = Math.max(0L, p.b);
            if (c75.c(i)) {
                j2 = Math.max(0L, c.D(i).A());
            }
            this.w = j2;
            ioVar2.c(t7b.c1(false, "⭐️".concat(jh6.E(j, ' ')), 0.7f, this.e), z, true);
            if (hkVar.l()) {
                ioVar.setVisibility(8);
            } else {
                ioVar.setVisibility(0);
                String concat = "⭐️".concat(hkVar.o(2).d());
                wo2[] wo2VarArr = this.f;
                ioVar.c(t7b.c1(true, concat, 0.7f, wo2VarArr), z, true);
                wo2 wo2Var = wo2VarArr[0];
                if (wo2Var != null) {
                    wo2Var.a(jwb.Xl);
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
            spannableString.setSpan(new sg6(am.M(48.0f), ioVar2), 0, 1, 33);
        } else {
            z2 = false;
            z3 = true;
        }
        ioVar2.c(this.h, z2, z3);
        ioVar.setVisibility(8);
        this.r = -1L;
        this.w = 0L;
        this.s = 0L;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ru7.B3 && i != ru7.e4) {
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
        ru7.f(i).a(this, ru7.B3);
        ru7.f(i).a(this, ru7.e4);
        if (c75.c(i) && c.D(i).y() == null) {
            c.D(i).M();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ru7.f(i).n(this, ru7.B3);
        ru7.f(i).n(this, ru7.e4);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        xkc xkcVar = this.n;
        if (xkcVar != null && i != i3) {
            xkcVar.a(Integer.valueOf(i));
        }
    }

    public void setOnWidthChanged(xkc xkcVar) {
        this.n = xkcVar;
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
