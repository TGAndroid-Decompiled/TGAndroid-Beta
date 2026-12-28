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
public final class rk2 extends dz0 {
    public final Drawable k1;
    public final ArrayList l1;
    public final oje m1;
    public final qk2 n1;
    public final boolean o1;
    public int p1;
    public final int[] q1;
    public final byte r1;
    public int s1;
    public boolean t1;
    public yu9 u1;
    public int v1;
    public int w1;
    public int x1;

    public rk2(Activity activity, tub tubVar) {
        super(1, (wie) null, (Context) activity, false);
        int i;
        ArrayList arrayList = new ArrayList();
        this.l1 = arrayList;
        int i2 = 2;
        this.q1 = new int[2];
        this.o1 = true;
        this.x0 = false;
        vub P0 = gj7.w1(this.a).P0(tubVar.id);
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
        int i3 = aje.b5;
        mutate.setColorFilter(new PorterDuffColorFilter(aje.u0(i3, this.K0), PorterDuff.Mode.MULTIPLY));
        pk2 pk2Var = new pk2(this, activity, (byte) 0);
        pk2Var.setFillViewport(true);
        pk2Var.setWillNotDraw(false);
        pk2Var.setClipToPadding(false);
        int i4 = this.v0;
        pk2Var.setPadding(i4, 0, i4, 0);
        this.b = pk2Var;
        oje ojeVar = new oje((byte) 4, activity, this);
        this.m1 = ojeVar;
        ojeVar.setOrientation(1);
        pk2Var.addView(ojeVar, nqh.x(-1, -2, 80));
        this.Q = ojeVar;
        b6f.h(this.a).e();
        gj7.w1(this.a);
        ?? imageView = new ImageView(activity);
        imageView.setAutoRepeat(false);
        imageView.f(2131624338, 120, 120, null);
        imageView.setPadding(0, nm.M(20.0f), 0, 0);
        imageView.d();
        ojeVar.addView((View) imageView, nqh.t(160, 160, 49, 17, 0, 17, 0));
        TextView textView = new TextView(activity);
        vs8.w(textView, 1, 24.0f);
        vs8.y(textView, aje.d5, null, null, 2131753823);
        ojeVar.addView(textView, nqh.t(-2, -2, 49, 17, 18, 17, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        cke.X(textView2, aje.l5, null);
        textView2.setGravity(1);
        if (pe2.T(tubVar) && !tubVar.megagroup) {
            textView2.setText(ki6.M0(2131753825, null));
        } else {
            textView2.setText(ki6.M0(2131753824, null));
        }
        ojeVar.addView(textView2, nqh.t(-2, -2, 49, 30, 22, 30, 20));
        cva cvaVar = new cva(activity, null);
        cvaVar.setCallback(new fj2(this, pk2Var, false, (byte) 18));
        cvaVar.b(i2, null, ki6.M0(2131753803, null), ki6.M0(2131753833, null), ki6.M0(2131753832, null), ki6.M0(2131753834, null));
        ojeVar.addView(cvaVar, nqh.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(activity);
        vo2 vo2Var = new vo2(new ColorDrawable(aje.u0(aje.U6, this.K0)), aje.Y0(activity, 2131231239, aje.V6));
        vo2Var.x = true;
        frameLayout.setBackgroundDrawable(vo2Var);
        arrayList.add(vo2Var);
        ojeVar.addView(frameLayout, nqh.o(-1, -2));
        jge jgeVar = new jge(activity, null);
        jgeVar.setText(ki6.M0(2131753806, null));
        frameLayout.addView(jgeVar);
        qk2 qk2Var = new qk2(activity);
        this.n1 = qk2Var;
        cke.h(i3, null, qk2Var);
        qk2Var.setText(ki6.M0(2131753799, null));
        qk2Var.a.setOnClickListener(new o81(this, (byte) 17));
        frameLayout.addView(qk2Var);
        A0(false);
    }

    public final void A0(boolean z) {
        byte b = this.r1;
        int i = this.s1;
        qk2 qk2Var = this.n1;
        if (b == i && !this.o1) {
            if (z) {
                qk2Var.animate().alpha(0.0f).setDuration(180L).start();
                return;
            }
            qk2Var.setVisibility(4);
            qk2Var.setAlpha(0.0f);
            return;
        }
        qk2Var.setVisibility(0);
        if (z) {
            qk2Var.animate().alpha(1.0f).setDuration(180L).start();
        } else {
            qk2Var.setAlpha(1.0f);
        }
    }

    @Override
    public final void m0() {
        ArrayList arrayList = this.l1;
        try {
            super.m0();
            int u0 = aje.u0(aje.U6, this.K0);
            int u02 = aje.u0(aje.V6, this.K0);
            if (u0 != this.w1 || u02 != this.x1) {
                this.w1 = u0;
                this.x1 = u02;
                for (int i = 0; i < arrayList.size(); i++) {
                    vo2 vo2Var = (vo2) arrayList.get(i);
                    aje.A1(vo2Var, u0, false);
                    if (vo2Var.b != null) {
                        aje.A1(vo2Var, u02, true);
                    }
                    vo2Var.invalidateSelf();
                }
            }
            int u03 = aje.u0(aje.b5, this.K0);
            Drawable drawable = this.k1;
            if (drawable != null && u03 != this.v1) {
                this.v1 = u03;
                drawable.setColorFilter(new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            tg4.g(e, true);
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
