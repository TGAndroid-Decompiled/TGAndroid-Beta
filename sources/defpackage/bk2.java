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
import org.telegram.tgnet.TLRPC;
public final class bk2 extends yx0 {
    public final Drawable h1;
    public final ArrayList i1;
    public final yj2 j1;
    public final ak2 k1;
    public final boolean l1;
    public int m1;
    public final int[] n1;
    public final byte o1;
    public int p1;
    public boolean q1;
    public uf1 r1;
    public int s1;
    public int t1;
    public int u1;

    public bk2(Activity activity, TLRPC.Chat chat) {
        super(1, (vsb) null, (Context) activity, false);
        int i;
        ArrayList arrayList = new ArrayList();
        this.i1 = arrayList;
        int i2 = 2;
        this.n1 = new int[2];
        this.l1 = true;
        this.u0 = false;
        TLRPC.ChatFull N0 = fg7.s1(this.a).N0(chat.id);
        if (N0 != null) {
            i = N0.ttl_period;
        } else {
            i = 0;
        }
        if (i == 0) {
            this.o1 = (byte) 0;
            this.p1 = 0;
            i2 = 0;
        } else if (i == 86400) {
            this.o1 = (byte) 1;
            this.p1 = 1;
            i2 = 1;
        } else if (i == 604800) {
            this.o1 = (byte) 2;
            this.p1 = 2;
        } else {
            i2 = 3;
            this.o1 = (byte) 3;
            this.p1 = 3;
        }
        Drawable mutate = activity.getResources().getDrawable(2131232747).mutate();
        this.h1 = mutate;
        int i3 = zsb.h5;
        mutate.setColorFilter(new PorterDuffColorFilter(zsb.v0(i3, this.H0), PorterDuff.Mode.MULTIPLY));
        xj2 xj2Var = new xj2(this, activity);
        xj2Var.setFillViewport(true);
        xj2Var.setWillNotDraw(false);
        xj2Var.setClipToPadding(false);
        int i4 = this.s0;
        xj2Var.setPadding(i4, 0, i4, 0);
        this.b = xj2Var;
        yj2 yj2Var = new yj2(this, activity);
        this.j1 = yj2Var;
        yj2Var.setOrientation(1);
        xj2Var.addView(yj2Var, rxe.x(-1, -2, 80));
        this.N = yj2Var;
        yfc.h(this.a).e();
        fg7.s1(this.a);
        ?? imageView = new ImageView(activity);
        imageView.setAutoRepeat(false);
        imageView.f(2131624323, 120, 120, null);
        imageView.setPadding(0, gl.M(20.0f), 0, 0);
        imageView.d();
        yj2Var.addView((View) imageView, rxe.t(160, 160, 49, 17, 0, 17, 0));
        TextView textView = new TextView(activity);
        vo8.v(textView, 1, 24.0f);
        vo8.x(textView, zsb.j5, null, null, 2131753854);
        yj2Var.addView(textView, rxe.t(-2, -2, 49, 17, 18, 17, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        xtb.X(textView2, zsb.r5, null);
        textView2.setGravity(1);
        if (ae2.T(chat) && !chat.megagroup) {
            textView2.setText(ue6.M0(2131753856, null));
        } else {
            textView2.setText(ue6.M0(2131753855, null));
        }
        yj2Var.addView(textView2, rxe.t(-2, -2, 49, 30, 22, 30, 20));
        vra vraVar = new vra(activity, null);
        vraVar.setCallback(new zj2(this, xj2Var));
        vraVar.b(i2, null, ue6.M0(2131753834, null), ue6.M0(2131753864, null), ue6.M0(2131753863, null), ue6.M0(2131753865, null));
        yj2Var.addView(vraVar, rxe.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(activity);
        co2 co2Var = new co2(new ColorDrawable(zsb.v0(zsb.a7, this.H0)), zsb.W0(activity, 2131231236, zsb.b7));
        co2Var.x = true;
        frameLayout.setBackgroundDrawable(co2Var);
        arrayList.add(co2Var);
        yj2Var.addView(frameLayout, rxe.o(-1, -2));
        iqb iqbVar = new iqb(activity, null);
        iqbVar.setText(ue6.M0(2131753837, null));
        frameLayout.addView(iqbVar);
        ak2 ak2Var = new ak2(activity);
        this.k1 = ak2Var;
        xtb.h(i3, null, ak2Var);
        ak2Var.setText(ue6.M0(2131753830, null));
        ak2Var.a.setOnClickListener(new f91(this, (byte) 15));
        frameLayout.addView(ak2Var);
        z0(false);
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void l0() {
        ArrayList arrayList = this.i1;
        try {
            super.l0();
            int v0 = zsb.v0(zsb.a7, this.H0);
            int v02 = zsb.v0(zsb.b7, this.H0);
            if (v0 != this.t1 || v02 != this.u1) {
                this.t1 = v0;
                this.u1 = v02;
                for (int i = 0; i < arrayList.size(); i++) {
                    co2 co2Var = (co2) arrayList.get(i);
                    zsb.z1(co2Var, v0, false);
                    if (co2Var.b != null) {
                        zsb.z1(co2Var, v02, true);
                    }
                    co2Var.invalidateSelf();
                }
            }
            int v03 = zsb.v0(zsb.h5, this.H0);
            Drawable drawable = this.h1;
            if (drawable != null && v03 != this.s1) {
                this.s1 = v03;
                drawable.setColorFilter(new PorterDuffColorFilter(v03, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void y0() {
        float f;
        View childAt = this.j1.getChildAt(0);
        int[] iArr = this.n1;
        childAt.getLocationInWindow(iArr);
        int i = iArr[1];
        if (this.l1) {
            f = 6.0f;
        } else {
            f = 19.0f;
        }
        int max = Math.max(i - gl.M(f), 0);
        if (this.m1 != max) {
            this.m1 = max;
            this.b.invalidate();
        }
    }

    public final void z0(boolean z) {
        byte b = this.o1;
        int i = this.p1;
        ak2 ak2Var = this.k1;
        if (b == i && !this.l1) {
            if (z) {
                ak2Var.animate().alpha(0.0f).setDuration(180L).start();
                return;
            }
            ak2Var.setVisibility(4);
            ak2Var.setAlpha(0.0f);
            return;
        }
        ak2Var.setVisibility(0);
        if (z) {
            ak2Var.animate().alpha(1.0f).setDuration(180L).start();
        } else {
            ak2Var.setAlpha(1.0f);
        }
    }
}
