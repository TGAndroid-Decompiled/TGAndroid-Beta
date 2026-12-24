package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class up0 extends FrameLayout {
    public final k0c a;
    public final mf0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final ud6 h;

    public up0(Activity activity, k0c k0cVar) {
        super(activity);
        this.a = k0cVar;
        LinearLayout k = xu2.k(activity, 0);
        k.setPadding(bm.M(16.0f), bm.M(5.0f), bm.M(8.0f), bm.M(5.0f));
        cdf.b(k, 0.025f, 1.4f);
        addView(k, o6f.e(-1, -1, 119));
        int i = p0c.xi;
        Drawable W = p0c.W(p0c.p1(0.1f, p0c.u0(i, k0cVar)), 0, 0);
        n1c K = r1c.K(0.1f, i);
        setBackground(W);
        r1c.j(this, W, null, K, k0cVar);
        LinearLayout k2 = xu2.k(activity, 1);
        k.addView(k2, o6f.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        k2.addView(linearLayout, o6f.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = p0c.A6;
        r1c.X(textView, i2, k0cVar);
        textView.setTypeface(bm.o());
        linearLayout.addView(textView, o6f.p(-2, -2, 0.0f, 16));
        xw7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        r1c.X(textView2, i, k0cVar);
        cdf.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(bm.M(6.33f), 0, bm.M(6.33f), 0);
        ShapeDrawable Z = p0c.Z(bm.M(9.0f), p0c.p1(0.1f, p0c.u0(i, k0cVar)));
        n1c K2 = r1c.K(0.1f, i);
        textView2.setBackground(Z);
        r1c.j(textView2, Z, K2, null, k0cVar);
        textView2.setText(wi6.M0(2131753142, null));
        linearLayout.addView(textView2, o6f.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        r1c.X(textView3, i2, k0cVar);
        textView3.setTypeface(bm.o());
        k2.addView(textView3, o6f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        xw7.i(textView3);
        ud6 ud6Var = new ud6(activity, null);
        this.h = ud6Var;
        ud6Var.setTextSize(1, 13.0f);
        r1c.G(ud6Var, p0c.Rc, k0cVar);
        r1c.X(ud6Var, i2, k0cVar);
        k2.addView(ud6Var, o6f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        xw7.i(ud6Var);
        mf0 mf0Var = new mf0(activity);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(4.0f));
        mf0Var.setVisibility(8);
        k.addView(mf0Var, o6f.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(p0c.d0(5, p0c.p1(0.2f, p0c.u0(p0c.Q5, k0cVar)), -1));
        cdf.a(imageView);
        imageView.setImageResource(2131232110);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        r1c.s(imageView, p0c.Oe, k0cVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new f20((byte) 1));
        imageView.setVisibility(8);
        k.addView(imageView, o6f.t(32, 32, 53, 10, 3, 0, 2));
    }

    public final void a(final defpackage.zv1 r24, final defpackage.fc7 r25, defpackage.yz r26, defpackage.an1 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.up0.a(zv1, fc7, yz, an1):void");
    }
}
