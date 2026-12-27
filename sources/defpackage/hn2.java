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
public final class hn2 extends d01 {
    public final Drawable k1;
    public final ArrayList l1;
    public final en2 m1;
    public final gn2 n1;
    public final boolean o1;
    public int p1;
    public final int[] q1;
    public final byte r1;
    public int s1;
    public boolean t1;
    public fi1 u1;
    public int v1;
    public int w1;
    public int x1;

    public hn2(Activity activity, TLRPC.Chat chat) {
        super(1, (krd) null, (Context) activity, false);
        int i;
        ArrayList arrayList = new ArrayList();
        this.l1 = arrayList;
        int i2 = 2;
        this.q1 = new int[2];
        this.o1 = true;
        this.x0 = false;
        TLRPC.ChatFull P0 = kq7.w1(this.a).P0(chat.id);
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
        int i3 = ord.b5;
        mutate.setColorFilter(new PorterDuffColorFilter(ord.u0(i3, this.K0), PorterDuff.Mode.MULTIPLY));
        dn2 dn2Var = new dn2(this, activity);
        dn2Var.setFillViewport(true);
        dn2Var.setWillNotDraw(false);
        dn2Var.setClipToPadding(false);
        int i4 = this.v0;
        dn2Var.setPadding(i4, 0, i4, 0);
        this.b = dn2Var;
        en2 en2Var = new en2(this, activity);
        this.m1 = en2Var;
        en2Var.setOrientation(1);
        dn2Var.addView(en2Var, tzg.x(-1, -2, 80));
        this.Q = en2Var;
        mfe.h(this.a).e();
        kq7.w1(this.a);
        ?? imageView = new ImageView(activity);
        imageView.setAutoRepeat(false);
        imageView.f(2131624338, 120, 120, null);
        imageView.setPadding(0, an.M(20.0f), 0, 0);
        imageView.d();
        en2Var.addView((View) imageView, tzg.t(160, 160, 49, 17, 0, 17, 0));
        TextView textView = new TextView(activity);
        g19.w(textView, 1, 24.0f);
        g19.y(textView, ord.d5, null, null, 2131753823);
        en2Var.addView(textView, tzg.t(-2, -2, 49, 17, 18, 17, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        qsd.X(textView2, ord.l5, null);
        textView2.setGravity(1);
        if (yg2.T(chat) && !chat.megagroup) {
            textView2.setText(qo6.M0(2131753825, null));
        } else {
            textView2.setText(qo6.M0(2131753824, null));
        }
        en2Var.addView(textView2, tzg.t(-2, -2, 49, 30, 22, 30, 20));
        e6b e6bVar = new e6b(activity, null);
        e6bVar.setCallback(new fn2(this, dn2Var));
        e6bVar.b(i2, null, qo6.M0(2131753803, null), qo6.M0(2131753833, null), qo6.M0(2131753832, null), qo6.M0(2131753834, null));
        en2Var.addView(e6bVar, tzg.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(activity);
        kr2 kr2Var = new kr2(new ColorDrawable(ord.u0(ord.U6, this.K0)), ord.Y0(activity, 2131231239, ord.V6));
        kr2Var.x = true;
        frameLayout.setBackgroundDrawable(kr2Var);
        arrayList.add(kr2Var);
        en2Var.addView(frameLayout, tzg.o(-1, -2));
        xod xodVar = new xod(activity, null);
        xodVar.setText(qo6.M0(2131753806, null));
        frameLayout.addView(xodVar);
        gn2 gn2Var = new gn2(activity);
        this.n1 = gn2Var;
        qsd.h(i3, null, gn2Var);
        gn2Var.setText(qo6.M0(2131753799, null));
        gn2Var.a.setOnClickListener(new t91(this, (byte) 17));
        frameLayout.addView(gn2Var);
        A0(false);
    }

    public final void A0(boolean z) {
        byte b = this.r1;
        int i = this.s1;
        gn2 gn2Var = this.n1;
        if (b == i && !this.o1) {
            if (z) {
                gn2Var.animate().alpha(0.0f).setDuration(180L).start();
                return;
            }
            gn2Var.setVisibility(4);
            gn2Var.setAlpha(0.0f);
            return;
        }
        gn2Var.setVisibility(0);
        if (z) {
            gn2Var.animate().alpha(1.0f).setDuration(180L).start();
        } else {
            gn2Var.setAlpha(1.0f);
        }
    }

    @Override
    public final void m0() {
        ArrayList arrayList = this.l1;
        try {
            super.m0();
            int u0 = ord.u0(ord.U6, this.K0);
            int u02 = ord.u0(ord.V6, this.K0);
            if (u0 != this.w1 || u02 != this.x1) {
                this.w1 = u0;
                this.x1 = u02;
                for (int i = 0; i < arrayList.size(); i++) {
                    kr2 kr2Var = (kr2) arrayList.get(i);
                    ord.A1(kr2Var, u0, false);
                    if (kr2Var.b != null) {
                        ord.A1(kr2Var, u02, true);
                    }
                    kr2Var.invalidateSelf();
                }
            }
            int u03 = ord.u0(ord.b5, this.K0);
            Drawable drawable = this.k1;
            if (drawable != null && u03 != this.v1) {
                this.v1 = u03;
                drawable.setColorFilter(new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            mk4.g(e, true);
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
        int max = Math.max(i - an.M(f), 0);
        if (this.p1 != max) {
            this.p1 = max;
            this.b.invalidate();
        }
    }
}
