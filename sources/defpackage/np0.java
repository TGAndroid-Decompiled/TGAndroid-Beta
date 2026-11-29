package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class np0 extends FrameLayout {
    public final wqb a;
    public final df0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final n86 h;

    public np0(Activity activity, wqb wqbVar) {
        super(activity);
        this.a = wqbVar;
        LinearLayout m = ht2.m(activity, 0);
        m.setPadding(hm.L(16.0f), hm.L(5.0f), hm.L(8.0f), hm.L(5.0f));
        s1f.b(m, 0.025f, 1.4f);
        addView(m, dve.e(-1, -1, 119));
        int i = brb.Fi;
        Drawable Y = brb.Y(brb.p1(0.1f, brb.v0(i, wqbVar)), 0, 0);
        wrb K = asb.K(0.1f, i);
        setBackground(Y);
        asb.j(this, Y, null, K, wqbVar);
        LinearLayout m2 = ht2.m(activity, 1);
        m.addView(m2, dve.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        m2.addView(linearLayout, dve.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = brb.G6;
        asb.X(textView, i2, wqbVar);
        textView.setTypeface(hm.o());
        linearLayout.addView(textView, dve.p(-2, -2, 0.0f, 16));
        op7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        asb.X(textView2, i, wqbVar);
        s1f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(hm.L(6.33f), 0, hm.L(6.33f), 0);
        ShapeDrawable b0 = brb.b0(hm.L(9.0f), brb.p1(0.1f, brb.v0(i, wqbVar)));
        wrb K2 = asb.K(0.1f, i);
        textView2.setBackground(b0);
        asb.j(textView2, b0, K2, null, wqbVar);
        textView2.setText(nd6.M0(2131753116, null));
        linearLayout.addView(textView2, dve.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        asb.X(textView3, i2, wqbVar);
        textView3.setTypeface(hm.o());
        m2.addView(textView3, dve.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        op7.i(textView3);
        n86 n86Var = new n86(activity, null);
        this.h = n86Var;
        n86Var.setTextSize(1, 13.0f);
        asb.G(n86Var, brb.Xc, wqbVar);
        asb.X(n86Var, i2, wqbVar);
        m2.addView(n86Var, dve.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        op7.i(n86Var);
        df0 df0Var = new df0(activity);
        this.b = df0Var;
        df0Var.setRoundRadius(hm.L(4.0f));
        df0Var.setVisibility(8);
        m.addView(df0Var, dve.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(brb.f0(5, brb.p1(0.2f, brb.v0(brb.W5, wqbVar)), -1));
        s1f.a(imageView);
        imageView.setImageResource(2131232102);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        asb.s(imageView, brb.Ue, wqbVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new x10((byte) 1));
        imageView.setVisibility(8);
        m.addView(imageView, dve.t(32, 32, 53, 10, 3, 0, 2));
    }

    public final void a(final defpackage.zv1 r24, final defpackage.s67 r25, defpackage.mz r26, defpackage.mz r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.np0.a(zv1, s67, mz, mz):void");
    }
}
