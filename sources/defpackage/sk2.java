package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
public final class sk2 extends dz0 {
    public final Drawable k1;
    public final ArrayList l1;
    public final mme m1;
    public final rk2 n1;
    public final boolean o1;
    public int p1;
    public final int[] q1;
    public final byte r1;
    public int s1;
    public boolean t1;
    public sw9 u1;
    public int v1;
    public int w1;
    public int x1;

    public sk2(Activity activity, bxb bxbVar) {
        super(1, (ule) null, (Context) activity, false);
        int i;
        ArrayList arrayList = new ArrayList();
        this.l1 = arrayList;
        int i2 = 2;
        this.q1 = new int[2];
        this.o1 = true;
        this.x0 = false;
        dxb P0 = mk7.w1(this.a).P0(bxbVar.id);
        if (P0 != null) {
            i = P0.ttl_period;
        } else {
            i = 0;
        }
        if (i == 0) {
            this.r1 = (byte) 0;
            this.s1 = 0;
            i2 = 0;
        } else if (i == 86400) {
            this.r1 = (byte) 1;
            this.s1 = 1;
            i2 = 1;
        } else if (i == 604800) {
            this.r1 = (byte) 2;
            this.s1 = 2;
        } else {
            i2 = 3;
            this.r1 = (byte) 3;
            this.s1 = 3;
        }
        Drawable mutate = activity.getResources().getDrawable(2131232760).mutate();
        this.k1 = mutate;
        int i3 = yle.b5;
        mutate.setColorFilter(new PorterDuffColorFilter(yle.u0(i3, this.K0), PorterDuff.Mode.MULTIPLY));
        qk2 qk2Var = new qk2(this, activity, (byte) 0);
        qk2Var.setFillViewport(true);
        qk2Var.setWillNotDraw(false);
        qk2Var.setClipToPadding(false);
        int i4 = this.v0;
        qk2Var.setPadding(i4, 0, i4, 0);
        this.b = qk2Var;
        mme mmeVar = new mme((byte) 4, activity, this);
        this.m1 = mmeVar;
        mmeVar.setOrientation(1);
        qk2Var.addView(mmeVar, euh.x(-1, -2, 80));
        this.Q = mmeVar;
        t9f.h(this.a).e();
        mk7.w1(this.a);
        ?? imageView = new ImageView(activity);
        imageView.setAutoRepeat(false);
        imageView.f(2131624338, 120, 120, null);
        imageView.setPadding(0, nm.M(20.0f), 0, 0);
        imageView.d();
        mmeVar.addView((View) imageView, euh.t(160, 160, 49, 17, 0, 17, 0));
        TextView textView = new TextView(activity);
        nu8.w(textView, 1, 24.0f);
        nu8.y(textView, yle.d5, null, null, 2131753823);
        mmeVar.addView(textView, euh.t(-2, -2, 49, 17, 18, 17, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        ane.X(textView2, yle.l5, null);
        textView2.setGravity(1);
        if (qe2.T(bxbVar) && !bxbVar.megagroup) {
            textView2.setText(fj6.M0(2131753825, null));
        } else {
            textView2.setText(fj6.M0(2131753824, null));
        }
        mmeVar.addView(textView2, euh.t(-2, -2, 49, 30, 22, 30, 20));
        xwa xwaVar = new xwa(activity, null);
        xwaVar.setCallback(new gj2(this, qk2Var, false, (byte) 18));
        xwaVar.b(i2, null, fj6.M0(2131753803, null), fj6.M0(2131753833, null), fj6.M0(2131753832, null), fj6.M0(2131753834, null));
        mmeVar.addView(xwaVar, euh.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(activity);
        wo2 wo2Var = new wo2(new ColorDrawable(yle.u0(yle.U6, this.K0)), yle.Y0(activity, 2131231239, yle.V6));
        wo2Var.x = true;
        frameLayout.setBackgroundDrawable(wo2Var);
        arrayList.add(wo2Var);
        mmeVar.addView(frameLayout, euh.o(-1, -2));
        fje fjeVar = new fje(activity, null);
        fjeVar.setText(fj6.M0(2131753806, null));
        frameLayout.addView(fjeVar);
        rk2 rk2Var = new rk2(activity);
        this.n1 = rk2Var;
        ane.h(i3, null, rk2Var);
        rk2Var.setText(fj6.M0(2131753799, null));
        rk2Var.a.setOnClickListener(new p81(this, (byte) 17));
        frameLayout.addView(rk2Var);
        A0(false);
    }

    public final void A0(boolean z) {
        byte b = this.r1;
        int i = this.s1;
        rk2 rk2Var = this.n1;
        if (b == i && !this.o1) {
            if (z) {
                rk2Var.animate().alpha(0.0f).setDuration(180L).start();
                return;
            }
            rk2Var.setVisibility(4);
            rk2Var.setAlpha(0.0f);
            return;
        }
        rk2Var.setVisibility(0);
        if (z) {
            rk2Var.animate().alpha(1.0f).setDuration(180L).start();
        } else {
            rk2Var.setAlpha(1.0f);
        }
    }

    @Override
    public final void m0() {
        ArrayList arrayList = this.l1;
        try {
            super.m0();
            int u0 = yle.u0(yle.U6, this.K0);
            int u02 = yle.u0(yle.V6, this.K0);
            if (u0 != this.w1 || u02 != this.x1) {
                this.w1 = u0;
                this.x1 = u02;
                for (int i = 0; i < arrayList.size(); i++) {
                    wo2 wo2Var = (wo2) arrayList.get(i);
                    yle.A1(wo2Var, u0, false);
                    if (wo2Var.b != null) {
                        yle.A1(wo2Var, u02, true);
                    }
                    wo2Var.invalidateSelf();
                }
            }
            int u03 = yle.u0(yle.b5, this.K0);
            Drawable drawable = this.k1;
            if (drawable != null && u03 != this.v1) {
                this.v1 = u03;
                drawable.setColorFilter(new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0() {
        float f;
        View childAt = this.m1.getChildAt(0);
        int[] iArr = this.q1;
        childAt.getLocationInWindow(iArr);
        int i = iArr[1];
        if (this.o1) {
            f = 6.0f;
        } else {
            f = 19.0f;
        }
        int max = Math.max(i - nm.M(f), 0);
        if (this.p1 != max) {
            this.p1 = max;
            this.b.invalidate();
        }
    }
}
