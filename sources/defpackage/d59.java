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
public class d59 extends ly0 {
    public final Bitmap h1;
    public final TextView i1;
    public final TextView j1;
    public final TextView k1;
    public final int l1;
    public final x89 m1;
    public boolean n1;
    public int o1;

    public d59(Context context, String str, String str2, String str3, boolean z) {
        super(1, (hvb) null, context, false);
        Bitmap bitmap;
        F();
        this.O = str;
        this.P = true;
        c51 c51Var = new c51(context, (byte) 4);
        c51Var.setScaleType(ImageView.ScaleType.FIT_XY);
        c51Var.setOutlineProvider(new gj((byte) 12));
        c51Var.setClipToOutline(true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, pl.M(16.0f), 0, 0);
        Bitmap bitmap2 = this.h1;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(m54.a, t64.M);
            hashMap.put(m54.c, 0);
            prb prbVar = new prb((byte) 0);
            bitmap = prbVar.a(str2, 768, 768, hashMap, bitmap2, 1.0f, -1, -16777216);
            this.l1 = prbVar.e;
        } catch (Exception e) {
            ef4.g(e, true);
            bitmap = null;
        }
        this.h1 = bitmap;
        c51Var.setImageBitmap(bitmap);
        ?? imageView = new ImageView(context);
        this.m1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setBackgroundColor(-1);
        k68 k68Var = new k68(this, context, c51Var);
        k68Var.addView(c51Var, j0f.c(-1.0f, -1));
        k68Var.addView((View) imageView, j0f.e(60, 60, 17));
        linearLayout.addView(k68Var, j0f.t(220, 220, 1, 30, 0, 30, 0));
        TextView textView = new TextView(context);
        this.i1 = textView;
        textView.setTextSize(1, 14.0f);
        textView.setText(str3);
        textView.setGravity(1);
        linearLayout.addView(textView, j0f.d(-1, -2.0f, 0, 40.0f, 8.0f, 40.0f, 8.0f));
        TextView textView2 = new TextView(context);
        this.j1 = textView2;
        textView2.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pl.o());
        textView2.setText(ag6.M0(2131745120, null));
        textView2.setOnClickListener(new o39(this, context, (byte) 2));
        linearLayout.addView(textView2, j0f.t(-1, 48, 80, 16, 15, 16, 3));
        if (z) {
            TextView textView3 = new TextView(context);
            this.k1 = textView3;
            textView3.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
            textView3.setGravity(17);
            textView3.setTextSize(1, 14.0f);
            textView3.setText(ag6.M0(2131745130, null));
            textView3.setOnClickListener(new o39(str2, context, (byte) 3));
            linearLayout.addView(textView3, j0f.t(-1, 48, 80, 16, 3, 16, 16));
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
            int i = lvb.Ji;
            int i2 = lvb.Fi;
            int v0 = (lvb.v0(i2, this.H0) * 17) + (lvb.v0(i, this.H0) * 31);
            int i3 = lvb.Hi;
            int v02 = (lvb.v0(i3, this.H0) * 13) + v0;
            int i4 = lvb.i6;
            int v03 = (lvb.v0(i4, this.H0) * 7) + v02;
            int i5 = lvb.y6;
            int v04 = (lvb.v0(i5, this.H0) * 5) + v03;
            int i6 = lvb.G6;
            int v05 = (lvb.v0(i6, this.H0) * 3) + v04;
            int i7 = lvb.h5;
            int v06 = v05 + lvb.v0(i7, this.H0);
            if (this.n1 && v06 == this.o1) {
                return;
            }
            this.n1 = true;
            this.o1 = v06;
            TextView textView = this.j1;
            if (textView != null) {
                textView.setTextColor(lvb.v0(i, this.H0));
                lvb.F1(textView.getBackground(), lvb.v0(i2, this.H0), false);
                lvb.F1(textView.getBackground(), lvb.v0(i3, this.H0), true);
            }
            TextView textView2 = this.k1;
            if (textView2 != null) {
                textView2.setTextColor(lvb.v0(i2, this.H0));
                lvb.F1(textView2.getBackground(), mo2.o(lvb.v0(i2, this.H0), Math.min(255, Color.alpha(lvb.v0(i4, this.H0)) << 1)), true);
            }
            TextView textView3 = this.i1;
            if (textView3 != null) {
                textView3.setTextColor(lvb.v0(i5, this.H0));
            }
            dy0 dy0Var = this.k0;
            if (dy0Var != null) {
                dy0Var.setTextColor(lvb.v0(i6, this.H0));
            }
            o0(lvb.v0(i7, this.H0));
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final void updateColors() {
        int v0 = lvb.v0(lvb.Ji, this.H0);
        TextView textView = this.j1;
        textView.setTextColor(v0);
        int M = pl.M(24.0f);
        int i = lvb.Fi;
        int v02 = lvb.v0(i, this.H0);
        int v03 = lvb.v0(lvb.Hi, this.H0);
        textView.setBackground(lvb.i0(M, M, M, M, v02, v03, v03));
        TextView textView2 = this.k1;
        if (textView2 != null) {
            textView2.setTextColor(lvb.v0(i, this.H0));
            textView2.setBackground(lvb.f0(mo2.o(lvb.v0(i, this.H0), Math.min(255, Color.alpha(lvb.v0(lvb.i6, this.H0)) << 1)), 7, -1));
        }
        int i2 = lvb.y6;
        int v04 = lvb.v0(i2, this.H0);
        TextView textView3 = this.i1;
        textView3.setTextColor(v04);
        textView3.setTextColor(lvb.v0(i2, this.H0));
        dy0 dy0Var = this.k0;
        if (dy0Var != null) {
            dy0Var.setTextColor(lvb.v0(lvb.G6, this.H0));
        }
        o0(lvb.v0(lvb.h5, this.H0));
    }

    public final void y0() {
        x89 x89Var = this.m1;
        x89Var.setAutoRepeat(true);
        x89Var.f(2131624169, 60, 60, null);
        x89Var.d();
    }
}
