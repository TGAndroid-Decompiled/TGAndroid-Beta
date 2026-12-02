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
public class d39 extends yx0 {
    public final Bitmap h1;
    public final TextView i1;
    public final TextView j1;
    public final TextView k1;
    public final int l1;
    public final w69 m1;
    public boolean n1;
    public int o1;

    public d39(Context context, String str, String str2, String str3, boolean z) {
        super(1, (atb) null, context, false);
        Bitmap bitmap;
        G();
        this.O = str;
        this.P = true;
        p41 p41Var = new p41(context, (byte) 4);
        p41Var.setScaleType(ImageView.ScaleType.FIT_XY);
        p41Var.setOutlineProvider(new xi((byte) 12));
        p41Var.setClipToOutline(true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, gl.M(16.0f), 0, 0);
        Bitmap bitmap2 = this.h1;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(q44.a, y54.M);
            hashMap.put(q44.c, 0);
            jpb jpbVar = new jpb((byte) 0);
            bitmap = jpbVar.a(str2, 768, 768, hashMap, bitmap2, 1.0f, -1, -16777216);
            this.l1 = jpbVar.e;
        } catch (Exception e) {
            zd4.g(e, true);
            bitmap = null;
        }
        this.h1 = bitmap;
        p41Var.setImageBitmap(bitmap);
        ?? imageView = new ImageView(context);
        this.m1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setBackgroundColor(-1);
        k48 k48Var = new k48(this, context, p41Var);
        k48Var.addView(p41Var, vxe.c(-1.0f, -1));
        k48Var.addView((View) imageView, vxe.e(60, 60, 17));
        linearLayout.addView(k48Var, vxe.t(220, 220, 1, 30, 0, 30, 0));
        TextView textView = new TextView(context);
        this.i1 = textView;
        textView.setTextSize(1, 14.0f);
        textView.setText(str3);
        textView.setGravity(1);
        linearLayout.addView(textView, vxe.d(-1, -2.0f, 0, 40.0f, 8.0f, 40.0f, 8.0f));
        TextView textView2 = new TextView(context);
        this.j1 = textView2;
        textView2.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        textView2.setText(ue6.M0(2131745163, null));
        textView2.setOnClickListener(new f29(this, context, (byte) 1));
        linearLayout.addView(textView2, vxe.t(-1, 48, 80, 16, 15, 16, 3));
        if (z) {
            TextView textView3 = new TextView(context);
            this.k1 = textView3;
            textView3.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
            textView3.setGravity(17);
            textView3.setTextSize(1, 14.0f);
            textView3.setText(ue6.M0(2131745173, null));
            textView3.setOnClickListener(new f29(str2, context, (byte) 2));
            linearLayout.addView(textView3, vxe.t(-1, 48, 80, 16, 3, 16, 16));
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
            int i = etb.Ji;
            int i2 = etb.Fi;
            int v0 = (etb.v0(i2, this.H0) * 17) + (etb.v0(i, this.H0) * 31);
            int i3 = etb.Hi;
            int v02 = (etb.v0(i3, this.H0) * 13) + v0;
            int i4 = etb.i6;
            int v03 = (etb.v0(i4, this.H0) * 7) + v02;
            int i5 = etb.y6;
            int v04 = (etb.v0(i5, this.H0) * 5) + v03;
            int i6 = etb.G6;
            int v05 = (etb.v0(i6, this.H0) * 3) + v04;
            int i7 = etb.h5;
            int v06 = v05 + etb.v0(i7, this.H0);
            if (this.n1 && v06 == this.o1) {
                return;
            }
            this.n1 = true;
            this.o1 = v06;
            TextView textView = this.j1;
            if (textView != null) {
                textView.setTextColor(etb.v0(i, this.H0));
                etb.F1(textView.getBackground(), etb.v0(i2, this.H0), false);
                etb.F1(textView.getBackground(), etb.v0(i3, this.H0), true);
            }
            TextView textView2 = this.k1;
            if (textView2 != null) {
                textView2.setTextColor(etb.v0(i2, this.H0));
                etb.F1(textView2.getBackground(), yn2.o(etb.v0(i2, this.H0), Math.min(255, Color.alpha(etb.v0(i4, this.H0)) << 1)), true);
            }
            TextView textView3 = this.i1;
            if (textView3 != null) {
                textView3.setTextColor(etb.v0(i5, this.H0));
            }
            qx0 qx0Var = this.k0;
            if (qx0Var != null) {
                qx0Var.setTextColor(etb.v0(i6, this.H0));
            }
            o0(etb.v0(i7, this.H0));
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void updateColors() {
        int v0 = etb.v0(etb.Ji, this.H0);
        TextView textView = this.j1;
        textView.setTextColor(v0);
        int M = gl.M(24.0f);
        int i = etb.Fi;
        int v02 = etb.v0(i, this.H0);
        int v03 = etb.v0(etb.Hi, this.H0);
        textView.setBackground(etb.i0(M, M, M, M, v02, v03, v03));
        TextView textView2 = this.k1;
        if (textView2 != null) {
            textView2.setTextColor(etb.v0(i, this.H0));
            textView2.setBackground(etb.f0(yn2.o(etb.v0(i, this.H0), Math.min(255, Color.alpha(etb.v0(etb.i6, this.H0)) << 1)), 7, -1));
        }
        int i2 = etb.y6;
        int v04 = etb.v0(i2, this.H0);
        TextView textView3 = this.i1;
        textView3.setTextColor(v04);
        textView3.setTextColor(etb.v0(i2, this.H0));
        qx0 qx0Var = this.k0;
        if (qx0Var != null) {
            qx0Var.setTextColor(etb.v0(etb.G6, this.H0));
        }
        o0(etb.v0(etb.h5, this.H0));
    }

    public final void y0() {
        w69 w69Var = this.m1;
        w69Var.setAutoRepeat(true);
        w69Var.f(2131624169, 60, 60, null);
        w69Var.d();
    }
}
