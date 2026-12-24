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
public class cg9 extends i01 {
    public final Bitmap k1;
    public final TextView l1;
    public final TextView m1;
    public final TextView n1;
    public final int o1;
    public final yj9 p1;
    public boolean q1;
    public int r1;

    public cg9(Context context, String str, String str2, String str3, boolean z) {
        super(1, (h8c) null, context, false);
        Bitmap bitmap;
        E();
        this.R = str;
        this.S = true;
        d71 d71Var = new d71(context, (byte) 5);
        d71Var.setScaleType(ImageView.ScaleType.FIT_XY);
        d71Var.setOutlineProvider(new tk((byte) 10));
        d71Var.setClipToOutline(true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, cn.M(16.0f), 0, 0);
        Bitmap bitmap2 = this.k1;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(ja4.a, tb4.M);
            hashMap.put(ja4.c, 0);
            m4c m4cVar = new m4c((byte) 0);
            bitmap = m4cVar.a(str2, 768, 768, hashMap, bitmap2, 1.0f, -1, -16777216);
            this.o1 = m4cVar.e;
        } catch (Exception e) {
            tk4.g(e, true);
            bitmap = null;
        }
        this.k1 = bitmap;
        d71Var.setImageBitmap(bitmap);
        ?? imageView = new ImageView(context);
        this.p1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setBackgroundColor(-1);
        bg9 bg9Var = new bg9(this, context, d71Var);
        bg9Var.addView(d71Var, mgf.c(-1.0f, -1));
        bg9Var.addView((View) imageView, mgf.e(60, 60, 17));
        linearLayout.addView(bg9Var, mgf.t(220, 220, 1, 30, 0, 30, 0));
        TextView textView = new TextView(context);
        this.l1 = textView;
        textView.setTextSize(1, 14.0f);
        textView.setText(str3);
        textView.setGravity(1);
        linearLayout.addView(textView, mgf.d(-1, -2.0f, 0, 40.0f, 8.0f, 40.0f, 8.0f));
        TextView textView2 = new TextView(context);
        this.m1 = textView2;
        textView2.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.o());
        textView2.setText(xo6.M0(2131745001, null));
        textView2.setOnClickListener(new s69(this, context, (byte) 4));
        linearLayout.addView(textView2, mgf.t(-1, 48, 80, 16, 15, 16, 3));
        if (z) {
            TextView textView3 = new TextView(context);
            this.n1 = textView3;
            textView3.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
            textView3.setGravity(17);
            textView3.setTextSize(1, 14.0f);
            textView3.setText(xo6.M0(2131745011, null));
            textView3.setOnClickListener(new s69(str2, context, (byte) 5));
            linearLayout.addView(textView3, mgf.t(-1, 48, 80, 16, 3, 16, 16));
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
            int i = l8c.Bi;
            int i2 = l8c.xi;
            int u0 = (l8c.u0(i2, this.K0) * 17) + (l8c.u0(i, this.K0) * 31);
            int i3 = l8c.zi;
            int u02 = (l8c.u0(i3, this.K0) * 13) + u0;
            int i4 = l8c.c6;
            int u03 = (l8c.u0(i4, this.K0) * 7) + u02;
            int i5 = l8c.s6;
            int u04 = (l8c.u0(i5, this.K0) * 5) + u03;
            int i6 = l8c.A6;
            int u05 = (l8c.u0(i6, this.K0) * 3) + u04;
            int i7 = l8c.b5;
            int u06 = u05 + l8c.u0(i7, this.K0);
            if (this.q1 && u06 == this.r1) {
                return;
            }
            this.q1 = true;
            this.r1 = u06;
            TextView textView = this.m1;
            if (textView != null) {
                textView.setTextColor(l8c.u0(i, this.K0));
                l8c.G1(textView.getBackground(), l8c.u0(i2, this.K0), false);
                l8c.G1(textView.getBackground(), l8c.u0(i3, this.K0), true);
            }
            TextView textView2 = this.n1;
            if (textView2 != null) {
                textView2.setTextColor(l8c.u0(i2, this.K0));
                l8c.G1(textView2.getBackground(), or2.p(l8c.u0(i2, this.K0), Math.min(255, Color.alpha(l8c.u0(i4, this.K0)) << 1)), true);
            }
            TextView textView3 = this.l1;
            if (textView3 != null) {
                textView3.setTextColor(l8c.u0(i5, this.K0));
            }
            a01 a01Var = this.n0;
            if (a01Var != null) {
                a01Var.setTextColor(l8c.u0(i6, this.K0));
            }
            o0(l8c.u0(i7, this.K0));
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void updateColors() {
        int u0 = l8c.u0(l8c.Bi, this.K0);
        TextView textView = this.m1;
        textView.setTextColor(u0);
        int M = cn.M(24.0f);
        int i = l8c.xi;
        int u02 = l8c.u0(i, this.K0);
        int u03 = l8c.u0(l8c.zi, this.K0);
        textView.setBackground(l8c.h0(M, M, M, M, u02, u03, u03));
        TextView textView2 = this.n1;
        if (textView2 != null) {
            textView2.setTextColor(l8c.u0(i, this.K0));
            textView2.setBackground(l8c.d0(or2.p(l8c.u0(i, this.K0), Math.min(255, Color.alpha(l8c.u0(l8c.c6, this.K0)) << 1)), 7, -1));
        }
        int i2 = l8c.s6;
        int u04 = l8c.u0(i2, this.K0);
        TextView textView3 = this.l1;
        textView3.setTextColor(u04);
        textView3.setTextColor(l8c.u0(i2, this.K0));
        a01 a01Var = this.n0;
        if (a01Var != null) {
            a01Var.setTextColor(l8c.u0(l8c.A6, this.K0));
        }
        o0(l8c.u0(l8c.b5, this.K0));
    }

    public final void z0() {
        yj9 yj9Var = this.p1;
        yj9Var.setAutoRepeat(true);
        yj9Var.f(2131624187, 60, 60, null);
        yj9Var.d();
    }
}
