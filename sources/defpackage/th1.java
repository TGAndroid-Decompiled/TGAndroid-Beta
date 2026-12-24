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
public final class th1 extends FrameLayout {
    public final int a;
    public final k0c b;
    public final mf0 c;
    public final View d;
    public final View e;
    public final ImageView f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;

    public th1(int i, k0c k0cVar, Context context) {
        super(context);
        this.a = i;
        this.b = k0cVar;
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(46.0f));
        addView(mf0Var, o6f.d(46, 46.0f, 19, 13.0f, 0.0f, 13.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        int M = bm.M(11.0f);
        int i2 = p0c.X5;
        Drawable I = p0c.I(M, p0c.u0(i2, k0cVar));
        n1c M2 = r1c.M(i2);
        view.setBackground(I);
        r1c.j(view, I, M2, null, k0cVar);
        addView(view, o6f.d(22, 22.0f, 19, 40.0f, 15.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.e = view2;
        int M3 = bm.M(9.665f);
        int i3 = p0c.dk;
        Drawable I2 = p0c.I(M3, p0c.u0(i3, k0cVar));
        n1c M4 = r1c.M(i3);
        view2.setBackground(I2);
        r1c.j(view2, I2, M4, null, k0cVar);
        addView(view2, o6f.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleX(0.6f);
        imageView.setScaleY(0.6f);
        addView(imageView, o6f.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, o6f.d(-1, -2.0f, 55, 66.0f, 8.66f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 16.0f);
        r1c.X(textView, p0c.A6, k0cVar);
        xw7.i(textView);
        TextView j = nu9.j(linearLayout, textView, o6f.t(-1, -2, 55, 6, 0, 24, 0), context);
        this.n = j;
        j.setMaxLines(1);
        j.setSingleLine(true);
        j.setEllipsize(truncateAt);
        j.setTextSize(1, 14.0f);
        r1c.X(j, p0c.t6, k0cVar);
        linearLayout.addView(j, o6f.t(-1, -2, 55, 6, 1, 24, 0));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        r1c.s(imageView2, p0c.G6, k0cVar, PorterDuff.Mode.SRC_IN);
        imageView2.setImageResource(2131232073);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView2, o6f.d(24, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.s) {
            canvas.drawRect(bm.M(72.0f), getHeight() - 1, getWidth(), getHeight(), p0c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(58.0f), 1073741824));
    }
}
