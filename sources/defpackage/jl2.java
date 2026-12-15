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
public final class jl2 extends vy0 {
    public final Drawable h1;
    public final ArrayList i1;
    public final gl2 j1;
    public final il2 k1;
    public final boolean l1;
    public int m1;
    public final int[] n1;
    public final byte o1;
    public int p1;
    public boolean q1;
    public tg1 r1;
    public int s1;
    public int t1;
    public int u1;

    public jl2(Activity activity, TLRPC.Chat chat) {
        super(1, (ayb) null, (Context) activity, false);
        int i;
        ArrayList arrayList = new ArrayList();
        this.i1 = arrayList;
        int i2 = 2;
        this.n1 = new int[2];
        this.l1 = true;
        this.u0 = false;
        TLRPC.ChatFull N0 = mj7.s1(this.a).N0(chat.id);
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
        Drawable mutate = activity.getResources().getDrawable(2131232755).mutate();
        this.h1 = mutate;
        int i3 = eyb.b5;
        mutate.setColorFilter(new PorterDuffColorFilter(eyb.u0(i3, this.H0), PorterDuff.Mode.MULTIPLY));
        fl2 fl2Var = new fl2(this, activity);
        fl2Var.setFillViewport(true);
        fl2Var.setWillNotDraw(false);
        fl2Var.setClipToPadding(false);
        int i4 = this.s0;
        fl2Var.setPadding(i4, 0, i4, 0);
        this.b = fl2Var;
        gl2 gl2Var = new gl2(this, activity);
        this.j1 = gl2Var;
        gl2Var.setOrientation(1);
        fl2Var.addView(gl2Var, j3f.x(-1, -2, 80));
        this.N = gl2Var;
        glc.h(this.a).e();
        mj7.s1(this.a);
        ?? imageView = new ImageView(activity);
        imageView.setAutoRepeat(false);
        imageView.f(2131624324, 120, 120, null);
        imageView.setPadding(0, bm.M(20.0f), 0, 0);
        imageView.d();
        gl2Var.addView((View) imageView, j3f.t(160, 160, 49, 17, 0, 17, 0));
        TextView textView = new TextView(activity);
        dt8.w(textView, 1, 24.0f);
        dt8.y(textView, eyb.d5, null, null, 2131753855);
        gl2Var.addView(textView, j3f.t(-2, -2, 49, 17, 18, 17, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        gzb.X(textView2, eyb.l5, null);
        textView2.setGravity(1);
        if (bf2.T(chat) && !chat.megagroup) {
            textView2.setText(ii6.M0(2131753857, null));
        } else {
            textView2.setText(ii6.M0(2131753856, null));
        }
        gl2Var.addView(textView2, j3f.t(-2, -2, 49, 30, 22, 30, 20));
        qwa qwaVar = new qwa(activity, null);
        qwaVar.setCallback(new hl2(this, fl2Var));
        qwaVar.b(i2, null, ii6.M0(2131753835, null), ii6.M0(2131753865, null), ii6.M0(2131753864, null), ii6.M0(2131753866, null));
        gl2Var.addView(qwaVar, j3f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(activity);
        lp2 lp2Var = new lp2(new ColorDrawable(eyb.u0(eyb.U6, this.H0)), eyb.W0(activity, 2131231236, eyb.V6));
        lp2Var.x = true;
        frameLayout.setBackgroundDrawable(lp2Var);
        arrayList.add(lp2Var);
        gl2Var.addView(frameLayout, j3f.o(-1, -2));
        ovb ovbVar = new ovb(activity, null);
        ovbVar.setText(ii6.M0(2131753838, null));
        frameLayout.addView(ovbVar);
        il2 il2Var = new il2(activity);
        this.k1 = il2Var;
        gzb.h(i3, null, il2Var);
        il2Var.setText(ii6.M0(2131753831, null));
        il2Var.a.setOnClickListener(new x81(this, (byte) 16));
        frameLayout.addView(il2Var);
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
            int u0 = eyb.u0(eyb.U6, this.H0);
            int u02 = eyb.u0(eyb.V6, this.H0);
            if (u0 != this.t1 || u02 != this.u1) {
                this.t1 = u0;
                this.u1 = u02;
                for (int i = 0; i < arrayList.size(); i++) {
                    lp2 lp2Var = (lp2) arrayList.get(i);
                    eyb.z1(lp2Var, u0, false);
                    if (lp2Var.b != null) {
                        eyb.z1(lp2Var, u02, true);
                    }
                    lp2Var.invalidateSelf();
                }
            }
            int u03 = eyb.u0(eyb.b5, this.H0);
            Drawable drawable = this.h1;
            if (drawable != null && u03 != this.s1) {
                this.s1 = u03;
                drawable.setColorFilter(new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            cg4.g(e, true);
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
        int max = Math.max(i - bm.M(f), 0);
        if (this.m1 != max) {
            this.m1 = max;
            this.b.invalidate();
        }
    }

    public final void z0(boolean z) {
        byte b = this.o1;
        int i = this.p1;
        il2 il2Var = this.k1;
        if (b == i && !this.l1) {
            if (z) {
                il2Var.animate().alpha(0.0f).setDuration(180L).start();
                return;
            }
            il2Var.setVisibility(4);
            il2Var.setAlpha(0.0f);
            return;
        }
        il2Var.setVisibility(0);
        if (z) {
            il2Var.animate().alpha(1.0f).setDuration(180L).start();
        } else {
            il2Var.setAlpha(1.0f);
        }
    }
}
