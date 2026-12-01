package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Wallet.c;
public final class lh9 extends FrameLayout implements kr7, iqa {
    public final int a;
    public final LinearLayout b;
    public final hn c;
    public final hn d;
    public final zn2[] e;
    public final zn2[] f;
    public SpannableString h;
    public vhc n;
    public long r;
    public long s;
    public long w;
    public boolean x;

    public lh9(int i, atb atbVar, Context context) {
        super(context);
        this.e = new zn2[1];
        this.f = new zn2[1];
        this.r = -1L;
        this.a = i;
        int M = gl.M(6.0f);
        setPadding(M, M, M, M);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(gl.M(13.0f), 0, gl.M(14.0f), 0);
        addView(linearLayout, vxe.c(-1.0f, -2));
        hn a = a(context, atbVar);
        this.c = a;
        linearLayout.addView(a, vxe.r(-2, 18, 5));
        hn a2 = a(context, atbVar);
        this.d = a2;
        linearLayout.addView(a2, vxe.r(-2, 18, 5));
        c(false);
    }

    public static hn a(Context context, atb atbVar) {
        hn hnVar = new hn(context, false, true, false);
        hnVar.n = true;
        hnVar.setTypeface(gl.o());
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setGravity(5);
        cub.U(hnVar, etb.G6, atbVar);
        return hnVar;
    }

    public final void b(hx5 hx5Var, vhc vhcVar, Runnable runnable) {
        long j = this.s + this.w;
        un0 un0Var = new un0(vhcVar, (byte) 12);
        b49 b49Var = new b49(this, vhcVar, (byte) 21);
        if (this.r > 0 && j > 0) {
            String M0 = ue6.M0(2131750240, null);
            String E = ue6.E(this.r, ' ');
            int i = etb.F8;
            int i2 = etb.E8;
            hx5Var.a(2131232738, null, M0, E, i, i2, un0Var);
            hx5Var.a(2131231836, null, ue6.M0(2131750241, null), nj.j(j, oj.b).o(2).d(), i, i2, b49Var);
            runnable.run();
        } else if (j > 0) {
            b49Var.run();
        } else {
            un0Var.run();
        }
    }

    public final void c(boolean z) {
        j2b j2bVar;
        nj njVar;
        boolean z2;
        boolean z3;
        int i = this.a;
        j2b v = j2b.v(i, false);
        j2b v2 = j2b.v(i, true);
        long j = v.m().amount;
        nj p = v2.p();
        long j2 = 0;
        if (o45.c(i)) {
            j2bVar = v2;
            njVar = nj.j(Math.max(0L, c.D(i).A()) + p.b, oj.b);
        } else {
            j2bVar = v2;
            njVar = p;
        }
        boolean z4 = v.e;
        hn hnVar = this.d;
        hn hnVar2 = this.c;
        if (z4 && j2bVar.e) {
            this.s = Math.max(0L, p.b);
            if (o45.c(i)) {
                j2 = Math.max(0L, c.D(i).A());
            }
            this.w = j2;
            hnVar2.c(m4b.b1(false, "⭐️".concat(ue6.E(j, ' ')), 0.7f, this.e), z, true);
            if (njVar.l()) {
                hnVar.setVisibility(8);
            } else {
                hnVar.setVisibility(0);
                String concat = "⭐️".concat(njVar.o(2).d());
                zn2[] zn2VarArr = this.f;
                hnVar.c(m4b.b1(true, concat, 0.7f, zn2VarArr), z, true);
                zn2 zn2Var = zn2VarArr[0];
                if (zn2Var != null) {
                    zn2Var.a(etb.Zl);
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
            spannableString.setSpan(new de6(gl.M(48.0f), hnVar2), 0, 1, 33);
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
        if (i != or7.z3 && i != or7.c4) {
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
        or7.f(i).a(this, or7.z3);
        or7.f(i).a(this, or7.c4);
        if (o45.c(i) && c.D(i).y() == null) {
            c.D(i).M();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        or7.f(i).n(this, or7.z3);
        or7.f(i).n(this, or7.c4);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        vhc vhcVar = this.n;
        if (vhcVar != null && i != i3) {
            vhcVar.a(Integer.valueOf(i));
        }
    }

    public void setOnWidthChanged(vhc vhcVar) {
        this.n = vhcVar;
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
