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
    public final hvb a;
    public final bf0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final ya6 h;

    public lp0(Activity activity, hvb hvbVar) {
        super(activity);
        this.a = hvbVar;
        LinearLayout l = tg4.l(activity, 0);
        l.setPadding(pl.M(16.0f), pl.M(5.0f), pl.M(8.0f), pl.M(5.0f));
        x6f.b(l, 0.025f, 1.4f);
        addView(l, j0f.e(-1, -1, 119));
        int i = lvb.Fi;
        Drawable Y = lvb.Y(lvb.p1(0.1f, lvb.v0(i, hvbVar)), 0, 0);
        fwb K = jwb.K(0.1f, i);
        setBackground(Y);
        jwb.j(this, Y, null, K, hvbVar);
        LinearLayout l2 = tg4.l(activity, 1);
        l.addView(l2, j0f.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        l2.addView(linearLayout, j0f.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = lvb.G6;
        jwb.X(textView, i2, hvbVar);
        textView.setTypeface(pl.o());
        linearLayout.addView(textView, j0f.p(-2, -2, 0.0f, 16));
        rt7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        jwb.X(textView2, i, hvbVar);
        x6f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(pl.M(6.33f), 0, pl.M(6.33f), 0);
        ShapeDrawable b0 = lvb.b0(pl.M(9.0f), lvb.p1(0.1f, lvb.v0(i, hvbVar)));
        fwb K2 = jwb.K(0.1f, i);
        textView2.setBackground(b0);
        jwb.j(textView2, b0, K2, null, hvbVar);
        textView2.setText(ag6.M0(2131753140, null));
        linearLayout.addView(textView2, j0f.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        jwb.X(textView3, i2, hvbVar);
        textView3.setTypeface(pl.o());
        l2.addView(textView3, j0f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        rt7.i(textView3);
        ya6 ya6Var = new ya6(activity, null);
        this.h = ya6Var;
        ya6Var.setTextSize(1, 13.0f);
        jwb.G(ya6Var, lvb.Xc, hvbVar);
        jwb.X(ya6Var, i2, hvbVar);
        l2.addView(ya6Var, j0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        rt7.i(ya6Var);
        bf0 bf0Var = new bf0(activity);
        this.b = bf0Var;
        bf0Var.setRoundRadius(pl.M(4.0f));
        bf0Var.setVisibility(8);
        l.addView(bf0Var, j0f.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(lvb.f0(5, lvb.p1(0.2f, lvb.v0(lvb.W5, hvbVar)), -1));
        x6f.a(imageView);
        imageView.setImageResource(2131232104);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        jwb.s(imageView, lvb.Ue, hvbVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new w10((byte) 1));
        imageView.setVisibility(8);
        l.addView(imageView, j0f.t(32, 32, 53, 10, 3, 0, 2));
    }

    public final void a(final defpackage.bw1 r24, final defpackage.e97 r25, defpackage.mz r26, defpackage.mz r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lp0.a(bw1, e97, mz, mz):void");
    }
}
