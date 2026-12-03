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
    public final rtb a;
    public final af0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final ma6 h;

    public kp0(Activity activity, rtb rtbVar) {
        super(activity);
        this.a = rtbVar;
        LinearLayout m = wt2.m(activity, 0);
        m.setPadding(ol.M(16.0f), ol.M(5.0f), ol.M(8.0f), ol.M(5.0f));
        d5f.b(m, 0.025f, 1.4f);
        addView(m, sye.e(-1, -1, 119));
        int i = wtb.Fi;
        Drawable Y = wtb.Y(wtb.p1(0.1f, wtb.v0(i, rtbVar)), 0, 0);
        qub K = uub.K(0.1f, i);
        setBackground(Y);
        uub.j(this, Y, null, K, rtbVar);
        LinearLayout m2 = wt2.m(activity, 1);
        m.addView(m2, sye.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        m2.addView(linearLayout, sye.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = wtb.G6;
        uub.X(textView, i2, rtbVar);
        textView.setTypeface(ol.o());
        linearLayout.addView(textView, sye.p(-2, -2, 0.0f, 16));
        ds7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        uub.X(textView2, i, rtbVar);
        d5f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(ol.M(6.33f), 0, ol.M(6.33f), 0);
        ShapeDrawable b0 = wtb.b0(ol.M(9.0f), wtb.p1(0.1f, wtb.v0(i, rtbVar)));
        qub K2 = uub.K(0.1f, i);
        textView2.setBackground(b0);
        uub.j(textView2, b0, K2, null, rtbVar);
        textView2.setText(of6.M0(2131753140, null));
        linearLayout.addView(textView2, sye.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        uub.X(textView3, i2, rtbVar);
        textView3.setTypeface(ol.o());
        m2.addView(textView3, sye.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        ds7.i(textView3);
        ma6 ma6Var = new ma6(activity, null);
        this.h = ma6Var;
        ma6Var.setTextSize(1, 13.0f);
        uub.G(ma6Var, wtb.Xc, rtbVar);
        uub.X(ma6Var, i2, rtbVar);
        m2.addView(ma6Var, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        ds7.i(ma6Var);
        af0 af0Var = new af0(activity);
        this.b = af0Var;
        af0Var.setRoundRadius(ol.M(4.0f));
        af0Var.setVisibility(8);
        m.addView(af0Var, sye.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(wtb.f0(5, wtb.p1(0.2f, wtb.v0(wtb.W5, rtbVar)), -1));
        d5f.a(imageView);
        imageView.setImageResource(2131232104);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        uub.s(imageView, wtb.Ue, rtbVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new v10((byte) 1));
        imageView.setVisibility(8);
        m.addView(imageView, sye.t(32, 32, 53, 10, 3, 0, 2));
    }

    public final void a(final defpackage.bw1 r24, final defpackage.s87 r25, defpackage.lz r26, defpackage.lz r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kp0.a(bw1, s87, lz, lz):void");
    }
}
