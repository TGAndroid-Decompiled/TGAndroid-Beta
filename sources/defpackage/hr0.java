package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class hr0 extends FrameLayout {
    public final krd a;
    public final vg0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final pj6 h;

    public hr0(Activity activity, krd krdVar) {
        super(activity);
        this.a = krdVar;
        LinearLayout m = kl4.m(activity, 0);
        m.setPadding(an.M(16.0f), an.M(5.0f), an.M(8.0f), an.M(5.0f));
        m6h.b(m, 0.025f, 1.4f);
        addView(m, tzg.e(-1, -1, 119));
        int i = ord.xi;
        Drawable W = ord.W(ord.q1(0.1f, ord.u0(i, krdVar)), 0, 0);
        msd K = qsd.K(0.1f, i);
        setBackground(W);
        qsd.j(this, W, null, K, krdVar);
        LinearLayout m2 = kl4.m(activity, 1);
        m.addView(m2, tzg.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        m2.addView(linearLayout, tzg.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = ord.A6;
        qsd.X(textView, i2, krdVar);
        textView.setTypeface(an.o());
        linearLayout.addView(textView, tzg.p(-2, -2, 0.0f, 16));
        e38.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        qsd.X(textView2, i, krdVar);
        m6h.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(an.M(6.33f), 0, an.M(6.33f), 0);
        ShapeDrawable Z = ord.Z(an.M(9.0f), ord.q1(0.1f, ord.u0(i, krdVar)));
        msd K2 = qsd.K(0.1f, i);
        textView2.setBackground(Z);
        qsd.j(textView2, Z, K2, null, krdVar);
        textView2.setText(qo6.M0(2131753110, null));
        linearLayout.addView(textView2, tzg.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        qsd.X(textView3, i2, krdVar);
        textView3.setTypeface(an.o());
        m2.addView(textView3, tzg.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        e38.i(textView3);
        pj6 pj6Var = new pj6(activity, null);
        this.h = pj6Var;
        pj6Var.setTextSize(1, 13.0f);
        qsd.G(pj6Var, ord.Rc, krdVar);
        qsd.X(pj6Var, i2, krdVar);
        m2.addView(pj6Var, tzg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        e38.i(pj6Var);
        vg0 vg0Var = new vg0(activity);
        this.b = vg0Var;
        vg0Var.setRoundRadius(an.M(4.0f));
        vg0Var.setVisibility(8);
        m.addView(vg0Var, tzg.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(ord.d0(5, ord.q1(0.2f, ord.u0(ord.Q5, krdVar)), -1));
        m6h.a(imageView);
        imageView.setImageResource(2131232111);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        qsd.s(imageView, ord.Oe, krdVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new o30((byte) 1));
        imageView.setVisibility(8);
        m.addView(imageView, tzg.t(32, 32, 53, 10, 3, 0, 2));
    }

    public final void a(final defpackage.rx1 r24, final defpackage.vh7 r25, defpackage.b10 r26, defpackage.ro1 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hr0.a(rx1, vh7, b10, ro1):void");
    }
}
