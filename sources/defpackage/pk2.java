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
public final class pk2 extends ly0 {
    public final Drawable h1;
    public final ArrayList i1;
    public final mk2 j1;
    public final ok2 k1;
    public final boolean l1;
    public int m1;
    public final int[] n1;
    public final byte o1;
    public int p1;
    public boolean q1;
    public ig1 r1;
    public int s1;
    public int t1;
    public int u1;

    public pk2(Activity activity, TLRPC.Chat chat) {
        super(1, (stb) null, (Context) activity, false);
        int i;
        ArrayList arrayList = new ArrayList();
        this.i1 = arrayList;
        int i2 = 2;
        this.n1 = new int[2];
        this.l1 = true;
        this.u0 = false;
        TLRPC.ChatFull N0 = ah7.s1(this.a).N0(chat.id);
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
        Drawable mutate = activity.getResources().getDrawable(2131232748).mutate();
        this.h1 = mutate;
        int i3 = wtb.h5;
        mutate.setColorFilter(new PorterDuffColorFilter(wtb.v0(i3, this.H0), PorterDuff.Mode.MULTIPLY));
        lk2 lk2Var = new lk2(this, activity);
        lk2Var.setFillViewport(true);
        lk2Var.setWillNotDraw(false);
        lk2Var.setClipToPadding(false);
        int i4 = this.s0;
        lk2Var.setPadding(i4, 0, i4, 0);
        this.b = lk2Var;
        mk2 mk2Var = new mk2(this, activity);
        this.j1 = mk2Var;
        mk2Var.setOrientation(1);
        lk2Var.addView(mk2Var, sye.x(-1, -2, 80));
        this.N = mk2Var;
        ygc.h(this.a).e();
        ah7.s1(this.a);
        ?? imageView = new ImageView(activity);
        imageView.setAutoRepeat(false);
        imageView.f(2131624323, 120, 120, null);
        imageView.setPadding(0, pl.M(20.0f), 0, 0);
        imageView.d();
        mk2Var.addView((View) imageView, sye.t(160, 160, 49, 17, 0, 17, 0));
        TextView textView = new TextView(activity);
        op8.v(textView, 1, 24.0f);
        op8.x(textView, wtb.j5, null, null, 2131753854);
        mk2Var.addView(textView, sye.t(-2, -2, 49, 17, 18, 17, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        uub.X(textView2, wtb.r5, null);
        textView2.setGravity(1);
        if (oe2.T(chat) && !chat.megagroup) {
            textView2.setText(qf6.M0(2131753856, null));
        } else {
            textView2.setText(qf6.M0(2131753855, null));
        }
        mk2Var.addView(textView2, sye.t(-2, -2, 49, 30, 22, 30, 20));
        ssa ssaVar = new ssa(activity, null);
        ssaVar.setCallback(new nk2(this, lk2Var));
        ssaVar.b(i2, null, qf6.M0(2131753834, null), qf6.M0(2131753864, null), qf6.M0(2131753863, null), qf6.M0(2131753865, null));
        mk2Var.addView(ssaVar, sye.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(activity);
        qo2 qo2Var = new qo2(new ColorDrawable(wtb.v0(wtb.a7, this.H0)), wtb.W0(activity, 2131231236, wtb.b7));
        qo2Var.x = true;
        frameLayout.setBackgroundDrawable(qo2Var);
        arrayList.add(qo2Var);
        mk2Var.addView(frameLayout, sye.o(-1, -2));
        grb grbVar = new grb(activity, null);
        grbVar.setText(qf6.M0(2131753837, null));
        frameLayout.addView(grbVar);
        ok2 ok2Var = new ok2(activity);
        this.k1 = ok2Var;
        uub.h(i3, null, ok2Var);
        ok2Var.setText(qf6.M0(2131753830, null));
        ok2Var.a.setOnClickListener(new s91(this, (byte) 15));
        frameLayout.addView(ok2Var);
        z0(false);
    }

    @Override
    public final void l0() {
        ArrayList arrayList = this.i1;
        try {
            super.l0();
            int v0 = wtb.v0(wtb.a7, this.H0);
            int v02 = wtb.v0(wtb.b7, this.H0);
            if (v0 != this.t1 || v02 != this.u1) {
                this.t1 = v0;
                this.u1 = v02;
                for (int i = 0; i < arrayList.size(); i++) {
                    qo2 qo2Var = (qo2) arrayList.get(i);
                    wtb.z1(qo2Var, v0, false);
                    if (qo2Var.b != null) {
                        wtb.z1(qo2Var, v02, true);
                    }
                    qo2Var.invalidateSelf();
                }
            }
            int v03 = wtb.v0(wtb.h5, this.H0);
            Drawable drawable = this.h1;
            if (drawable != null && v03 != this.s1) {
                this.s1 = v03;
                drawable.setColorFilter(new PorterDuffColorFilter(v03, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            ve4.g(e, true);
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
        int max = Math.max(i - pl.M(f), 0);
        if (this.m1 != max) {
            this.m1 = max;
            this.b.invalidate();
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0(boolean z) {
        byte b = this.o1;
        int i = this.p1;
        ok2 ok2Var = this.k1;
        if (b == i && !this.l1) {
            if (z) {
                ok2Var.animate().alpha(0.0f).setDuration(180L).start();
                return;
            }
            ok2Var.setVisibility(4);
            ok2Var.setAlpha(0.0f);
            return;
        }
        ok2Var.setVisibility(0);
        if (z) {
            ok2Var.animate().alpha(1.0f).setDuration(180L).start();
        } else {
            ok2Var.setAlpha(1.0f);
        }
    }
}
