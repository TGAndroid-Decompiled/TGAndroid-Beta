package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class lp0 extends FrameLayout {
    public final stb a;
    public final bf0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final oa6 h;

    public lp0(Activity activity, stb stbVar) {
        super(activity);
        this.a = stbVar;
        LinearLayout l = zt2.l(activity, 0);
        l.setPadding(pl.M(16.0f), pl.M(5.0f), pl.M(8.0f), pl.M(5.0f));
        d5f.b(l, 0.025f, 1.4f);
        addView(l, sye.e(-1, -1, 119));
        int i = wtb.Fi;
        Drawable Y = wtb.Y(wtb.p1(0.1f, wtb.v0(i, stbVar)), 0, 0);
        qub K = uub.K(0.1f, i);
        setBackground(Y);
        uub.j(this, Y, null, K, stbVar);
        LinearLayout l2 = zt2.l(activity, 1);
        l.addView(l2, sye.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        l2.addView(linearLayout, sye.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = wtb.G6;
        uub.X(textView, i2, stbVar);
        textView.setTypeface(pl.o());
        linearLayout.addView(textView, sye.p(-2, -2, 0.0f, 16));
        es7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        uub.X(textView2, i, stbVar);
        d5f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(pl.M(6.33f), 0, pl.M(6.33f), 0);
        ShapeDrawable b0 = wtb.b0(pl.M(9.0f), wtb.p1(0.1f, wtb.v0(i, stbVar)));
        qub K2 = uub.K(0.1f, i);
        textView2.setBackground(b0);
        uub.j(textView2, b0, K2, null, stbVar);
        textView2.setText(qf6.M0(2131753140, null));
        linearLayout.addView(textView2, sye.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        uub.X(textView3, i2, stbVar);
        textView3.setTypeface(pl.o());
        l2.addView(textView3, sye.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        es7.i(textView3);
        oa6 oa6Var = new oa6(activity, null);
        this.h = oa6Var;
        oa6Var.setTextSize(1, 13.0f);
        uub.G(oa6Var, wtb.Xc, stbVar);
        uub.X(oa6Var, i2, stbVar);
        l2.addView(oa6Var, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        es7.i(oa6Var);
        bf0 bf0Var = new bf0(activity);
        this.b = bf0Var;
        bf0Var.setRoundRadius(pl.M(4.0f));
        bf0Var.setVisibility(8);
        l.addView(bf0Var, sye.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(wtb.f0(5, wtb.p1(0.2f, wtb.v0(wtb.W5, stbVar)), -1));
        d5f.a(imageView);
        imageView.setImageResource(2131232104);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        uub.s(imageView, wtb.Ue, stbVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new w10((byte) 1));
        imageView.setVisibility(8);
        l.addView(imageView, sye.t(32, 32, 53, 10, 3, 0, 2));
    }

    public final void a(final defpackage.cw1 r24, final defpackage.u87 r25, defpackage.mz r26, defpackage.mz r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lp0.a(cw1, u87, mz, mz):void");
    }
}
