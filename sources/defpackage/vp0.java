package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class vp0 extends FrameLayout {
    public final iwb a;
    public final lf0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final ic6 h;

    public vp0(Activity activity, iwb iwbVar) {
        super(activity);
        this.a = iwbVar;
        LinearLayout l = lu2.l(activity, 0);
        l.setPadding(bm.M(16.0f), bm.M(5.0f), bm.M(8.0f), bm.M(5.0f));
        w7f.b(l, 0.025f, 1.4f);
        addView(l, k1f.e(-1, -1, 119));
        int i = nwb.Di;
        Drawable Y = nwb.Y(nwb.r1(0.1f, nwb.w0(i, iwbVar)), 0, 0);
        hxb K = lxb.K(0.1f, i);
        setBackground(Y);
        lxb.j(this, Y, null, K, iwbVar);
        LinearLayout l2 = lu2.l(activity, 1);
        l.addView(l2, k1f.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        l2.addView(linearLayout, k1f.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = nwb.G6;
        lxb.X(textView, i2, iwbVar);
        textView.setTypeface(bm.o());
        linearLayout.addView(textView, k1f.p(-2, -2, 0.0f, 16));
        dv7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        lxb.X(textView2, i, iwbVar);
        w7f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(bm.M(6.33f), 0, bm.M(6.33f), 0);
        ShapeDrawable b0 = nwb.b0(bm.M(9.0f), nwb.r1(0.1f, nwb.w0(i, iwbVar)));
        hxb K2 = lxb.K(0.1f, i);
        textView2.setBackground(b0);
        lxb.j(textView2, b0, K2, null, iwbVar);
        textView2.setText(kh6.M0(2131753141, null));
        linearLayout.addView(textView2, k1f.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        lxb.X(textView3, i2, iwbVar);
        textView3.setTypeface(bm.o());
        l2.addView(textView3, k1f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        dv7.i(textView3);
        ic6 ic6Var = new ic6(activity, null);
        this.h = ic6Var;
        ic6Var.setTextSize(1, 13.0f);
        lxb.G(ic6Var, nwb.Xc, iwbVar);
        lxb.X(ic6Var, i2, iwbVar);
        l2.addView(ic6Var, k1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        dv7.i(ic6Var);
        lf0 lf0Var = new lf0(activity);
        this.b = lf0Var;
        lf0Var.setRoundRadius(bm.M(4.0f));
        lf0Var.setVisibility(8);
        l.addView(lf0Var, k1f.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(nwb.f0(5, nwb.r1(0.2f, nwb.w0(nwb.W5, iwbVar)), -1));
        w7f.a(imageView);
        imageView.setImageResource(2131232106);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        lxb.s(imageView, nwb.Ue, iwbVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new g20((byte) 1));
        imageView.setVisibility(8);
        l.addView(imageView, k1f.t(32, 32, 53, 10, 3, 0, 2));
    }

    public final void a(final defpackage.kw1 r24, final defpackage.pa7 r25, defpackage.xz r26, defpackage.xz r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vp0.a(kw1, pa7, xz, xz):void");
    }
}
