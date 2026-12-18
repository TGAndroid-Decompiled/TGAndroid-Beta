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
public final class qi1 extends FrameLayout {
    public final int a;
    public final f6c b;
    public final xf0 c;
    public final View d;
    public final View e;
    public final ImageView f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;

    public qi1(int i, f6c f6cVar, Context context) {
        super(context);
        this.a = i;
        this.b = f6cVar;
        xf0 xf0Var = new xf0(context);
        this.c = xf0Var;
        xf0Var.setRoundRadius(cm.M(46.0f));
        addView(xf0Var, zdf.d(46, 46.0f, 19, 13.0f, 0.0f, 13.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        int M = cm.M(11.0f);
        int i2 = j6c.X5;
        Drawable H = j6c.H(M, j6c.u0(i2, f6cVar));
        i7c M2 = m7c.M(i2);
        view.setBackground(H);
        m7c.j(view, H, M2, null, f6cVar);
        addView(view, zdf.d(22, 22.0f, 19, 40.0f, 15.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.e = view2;
        int M3 = cm.M(9.665f);
        int i3 = j6c.dk;
        Drawable H2 = j6c.H(M3, j6c.u0(i3, f6cVar));
        i7c M4 = m7c.M(i3);
        view2.setBackground(H2);
        m7c.j(view2, H2, M4, null, f6cVar);
        addView(view2, zdf.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleX(0.6f);
        imageView.setScaleY(0.6f);
        addView(imageView, zdf.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, zdf.d(-1, -2.0f, 55, 66.0f, 8.66f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTypeface(cm.o());
        textView.setTextSize(1, 16.0f);
        m7c.X(textView, j6c.A6, f6cVar);
        v18.i(textView);
        TextView m = wz8.m(linearLayout, textView, zdf.t(-1, -2, 55, 6, 0, 24, 0), context);
        this.n = m;
        m.setMaxLines(1);
        m.setSingleLine(true);
        m.setEllipsize(truncateAt);
        m.setTextSize(1, 14.0f);
        m7c.X(m, j6c.t6, f6cVar);
        linearLayout.addView(m, zdf.t(-1, -2, 55, 6, 1, 24, 0));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        m7c.s(imageView2, j6c.G6, f6cVar, PorterDuff.Mode.SRC_IN);
        imageView2.setImageResource(2131232073);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView2, zdf.d(24, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.s) {
            canvas.drawRect(cm.M(72.0f), getHeight() - 1, getWidth(), getHeight(), j6c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(58.0f), 1073741824));
    }
}
