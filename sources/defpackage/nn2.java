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
public final class nn2 extends h01 {
    public final Drawable k1;
    public final ArrayList l1;
    public final kn2 m1;
    public final mn2 n1;
    public final boolean o1;
    public int p1;
    public final int[] q1;
    public final byte r1;
    public int s1;
    public boolean t1;
    public ji1 u1;
    public int v1;
    public int w1;
    public int x1;

    public nn2(Activity activity, TLRPC.Chat chat) {
        super(1, (z6c) null, (Context) activity, false);
        int i;
        ArrayList arrayList = new ArrayList();
        this.l1 = arrayList;
        int i2 = 2;
        this.q1 = new int[2];
        this.o1 = true;
        this.x0 = false;
        TLRPC.ChatFull P0 = cq7.w1(this.a).P0(chat.id);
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
        int i3 = d7c.b5;
        mutate.setColorFilter(new PorterDuffColorFilter(d7c.u0(i3, this.K0), PorterDuff.Mode.MULTIPLY));
        jn2 jn2Var = new jn2(this, activity);
        jn2Var.setFillViewport(true);
        jn2Var.setWillNotDraw(false);
        jn2Var.setClipToPadding(false);
        int i4 = this.v0;
        jn2Var.setPadding(i4, 0, i4, 0);
        this.b = jn2Var;
        kn2 kn2Var = new kn2(this, activity);
        this.m1 = kn2Var;
        kn2Var.setOrientation(1);
        jn2Var.addView(kn2Var, eff.x(-1, -2, 80));
        this.Q = kn2Var;
        yuc.h(this.a).e();
        cq7.w1(this.a);
        ?? imageView = new ImageView(activity);
        imageView.setAutoRepeat(false);
        imageView.f(2131624338, 120, 120, null);
        imageView.setPadding(0, cn.M(20.0f), 0, 0);
        imageView.d();
        kn2Var.addView((View) imageView, eff.t(160, 160, 49, 17, 0, 17, 0));
        TextView textView = new TextView(activity);
        k09.w(textView, 1, 24.0f);
        k09.y(textView, d7c.d5, null, null, 2131753823);
        kn2Var.addView(textView, eff.t(-2, -2, 49, 17, 18, 17, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        f8c.X(textView2, d7c.l5, null);
        textView2.setGravity(1);
        if (fh2.T(chat) && !chat.megagroup) {
            textView2.setText(uo6.M0(2131753825, null));
        } else {
            textView2.setText(uo6.M0(2131753824, null));
        }
        kn2Var.addView(textView2, eff.t(-2, -2, 49, 30, 22, 30, 20));
        m5b m5bVar = new m5b(activity, null);
        m5bVar.setCallback(new ln2(this, jn2Var));
        m5bVar.b(i2, null, uo6.M0(2131753803, null), uo6.M0(2131753833, null), uo6.M0(2131753832, null), uo6.M0(2131753834, null));
        kn2Var.addView(m5bVar, eff.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(activity);
        qr2 qr2Var = new qr2(new ColorDrawable(d7c.u0(d7c.U6, this.K0)), d7c.Y0(activity, 2131231239, d7c.V6));
        qr2Var.x = true;
        frameLayout.setBackgroundDrawable(qr2Var);
        arrayList.add(qr2Var);
        kn2Var.addView(frameLayout, eff.o(-1, -2));
        m4c m4cVar = new m4c(activity, null);
        m4cVar.setText(uo6.M0(2131753806, null));
        frameLayout.addView(m4cVar);
        mn2 mn2Var = new mn2(activity);
        this.n1 = mn2Var;
        f8c.h(i3, null, mn2Var);
        mn2Var.setText(uo6.M0(2131753799, null));
        mn2Var.a.setOnClickListener(new x91(this, (byte) 17));
        frameLayout.addView(mn2Var);
        A0(false);
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0(boolean z) {
        byte b = this.r1;
        int i = this.s1;
        mn2 mn2Var = this.n1;
        if (b == i && !this.o1) {
            if (z) {
                mn2Var.animate().alpha(0.0f).setDuration(180L).start();
                return;
            }
            mn2Var.setVisibility(4);
            mn2Var.setAlpha(0.0f);
            return;
        }
        mn2Var.setVisibility(0);
        if (z) {
            mn2Var.animate().alpha(1.0f).setDuration(180L).start();
        } else {
            mn2Var.setAlpha(1.0f);
        }
    }

    @Override
    public final void l0() {
        ArrayList arrayList = this.l1;
        try {
            super.l0();
            int u0 = d7c.u0(d7c.U6, this.K0);
            int u02 = d7c.u0(d7c.V6, this.K0);
            if (u0 != this.w1 || u02 != this.x1) {
                this.w1 = u0;
                this.x1 = u02;
                for (int i = 0; i < arrayList.size(); i++) {
                    qr2 qr2Var = (qr2) arrayList.get(i);
                    d7c.A1(qr2Var, u0, false);
                    if (qr2Var.b != null) {
                        d7c.A1(qr2Var, u02, true);
                    }
                    qr2Var.invalidateSelf();
                }
            }
            int u03 = d7c.u0(d7c.b5, this.K0);
            Drawable drawable = this.k1;
            if (drawable != null && u03 != this.v1) {
                this.v1 = u03;
                drawable.setColorFilter(new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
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
        int max = Math.max(i - cn.M(f), 0);
        if (this.p1 != max) {
            this.p1 = max;
            this.b.invalidate();
        }
    }
}
