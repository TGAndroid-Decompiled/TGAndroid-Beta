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
public class j39 extends sy0 {
    public final Bitmap k1;
    public final TextView l1;
    public final TextView m1;
    public final TextView n1;
    public final int o1;
    public final d79 p1;
    public boolean q1;
    public int r1;

    public j39(Context context, String str, String str2, String str3, boolean z) {
        super(1, (wue) null, context, false);
        Bitmap bitmap;
        D();
        this.R = str;
        this.S = true;
        j51 j51Var = new j51(context, (byte) 5);
        j51Var.setScaleType(ImageView.ScaleType.FIT_XY);
        j51Var.setOutlineProvider(new jk((byte) 11));
        j51Var.setClipToOutline(true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, pm.M(16.0f), 0, 0);
        Bitmap bitmap2 = this.k1;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(q44.a, x54.M);
            hashMap.put(q44.c, 0);
            cre creVar = new cre((byte) 0);
            bitmap = creVar.a(str2, 768, 768, hashMap, bitmap2, 1.0f, -1, -16777216);
            this.o1 = creVar.e;
        } catch (Exception e) {
            qe4.g(e, true);
            bitmap = null;
        }
        this.k1 = bitmap;
        j51Var.setImageBitmap(bitmap);
        ?? imageView = new ImageView(context);
        this.p1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setBackgroundColor(-1);
        i39 i39Var = new i39(this, context, j51Var);
        i39Var.addView(j51Var, g2i.c(-1.0f, -1));
        i39Var.addView((View) imageView, g2i.e(60, 60, 17));
        linearLayout.addView(i39Var, g2i.t(220, 220, 1, 30, 0, 30, 0));
        TextView textView = new TextView(context);
        this.l1 = textView;
        textView.setTextSize(1, 14.0f);
        textView.setText(str3);
        textView.setGravity(1);
        linearLayout.addView(textView, g2i.d(-1, -2.0f, 0, 40.0f, 8.0f, 40.0f, 8.0f));
        TextView textView2 = new TextView(context);
        this.m1 = textView2;
        textView2.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pm.o());
        textView2.setText(rf6.M0(2131744971, null));
        textView2.setOnClickListener(new su8(this, context, (byte) 3));
        linearLayout.addView(textView2, g2i.t(-1, 48, 80, 16, 15, 16, 3));
        if (z) {
            TextView textView3 = new TextView(context);
            this.n1 = textView3;
            textView3.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
            textView3.setGravity(17);
            textView3.setTextSize(1, 14.0f);
            textView3.setText(rf6.M0(2131744981, null));
            textView3.setOnClickListener(new su8(str2, context, (byte) 4));
            linearLayout.addView(textView3, g2i.t(-1, 48, 80, 16, 3, 16, 16));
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
            int i = ave.Bi;
            int i2 = ave.xi;
            int u0 = (ave.u0(i2, this.K0) * 17) + (ave.u0(i, this.K0) * 31);
            int i3 = ave.zi;
            int u02 = (ave.u0(i3, this.K0) * 13) + u0;
            int i4 = ave.c6;
            int u03 = (ave.u0(i4, this.K0) * 7) + u02;
            int i5 = ave.s6;
            int u04 = (ave.u0(i5, this.K0) * 5) + u03;
            int i6 = ave.A6;
            int u05 = (ave.u0(i6, this.K0) * 3) + u04;
            int i7 = ave.b5;
            int u06 = u05 + ave.u0(i7, this.K0);
            if (this.q1 && u06 == this.r1) {
                return;
            }
            this.q1 = true;
            this.r1 = u06;
            TextView textView = this.m1;
            if (textView != null) {
                textView.setTextColor(ave.u0(i, this.K0));
                ave.G1(textView.getBackground(), ave.u0(i2, this.K0), false);
                ave.G1(textView.getBackground(), ave.u0(i3, this.K0), true);
            }
            TextView textView2 = this.n1;
            if (textView2 != null) {
                textView2.setTextColor(ave.u0(i2, this.K0));
                ave.G1(textView2.getBackground(), en2.p(ave.u0(i2, this.K0), Math.min(255, Color.alpha(ave.u0(i4, this.K0)) << 1)), true);
            }
            TextView textView3 = this.l1;
            if (textView3 != null) {
                textView3.setTextColor(ave.u0(i5, this.K0));
            }
            ky0 ky0Var = this.n0;
            if (ky0Var != null) {
                ky0Var.setTextColor(ave.u0(i6, this.K0));
            }
            o0(ave.u0(i7, this.K0));
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void updateColors() {
        int u0 = ave.u0(ave.Bi, this.K0);
        TextView textView = this.m1;
        textView.setTextColor(u0);
        int M = pm.M(24.0f);
        int i = ave.xi;
        int u02 = ave.u0(i, this.K0);
        int u03 = ave.u0(ave.zi, this.K0);
        textView.setBackground(ave.h0(M, M, M, M, u02, u03, u03));
        TextView textView2 = this.n1;
        if (textView2 != null) {
            textView2.setTextColor(ave.u0(i, this.K0));
            textView2.setBackground(ave.d0(en2.p(ave.u0(i, this.K0), Math.min(255, Color.alpha(ave.u0(ave.c6, this.K0)) << 1)), 7, -1));
        }
        int i2 = ave.s6;
        int u04 = ave.u0(i2, this.K0);
        TextView textView3 = this.l1;
        textView3.setTextColor(u04);
        textView3.setTextColor(ave.u0(i2, this.K0));
        ky0 ky0Var = this.n0;
        if (ky0Var != null) {
            ky0Var.setTextColor(ave.u0(ave.A6, this.K0));
        }
        o0(ave.u0(ave.b5, this.K0));
    }

    public final void y0() {
        d79 d79Var = this.p1;
        d79Var.setAutoRepeat(true);
        d79Var.f(2131624187, 60, 60, null);
        d79Var.d();
    }
}
