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
public class m99 extends ry0 {
    public final Bitmap h1;
    public final TextView i1;
    public final TextView j1;
    public final TextView k1;
    public final int l1;
    public final fd9 m1;
    public boolean n1;
    public int o1;

    public m99(Context context, String str, String str2, String str3, boolean z) {
        super(1, (k0c) null, context, false);
        Bitmap bitmap;
        F();
        this.O = str;
        this.P = true;
        j51 j51Var = new j51(context, (byte) 4);
        j51Var.setScaleType(ImageView.ScaleType.FIT_XY);
        j51Var.setOutlineProvider(new sj((byte) 12));
        j51Var.setClipToOutline(true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, bm.M(16.0f), 0, 0);
        Bitmap bitmap2 = this.h1;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(h64.a, o74.M);
            hashMap.put(h64.c, 0);
            swb swbVar = new swb((byte) 0);
            bitmap = swbVar.a(str2, 768, 768, hashMap, bitmap2, 1.0f, -1, -16777216);
            this.l1 = swbVar.e;
        } catch (Exception e) {
            zf4.g(e, true);
            bitmap = null;
        }
        this.h1 = bitmap;
        j51Var.setImageBitmap(bitmap);
        ?? imageView = new ImageView(context);
        this.m1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setBackgroundColor(-1);
        l99 l99Var = new l99(this, context, j51Var);
        l99Var.addView(j51Var, o6f.c(-1.0f, -1));
        l99Var.addView((View) imageView, o6f.e(60, 60, 17));
        linearLayout.addView(l99Var, o6f.t(220, 220, 1, 30, 0, 30, 0));
        TextView textView = new TextView(context);
        this.i1 = textView;
        textView.setTextSize(1, 14.0f);
        textView.setText(str3);
        textView.setGravity(1);
        linearLayout.addView(textView, o6f.d(-1, -2.0f, 0, 40.0f, 8.0f, 40.0f, 8.0f));
        TextView textView2 = new TextView(context);
        this.j1 = textView2;
        textView2.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setText(wi6.M0(2131745032, null));
        textView2.setOnClickListener(new b09(this, context, (byte) 4));
        linearLayout.addView(textView2, o6f.t(-1, 48, 80, 16, 15, 16, 3));
        if (z) {
            TextView textView3 = new TextView(context);
            this.k1 = textView3;
            textView3.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
            textView3.setGravity(17);
            textView3.setTextSize(1, 14.0f);
            textView3.setText(wi6.M0(2131745042, null));
            textView3.setOnClickListener(new b09(str2, context, (byte) 5));
            linearLayout.addView(textView3, o6f.t(-1, 48, 80, 16, 3, 16, 16));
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
            int i = p0c.Bi;
            int i2 = p0c.xi;
            int u0 = (p0c.u0(i2, this.H0) * 17) + (p0c.u0(i, this.H0) * 31);
            int i3 = p0c.zi;
            int u02 = (p0c.u0(i3, this.H0) * 13) + u0;
            int i4 = p0c.c6;
            int u03 = (p0c.u0(i4, this.H0) * 7) + u02;
            int i5 = p0c.s6;
            int u04 = (p0c.u0(i5, this.H0) * 5) + u03;
            int i6 = p0c.A6;
            int u05 = (p0c.u0(i6, this.H0) * 3) + u04;
            int i7 = p0c.b5;
            int u06 = u05 + p0c.u0(i7, this.H0);
            if (this.n1 && u06 == this.o1) {
                return;
            }
            this.n1 = true;
            this.o1 = u06;
            TextView textView = this.j1;
            if (textView != null) {
                textView.setTextColor(p0c.u0(i, this.H0));
                p0c.F1(textView.getBackground(), p0c.u0(i2, this.H0), false);
                p0c.F1(textView.getBackground(), p0c.u0(i3, this.H0), true);
            }
            TextView textView2 = this.k1;
            if (textView2 != null) {
                textView2.setTextColor(p0c.u0(i2, this.H0));
                p0c.F1(textView2.getBackground(), fp2.p(p0c.u0(i2, this.H0), Math.min(255, Color.alpha(p0c.u0(i4, this.H0)) << 1)), true);
            }
            TextView textView3 = this.i1;
            if (textView3 != null) {
                textView3.setTextColor(p0c.u0(i5, this.H0));
            }
            jy0 jy0Var = this.k0;
            if (jy0Var != null) {
                jy0Var.setTextColor(p0c.u0(i6, this.H0));
            }
            p0(p0c.u0(i7, this.H0));
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void updateColors() {
        int u0 = p0c.u0(p0c.Bi, this.H0);
        TextView textView = this.j1;
        textView.setTextColor(u0);
        int M = bm.M(24.0f);
        int i = p0c.xi;
        int u02 = p0c.u0(i, this.H0);
        int u03 = p0c.u0(p0c.zi, this.H0);
        textView.setBackground(p0c.h0(M, M, M, M, u02, u03, u03));
        TextView textView2 = this.k1;
        if (textView2 != null) {
            textView2.setTextColor(p0c.u0(i, this.H0));
            textView2.setBackground(p0c.d0(fp2.p(p0c.u0(i, this.H0), Math.min(255, Color.alpha(p0c.u0(p0c.c6, this.H0)) << 1)), 7, -1));
        }
        int i2 = p0c.s6;
        int u04 = p0c.u0(i2, this.H0);
        TextView textView3 = this.i1;
        textView3.setTextColor(u04);
        textView3.setTextColor(p0c.u0(i2, this.H0));
        jy0 jy0Var = this.k0;
        if (jy0Var != null) {
            jy0Var.setTextColor(p0c.u0(p0c.A6, this.H0));
        }
        p0(p0c.u0(p0c.b5, this.H0));
    }

    public final void z0() {
        fd9 fd9Var = this.m1;
        fd9Var.setAutoRepeat(true);
        fd9Var.f(2131624171, 60, 60, null);
        fd9Var.d();
    }
}
