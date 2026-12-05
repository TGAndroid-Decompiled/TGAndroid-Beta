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
public final class ok2 extends ly0 {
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
        super(1, (hvb) null, (Context) activity, false);
        int i;
        ArrayList arrayList = new ArrayList();
        this.i1 = arrayList;
        int i2 = 2;
        this.n1 = new int[2];
        this.l1 = true;
        this.u0 = false;
        TLRPC.ChatFull N0 = kh7.s1(this.a).N0(chat.id);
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
        Drawable mutate = activity.getResources().getDrawable(2131232752).mutate();
        this.h1 = mutate;
        int i3 = lvb.h5;
        mutate.setColorFilter(new PorterDuffColorFilter(lvb.v0(i3, this.H0), PorterDuff.Mode.MULTIPLY));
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
        kk2Var.addView(lk2Var, j0f.x(-1, -2, 80));
        this.N = lk2Var;
        nic.h(this.a).e();
        kh7.s1(this.a);
        ?? imageView = new ImageView(activity);
        imageView.setAutoRepeat(false);
        imageView.f(2131624323, 120, 120, null);
        imageView.setPadding(0, pl.M(20.0f), 0, 0);
        imageView.d();
        lk2Var.addView((View) imageView, j0f.t(160, 160, 49, 17, 0, 17, 0));
        TextView textView = new TextView(activity);
        xq8.v(textView, 1, 24.0f);
        xq8.x(textView, lvb.j5, null, null, 2131753854);
        lk2Var.addView(textView, j0f.t(-2, -2, 49, 17, 18, 17, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        jwb.X(textView2, lvb.r5, null);
        textView2.setGravity(1);
        if (ne2.T(chat) && !chat.megagroup) {
            textView2.setText(ag6.M0(2131753856, null));
        } else {
            textView2.setText(ag6.M0(2131753855, null));
        }
        lk2Var.addView(textView2, j0f.t(-2, -2, 49, 30, 22, 30, 20));
        eua euaVar = new eua(activity, null);
        euaVar.setCallback(new mk2(this, kk2Var));
        euaVar.b(i2, null, ag6.M0(2131753834, null), ag6.M0(2131753864, null), ag6.M0(2131753863, null), ag6.M0(2131753865, null));
        lk2Var.addView(euaVar, j0f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(activity);
        qo2 qo2Var = new qo2(new ColorDrawable(lvb.v0(lvb.a7, this.H0)), lvb.W0(activity, 2131231236, lvb.b7));
        qo2Var.x = true;
        frameLayout.setBackgroundDrawable(qo2Var);
        arrayList.add(qo2Var);
        lk2Var.addView(frameLayout, j0f.o(-1, -2));
        tsb tsbVar = new tsb(activity, null);
        tsbVar.setText(ag6.M0(2131753837, null));
        frameLayout.addView(tsbVar);
        nk2 nk2Var = new nk2(activity);
        this.k1 = nk2Var;
        jwb.h(i3, null, nk2Var);
        nk2Var.setText(ag6.M0(2131753830, null));
        nk2Var.a.setOnClickListener(new s91(this, (byte) 15));
        frameLayout.addView(nk2Var);
        z0(false);
    }

    @Override
    public final void l0() {
        ArrayList arrayList = this.i1;
        try {
            super.l0();
            int v0 = lvb.v0(lvb.a7, this.H0);
            int v02 = lvb.v0(lvb.b7, this.H0);
            if (v0 != this.t1 || v02 != this.u1) {
                this.t1 = v0;
                this.u1 = v02;
                for (int i = 0; i < arrayList.size(); i++) {
                    qo2 qo2Var = (qo2) arrayList.get(i);
                    lvb.z1(qo2Var, v0, false);
                    if (qo2Var.b != null) {
                        lvb.z1(qo2Var, v02, true);
                    }
                    qo2Var.invalidateSelf();
                }
            }
            int v03 = lvb.v0(lvb.h5, this.H0);
            Drawable drawable = this.h1;
            if (drawable != null && v03 != this.s1) {
                this.s1 = v03;
                drawable.setColorFilter(new PorterDuffColorFilter(v03, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            ef4.g(e, true);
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
