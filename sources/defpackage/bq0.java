package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class bq0 extends FrameLayout {
    public final wue a;
    public final wf0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final aa6 h;

    public bq0(Activity activity, wue wueVar) {
        super(activity);
        this.a = wueVar;
        LinearLayout n = of4.n(activity, 0);
        n.setPadding(pm.M(16.0f), pm.M(5.0f), pm.M(8.0f), pm.M(5.0f));
        u8i.b(n, 0.025f, 1.4f);
        addView(n, g2i.e(-1, -1, 119));
        int i = ave.xi;
        Drawable W = ave.W(ave.q1(0.1f, ave.u0(i, wueVar)), 0, 0);
        xve K = bwe.K(0.1f, i);
        setBackground(W);
        bwe.j(this, W, null, K, wueVar);
        LinearLayout n2 = of4.n(activity, 1);
        n.addView(n2, g2i.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        n2.addView(linearLayout, g2i.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = ave.A6;
        bwe.X(textView, i2, wueVar);
        textView.setTypeface(pm.o());
        linearLayout.addView(textView, g2i.p(-2, -2, 0.0f, 16));
        ws7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        bwe.X(textView2, i, wueVar);
        u8i.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(pm.M(6.33f), 0, pm.M(6.33f), 0);
        ShapeDrawable Z = ave.Z(pm.M(9.0f), ave.q1(0.1f, ave.u0(i, wueVar)));
        xve K2 = bwe.K(0.1f, i);
        textView2.setBackground(Z);
        bwe.j(textView2, Z, K2, null, wueVar);
        textView2.setText(rf6.M0(2131753110, null));
        linearLayout.addView(textView2, g2i.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        bwe.X(textView3, i2, wueVar);
        textView3.setTypeface(pm.o());
        n2.addView(textView3, g2i.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        ws7.i(textView3);
        aa6 aa6Var = new aa6(activity, null);
        this.h = aa6Var;
        aa6Var.setTextSize(1, 13.0f);
        bwe.G(aa6Var, ave.Rc, wueVar);
        bwe.X(aa6Var, i2, wueVar);
        n2.addView(aa6Var, g2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        ws7.i(aa6Var);
        wf0 wf0Var = new wf0(activity);
        this.b = wf0Var;
        wf0Var.setRoundRadius(pm.M(4.0f));
        wf0Var.setVisibility(8);
        n.addView(wf0Var, g2i.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(ave.d0(5, ave.q1(0.2f, ave.u0(ave.Q5, wueVar)), -1));
        u8i.a(imageView);
        imageView.setImageResource(2131232111);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        bwe.s(imageView, ave.Oe, wueVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new u20((byte) 1));
        imageView.setVisibility(8);
        n.addView(imageView, g2i.t(32, 32, 53, 10, 3, 0, 2));
    }

    public final void a(final defpackage.wu1 r24, final defpackage.z77 r25, defpackage.i00 r26, defpackage.om1 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bq0.a(wu1, z77, i00, om1):void");
    }
}
