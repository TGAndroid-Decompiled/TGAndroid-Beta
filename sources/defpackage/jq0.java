package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class jq0 extends FrameLayout {
    public final ule a;
    public final cg0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final od6 h;

    public jq0(Activity activity, ule uleVar) {
        super(activity);
        this.a = uleVar;
        LinearLayout m = sh4.m(activity, 0);
        m.setPadding(nm.M(16.0f), nm.M(5.0f), nm.M(8.0f), nm.M(5.0f));
        u0i.b(m, 0.025f, 1.4f);
        addView(m, euh.e(-1, -1, 119));
        int i = yle.xi;
        Drawable W = yle.W(yle.q1(0.1f, yle.u0(i, uleVar)), 0, 0);
        wme K = ane.K(0.1f, i);
        setBackground(W);
        ane.j(this, W, null, K, uleVar);
        LinearLayout m2 = sh4.m(activity, 1);
        m.addView(m2, euh.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        m2.addView(linearLayout, euh.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = yle.A6;
        ane.X(textView, i2, uleVar);
        textView.setTypeface(nm.o());
        linearLayout.addView(textView, euh.p(-2, -2, 0.0f, 16));
        ex7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        ane.X(textView2, i, uleVar);
        u0i.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(nm.M(6.33f), 0, nm.M(6.33f), 0);
        ShapeDrawable Z = yle.Z(nm.M(9.0f), yle.q1(0.1f, yle.u0(i, uleVar)));
        wme K2 = ane.K(0.1f, i);
        textView2.setBackground(Z);
        ane.j(textView2, Z, K2, null, uleVar);
        textView2.setText(fj6.M0(2131753110, null));
        linearLayout.addView(textView2, euh.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        ane.X(textView3, i2, uleVar);
        textView3.setTypeface(nm.o());
        m2.addView(textView3, euh.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        ex7.i(textView3);
        od6 od6Var = new od6(activity, null);
        this.h = od6Var;
        od6Var.setTextSize(1, 13.0f);
        ane.G(od6Var, yle.Rc, uleVar);
        ane.X(od6Var, i2, uleVar);
        m2.addView(od6Var, euh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        ex7.i(od6Var);
        cg0 cg0Var = new cg0(activity);
        this.b = cg0Var;
        cg0Var.setRoundRadius(nm.M(4.0f));
        cg0Var.setVisibility(8);
        m.addView(cg0Var, euh.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(yle.d0(5, yle.q1(0.2f, yle.u0(yle.Q5, uleVar)), -1));
        u0i.a(imageView);
        imageView.setImageResource(2131232111);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ane.s(imageView, yle.Oe, uleVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new z20((byte) 1));
        imageView.setVisibility(8);
        m.addView(imageView, euh.t(32, 32, 53, 10, 3, 0, 2));
    }

    public final void a(final defpackage.yv1 r24, final defpackage.dc7 r25, defpackage.m00 r26, defpackage.hn1 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq0.a(yv1, dc7, m00, hn1):void");
    }
}
