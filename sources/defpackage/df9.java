package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.HashMap;
public class df9 extends h01 {
    public final Bitmap k1;
    public final TextView l1;
    public final TextView m1;
    public final TextView n1;
    public final int o1;
    public final yi9 p1;
    public boolean q1;
    public int r1;

    public df9(Context context, String str, String str2, String str3, boolean z) {
        super(1, (z6c) null, context, false);
        Bitmap bitmap;
        E();
        this.R = str;
        this.S = true;
        b71 b71Var = new b71(context, (byte) 5);
        b71Var.setScaleType(ImageView.ScaleType.FIT_XY);
        b71Var.setOutlineProvider(new tk((byte) 10));
        b71Var.setClipToOutline(true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, cn.M(16.0f), 0, 0);
        Bitmap bitmap2 = this.k1;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(ha4.a, rb4.M);
            hashMap.put(ha4.c, 0);
            g3c g3cVar = new g3c((byte) 0);
            bitmap = g3cVar.a(str2, 768, 768, hashMap, bitmap2, 1.0f, -1, -16777216);
            this.o1 = g3cVar.e;
        } catch (Exception e) {
            rk4.g(e, true);
            bitmap = null;
        }
        this.k1 = bitmap;
        b71Var.setImageBitmap(bitmap);
        ?? imageView = new ImageView(context);
        this.p1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setBackgroundColor(-1);
        cf9 cf9Var = new cf9(this, context, b71Var);
        cf9Var.addView(b71Var, eff.c(-1.0f, -1));
        cf9Var.addView((View) imageView, eff.e(60, 60, 17));
        linearLayout.addView(cf9Var, eff.t(220, 220, 1, 30, 0, 30, 0));
        TextView textView = new TextView(context);
        this.l1 = textView;
        textView.setTextSize(1, 14.0f);
        textView.setText(str3);
        textView.setGravity(1);
        linearLayout.addView(textView, eff.d(-1, -2.0f, 0, 40.0f, 8.0f, 40.0f, 8.0f));
        TextView textView2 = new TextView(context);
        this.m1 = textView2;
        textView2.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.o());
        textView2.setText(uo6.M0(2131745004, null));
        textView2.setOnClickListener(new t59(this, context, (byte) 4));
        linearLayout.addView(textView2, eff.t(-1, 48, 80, 16, 15, 16, 3));
        if (z) {
            TextView textView3 = new TextView(context);
            this.n1 = textView3;
            textView3.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
            textView3.setGravity(17);
            textView3.setTextSize(1, 14.0f);
            textView3.setText(uo6.M0(2131745014, null));
            textView3.setOnClickListener(new t59(str2, context, (byte) 5));
            linearLayout.addView(textView3, eff.t(-1, 48, 80, 16, 3, 16, 16));
        }
        updateColors();
        ScrollView scrollView = new ScrollView(context);
        scrollView.addView(linearLayout);
        this.Q = scrollView;
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int i = d7c.Bi;
            int i2 = d7c.xi;
            int u0 = (d7c.u0(i2, this.K0) * 17) + (d7c.u0(i, this.K0) * 31);
            int i3 = d7c.zi;
            int u02 = (d7c.u0(i3, this.K0) * 13) + u0;
            int i4 = d7c.c6;
            int u03 = (d7c.u0(i4, this.K0) * 7) + u02;
            int i5 = d7c.s6;
            int u04 = (d7c.u0(i5, this.K0) * 5) + u03;
            int i6 = d7c.A6;
            int u05 = (d7c.u0(i6, this.K0) * 3) + u04;
            int i7 = d7c.b5;
            int u06 = u05 + d7c.u0(i7, this.K0);
            if (this.q1 && u06 == this.r1) {
                return;
            }
            this.q1 = true;
            this.r1 = u06;
            TextView textView = this.m1;
            if (textView != null) {
                textView.setTextColor(d7c.u0(i, this.K0));
                d7c.G1(textView.getBackground(), d7c.u0(i2, this.K0), false);
                d7c.G1(textView.getBackground(), d7c.u0(i3, this.K0), true);
            }
            TextView textView2 = this.n1;
            if (textView2 != null) {
                textView2.setTextColor(d7c.u0(i2, this.K0));
                d7c.G1(textView2.getBackground(), mr2.p(d7c.u0(i2, this.K0), Math.min(255, Color.alpha(d7c.u0(i4, this.K0)) << 1)), true);
            }
            TextView textView3 = this.l1;
            if (textView3 != null) {
                textView3.setTextColor(d7c.u0(i5, this.K0));
            }
            zz0 zz0Var = this.n0;
            if (zz0Var != null) {
                zz0Var.setTextColor(d7c.u0(i6, this.K0));
            }
            o0(d7c.u0(i7, this.K0));
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void updateColors() {
        int u0 = d7c.u0(d7c.Bi, this.K0);
        TextView textView = this.m1;
        textView.setTextColor(u0);
        int M = cn.M(24.0f);
        int i = d7c.xi;
        int u02 = d7c.u0(i, this.K0);
        int u03 = d7c.u0(d7c.zi, this.K0);
        textView.setBackground(d7c.h0(M, M, M, M, u02, u03, u03));
        TextView textView2 = this.n1;
        if (textView2 != null) {
            textView2.setTextColor(d7c.u0(i, this.K0));
            textView2.setBackground(d7c.d0(mr2.p(d7c.u0(i, this.K0), Math.min(255, Color.alpha(d7c.u0(d7c.c6, this.K0)) << 1)), 7, -1));
        }
        int i2 = d7c.s6;
        int u04 = d7c.u0(i2, this.K0);
        TextView textView3 = this.l1;
        textView3.setTextColor(u04);
        textView3.setTextColor(d7c.u0(i2, this.K0));
        zz0 zz0Var = this.n0;
        if (zz0Var != null) {
            zz0Var.setTextColor(d7c.u0(d7c.A6, this.K0));
        }
        o0(d7c.u0(d7c.b5, this.K0));
    }

    public final void z0() {
        yi9 yi9Var = this.p1;
        yi9Var.setAutoRepeat(true);
        yi9Var.f(2131624187, 60, 60, null);
        yi9Var.d();
    }
}
