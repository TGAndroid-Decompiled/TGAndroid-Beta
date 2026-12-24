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
public final class pn2 extends i01 {
    public final Drawable k1;
    public final ArrayList l1;
    public final mn2 m1;
    public final on2 n1;
    public final boolean o1;
    public int p1;
    public final int[] q1;
    public final byte r1;
    public int s1;
    public boolean t1;
    public li1 u1;
    public int v1;
    public int w1;
    public int x1;

    public pn2(Activity activity, TLRPC.Chat chat) {
        super(1, (h8c) null, (Context) activity, false);
        int i;
        ArrayList arrayList = new ArrayList();
        this.l1 = arrayList;
        int i2 = 2;
        this.q1 = new int[2];
        this.o1 = true;
        this.x0 = false;
        TLRPC.ChatFull O0 = pq7.v1(this.a).O0(chat.id);
        if (O0 != null) {
            i = O0.ttl_period;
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
        int i3 = l8c.b5;
        mutate.setColorFilter(new PorterDuffColorFilter(l8c.u0(i3, this.K0), PorterDuff.Mode.MULTIPLY));
        ln2 ln2Var = new ln2(this, activity);
        ln2Var.setFillViewport(true);
        ln2Var.setWillNotDraw(false);
        ln2Var.setClipToPadding(false);
        int i4 = this.v0;
        ln2Var.setPadding(i4, 0, i4, 0);
        this.b = ln2Var;
        mn2 mn2Var = new mn2(this, activity);
        this.m1 = mn2Var;
        mn2Var.setOrientation(1);
        ln2Var.addView(mn2Var, mgf.x(-1, -2, 80));
        this.Q = mn2Var;
        hwc.h(this.a).e();
        pq7.v1(this.a);
        ?? imageView = new ImageView(activity);
        imageView.setAutoRepeat(false);
        imageView.f(2131624338, 120, 120, null);
        imageView.setPadding(0, cn.M(20.0f), 0, 0);
        imageView.d();
        mn2Var.addView((View) imageView, mgf.t(160, 160, 49, 17, 0, 17, 0));
        TextView textView = new TextView(activity);
        j19.w(textView, 1, 24.0f);
        j19.y(textView, l8c.d5, null, null, 2131753823);
        mn2Var.addView(textView, mgf.t(-2, -2, 49, 17, 18, 17, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        n9c.X(textView2, l8c.l5, null);
        textView2.setGravity(1);
        if (hh2.T(chat) && !chat.megagroup) {
            textView2.setText(xo6.M0(2131753825, null));
        } else {
            textView2.setText(xo6.M0(2131753824, null));
        }
        mn2Var.addView(textView2, mgf.t(-2, -2, 49, 30, 22, 30, 20));
        l6b l6bVar = new l6b(activity, null);
        l6bVar.setCallback(new nn2(this, ln2Var));
        l6bVar.b(i2, null, xo6.M0(2131753803, null), xo6.M0(2131753833, null), xo6.M0(2131753832, null), xo6.M0(2131753834, null));
        mn2Var.addView(l6bVar, mgf.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(activity);
        sr2 sr2Var = new sr2(new ColorDrawable(l8c.u0(l8c.U6, this.K0)), l8c.Y0(activity, 2131231239, l8c.V6));
        sr2Var.x = true;
        frameLayout.setBackgroundDrawable(sr2Var);
        arrayList.add(sr2Var);
        mn2Var.addView(frameLayout, mgf.o(-1, -2));
        s5c s5cVar = new s5c(activity, null);
        s5cVar.setText(xo6.M0(2131753806, null));
        frameLayout.addView(s5cVar);
        on2 on2Var = new on2(activity);
        this.n1 = on2Var;
        n9c.h(i3, null, on2Var);
        on2Var.setText(xo6.M0(2131753799, null));
        on2Var.a.setOnClickListener(new z91(this, (byte) 17));
        frameLayout.addView(on2Var);
        A0(false);
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0(boolean z) {
        byte b = this.r1;
        int i = this.s1;
        on2 on2Var = this.n1;
        if (b == i && !this.o1) {
            if (z) {
                on2Var.animate().alpha(0.0f).setDuration(180L).start();
                return;
            }
            on2Var.setVisibility(4);
            on2Var.setAlpha(0.0f);
            return;
        }
        on2Var.setVisibility(0);
        if (z) {
            on2Var.animate().alpha(1.0f).setDuration(180L).start();
        } else {
            on2Var.setAlpha(1.0f);
        }
    }

    @Override
    public final void l0() {
        ArrayList arrayList = this.l1;
        try {
            super.l0();
            int u0 = l8c.u0(l8c.U6, this.K0);
            int u02 = l8c.u0(l8c.V6, this.K0);
            if (u0 != this.w1 || u02 != this.x1) {
                this.w1 = u0;
                this.x1 = u02;
                for (int i = 0; i < arrayList.size(); i++) {
                    sr2 sr2Var = (sr2) arrayList.get(i);
                    l8c.A1(sr2Var, u0, false);
                    if (sr2Var.b != null) {
                        l8c.A1(sr2Var, u02, true);
                    }
                    sr2Var.invalidateSelf();
                }
            }
            int u03 = l8c.u0(l8c.b5, this.K0);
            Drawable drawable = this.k1;
            if (drawable != null && u03 != this.v1) {
                this.v1 = u03;
                drawable.setColorFilter(new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            tk4.g(e, true);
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
