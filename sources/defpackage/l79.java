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
public class l79 extends vy0 {
    public final Bitmap h1;
    public final TextView i1;
    public final TextView j1;
    public final TextView k1;
    public final int l1;
    public final db9 m1;
    public boolean n1;
    public int o1;

    public l79(Context context, String str, String str2, String str3, boolean z) {
        super(1, (rxb) null, context, false);
        Bitmap bitmap;
        G();
        this.O = str;
        this.P = true;
        m51 m51Var = new m51(context, (byte) 4);
        m51Var.setScaleType(ImageView.ScaleType.FIT_XY);
        m51Var.setOutlineProvider(new sj((byte) 12));
        m51Var.setClipToOutline(true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, bm.M(16.0f), 0, 0);
        Bitmap bitmap2 = this.h1;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(g64.a, o74.M);
            hashMap.put(g64.c, 0);
            bub bubVar = new bub((byte) 0);
            bitmap = bubVar.a(str2, 768, 768, hashMap, bitmap2, 1.0f, -1, -16777216);
            this.l1 = bubVar.e;
        } catch (Exception e) {
            zf4.g(e, true);
            bitmap = null;
        }
        this.h1 = bitmap;
        m51Var.setImageBitmap(bitmap);
        ?? imageView = new ImageView(context);
        this.m1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setBackgroundColor(-1);
        m88 m88Var = new m88(this, context, m51Var);
        m88Var.addView(m51Var, x2f.c(-1.0f, -1));
        m88Var.addView((View) imageView, x2f.e(60, 60, 17));
        linearLayout.addView(m88Var, x2f.t(220, 220, 1, 30, 0, 30, 0));
        TextView textView = new TextView(context);
        this.i1 = textView;
        textView.setTextSize(1, 14.0f);
        textView.setText(str3);
        textView.setGravity(1);
        linearLayout.addView(textView, x2f.d(-1, -2.0f, 0, 40.0f, 8.0f, 40.0f, 8.0f));
        TextView textView2 = new TextView(context);
        this.j1 = textView2;
        textView2.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setText(fi6.M0(2131745082, null));
        textView2.setOnClickListener(new gy8(this, context, (byte) 4));
        linearLayout.addView(textView2, x2f.t(-1, 48, 80, 16, 15, 16, 3));
        if (z) {
            TextView textView3 = new TextView(context);
            this.k1 = textView3;
            textView3.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
            textView3.setGravity(17);
            textView3.setTextSize(1, 14.0f);
            textView3.setText(fi6.M0(2131745092, null));
            textView3.setOnClickListener(new gy8(str2, context, (byte) 5));
            linearLayout.addView(textView3, x2f.t(-1, 48, 80, 16, 3, 16, 16));
        }
        updateColors();
        ScrollView scrollView = new ScrollView(context);
        scrollView.addView(linearLayout);
        this.N = scrollView;
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int i = vxb.Bi;
            int i2 = vxb.xi;
            int u0 = (vxb.u0(i2, this.H0) * 17) + (vxb.u0(i, this.H0) * 31);
            int i3 = vxb.zi;
            int u02 = (vxb.u0(i3, this.H0) * 13) + u0;
            int i4 = vxb.c6;
            int u03 = (vxb.u0(i4, this.H0) * 7) + u02;
            int i5 = vxb.s6;
            int u04 = (vxb.u0(i5, this.H0) * 5) + u03;
            int i6 = vxb.A6;
            int u05 = (vxb.u0(i6, this.H0) * 3) + u04;
            int i7 = vxb.b5;
            int u06 = u05 + vxb.u0(i7, this.H0);
            if (this.n1 && u06 == this.o1) {
                return;
            }
            this.n1 = true;
            this.o1 = u06;
            TextView textView = this.j1;
            if (textView != null) {
                textView.setTextColor(vxb.u0(i, this.H0));
                vxb.F1(textView.getBackground(), vxb.u0(i2, this.H0), false);
                vxb.F1(textView.getBackground(), vxb.u0(i3, this.H0), true);
            }
            TextView textView2 = this.k1;
            if (textView2 != null) {
                textView2.setTextColor(vxb.u0(i2, this.H0));
                vxb.F1(textView2.getBackground(), hp2.o(vxb.u0(i2, this.H0), Math.min(255, Color.alpha(vxb.u0(i4, this.H0)) << 1)), true);
            }
            TextView textView3 = this.i1;
            if (textView3 != null) {
                textView3.setTextColor(vxb.u0(i5, this.H0));
            }
            ny0 ny0Var = this.k0;
            if (ny0Var != null) {
                ny0Var.setTextColor(vxb.u0(i6, this.H0));
            }
            o0(vxb.u0(i7, this.H0));
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void updateColors() {
        int u0 = vxb.u0(vxb.Bi, this.H0);
        TextView textView = this.j1;
        textView.setTextColor(u0);
        int M = bm.M(24.0f);
        int i = vxb.xi;
        int u02 = vxb.u0(i, this.H0);
        int u03 = vxb.u0(vxb.zi, this.H0);
        textView.setBackground(vxb.g0(M, M, M, M, u02, u03, u03));
        TextView textView2 = this.k1;
        if (textView2 != null) {
            textView2.setTextColor(vxb.u0(i, this.H0));
            textView2.setBackground(vxb.c0(hp2.o(vxb.u0(i, this.H0), Math.min(255, Color.alpha(vxb.u0(vxb.c6, this.H0)) << 1)), 7, -1));
        }
        int i2 = vxb.s6;
        int u04 = vxb.u0(i2, this.H0);
        TextView textView3 = this.i1;
        textView3.setTextColor(u04);
        textView3.setTextColor(vxb.u0(i2, this.H0));
        ny0 ny0Var = this.k0;
        if (ny0Var != null) {
            ny0Var.setTextColor(vxb.u0(vxb.A6, this.H0));
        }
        o0(vxb.u0(vxb.b5, this.H0));
    }

    public final void y0() {
        db9 db9Var = this.m1;
        db9Var.setAutoRepeat(true);
        db9Var.f(2131624170, 60, 60, null);
        db9Var.d();
    }
}
