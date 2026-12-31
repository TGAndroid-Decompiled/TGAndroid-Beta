package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class pbb extends FrameLayout {
    public final Paint a;
    public final ImageView b;
    public final ImageView c;
    public final xo d;
    public final xo e;
    public final ImageView f;
    public final SpannableString h;
    public final SpannableString n;

    public pbb(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        setWillNotDraw(false);
        paint.setColor(-16777216);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231134);
        imageView.setColorFilter(new PorterDuffColorFilter(-15033089, PorterDuff.Mode.SRC_IN));
        addView(imageView, g2i.d(48, 48.0f, 19, 9.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setBackground(new ug2(pm.M(20.0f), pm.M(2.4f), -15033089));
        addView(imageView2, g2i.d(48, 48.0f, 19, 9.0f, 0.0f, 0.0f, 0.0f));
        xo xoVar = new xo(context, false, false, false);
        this.d = xoVar;
        xoVar.setTextColor(-15033089);
        xoVar.setTextSize(pm.M(14.21f));
        xoVar.setTypeface(pm.o());
        xoVar.setEllipsizeByGradient(true);
        wo drawable = xoVar.getDrawable();
        Point point = pm.q;
        drawable.N = point.x;
        addView(xoVar, g2i.d(-1, 24.0f, 55, 57.0f, 2.33f, 48.0f, 0.0f));
        xo xoVar2 = new xo(context, false, false, false);
        this.e = xoVar2;
        xoVar2.setTextColor(-8355712);
        xoVar2.setTextSize(pm.M(14.21f));
        xoVar2.setEllipsizeByGradient(true);
        xoVar2.getDrawable().N = point.x;
        addView(xoVar2, g2i.d(-1, 24.0f, 55, 57.0f, 20.66f, 48.0f, 0.0f));
        int textColor = xoVar.getTextColor();
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        je6 je6Var = new je6(pm.M(200.0f), xoVar);
        je6Var.e = 0.8f;
        je6Var.a(ave.q1(0.4f, textColor), ave.q1(0.08f, textColor));
        spannableString.setSpan(je6Var, 0, spannableString.length(), 33);
        int textColor2 = xoVar2.getTextColor();
        SpannableString spannableString2 = new SpannableString("x");
        this.n = spannableString2;
        je6 je6Var2 = new je6(pm.M(140.0f), xoVar2);
        je6Var2.e = 0.8f;
        je6Var2.a(ave.q1(0.4f, textColor2), ave.q1(0.08f, textColor2));
        spannableString2.setSpan(je6Var2, 0, spannableString2.length(), 33);
        ImageView imageView3 = new ImageView(context);
        this.f = imageView3;
        imageView3.setColorFilter(new PorterDuffColorFilter(1694498815, PorterDuff.Mode.MULTIPLY));
        imageView3.setImageResource(2131231509);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(ave.d0(436207615, 1, pm.M(18.0f)));
        addView(imageView3, g2i.d(48, 48.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint paint = this.a;
        canvas.drawRect(0.0f, 0.0f, getWidth(), pm.i1(), paint);
        canvas.drawRect(0.0f, getHeight() - pm.i1(), getWidth(), getHeight(), paint);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), 1073741824));
    }
}
