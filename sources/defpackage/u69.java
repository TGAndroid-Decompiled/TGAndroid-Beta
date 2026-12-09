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
public class u69 extends vy0 {
    public final Bitmap h1;
    public final TextView i1;
    public final TextView j1;
    public final TextView k1;
    public final int l1;
    public final la9 m1;
    public boolean n1;
    public int o1;

    public u69(Context context, String str, String str2, String str3, boolean z) {
        super(1, (iwb) null, context, false);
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
            hashMap.put(u54.a, b74.M);
            hashMap.put(u54.c, 0);
            ssb ssbVar = new ssb((byte) 0);
            bitmap = ssbVar.a(str2, 768, 768, hashMap, bitmap2, 1.0f, -1, -16777216);
            this.l1 = ssbVar.e;
        } catch (Exception e) {
            mf4.g(e, true);
            bitmap = null;
        }
        this.h1 = bitmap;
        m51Var.setImageBitmap(bitmap);
        ?? imageView = new ImageView(context);
        this.m1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setBackgroundColor(-1);
        w78 w78Var = new w78(this, context, m51Var);
        w78Var.addView(m51Var, k1f.c(-1.0f, -1));
        w78Var.addView((View) imageView, k1f.e(60, 60, 17));
        linearLayout.addView(w78Var, k1f.t(220, 220, 1, 30, 0, 30, 0));
        TextView textView = new TextView(context);
        this.i1 = textView;
        textView.setTextSize(1, 14.0f);
        textView.setText(str3);
        textView.setGravity(1);
        linearLayout.addView(textView, k1f.d(-1, -2.0f, 0, 40.0f, 8.0f, 40.0f, 8.0f));
        TextView textView2 = new TextView(context);
        this.j1 = textView2;
        textView2.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setText(kh6.M0(2131745112, null));
        textView2.setOnClickListener(new px8(this, context, (byte) 4));
        linearLayout.addView(textView2, k1f.t(-1, 48, 80, 16, 15, 16, 3));
        if (z) {
            TextView textView3 = new TextView(context);
            this.k1 = textView3;
            textView3.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
            textView3.setGravity(17);
            textView3.setTextSize(1, 14.0f);
            textView3.setText(kh6.M0(2131745122, null));
            textView3.setOnClickListener(new px8(str2, context, (byte) 5));
            linearLayout.addView(textView3, k1f.t(-1, 48, 80, 16, 3, 16, 16));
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
            int i = nwb.Hi;
            int i2 = nwb.Di;
            int w0 = (nwb.w0(i2, this.H0) * 17) + (nwb.w0(i, this.H0) * 31);
            int i3 = nwb.Fi;
            int w02 = (nwb.w0(i3, this.H0) * 13) + w0;
            int i4 = nwb.i6;
            int w03 = (nwb.w0(i4, this.H0) * 7) + w02;
            int i5 = nwb.y6;
            int w04 = (nwb.w0(i5, this.H0) * 5) + w03;
            int i6 = nwb.G6;
            int w05 = (nwb.w0(i6, this.H0) * 3) + w04;
            int i7 = nwb.h5;
            int w06 = w05 + nwb.w0(i7, this.H0);
            if (this.n1 && w06 == this.o1) {
                return;
            }
            this.n1 = true;
            this.o1 = w06;
            TextView textView = this.j1;
            if (textView != null) {
                textView.setTextColor(nwb.w0(i, this.H0));
                nwb.H1(textView.getBackground(), nwb.w0(i2, this.H0), false);
                nwb.H1(textView.getBackground(), nwb.w0(i3, this.H0), true);
            }
            TextView textView2 = this.k1;
            if (textView2 != null) {
                textView2.setTextColor(nwb.w0(i2, this.H0));
                nwb.H1(textView2.getBackground(), vo2.o(nwb.w0(i2, this.H0), Math.min(255, Color.alpha(nwb.w0(i4, this.H0)) << 1)), true);
            }
            TextView textView3 = this.i1;
            if (textView3 != null) {
                textView3.setTextColor(nwb.w0(i5, this.H0));
            }
            ny0 ny0Var = this.k0;
            if (ny0Var != null) {
                ny0Var.setTextColor(nwb.w0(i6, this.H0));
            }
            o0(nwb.w0(i7, this.H0));
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void updateColors() {
        int w0 = nwb.w0(nwb.Hi, this.H0);
        TextView textView = this.j1;
        textView.setTextColor(w0);
        int M = bm.M(24.0f);
        int i = nwb.Di;
        int w02 = nwb.w0(i, this.H0);
        int w03 = nwb.w0(nwb.Fi, this.H0);
        textView.setBackground(nwb.i0(M, M, M, M, w02, w03, w03));
        TextView textView2 = this.k1;
        if (textView2 != null) {
            textView2.setTextColor(nwb.w0(i, this.H0));
            textView2.setBackground(nwb.f0(vo2.o(nwb.w0(i, this.H0), Math.min(255, Color.alpha(nwb.w0(nwb.i6, this.H0)) << 1)), 7, -1));
        }
        int i2 = nwb.y6;
        int w04 = nwb.w0(i2, this.H0);
        TextView textView3 = this.i1;
        textView3.setTextColor(w04);
        textView3.setTextColor(nwb.w0(i2, this.H0));
        ny0 ny0Var = this.k0;
        if (ny0Var != null) {
            ny0Var.setTextColor(nwb.w0(nwb.G6, this.H0));
        }
        o0(nwb.w0(nwb.h5, this.H0));
    }

    public final void y0() {
        la9 la9Var = this.m1;
        la9Var.setAutoRepeat(true);
        la9Var.f(2131624170, 60, 60, null);
        la9Var.d();
    }
}
