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
public final class oj1 extends FrameLayout {
    public final int a;
    public final h8c b;
    public final yg0 c;
    public final View d;
    public final View e;
    public final ImageView f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;

    public oj1(int i, h8c h8cVar, Context context) {
        super(context);
        this.a = i;
        this.b = h8cVar;
        yg0 yg0Var = new yg0(context);
        this.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(46.0f));
        addView(yg0Var, mgf.d(46, 46.0f, 19, 13.0f, 0.0f, 13.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        int M = cn.M(11.0f);
        int i2 = l8c.X5;
        Drawable I = l8c.I(M, l8c.u0(i2, h8cVar));
        j9c M2 = n9c.M(i2);
        view.setBackground(I);
        n9c.j(view, I, M2, null, h8cVar);
        addView(view, mgf.d(22, 22.0f, 19, 40.0f, 15.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.e = view2;
        int M3 = cn.M(9.665f);
        int i3 = l8c.dk;
        Drawable I2 = l8c.I(M3, l8c.u0(i3, h8cVar));
        j9c M4 = n9c.M(i3);
        view2.setBackground(I2);
        n9c.j(view2, I2, M4, null, h8cVar);
        addView(view2, mgf.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleX(0.6f);
        imageView.setScaleY(0.6f);
        addView(imageView, mgf.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, mgf.d(-1, -2.0f, 55, 66.0f, 8.66f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 16.0f);
        n9c.X(textView, l8c.A6, h8cVar);
        j38.i(textView);
        TextView l = dg9.l(linearLayout, textView, mgf.t(-1, -2, 55, 6, 0, 24, 0), context);
        this.n = l;
        l.setMaxLines(1);
        l.setSingleLine(true);
        l.setEllipsize(truncateAt);
        l.setTextSize(1, 14.0f);
        n9c.X(l, l8c.t6, h8cVar);
        linearLayout.addView(l, mgf.t(-1, -2, 55, 6, 1, 24, 0));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        n9c.s(imageView2, l8c.G6, h8cVar, PorterDuff.Mode.SRC_IN);
        imageView2.setImageResource(2131232074);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView2, mgf.d(24, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.s) {
            canvas.drawRect(cn.M(72.0f), getHeight() - 1, getWidth(), getHeight(), l8c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(58.0f), 1073741824));
    }
}
