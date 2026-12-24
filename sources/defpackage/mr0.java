package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class mr0 extends FrameLayout {
    public final h8c a;
    public final yg0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final vj6 h;

    public mr0(Activity activity, h8c h8cVar) {
        super(activity);
        this.a = h8cVar;
        LinearLayout m = rl4.m(activity, 0);
        m.setPadding(cn.M(16.0f), cn.M(5.0f), cn.M(8.0f), cn.M(5.0f));
        anf.b(m, 0.025f, 1.4f);
        addView(m, mgf.e(-1, -1, 119));
        int i = l8c.xi;
        Drawable W = l8c.W(l8c.q1(0.1f, l8c.u0(i, h8cVar)), 0, 0);
        j9c K = n9c.K(0.1f, i);
        setBackground(W);
        n9c.j(this, W, null, K, h8cVar);
        LinearLayout m2 = rl4.m(activity, 1);
        m.addView(m2, mgf.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        m2.addView(linearLayout, mgf.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = l8c.A6;
        n9c.X(textView, i2, h8cVar);
        textView.setTypeface(cn.o());
        linearLayout.addView(textView, mgf.p(-2, -2, 0.0f, 16));
        j38.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        n9c.X(textView2, i, h8cVar);
        anf.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(cn.M(6.33f), 0, cn.M(6.33f), 0);
        ShapeDrawable Z = l8c.Z(cn.M(9.0f), l8c.q1(0.1f, l8c.u0(i, h8cVar)));
        j9c K2 = n9c.K(0.1f, i);
        textView2.setBackground(Z);
        n9c.j(textView2, Z, K2, null, h8cVar);
        textView2.setText(xo6.M0(2131753110, null));
        linearLayout.addView(textView2, mgf.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        n9c.X(textView3, i2, h8cVar);
        textView3.setTypeface(cn.o());
        m2.addView(textView3, mgf.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        j38.i(textView3);
        vj6 vj6Var = new vj6(activity, null);
        this.h = vj6Var;
        vj6Var.setTextSize(1, 13.0f);
        n9c.G(vj6Var, l8c.Rc, h8cVar);
        n9c.X(vj6Var, i2, h8cVar);
        m2.addView(vj6Var, mgf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        j38.i(vj6Var);
        yg0 yg0Var = new yg0(activity);
        this.b = yg0Var;
        yg0Var.setRoundRadius(cn.M(4.0f));
        yg0Var.setVisibility(8);
        m.addView(yg0Var, mgf.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(l8c.d0(5, l8c.q1(0.2f, l8c.u0(l8c.Q5, h8cVar)), -1));
        anf.a(imageView);
        imageView.setImageResource(2131232111);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        n9c.s(imageView, l8c.Oe, h8cVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new q30((byte) 1));
        imageView.setVisibility(8);
        m.addView(imageView, mgf.t(32, 32, 53, 10, 3, 0, 2));
    }

    public final void a(final defpackage.yx1 r24, final defpackage.fi7 r25, defpackage.d10 r26, defpackage.xo1 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr0.a(yx1, fi7, d10, xo1):void");
    }
}
