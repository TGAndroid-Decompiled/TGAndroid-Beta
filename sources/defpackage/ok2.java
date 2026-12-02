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
public final class ok2 extends ky0 {
    public final Drawable h1;
    public final ArrayList i1;
    public final lk2 j1;
    public final nk2 k1;
    public final boolean l1;
    public int m1;
    public final int[] n1;
    public final byte o1;
    public int p1;
    public boolean q1;
    public hg1 r1;
    public int s1;
    public int t1;
    public int u1;

    public ok2(Activity activity, TLRPC.Chat chat) {
        super(1, (stb) null, (Context) activity, false);
        int i;
        ArrayList arrayList = new ArrayList();
        this.i1 = arrayList;
        int i2 = 2;
        this.n1 = new int[2];
        this.l1 = true;
        this.u0 = false;
        TLRPC.ChatFull N0 = zg7.s1(this.a).N0(chat.id);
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
        int i3 = xtb.h5;
        mutate.setColorFilter(new PorterDuffColorFilter(xtb.v0(i3, this.H0), PorterDuff.Mode.MULTIPLY));
        kk2 kk2Var = new kk2(this, activity);
        kk2Var.setFillViewport(true);
        kk2Var.setWillNotDraw(false);
        kk2Var.setClipToPadding(false);
        int i4 = this.s0;
        kk2Var.setPadding(i4, 0, i4, 0);
        this.b = kk2Var;
        lk2 lk2Var = new lk2(this, activity);
        this.j1 = lk2Var;
        lk2Var.setOrientation(1);
        kk2Var.addView(lk2Var, tye.x(-1, -2, 80));
        this.N = lk2Var;
        ygc.h(this.a).e();
        zg7.s1(this.a);
        ?? imageView = new ImageView(activity);
        imageView.setAutoRepeat(false);
        imageView.f(2131624323, 120, 120, null);
        imageView.setPadding(0, ol.M(20.0f), 0, 0);
        imageView.d();
        lk2Var.addView((View) imageView, tye.t(160, 160, 49, 17, 0, 17, 0));
        TextView textView = new TextView(activity);
        op8.v(textView, 1, 24.0f);
        op8.x(textView, xtb.j5, null, null, 2131753854);
        lk2Var.addView(textView, tye.t(-2, -2, 49, 17, 18, 17, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        vub.X(textView2, xtb.r5, null);
        textView2.setGravity(1);
        if (ne2.T(chat) && !chat.megagroup) {
            textView2.setText(pf6.M0(2131753856, null));
        } else {
            textView2.setText(pf6.M0(2131753855, null));
        }
        lk2Var.addView(textView2, tye.t(-2, -2, 49, 30, 22, 30, 20));
        ssa ssaVar = new ssa(activity, null);
        ssaVar.setCallback(new mk2(this, kk2Var));
        ssaVar.b(i2, null, pf6.M0(2131753834, null), pf6.M0(2131753864, null), pf6.M0(2131753863, null), pf6.M0(2131753865, null));
        lk2Var.addView(ssaVar, tye.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(activity);
        po2 po2Var = new po2(new ColorDrawable(xtb.v0(xtb.a7, this.H0)), xtb.W0(activity, 2131231236, xtb.b7));
        po2Var.x = true;
        frameLayout.setBackgroundDrawable(po2Var);
        arrayList.add(po2Var);
        lk2Var.addView(frameLayout, tye.o(-1, -2));
        grb grbVar = new grb(activity, null);
        grbVar.setText(pf6.M0(2131753837, null));
        frameLayout.addView(grbVar);
        nk2 nk2Var = new nk2(activity);
        this.k1 = nk2Var;
        vub.h(i3, null, nk2Var);
        nk2Var.setText(pf6.M0(2131753830, null));
        nk2Var.a.setOnClickListener(new r91(this, (byte) 15));
        frameLayout.addView(nk2Var);
        z0(false);
    }

    @Override
    public final void l0() {
        ArrayList arrayList = this.i1;
        try {
            super.l0();
            int v0 = xtb.v0(xtb.a7, this.H0);
            int v02 = xtb.v0(xtb.b7, this.H0);
            if (v0 != this.t1 || v02 != this.u1) {
                this.t1 = v0;
                this.u1 = v02;
                for (int i = 0; i < arrayList.size(); i++) {
                    po2 po2Var = (po2) arrayList.get(i);
                    xtb.z1(po2Var, v0, false);
                    if (po2Var.b != null) {
                        xtb.z1(po2Var, v02, true);
                    }
                    po2Var.invalidateSelf();
                }
            }
            int v03 = xtb.v0(xtb.h5, this.H0);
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
        int max = Math.max(i - ol.M(f), 0);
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
        nk2 nk2Var = this.k1;
        if (b == i && !this.l1) {
            if (z) {
                nk2Var.animate().alpha(0.0f).setDuration(180L).start();
                return;
            }
            nk2Var.setVisibility(4);
            nk2Var.setAlpha(0.0f);
            return;
        }
        nk2Var.setVisibility(0);
        if (z) {
            nk2Var.animate().alpha(1.0f).setDuration(180L).start();
        } else {
            nk2Var.setAlpha(1.0f);
        }
    }
}
