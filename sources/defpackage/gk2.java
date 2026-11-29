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
public final class gk2 extends my0 {
    public final Drawable l1;
    public final ArrayList m1;
    public final dk2 n1;
    public final fk2 o1;
    public final boolean p1;
    public int q1;
    public final int[] r1;
    public final byte s1;
    public int t1;
    public boolean u1;
    public gg1 v1;
    public int w1;
    public int x1;
    public int y1;

    public gk2(Activity activity, TLRPC.Chat chat) {
        super(1, (wqb) null, (Context) activity, false);
        int i;
        ArrayList arrayList = new ArrayList();
        this.m1 = arrayList;
        int i2 = 2;
        this.r1 = new int[2];
        this.p1 = true;
        this.w0 = false;
        TLRPC.ChatFull O0 = ye7.t1(this.a).O0(chat.id);
        if (O0 != null) {
            i = O0.ttl_period;
        } else {
            i = 0;
        }
        if (i == 0) {
            this.s1 = (byte) 0;
            this.t1 = 0;
            i2 = 0;
        } else if (i == 86400) {
            this.s1 = (byte) 1;
            this.t1 = 1;
            i2 = 1;
        } else if (i == 604800) {
            this.s1 = (byte) 2;
            this.t1 = 2;
        } else {
            i2 = 3;
            this.s1 = (byte) 3;
            this.t1 = 3;
        }
        Drawable mutate = activity.getResources().getDrawable(2131232745).mutate();
        this.l1 = mutate;
        int i3 = brb.h5;
        mutate.setColorFilter(new PorterDuffColorFilter(brb.v0(i3, this.J0), PorterDuff.Mode.MULTIPLY));
        ck2 ck2Var = new ck2(this, activity);
        ck2Var.setFillViewport(true);
        ck2Var.setWillNotDraw(false);
        ck2Var.setClipToPadding(false);
        int i4 = this.u0;
        ck2Var.setPadding(i4, 0, i4, 0);
        this.b = ck2Var;
        dk2 dk2Var = new dk2(this, activity);
        this.n1 = dk2Var;
        dk2Var.setOrientation(1);
        ck2Var.addView(dk2Var, dve.x(-1, -2, 80));
        this.O = dk2Var;
        aec.h(this.a).e();
        ye7.t1(this.a);
        ?? imageView = new ImageView(activity);
        imageView.setAutoRepeat(false);
        imageView.f(2131624321, 120, 120, null);
        imageView.setPadding(0, hm.L(20.0f), 0, 0);
        imageView.d();
        dk2Var.addView((View) imageView, dve.t(160, 160, 49, 17, 0, 17, 0));
        TextView textView = new TextView(activity);
        um8.v(textView, 1, 24.0f);
        um8.x(textView, brb.j5, null, null, 2131753830);
        dk2Var.addView(textView, dve.t(-2, -2, 49, 17, 18, 17, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        asb.X(textView2, brb.r5, null);
        textView2.setGravity(1);
        if (de2.T(chat) && !chat.megagroup) {
            textView2.setText(nd6.M0(2131753832, null));
        } else {
            textView2.setText(nd6.M0(2131753831, null));
        }
        dk2Var.addView(textView2, dve.t(-2, -2, 49, 30, 22, 30, 20));
        upa upaVar = new upa(activity, null);
        upaVar.setCallback(new ek2(this, ck2Var));
        upaVar.b(i2, null, nd6.M0(2131753810, null), nd6.M0(2131753840, null), nd6.M0(2131753839, null), nd6.M0(2131753841, null));
        dk2Var.addView(upaVar, dve.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(activity);
        go2 go2Var = new go2(new ColorDrawable(brb.v0(brb.a7, this.J0)), brb.W0(activity, 2131231234, brb.b7));
        go2Var.x = true;
        frameLayout.setBackgroundDrawable(go2Var);
        arrayList.add(go2Var);
        dk2Var.addView(frameLayout, dve.o(-1, -2));
        job jobVar = new job(activity, null);
        jobVar.setText(nd6.M0(2131753813, null));
        frameLayout.addView(jobVar);
        fk2 fk2Var = new fk2(activity);
        this.o1 = fk2Var;
        asb.h(i3, null, fk2Var);
        fk2Var.setText(nd6.M0(2131753806, null));
        fk2Var.a.setOnClickListener(new l81(this, (byte) 16));
        frameLayout.addView(fk2Var);
        F0(false);
    }

    @Override
    public final boolean D() {
        return false;
    }

    public final void E0() {
        float f;
        View childAt = this.n1.getChildAt(0);
        int[] iArr = this.r1;
        childAt.getLocationInWindow(iArr);
        int i = iArr[1];
        if (this.p1) {
            f = 6.0f;
        } else {
            f = 19.0f;
        }
        int max = Math.max(i - hm.L(f), 0);
        if (this.q1 != max) {
            this.q1 = max;
            this.b.invalidate();
        }
    }

    public final void F0(boolean z) {
        byte b = this.s1;
        int i = this.t1;
        fk2 fk2Var = this.o1;
        if (b == i && !this.p1) {
            if (z) {
                fk2Var.animate().alpha(0.0f).setDuration(180L).start();
                return;
            }
            fk2Var.setVisibility(4);
            fk2Var.setAlpha(0.0f);
            return;
        }
        fk2Var.setVisibility(0);
        if (z) {
            fk2Var.animate().alpha(1.0f).setDuration(180L).start();
        } else {
            fk2Var.setAlpha(1.0f);
        }
    }

    @Override
    public final void q0() {
        ArrayList arrayList = this.m1;
        try {
            super.q0();
            int v0 = brb.v0(brb.a7, this.J0);
            int v02 = brb.v0(brb.b7, this.J0);
            if (v0 != this.x1 || v02 != this.y1) {
                this.x1 = v0;
                this.y1 = v02;
                for (int i = 0; i < arrayList.size(); i++) {
                    go2 go2Var = (go2) arrayList.get(i);
                    brb.z1(go2Var, v0, false);
                    if (go2Var.b != null) {
                        brb.z1(go2Var, v02, true);
                    }
                    go2Var.invalidateSelf();
                }
            }
            int v03 = brb.v0(brb.h5, this.J0);
            Drawable drawable = this.l1;
            if (drawable != null && v03 != this.w1) {
                this.w1 = v03;
                drawable.setColorFilter(new PorterDuffColorFilter(v03, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
