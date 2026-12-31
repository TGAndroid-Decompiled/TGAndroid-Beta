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
public final class gj2 extends sy0 {
    public final Drawable k1;
    public final ArrayList l1;
    public final nve m1;
    public final fj2 n1;
    public final boolean o1;
    public int p1;
    public final int[] q1;
    public final byte r1;
    public int s1;
    public boolean t1;
    public tq9 u1;
    public int v1;
    public int w1;
    public int x1;

    public gj2(Activity activity, iqb iqbVar) {
        super(1, (wue) null, (Context) activity, false);
        int i;
        ArrayList arrayList = new ArrayList();
        this.l1 = arrayList;
        int i2 = 2;
        this.q1 = new int[2];
        this.o1 = true;
        this.x0 = false;
        lqb P0 = gg7.w1(this.a).P0(iqbVar.id);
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
        int i3 = ave.b5;
        mutate.setColorFilter(new PorterDuffColorFilter(ave.u0(i3, this.K0), PorterDuff.Mode.MULTIPLY));
        ej2 ej2Var = new ej2(this, activity, (byte) 0);
        ej2Var.setFillViewport(true);
        ej2Var.setWillNotDraw(false);
        ej2Var.setClipToPadding(false);
        int i4 = this.v0;
        ej2Var.setPadding(i4, 0, i4, 0);
        this.b = ej2Var;
        nve nveVar = new nve((byte) 4, activity, this);
        this.m1 = nveVar;
        nveVar.setOrientation(1);
        ej2Var.addView(nveVar, g2i.x(-1, -2, 80));
        this.Q = nveVar;
        zhf.h(this.a).e();
        gg7.w1(this.a);
        ?? imageView = new ImageView(activity);
        imageView.setAutoRepeat(false);
        imageView.f(2131624338, 120, 120, null);
        imageView.setPadding(0, pm.M(20.0f), 0, 0);
        imageView.d();
        nveVar.addView((View) imageView, g2i.t(160, 160, 49, 17, 0, 17, 0));
        TextView textView = new TextView(activity);
        qp8.w(textView, 1, 24.0f);
        qp8.y(textView, ave.d5, null, null, 2131753823);
        nveVar.addView(textView, g2i.t(-2, -2, 49, 17, 18, 17, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        bwe.X(textView2, ave.l5, null);
        textView2.setGravity(1);
        if (gd2.T(iqbVar) && !iqbVar.megagroup) {
            textView2.setText(rf6.M0(2131753825, null));
        } else {
            textView2.setText(rf6.M0(2131753824, null));
        }
        nveVar.addView(textView2, g2i.t(-2, -2, 49, 30, 22, 30, 20));
        fqa fqaVar = new fqa(activity, null);
        fqaVar.setCallback(new e17(this, ej2Var, false, (byte) 19));
        fqaVar.b(i2, null, rf6.M0(2131753803, null), rf6.M0(2131753833, null), rf6.M0(2131753832, null), rf6.M0(2131753834, null));
        nveVar.addView(fqaVar, g2i.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(activity);
        in2 in2Var = new in2(new ColorDrawable(ave.u0(ave.U6, this.K0)), ave.Y0(activity, 2131231239, ave.V6));
        in2Var.x = true;
        frameLayout.setBackgroundDrawable(in2Var);
        arrayList.add(in2Var);
        nveVar.addView(frameLayout, g2i.o(-1, -2));
        hse hseVar = new hse(activity, null);
        hseVar.setText(rf6.M0(2131753806, null));
        frameLayout.addView(hseVar);
        fj2 fj2Var = new fj2(activity);
        this.n1 = fj2Var;
        bwe.h(i3, null, fj2Var);
        fj2Var.setText(rf6.M0(2131753799, null));
        fj2Var.a.setOnClickListener(new d81(this, (byte) 17));
        frameLayout.addView(fj2Var);
        z0(false);
    }

    @Override
    public final void l0() {
        ArrayList arrayList = this.l1;
        try {
            super.l0();
            int u0 = ave.u0(ave.U6, this.K0);
            int u02 = ave.u0(ave.V6, this.K0);
            if (u0 != this.w1 || u02 != this.x1) {
                this.w1 = u0;
                this.x1 = u02;
                for (int i = 0; i < arrayList.size(); i++) {
                    in2 in2Var = (in2) arrayList.get(i);
                    ave.A1(in2Var, u0, false);
                    if (in2Var.b != null) {
                        ave.A1(in2Var, u02, true);
                    }
                    in2Var.invalidateSelf();
                }
            }
            int u03 = ave.u0(ave.b5, this.K0);
            Drawable drawable = this.k1;
            if (drawable != null && u03 != this.v1) {
                this.v1 = u03;
                drawable.setColorFilter(new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void y0() {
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
        int max = Math.max(i - pm.M(f), 0);
        if (this.p1 != max) {
            this.p1 = max;
            this.b.invalidate();
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0(boolean z) {
        byte b = this.r1;
        int i = this.s1;
        fj2 fj2Var = this.n1;
        if (b == i && !this.o1) {
            if (z) {
                fj2Var.animate().alpha(0.0f).setDuration(180L).start();
                return;
            }
            fj2Var.setVisibility(4);
            fj2Var.setAlpha(0.0f);
            return;
        }
        fj2Var.setVisibility(0);
        if (z) {
            fj2Var.animate().alpha(1.0f).setDuration(180L).start();
        } else {
            fj2Var.setAlpha(1.0f);
        }
    }
}
