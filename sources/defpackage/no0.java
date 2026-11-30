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
    public final kqb a;
    public final de0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final s76 h;

    public no0(Activity activity, kqb kqbVar) {
        super(activity);
        this.a = kqbVar;
        LinearLayout m = ks2.m(activity, 0);
        m.setPadding(gl.M(16.0f), gl.M(5.0f), gl.M(8.0f), gl.M(5.0f));
        g1f.b(m, 0.025f, 1.4f);
        addView(m, que.e(-1, -1, 119));
        int i = pqb.Fi;
        Drawable Y = pqb.Y(pqb.p1(0.1f, pqb.v0(i, kqbVar)), 0, 0);
        jrb K = nrb.K(0.1f, i);
        setBackground(Y);
        nrb.j(this, Y, null, K, kqbVar);
        LinearLayout m2 = ks2.m(activity, 1);
        m.addView(m2, que.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        m2.addView(linearLayout, que.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = pqb.G6;
        nrb.X(textView, i2, kqbVar);
        textView.setTypeface(gl.o());
        linearLayout.addView(textView, que.p(-2, -2, 0.0f, 16));
        ep7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        nrb.X(textView2, i, kqbVar);
        g1f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(gl.M(6.33f), 0, gl.M(6.33f), 0);
        ShapeDrawable b0 = pqb.b0(gl.M(9.0f), pqb.p1(0.1f, pqb.v0(i, kqbVar)));
        jrb K2 = nrb.K(0.1f, i);
        textView2.setBackground(b0);
        nrb.j(textView2, b0, K2, null, kqbVar);
        textView2.setText(sc6.M0(2131753140, null));
        linearLayout.addView(textView2, que.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        nrb.X(textView3, i2, kqbVar);
        textView3.setTypeface(gl.o());
        m2.addView(textView3, que.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        ep7.i(textView3);
        s76 s76Var = new s76(activity, null);
        this.h = s76Var;
        s76Var.setTextSize(1, 13.0f);
        nrb.G(s76Var, pqb.Xc, kqbVar);
        nrb.X(s76Var, i2, kqbVar);
        m2.addView(s76Var, que.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        ep7.i(s76Var);
        de0 de0Var = new de0(activity);
        this.b = de0Var;
        de0Var.setRoundRadius(gl.M(4.0f));
        de0Var.setVisibility(8);
        m.addView(de0Var, que.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(pqb.f0(5, pqb.p1(0.2f, pqb.v0(pqb.W5, kqbVar)), -1));
        g1f.a(imageView);
        imageView.setImageResource(2131232104);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        nrb.s(imageView, pqb.Ue, kqbVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new x00((byte) 1));
        imageView.setVisibility(8);
        m.addView(imageView, que.t(32, 32, 53, 10, 3, 0, 2));
    }

    public final void a(final defpackage.cv1 r24, final defpackage.y57 r25, defpackage.my r26, defpackage.my r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.no0.a(cv1, y57, my, my):void");
    }
}
