package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class no0 extends FrameLayout {
    public final trb a;
    public final de0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final v86 h;

    public no0(Activity activity, trb trbVar) {
        super(activity);
        this.a = trbVar;
        LinearLayout l = se4.l(activity, 0);
        l.setPadding(hl.M(16.0f), hl.M(5.0f), hl.M(8.0f), hl.M(5.0f));
        c3f.b(l, 0.025f, 1.4f);
        addView(l, rwe.e(-1, -1, 119));
        int i = xrb.Fi;
        Drawable Y = xrb.Y(xrb.p1(0.1f, xrb.v0(i, trbVar)), 0, 0);
        rsb K = vsb.K(0.1f, i);
        setBackground(Y);
        vsb.j(this, Y, null, K, trbVar);
        LinearLayout l2 = se4.l(activity, 1);
        l.addView(l2, rwe.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        l2.addView(linearLayout, rwe.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = xrb.G6;
        vsb.X(textView, i2, trbVar);
        textView.setTypeface(hl.o());
        linearLayout.addView(textView, rwe.p(-2, -2, 0.0f, 16));
        lq7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        vsb.X(textView2, i, trbVar);
        c3f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(hl.M(6.33f), 0, hl.M(6.33f), 0);
        ShapeDrawable b0 = xrb.b0(hl.M(9.0f), xrb.p1(0.1f, xrb.v0(i, trbVar)));
        rsb K2 = vsb.K(0.1f, i);
        textView2.setBackground(b0);
        vsb.j(textView2, b0, K2, null, trbVar);
        textView2.setText(xd6.M0(2131753140, null));
        linearLayout.addView(textView2, rwe.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        vsb.X(textView3, i2, trbVar);
        textView3.setTypeface(hl.o());
        l2.addView(textView3, rwe.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        lq7.i(textView3);
        v86 v86Var = new v86(activity, null);
        this.h = v86Var;
        v86Var.setTextSize(1, 13.0f);
        vsb.G(v86Var, xrb.Xc, trbVar);
        vsb.X(v86Var, i2, trbVar);
        l2.addView(v86Var, rwe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        lq7.i(v86Var);
        de0 de0Var = new de0(activity);
        this.b = de0Var;
        de0Var.setRoundRadius(hl.M(4.0f));
        de0Var.setVisibility(8);
        l.addView(de0Var, rwe.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(xrb.f0(5, xrb.p1(0.2f, xrb.v0(xrb.W5, trbVar)), -1));
        c3f.a(imageView);
        imageView.setImageResource(2131232104);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        vsb.s(imageView, xrb.Ue, trbVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new x00((byte) 1));
        imageView.setVisibility(8);
        l.addView(imageView, rwe.t(32, 32, 53, 10, 3, 0, 2));
    }

    public final void a(final defpackage.cv1 r24, final defpackage.a77 r25, defpackage.my r26, defpackage.my r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.no0.a(cv1, a77, my, my):void");
    }
}
