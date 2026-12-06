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
public class m59 extends qy0 {
    public final Bitmap h1;
    public final TextView i1;
    public final TextView j1;
    public final TextView k1;
    public final int l1;
    public final g99 m1;
    public boolean n1;
    public int o1;

    public m59(Context context, String str, String str2, String str3, boolean z) {
        super(1, (nvb) null, context, false);
        Bitmap bitmap;
        F();
        this.O = str;
        this.P = true;
        h51 h51Var = new h51(context, (byte) 4);
        h51Var.setScaleType(ImageView.ScaleType.FIT_XY);
        h51Var.setOutlineProvider(new mj((byte) 12));
        h51Var.setClipToOutline(true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, ul.M(16.0f), 0, 0);
        Bitmap bitmap2 = this.h1;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(q54.a, x64.M);
            hashMap.put(q54.c, 0);
            wrb wrbVar = new wrb((byte) 0);
            bitmap = wrbVar.a(str2, 768, 768, hashMap, bitmap2, 1.0f, -1, -16777216);
            this.l1 = wrbVar.e;
        } catch (Exception e) {
            if4.g(e, true);
            bitmap = null;
        }
        this.h1 = bitmap;
        h51Var.setImageBitmap(bitmap);
        ?? imageView = new ImageView(context);
        this.m1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setBackgroundColor(-1);
        r68 r68Var = new r68(this, context, h51Var);
        r68Var.addView(h51Var, n0f.c(-1.0f, -1));
        r68Var.addView((View) imageView, n0f.e(60, 60, 17));
        linearLayout.addView(r68Var, n0f.t(220, 220, 1, 30, 0, 30, 0));
        TextView textView = new TextView(context);
        this.i1 = textView;
        textView.setTextSize(1, 14.0f);
        textView.setText(str3);
        textView.setGravity(1);
        linearLayout.addView(textView, n0f.d(-1, -2.0f, 0, 40.0f, 8.0f, 40.0f, 8.0f));
        TextView textView2 = new TextView(context);
        this.j1 = textView2;
        textView2.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ul.o());
        textView2.setText(fg6.M0(2131745121, null));
        textView2.setOnClickListener(new x39(this, context, (byte) 2));
        linearLayout.addView(textView2, n0f.t(-1, 48, 80, 16, 15, 16, 3));
        if (z) {
            TextView textView3 = new TextView(context);
            this.k1 = textView3;
            textView3.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
            textView3.setGravity(17);
            textView3.setTextSize(1, 14.0f);
            textView3.setText(fg6.M0(2131745131, null));
            textView3.setOnClickListener(new x39(str2, context, (byte) 3));
            linearLayout.addView(textView3, n0f.t(-1, 48, 80, 16, 3, 16, 16));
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
            int i = svb.Hi;
            int i2 = svb.Di;
            int w0 = (svb.w0(i2, this.H0) * 17) + (svb.w0(i, this.H0) * 31);
            int i3 = svb.Fi;
            int w02 = (svb.w0(i3, this.H0) * 13) + w0;
            int i4 = svb.i6;
            int w03 = (svb.w0(i4, this.H0) * 7) + w02;
            int i5 = svb.y6;
            int w04 = (svb.w0(i5, this.H0) * 5) + w03;
            int i6 = svb.G6;
            int w05 = (svb.w0(i6, this.H0) * 3) + w04;
            int i7 = svb.h5;
            int w06 = w05 + svb.w0(i7, this.H0);
            if (this.n1 && w06 == this.o1) {
                return;
            }
            this.n1 = true;
            this.o1 = w06;
            TextView textView = this.j1;
            if (textView != null) {
                textView.setTextColor(svb.w0(i, this.H0));
                svb.H1(textView.getBackground(), svb.w0(i2, this.H0), false);
                svb.H1(textView.getBackground(), svb.w0(i3, this.H0), true);
            }
            TextView textView2 = this.k1;
            if (textView2 != null) {
                textView2.setTextColor(svb.w0(i2, this.H0));
                svb.H1(textView2.getBackground(), qo2.o(svb.w0(i2, this.H0), Math.min(255, Color.alpha(svb.w0(i4, this.H0)) << 1)), true);
            }
            TextView textView3 = this.i1;
            if (textView3 != null) {
                textView3.setTextColor(svb.w0(i5, this.H0));
            }
            iy0 iy0Var = this.k0;
            if (iy0Var != null) {
                iy0Var.setTextColor(svb.w0(i6, this.H0));
            }
            o0(svb.w0(i7, this.H0));
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void updateColors() {
        int w0 = svb.w0(svb.Hi, this.H0);
        TextView textView = this.j1;
        textView.setTextColor(w0);
        int M = ul.M(24.0f);
        int i = svb.Di;
        int w02 = svb.w0(i, this.H0);
        int w03 = svb.w0(svb.Fi, this.H0);
        textView.setBackground(svb.i0(M, M, M, M, w02, w03, w03));
        TextView textView2 = this.k1;
        if (textView2 != null) {
            textView2.setTextColor(svb.w0(i, this.H0));
            textView2.setBackground(svb.f0(qo2.o(svb.w0(i, this.H0), Math.min(255, Color.alpha(svb.w0(svb.i6, this.H0)) << 1)), 7, -1));
        }
        int i2 = svb.y6;
        int w04 = svb.w0(i2, this.H0);
        TextView textView3 = this.i1;
        textView3.setTextColor(w04);
        textView3.setTextColor(svb.w0(i2, this.H0));
        iy0 iy0Var = this.k0;
        if (iy0Var != null) {
            iy0Var.setTextColor(svb.w0(svb.G6, this.H0));
        }
        o0(svb.w0(svb.h5, this.H0));
    }

    public final void y0() {
        g99 g99Var = this.m1;
        g99Var.setAutoRepeat(true);
        g99Var.f(2131624170, 60, 60, null);
        g99Var.d();
    }
}
