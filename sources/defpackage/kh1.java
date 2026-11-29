package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class kh1 extends FrameLayout {
    public final int a;
    public final wqb b;
    public final df0 c;
    public final View d;
    public final View e;
    public final ImageView f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;

    public kh1(int i, wqb wqbVar, Context context) {
        super(context);
        this.a = i;
        this.b = wqbVar;
        df0 df0Var = new df0(context);
        this.c = df0Var;
        df0Var.setRoundRadius(hm.L(46.0f));
        addView(df0Var, dve.d(46, 46.0f, 19, 13.0f, 0.0f, 13.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        int L = hm.L(11.0f);
        int i2 = brb.d6;
        Drawable K = brb.K(L, brb.v0(i2, wqbVar));
        wrb M = asb.M(i2);
        view.setBackground(K);
        asb.j(view, K, M, null, wqbVar);
        addView(view, dve.d(22, 22.0f, 19, 40.0f, 15.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.e = view2;
        int L2 = hm.L(9.665f);
        int i3 = brb.lk;
        Drawable K2 = brb.K(L2, brb.v0(i3, wqbVar));
        wrb M2 = asb.M(i3);
        view2.setBackground(K2);
        asb.j(view2, K2, M2, null, wqbVar);
        addView(view2, dve.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleX(0.6f);
        imageView.setScaleY(0.6f);
        addView(imageView, dve.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, dve.d(-1, -2.0f, 55, 66.0f, 8.66f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTypeface(hm.o());
        textView.setTextSize(1, 16.0f);
        asb.X(textView, brb.G6, wqbVar);
        op7.i(textView);
        TextView m = um8.m(linearLayout, textView, dve.t(-1, -2, 55, 6, 0, 24, 0), context);
        this.n = m;
        m.setMaxLines(1);
        m.setSingleLine(true);
        m.setEllipsize(truncateAt);
        m.setTextSize(1, 14.0f);
        asb.X(m, brb.z6, wqbVar);
        linearLayout.addView(m, dve.t(-1, -2, 55, 6, 1, 24, 0));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        asb.s(imageView2, brb.M6, wqbVar, PorterDuff.Mode.SRC_IN);
        imageView2.setImageResource(2131232065);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView2, dve.d(24, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.s) {
            canvas.drawRect(hm.L(72.0f), getHeight() - 1, getWidth(), getHeight(), brb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(58.0f), 1073741824));
    }
}
