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
    public final wie a;
    public final cg0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final kd6 h;

    public jq0(Activity activity, wie wieVar) {
        super(activity);
        this.a = wieVar;
        LinearLayout m = rh4.m(activity, 0);
        m.setPadding(nm.M(16.0f), nm.M(5.0f), nm.M(8.0f), nm.M(5.0f));
        cxh.b(m, 0.025f, 1.4f);
        addView(m, nqh.e(-1, -1, 119));
        int i = aje.xi;
        Drawable W = aje.W(aje.q1(0.1f, aje.u0(i, wieVar)), 0, 0);
        yje K = cke.K(0.1f, i);
        setBackground(W);
        cke.j(this, W, null, K, wieVar);
        LinearLayout m2 = rh4.m(activity, 1);
        m.addView(m2, nqh.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        m2.addView(linearLayout, nqh.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = aje.A6;
        cke.X(textView, i2, wieVar);
        textView.setTypeface(nm.o());
        linearLayout.addView(textView, nqh.p(-2, -2, 0.0f, 16));
        yv7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        cke.X(textView2, i, wieVar);
        cxh.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(nm.M(6.33f), 0, nm.M(6.33f), 0);
        ShapeDrawable Z = aje.Z(nm.M(9.0f), aje.q1(0.1f, aje.u0(i, wieVar)));
        yje K2 = cke.K(0.1f, i);
        textView2.setBackground(Z);
        cke.j(textView2, Z, K2, null, wieVar);
        textView2.setText(ki6.M0(2131753110, null));
        linearLayout.addView(textView2, nqh.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        cke.X(textView3, i2, wieVar);
        textView3.setTypeface(nm.o());
        m2.addView(textView3, nqh.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        yv7.i(textView3);
        kd6 kd6Var = new kd6(activity, null);
        this.h = kd6Var;
        kd6Var.setTextSize(1, 13.0f);
        cke.G(kd6Var, aje.Rc, wieVar);
        cke.X(kd6Var, i2, wieVar);
        m2.addView(kd6Var, nqh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        yv7.i(kd6Var);
        cg0 cg0Var = new cg0(activity);
        this.b = cg0Var;
        cg0Var.setRoundRadius(nm.M(4.0f));
        cg0Var.setVisibility(8);
        m.addView(cg0Var, nqh.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(aje.d0(5, aje.q1(0.2f, aje.u0(aje.Q5, wieVar)), -1));
        cxh.a(imageView);
        imageView.setImageResource(2131232111);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        cke.s(imageView, aje.Oe, wieVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new z20((byte) 1));
        imageView.setVisibility(8);
        m.addView(imageView, nqh.t(32, 32, 53, 10, 3, 0, 2));
    }

    public final void a(final defpackage.yv1 r24, final defpackage.xa7 r25, defpackage.m00 r26, defpackage.gn1 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq0.a(yv1, xa7, m00, gn1):void");
    }
}
