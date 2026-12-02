package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class kp0 extends FrameLayout {
    public final stb a;
    public final af0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final na6 h;

    public kp0(Activity activity, stb stbVar) {
        super(activity);
        this.a = stbVar;
        LinearLayout m = wt2.m(activity, 0);
        m.setPadding(ol.M(16.0f), ol.M(5.0f), ol.M(8.0f), ol.M(5.0f));
        e5f.b(m, 0.025f, 1.4f);
        addView(m, tye.e(-1, -1, 119));
        int i = xtb.Fi;
        Drawable Y = xtb.Y(xtb.p1(0.1f, xtb.v0(i, stbVar)), 0, 0);
        rub K = vub.K(0.1f, i);
        setBackground(Y);
        vub.j(this, Y, null, K, stbVar);
        LinearLayout m2 = wt2.m(activity, 1);
        m.addView(m2, tye.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        m2.addView(linearLayout, tye.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = xtb.G6;
        vub.X(textView, i2, stbVar);
        textView.setTypeface(ol.o());
        linearLayout.addView(textView, tye.p(-2, -2, 0.0f, 16));
        es7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        vub.X(textView2, i, stbVar);
        e5f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(ol.M(6.33f), 0, ol.M(6.33f), 0);
        ShapeDrawable b0 = xtb.b0(ol.M(9.0f), xtb.p1(0.1f, xtb.v0(i, stbVar)));
        rub K2 = vub.K(0.1f, i);
        textView2.setBackground(b0);
        vub.j(textView2, b0, K2, null, stbVar);
        textView2.setText(pf6.M0(2131753140, null));
        linearLayout.addView(textView2, tye.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        vub.X(textView3, i2, stbVar);
        textView3.setTypeface(ol.o());
        m2.addView(textView3, tye.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        es7.i(textView3);
        na6 na6Var = new na6(activity, null);
        this.h = na6Var;
        na6Var.setTextSize(1, 13.0f);
        vub.G(na6Var, xtb.Xc, stbVar);
        vub.X(na6Var, i2, stbVar);
        m2.addView(na6Var, tye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        es7.i(na6Var);
        af0 af0Var = new af0(activity);
        this.b = af0Var;
        af0Var.setRoundRadius(ol.M(4.0f));
        af0Var.setVisibility(8);
        m.addView(af0Var, tye.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(xtb.f0(5, xtb.p1(0.2f, xtb.v0(xtb.W5, stbVar)), -1));
        e5f.a(imageView);
        imageView.setImageResource(2131232104);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        vub.s(imageView, xtb.Ue, stbVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new v10((byte) 1));
        imageView.setVisibility(8);
        m.addView(imageView, tye.t(32, 32, 53, 10, 3, 0, 2));
    }

    public final void a(final defpackage.bw1 r24, final defpackage.t87 r25, defpackage.lz r26, defpackage.lz r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kp0.a(bw1, t87, lz, lz):void");
    }
}
