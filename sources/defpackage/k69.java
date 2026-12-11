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
public class k69 extends vy0 {
    public final Bitmap h1;
    public final TextView i1;
    public final TextView j1;
    public final TextView k1;
    public final int l1;
    public final ca9 m1;
    public boolean n1;
    public int o1;

    public k69(Context context, String str, String str2, String str3, boolean z) {
        super(1, (ewb) null, context, false);
        Bitmap bitmap;
        F();
        this.O = str;
        this.P = true;
        m51 m51Var = new m51(context, (byte) 4);
        m51Var.setScaleType(ImageView.ScaleType.FIT_XY);
        m51Var.setOutlineProvider(new rj((byte) 12));
        m51Var.setClipToOutline(true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, am.M(16.0f), 0, 0);
        Bitmap bitmap2 = this.h1;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(s54.a, a74.M);
            hashMap.put(s54.c, 0);
            nsb nsbVar = new nsb((byte) 0);
            bitmap = nsbVar.a(str2, 768, 768, hashMap, bitmap2, 1.0f, -1, -16777216);
            this.l1 = nsbVar.e;
        } catch (Exception e) {
            lf4.g(e, true);
            bitmap = null;
        }
        this.h1 = bitmap;
        m51Var.setImageBitmap(bitmap);
        ?? imageView = new ImageView(context);
        this.m1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setBackgroundColor(-1);
        l78 l78Var = new l78(this, context, m51Var);
        l78Var.addView(m51Var, b1f.c(-1.0f, -1));
        l78Var.addView((View) imageView, b1f.e(60, 60, 17));
        linearLayout.addView(l78Var, b1f.t(220, 220, 1, 30, 0, 30, 0));
        TextView textView = new TextView(context);
        this.i1 = textView;
        textView.setTextSize(1, 14.0f);
        textView.setText(str3);
        textView.setGravity(1);
        linearLayout.addView(textView, b1f.d(-1, -2.0f, 0, 40.0f, 8.0f, 40.0f, 8.0f));
        TextView textView2 = new TextView(context);
        this.j1 = textView2;
        textView2.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(am.o());
        textView2.setText(jh6.M0(2131745098, null));
        textView2.setOnClickListener(new gx8(this, context, (byte) 4));
        linearLayout.addView(textView2, b1f.t(-1, 48, 80, 16, 15, 16, 3));
        if (z) {
            TextView textView3 = new TextView(context);
            this.k1 = textView3;
            textView3.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
            textView3.setGravity(17);
            textView3.setTextSize(1, 14.0f);
            textView3.setText(jh6.M0(2131745108, null));
            textView3.setOnClickListener(new gx8(str2, context, (byte) 5));
            linearLayout.addView(textView3, b1f.t(-1, 48, 80, 16, 3, 16, 16));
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
            int i = jwb.Hi;
            int i2 = jwb.Di;
            int w0 = (jwb.w0(i2, this.H0) * 17) + (jwb.w0(i, this.H0) * 31);
            int i3 = jwb.Fi;
            int w02 = (jwb.w0(i3, this.H0) * 13) + w0;
            int i4 = jwb.i6;
            int w03 = (jwb.w0(i4, this.H0) * 7) + w02;
            int i5 = jwb.y6;
            int w04 = (jwb.w0(i5, this.H0) * 5) + w03;
            int i6 = jwb.G6;
            int w05 = (jwb.w0(i6, this.H0) * 3) + w04;
            int i7 = jwb.h5;
            int w06 = w05 + jwb.w0(i7, this.H0);
            if (this.n1 && w06 == this.o1) {
                return;
            }
            this.n1 = true;
            this.o1 = w06;
            TextView textView = this.j1;
            if (textView != null) {
                textView.setTextColor(jwb.w0(i, this.H0));
                jwb.H1(textView.getBackground(), jwb.w0(i2, this.H0), false);
                jwb.H1(textView.getBackground(), jwb.w0(i3, this.H0), true);
            }
            TextView textView2 = this.k1;
            if (textView2 != null) {
                textView2.setTextColor(jwb.w0(i2, this.H0));
                jwb.H1(textView2.getBackground(), vo2.o(jwb.w0(i2, this.H0), Math.min(255, Color.alpha(jwb.w0(i4, this.H0)) << 1)), true);
            }
            TextView textView3 = this.i1;
            if (textView3 != null) {
                textView3.setTextColor(jwb.w0(i5, this.H0));
            }
            ny0 ny0Var = this.k0;
            if (ny0Var != null) {
                ny0Var.setTextColor(jwb.w0(i6, this.H0));
            }
            o0(jwb.w0(i7, this.H0));
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void updateColors() {
        int w0 = jwb.w0(jwb.Hi, this.H0);
        TextView textView = this.j1;
        textView.setTextColor(w0);
        int M = am.M(24.0f);
        int i = jwb.Di;
        int w02 = jwb.w0(i, this.H0);
        int w03 = jwb.w0(jwb.Fi, this.H0);
        textView.setBackground(jwb.i0(M, M, M, M, w02, w03, w03));
        TextView textView2 = this.k1;
        if (textView2 != null) {
            textView2.setTextColor(jwb.w0(i, this.H0));
            textView2.setBackground(jwb.f0(vo2.o(jwb.w0(i, this.H0), Math.min(255, Color.alpha(jwb.w0(jwb.i6, this.H0)) << 1)), 7, -1));
        }
        int i2 = jwb.y6;
        int w04 = jwb.w0(i2, this.H0);
        TextView textView3 = this.i1;
        textView3.setTextColor(w04);
        textView3.setTextColor(jwb.w0(i2, this.H0));
        ny0 ny0Var = this.k0;
        if (ny0Var != null) {
            ny0Var.setTextColor(jwb.w0(jwb.G6, this.H0));
        }
        o0(jwb.w0(jwb.h5, this.H0));
    }

    public final void y0() {
        ca9 ca9Var = this.m1;
        ca9Var.setAutoRepeat(true);
        ca9Var.f(2131624170, 60, 60, null);
        ca9Var.d();
    }
}
