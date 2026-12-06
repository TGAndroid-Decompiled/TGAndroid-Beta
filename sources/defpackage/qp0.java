package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class qp0 extends FrameLayout {
    public final nvb a;
    public final gf0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final db6 h;

    public qp0(Activity activity, nvb nvbVar) {
        super(activity);
        this.a = nvbVar;
        LinearLayout l = gu2.l(activity, 0);
        l.setPadding(ul.M(16.0f), ul.M(5.0f), ul.M(8.0f), ul.M(5.0f));
        b7f.b(l, 0.025f, 1.4f);
        addView(l, n0f.e(-1, -1, 119));
        int i = svb.Di;
        Drawable Y = svb.Y(svb.r1(0.1f, svb.w0(i, nvbVar)), 0, 0);
        mwb K = qwb.K(0.1f, i);
        setBackground(Y);
        qwb.j(this, Y, null, K, nvbVar);
        LinearLayout l2 = gu2.l(activity, 1);
        l.addView(l2, n0f.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        l2.addView(linearLayout, n0f.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = svb.G6;
        qwb.X(textView, i2, nvbVar);
        textView.setTypeface(ul.o());
        linearLayout.addView(textView, n0f.p(-2, -2, 0.0f, 16));
        yt7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        qwb.X(textView2, i, nvbVar);
        b7f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(ul.M(6.33f), 0, ul.M(6.33f), 0);
        ShapeDrawable b0 = svb.b0(ul.M(9.0f), svb.r1(0.1f, svb.w0(i, nvbVar)));
        mwb K2 = qwb.K(0.1f, i);
        textView2.setBackground(b0);
        qwb.j(textView2, b0, K2, null, nvbVar);
        textView2.setText(fg6.M0(2131753141, null));
        linearLayout.addView(textView2, n0f.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        qwb.X(textView3, i2, nvbVar);
        textView3.setTypeface(ul.o());
        l2.addView(textView3, n0f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        yt7.i(textView3);
        db6 db6Var = new db6(activity, null);
        this.h = db6Var;
        db6Var.setTextSize(1, 13.0f);
        qwb.G(db6Var, svb.Xc, nvbVar);
        qwb.X(db6Var, i2, nvbVar);
        l2.addView(db6Var, n0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        yt7.i(db6Var);
        gf0 gf0Var = new gf0(activity);
        this.b = gf0Var;
        gf0Var.setRoundRadius(ul.M(4.0f));
        gf0Var.setVisibility(8);
        l.addView(gf0Var, n0f.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(svb.f0(5, svb.r1(0.2f, svb.w0(svb.W5, nvbVar)), -1));
        b7f.a(imageView);
        imageView.setImageResource(2131232104);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        qwb.s(imageView, svb.Ue, nvbVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new b20((byte) 1));
        imageView.setVisibility(8);
        l.addView(imageView, n0f.t(32, 32, 53, 10, 3, 0, 2));
    }

    public final void a(final defpackage.gw1 r24, final defpackage.k97 r25, defpackage.rz r26, defpackage.rz r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qp0.a(gw1, k97, rz, rz):void");
    }
}
