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
public class u39 extends ky0 {
    public final Bitmap h1;
    public final TextView i1;
    public final TextView j1;
    public final TextView k1;
    public final int l1;
    public final o79 m1;
    public boolean n1;
    public int o1;

    public u39(Context context, String str, String str2, String str3, boolean z) {
        super(1, (stb) null, context, false);
        Bitmap bitmap;
        F();
        this.O = str;
        this.P = true;
        b51 b51Var = new b51(context, (byte) 4);
        b51Var.setScaleType(ImageView.ScaleType.FIT_XY);
        b51Var.setOutlineProvider(new fj((byte) 12));
        b51Var.setClipToOutline(true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, ol.M(16.0f), 0, 0);
        Bitmap bitmap2 = this.h1;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(l54.a, t64.M);
            hashMap.put(l54.c, 0);
            cqb cqbVar = new cqb((byte) 0);
            bitmap = cqbVar.a(str2, 768, 768, hashMap, bitmap2, 1.0f, -1, -16777216);
            this.l1 = cqbVar.e;
        } catch (Exception e) {
            ve4.g(e, true);
            bitmap = null;
        }
        this.h1 = bitmap;
        b51Var.setImageBitmap(bitmap);
        ?? imageView = new ImageView(context);
        this.m1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setBackgroundColor(-1);
        a58 a58Var = new a58(this, context, b51Var);
        a58Var.addView(b51Var, tye.c(-1.0f, -1));
        a58Var.addView((View) imageView, tye.e(60, 60, 17));
        linearLayout.addView(a58Var, tye.t(220, 220, 1, 30, 0, 30, 0));
        TextView textView = new TextView(context);
        this.i1 = textView;
        textView.setTextSize(1, 14.0f);
        textView.setText(str3);
        textView.setGravity(1);
        linearLayout.addView(textView, tye.d(-1, -2.0f, 0, 40.0f, 8.0f, 40.0f, 8.0f));
        TextView textView2 = new TextView(context);
        this.j1 = textView2;
        textView2.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ol.o());
        textView2.setText(pf6.M0(2131745163, null));
        textView2.setOnClickListener(new w29(this, context, (byte) 1));
        linearLayout.addView(textView2, tye.t(-1, 48, 80, 16, 15, 16, 3));
        if (z) {
            TextView textView3 = new TextView(context);
            this.k1 = textView3;
            textView3.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
            textView3.setGravity(17);
            textView3.setTextSize(1, 14.0f);
            textView3.setText(pf6.M0(2131745173, null));
            textView3.setOnClickListener(new w29(str2, context, (byte) 2));
            linearLayout.addView(textView3, tye.t(-1, 48, 80, 16, 3, 16, 16));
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
            int i = xtb.Ji;
            int i2 = xtb.Fi;
            int v0 = (xtb.v0(i2, this.H0) * 17) + (xtb.v0(i, this.H0) * 31);
            int i3 = xtb.Hi;
            int v02 = (xtb.v0(i3, this.H0) * 13) + v0;
            int i4 = xtb.i6;
            int v03 = (xtb.v0(i4, this.H0) * 7) + v02;
            int i5 = xtb.y6;
            int v04 = (xtb.v0(i5, this.H0) * 5) + v03;
            int i6 = xtb.G6;
            int v05 = (xtb.v0(i6, this.H0) * 3) + v04;
            int i7 = xtb.h5;
            int v06 = v05 + xtb.v0(i7, this.H0);
            if (this.n1 && v06 == this.o1) {
                return;
            }
            this.n1 = true;
            this.o1 = v06;
            TextView textView = this.j1;
            if (textView != null) {
                textView.setTextColor(xtb.v0(i, this.H0));
                xtb.F1(textView.getBackground(), xtb.v0(i2, this.H0), false);
                xtb.F1(textView.getBackground(), xtb.v0(i3, this.H0), true);
            }
            TextView textView2 = this.k1;
            if (textView2 != null) {
                textView2.setTextColor(xtb.v0(i2, this.H0));
                xtb.F1(textView2.getBackground(), lo2.o(xtb.v0(i2, this.H0), Math.min(255, Color.alpha(xtb.v0(i4, this.H0)) << 1)), true);
            }
            TextView textView3 = this.i1;
            if (textView3 != null) {
                textView3.setTextColor(xtb.v0(i5, this.H0));
            }
            cy0 cy0Var = this.k0;
            if (cy0Var != null) {
                cy0Var.setTextColor(xtb.v0(i6, this.H0));
            }
            o0(xtb.v0(i7, this.H0));
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void updateColors() {
        int v0 = xtb.v0(xtb.Ji, this.H0);
        TextView textView = this.j1;
        textView.setTextColor(v0);
        int M = ol.M(24.0f);
        int i = xtb.Fi;
        int v02 = xtb.v0(i, this.H0);
        int v03 = xtb.v0(xtb.Hi, this.H0);
        textView.setBackground(xtb.i0(M, M, M, M, v02, v03, v03));
        TextView textView2 = this.k1;
        if (textView2 != null) {
            textView2.setTextColor(xtb.v0(i, this.H0));
            textView2.setBackground(xtb.f0(lo2.o(xtb.v0(i, this.H0), Math.min(255, Color.alpha(xtb.v0(xtb.i6, this.H0)) << 1)), 7, -1));
        }
        int i2 = xtb.y6;
        int v04 = xtb.v0(i2, this.H0);
        TextView textView3 = this.i1;
        textView3.setTextColor(v04);
        textView3.setTextColor(xtb.v0(i2, this.H0));
        cy0 cy0Var = this.k0;
        if (cy0Var != null) {
            cy0Var.setTextColor(xtb.v0(xtb.G6, this.H0));
        }
        o0(xtb.v0(xtb.h5, this.H0));
    }

    public final void y0() {
        o79 o79Var = this.m1;
        o79Var.setAutoRepeat(true);
        o79Var.f(2131624169, 60, 60, null);
        o79Var.d();
    }
}
