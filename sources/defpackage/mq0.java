package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class mq0 extends FrameLayout {
    public final f6c a;
    public final xf0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final mi6 h;

    public mq0(Activity activity, f6c f6cVar) {
        super(activity);
        this.a = f6cVar;
        LinearLayout m = nk4.m(activity, 0);
        m.setPadding(cm.M(16.0f), cm.M(5.0f), cm.M(8.0f), cm.M(5.0f));
        nkf.b(m, 0.025f, 1.4f);
        addView(m, zdf.e(-1, -1, 119));
        int i = j6c.xi;
        Drawable V = j6c.V(j6c.p1(0.1f, j6c.u0(i, f6cVar)), 0, 0);
        i7c K = m7c.K(0.1f, i);
        setBackground(V);
        m7c.j(this, V, null, K, f6cVar);
        LinearLayout m2 = nk4.m(activity, 1);
        m.addView(m2, zdf.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        m2.addView(linearLayout, zdf.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = j6c.A6;
        m7c.X(textView, i2, f6cVar);
        textView.setTypeface(cm.o());
        linearLayout.addView(textView, zdf.p(-2, -2, 0.0f, 16));
        v18.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        m7c.X(textView2, i, f6cVar);
        nkf.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(cm.M(6.33f), 0, cm.M(6.33f), 0);
        ShapeDrawable Y = j6c.Y(cm.M(9.0f), j6c.p1(0.1f, j6c.u0(i, f6cVar)));
        i7c K2 = m7c.K(0.1f, i);
        textView2.setBackground(Y);
        m7c.j(textView2, Y, K2, null, f6cVar);
        textView2.setText(on6.M0(2131753142, null));
        linearLayout.addView(textView2, zdf.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        m7c.X(textView3, i2, f6cVar);
        textView3.setTypeface(cm.o());
        m2.addView(textView3, zdf.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        v18.i(textView3);
        mi6 mi6Var = new mi6(activity, null);
        this.h = mi6Var;
        mi6Var.setTextSize(1, 13.0f);
        m7c.G(mi6Var, j6c.Rc, f6cVar);
        m7c.X(mi6Var, i2, f6cVar);
        m2.addView(mi6Var, zdf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        v18.i(mi6Var);
        xf0 xf0Var = new xf0(activity);
        this.b = xf0Var;
        xf0Var.setRoundRadius(cm.M(4.0f));
        xf0Var.setVisibility(8);
        m.addView(xf0Var, zdf.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(j6c.c0(5, j6c.p1(0.2f, j6c.u0(j6c.Q5, f6cVar)), -1));
        nkf.a(imageView);
        imageView.setImageResource(2131232110);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        m7c.s(imageView, j6c.Oe, f6cVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new p20((byte) 1));
        imageView.setVisibility(8);
        m.addView(imageView, zdf.t(32, 32, 53, 10, 3, 0, 2));
    }

    public final void a(final defpackage.zw1 r24, final defpackage.ug7 r25, defpackage.d00 r26, defpackage.d00 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq0.a(zw1, ug7, d00, d00):void");
    }
}
