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
public final class hj2 extends nx0 {
    public final Drawable l1;
    public final ArrayList m1;
    public final ej2 n1;
    public final gj2 o1;
    public final boolean p1;
    public int q1;
    public final int[] r1;
    public final byte s1;
    public int t1;
    public boolean u1;
    public if1 v1;
    public int w1;
    public int x1;
    public int y1;

    public hj2(Activity activity, TLRPC.Chat chat) {
        super(1, (kqb) null, (Context) activity, false);
        int i;
        ArrayList arrayList = new ArrayList();
        this.m1 = arrayList;
        int i2 = 2;
        this.r1 = new int[2];
        this.p1 = true;
        this.w0 = false;
        TLRPC.ChatFull N0 = ce7.s1(this.a).N0(chat.id);
        if (N0 != null) {
            i = N0.ttl_period;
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
        Drawable mutate = activity.getResources().getDrawable(2131232747).mutate();
        this.l1 = mutate;
        int i3 = pqb.h5;
        mutate.setColorFilter(new PorterDuffColorFilter(pqb.v0(i3, this.J0), PorterDuff.Mode.MULTIPLY));
        dj2 dj2Var = new dj2(this, activity);
        dj2Var.setFillViewport(true);
        dj2Var.setWillNotDraw(false);
        dj2Var.setClipToPadding(false);
        int i4 = this.u0;
        dj2Var.setPadding(i4, 0, i4, 0);
        this.b = dj2Var;
        ej2 ej2Var = new ej2(this, activity);
        this.n1 = ej2Var;
        ej2Var.setOrientation(1);
        dj2Var.addView(ej2Var, que.x(-1, -2, 80));
        this.O = ej2Var;
        pdc.h(this.a).e();
        ce7.s1(this.a);
        ?? imageView = new ImageView(activity);
        imageView.setAutoRepeat(false);
        imageView.f(2131624323, 120, 120, null);
        imageView.setPadding(0, gl.M(20.0f), 0, 0);
        imageView.d();
        ej2Var.addView((View) imageView, que.t(160, 160, 49, 17, 0, 17, 0));
        TextView textView = new TextView(activity);
        km8.v(textView, 1, 24.0f);
        km8.x(textView, pqb.j5, null, null, 2131753854);
        ej2Var.addView(textView, que.t(-2, -2, 49, 17, 18, 17, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        nrb.X(textView2, pqb.r5, null);
        textView2.setGravity(1);
        if (fd2.T(chat) && !chat.megagroup) {
            textView2.setText(sc6.M0(2131753856, null));
        } else {
            textView2.setText(sc6.M0(2131753855, null));
        }
        ej2Var.addView(textView2, que.t(-2, -2, 49, 30, 22, 30, 20));
        mpa mpaVar = new mpa(activity, null);
        mpaVar.setCallback(new fj2(this, dj2Var));
        mpaVar.b(i2, null, sc6.M0(2131753834, null), sc6.M0(2131753864, null), sc6.M0(2131753863, null), sc6.M0(2131753865, null));
        ej2Var.addView(mpaVar, que.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(activity);
        in2 in2Var = new in2(new ColorDrawable(pqb.v0(pqb.a7, this.J0)), pqb.W0(activity, 2131231236, pqb.b7));
        in2Var.x = true;
        frameLayout.setBackgroundDrawable(in2Var);
        arrayList.add(in2Var);
        ej2Var.addView(frameLayout, que.o(-1, -2));
        xnb xnbVar = new xnb(activity, null);
        xnbVar.setText(sc6.M0(2131753837, null));
        frameLayout.addView(xnbVar);
        gj2 gj2Var = new gj2(activity);
        this.o1 = gj2Var;
        nrb.h(i3, null, gj2Var);
        gj2Var.setText(sc6.M0(2131753830, null));
        gj2Var.a.setOnClickListener(new t81(this, (byte) 15));
        frameLayout.addView(gj2Var);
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
        int max = Math.max(i - gl.M(f), 0);
        if (this.q1 != max) {
            this.q1 = max;
            this.b.invalidate();
        }
    }

    public final void F0(boolean z) {
        byte b = this.s1;
        int i = this.t1;
        gj2 gj2Var = this.o1;
        if (b == i && !this.p1) {
            if (z) {
                gj2Var.animate().alpha(0.0f).setDuration(180L).start();
                return;
            }
            gj2Var.setVisibility(4);
            gj2Var.setAlpha(0.0f);
            return;
        }
        gj2Var.setVisibility(0);
        if (z) {
            gj2Var.animate().alpha(1.0f).setDuration(180L).start();
        } else {
            gj2Var.setAlpha(1.0f);
        }
    }

    @Override
    public final void p0() {
        ArrayList arrayList = this.m1;
        try {
            super.p0();
            int v0 = pqb.v0(pqb.a7, this.J0);
            int v02 = pqb.v0(pqb.b7, this.J0);
            if (v0 != this.x1 || v02 != this.y1) {
                this.x1 = v0;
                this.y1 = v02;
                for (int i = 0; i < arrayList.size(); i++) {
                    in2 in2Var = (in2) arrayList.get(i);
                    pqb.z1(in2Var, v0, false);
                    if (in2Var.b != null) {
                        pqb.z1(in2Var, v02, true);
                    }
                    in2Var.invalidateSelf();
                }
            }
            int v03 = pqb.v0(pqb.h5, this.J0);
            Drawable drawable = this.l1;
            if (drawable != null && v03 != this.w1) {
                this.w1 = v03;
                drawable.setColorFilter(new PorterDuffColorFilter(v03, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
