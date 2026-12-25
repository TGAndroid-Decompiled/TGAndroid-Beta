package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class lr0 extends FrameLayout {
    public final z6c a;
    public final yg0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final tj6 h;

    public lr0(Activity activity, z6c z6cVar) {
        super(activity);
        this.a = z6cVar;
        LinearLayout m = pl4.m(activity, 0);
        m.setPadding(cn.M(16.0f), cn.M(5.0f), cn.M(8.0f), cn.M(5.0f));
        slf.b(m, 0.025f, 1.4f);
        addView(m, eff.e(-1, -1, 119));
        int i = d7c.xi;
        Drawable W = d7c.W(d7c.q1(0.1f, d7c.u0(i, z6cVar)), 0, 0);
        b8c K = f8c.K(0.1f, i);
        setBackground(W);
        f8c.j(this, W, null, K, z6cVar);
        LinearLayout m2 = pl4.m(activity, 1);
        m.addView(m2, eff.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        m2.addView(linearLayout, eff.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = d7c.A6;
        f8c.X(textView, i2, z6cVar);
        textView.setTypeface(cn.o());
        linearLayout.addView(textView, eff.p(-2, -2, 0.0f, 16));
        v28.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        f8c.X(textView2, i, z6cVar);
        slf.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(cn.M(6.33f), 0, cn.M(6.33f), 0);
        ShapeDrawable Z = d7c.Z(cn.M(9.0f), d7c.q1(0.1f, d7c.u0(i, z6cVar)));
        b8c K2 = f8c.K(0.1f, i);
        textView2.setBackground(Z);
        f8c.j(textView2, Z, K2, null, z6cVar);
        textView2.setText(uo6.M0(2131753110, null));
        linearLayout.addView(textView2, eff.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        f8c.X(textView3, i2, z6cVar);
        textView3.setTypeface(cn.o());
        m2.addView(textView3, eff.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        v28.i(textView3);
        tj6 tj6Var = new tj6(activity, null);
        this.h = tj6Var;
        tj6Var.setTextSize(1, 13.0f);
        f8c.G(tj6Var, d7c.Rc, z6cVar);
        f8c.X(tj6Var, i2, z6cVar);
        m2.addView(tj6Var, eff.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        v28.i(tj6Var);
        yg0 yg0Var = new yg0(activity);
        this.b = yg0Var;
        yg0Var.setRoundRadius(cn.M(4.0f));
        yg0Var.setVisibility(8);
        m.addView(yg0Var, eff.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(d7c.d0(5, d7c.q1(0.2f, d7c.u0(d7c.Q5, z6cVar)), -1));
        slf.a(imageView);
        imageView.setImageResource(2131232111);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        f8c.s(imageView, d7c.Oe, z6cVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new q30((byte) 1));
        imageView.setVisibility(8);
        m.addView(imageView, eff.t(32, 32, 53, 10, 3, 0, 2));
    }

    public final void a(final defpackage.wx1 r24, final defpackage.qh7 r25, defpackage.d10 r26, defpackage.vo1 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lr0.a(wx1, qh7, d10, vo1):void");
    }
}
