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
public final class jl2 extends ry0 {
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
    public qg1 r1;
    public int s1;
    public int t1;
    public int u1;

    public jl2(Activity activity, TLRPC.Chat chat) {
        super(1, (k0c) null, (Context) activity, false);
        int i;
        ArrayList arrayList = new ArrayList();
        this.i1 = arrayList;
        int i2 = 2;
        this.n1 = new int[2];
        this.l1 = true;
        this.u0 = false;
        TLRPC.ChatFull N0 = pk7.u1(this.a).N0(chat.id);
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
        Drawable mutate = activity.getResources().getDrawable(2131232759).mutate();
        this.h1 = mutate;
        int i3 = p0c.b5;
        mutate.setColorFilter(new PorterDuffColorFilter(p0c.u0(i3, this.H0), PorterDuff.Mode.MULTIPLY));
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
        fl2Var.addView(gl2Var, n6f.x(-1, -2, 80));
        this.N = gl2Var;
        znc.h(this.a).e();
        pk7.u1(this.a);
        ?? imageView = new ImageView(activity);
        imageView.setAutoRepeat(false);
        imageView.f(2131624325, 120, 120, null);
        imageView.setPadding(0, bm.M(20.0f), 0, 0);
        imageView.d();
        gl2Var.addView((View) imageView, n6f.t(160, 160, 49, 17, 0, 17, 0));
        TextView textView = new TextView(activity);
        vu8.w(textView, 1, 24.0f);
        vu8.y(textView, p0c.d5, null, null, 2131753855);
        gl2Var.addView(textView, n6f.t(-2, -2, 49, 17, 18, 17, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        r1c.X(textView2, p0c.l5, null);
        textView2.setGravity(1);
        if (bf2.T(chat) && !chat.megagroup) {
            textView2.setText(wi6.M0(2131753857, null));
        } else {
            textView2.setText(wi6.M0(2131753856, null));
        }
        gl2Var.addView(textView2, n6f.t(-2, -2, 49, 30, 22, 30, 20));
        rya ryaVar = new rya(activity, null);
        ryaVar.setCallback(new hl2(this, fl2Var));
        ryaVar.b(i2, null, wi6.M0(2131753835, null), wi6.M0(2131753865, null), wi6.M0(2131753864, null), wi6.M0(2131753866, null));
        gl2Var.addView(ryaVar, n6f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(activity);
        jp2 jp2Var = new jp2(new ColorDrawable(p0c.u0(p0c.U6, this.H0)), p0c.X0(activity, 2131231238, p0c.V6));
        jp2Var.x = true;
        frameLayout.setBackgroundDrawable(jp2Var);
        arrayList.add(jp2Var);
        gl2Var.addView(frameLayout, n6f.o(-1, -2));
        wxb wxbVar = new wxb(activity, null);
        wxbVar.setText(wi6.M0(2131753838, null));
        frameLayout.addView(wxbVar);
        il2 il2Var = new il2(activity);
        this.k1 = il2Var;
        r1c.h(i3, null, il2Var);
        il2Var.setText(wi6.M0(2131753831, null));
        il2Var.a.setOnClickListener(new u81(this, (byte) 16));
        frameLayout.addView(il2Var);
        A0(false);
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0(boolean z) {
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

    @Override
    public final void l0() {
        ArrayList arrayList = this.i1;
        try {
            super.l0();
            int u0 = p0c.u0(p0c.U6, this.H0);
            int u02 = p0c.u0(p0c.V6, this.H0);
            if (u0 != this.t1 || u02 != this.u1) {
                this.t1 = u0;
                this.u1 = u02;
                for (int i = 0; i < arrayList.size(); i++) {
                    jp2 jp2Var = (jp2) arrayList.get(i);
                    p0c.z1(jp2Var, u0, false);
                    if (jp2Var.b != null) {
                        p0c.z1(jp2Var, u02, true);
                    }
                    jp2Var.invalidateSelf();
                }
            }
            int u03 = p0c.u0(p0c.b5, this.H0);
            Drawable drawable = this.h1;
            if (drawable != null && u03 != this.s1) {
                this.s1 = u03;
                drawable.setColorFilter(new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void z0() {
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
}
