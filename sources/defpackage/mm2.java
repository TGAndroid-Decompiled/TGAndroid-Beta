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
public final class mm2 extends jz0 {
    public final Drawable k1;
    public final ArrayList l1;
    public final jm2 m1;
    public final lm2 n1;
    public final boolean o1;
    public int p1;
    public final int[] q1;
    public final byte r1;
    public int s1;
    public boolean t1;
    public nh1 u1;
    public int v1;
    public int w1;
    public int x1;

    public mm2(Activity activity, TLRPC.Chat chat) {
        super(1, (f6c) null, (Context) activity, false);
        int i;
        ArrayList arrayList = new ArrayList();
        this.l1 = arrayList;
        int i2 = 2;
        this.q1 = new int[2];
        this.o1 = true;
        this.x0 = false;
        TLRPC.ChatFull N0 = ep7.s1(this.a).N0(chat.id);
        if (N0 != null) {
            i = N0.ttl_period;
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
        Drawable mutate = activity.getResources().getDrawable(2131232759).mutate();
        this.k1 = mutate;
        int i3 = j6c.b5;
        mutate.setColorFilter(new PorterDuffColorFilter(j6c.u0(i3, this.K0), PorterDuff.Mode.MULTIPLY));
        im2 im2Var = new im2(this, activity);
        im2Var.setFillViewport(true);
        im2Var.setWillNotDraw(false);
        im2Var.setClipToPadding(false);
        int i4 = this.v0;
        im2Var.setPadding(i4, 0, i4, 0);
        this.b = im2Var;
        jm2 jm2Var = new jm2(this, activity);
        this.m1 = jm2Var;
        jm2Var.setOrientation(1);
        im2Var.addView(jm2Var, zdf.x(-1, -2, 80));
        this.Q = jm2Var;
        ztc.h(this.a).e();
        ep7.s1(this.a);
        ?? imageView = new ImageView(activity);
        imageView.setAutoRepeat(false);
        imageView.f(2131624337, 120, 120, null);
        imageView.setPadding(0, cm.M(20.0f), 0, 0);
        imageView.d();
        jm2Var.addView((View) imageView, zdf.t(160, 160, 49, 17, 0, 17, 0));
        TextView textView = new TextView(activity);
        wz8.w(textView, 1, 24.0f);
        wz8.y(textView, j6c.d5, null, null, 2131753855);
        jm2Var.addView(textView, zdf.t(-2, -2, 49, 17, 18, 17, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        m7c.X(textView2, j6c.l5, null);
        textView2.setGravity(1);
        if (dg2.T(chat) && !chat.megagroup) {
            textView2.setText(on6.M0(2131753857, null));
        } else {
            textView2.setText(on6.M0(2131753856, null));
        }
        jm2Var.addView(textView2, zdf.t(-2, -2, 49, 30, 22, 30, 20));
        o4b o4bVar = new o4b(activity, null);
        o4bVar.setCallback(new km2(this, im2Var));
        o4bVar.b(i2, null, on6.M0(2131753835, null), on6.M0(2131753865, null), on6.M0(2131753864, null), on6.M0(2131753866, null));
        jm2Var.addView(o4bVar, zdf.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(activity);
        pq2 pq2Var = new pq2(new ColorDrawable(j6c.u0(j6c.U6, this.K0)), j6c.W0(activity, 2131231238, j6c.V6));
        pq2Var.x = true;
        frameLayout.setBackgroundDrawable(pq2Var);
        arrayList.add(pq2Var);
        jm2Var.addView(frameLayout, zdf.o(-1, -2));
        r3c r3cVar = new r3c(activity, null);
        r3cVar.setText(on6.M0(2131753838, null));
        frameLayout.addView(r3cVar);
        lm2 lm2Var = new lm2(activity);
        this.n1 = lm2Var;
        m7c.h(i3, null, lm2Var);
        lm2Var.setText(on6.M0(2131753831, null));
        lm2Var.a.setOnClickListener(new o91(this, (byte) 16));
        frameLayout.addView(lm2Var);
        y0(false);
    }

    @Override
    public final void k0() {
        ArrayList arrayList = this.l1;
        try {
            super.k0();
            int u0 = j6c.u0(j6c.U6, this.K0);
            int u02 = j6c.u0(j6c.V6, this.K0);
            if (u0 != this.w1 || u02 != this.x1) {
                this.w1 = u0;
                this.x1 = u02;
                for (int i = 0; i < arrayList.size(); i++) {
                    pq2 pq2Var = (pq2) arrayList.get(i);
                    j6c.z1(pq2Var, u0, false);
                    if (pq2Var.b != null) {
                        j6c.z1(pq2Var, u02, true);
                    }
                    pq2Var.invalidateSelf();
                }
            }
            int u03 = j6c.u0(j6c.b5, this.K0);
            Drawable drawable = this.k1;
            if (drawable != null && u03 != this.v1) {
                this.v1 = u03;
                drawable.setColorFilter(new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void x0() {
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
        int max = Math.max(i - cm.M(f), 0);
        if (this.p1 != max) {
            this.p1 = max;
            this.b.invalidate();
        }
    }

    public final void y0(boolean z) {
        byte b = this.r1;
        int i = this.s1;
        lm2 lm2Var = this.n1;
        if (b == i && !this.o1) {
            if (z) {
                lm2Var.animate().alpha(0.0f).setDuration(180L).start();
                return;
            }
            lm2Var.setVisibility(4);
            lm2Var.setAlpha(0.0f);
            return;
        }
        lm2Var.setVisibility(0);
        if (z) {
            lm2Var.animate().alpha(1.0f).setDuration(180L).start();
        } else {
            lm2Var.setAlpha(1.0f);
        }
    }

    @Override
    public final boolean z() {
        return false;
    }
}
