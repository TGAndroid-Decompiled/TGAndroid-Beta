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
public final class leb extends FrameLayout {
    public final Paint a;
    public final ImageView b;
    public final ImageView c;
    public final un d;
    public final un e;
    public final ImageView f;
    public final SpannableString h;
    public final SpannableString n;

    public leb(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        setWillNotDraw(false);
        paint.setColor(-16777216);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231133);
        imageView.setColorFilter(new PorterDuffColorFilter(-15033089, PorterDuff.Mode.SRC_IN));
        addView(imageView, tye.d(48, 48.0f, 19, 9.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setBackground(new ai2(ol.M(20.0f), ol.M(2.4f), -15033089));
        addView(imageView2, tye.d(48, 48.0f, 19, 9.0f, 0.0f, 0.0f, 0.0f));
        un unVar = new un(context, false, false, false);
        this.d = unVar;
        unVar.setTextColor(-15033089);
        unVar.setTextSize(ol.M(14.21f));
        unVar.setTypeface(ol.o());
        unVar.setEllipsizeByGradient(true);
        tn drawable = unVar.getDrawable();
        Point point = ol.q;
        drawable.N = point.x;
        addView(unVar, tye.d(-1, 24.0f, 55, 57.0f, 2.33f, 48.0f, 0.0f));
        un unVar2 = new un(context, false, false, false);
        this.e = unVar2;
        unVar2.setTextColor(-8355712);
        unVar2.setTextSize(ol.M(14.21f));
        unVar2.setEllipsizeByGradient(true);
        unVar2.getDrawable().N = point.x;
        addView(unVar2, tye.d(-1, 24.0f, 55, 57.0f, 20.66f, 48.0f, 0.0f));
        int textColor = unVar.getTextColor();
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        ye6 ye6Var = new ye6(ol.M(200.0f), unVar);
        ye6Var.e = 0.8f;
        ye6Var.a(xtb.p1(0.4f, textColor), xtb.p1(0.08f, textColor));
        spannableString.setSpan(ye6Var, 0, spannableString.length(), 33);
        int textColor2 = unVar2.getTextColor();
        SpannableString spannableString2 = new SpannableString("x");
        this.n = spannableString2;
        ye6 ye6Var2 = new ye6(ol.M(140.0f), unVar2);
        ye6Var2.e = 0.8f;
        ye6Var2.a(xtb.p1(0.4f, textColor2), xtb.p1(0.08f, textColor2));
        spannableString2.setSpan(ye6Var2, 0, spannableString2.length(), 33);
        ImageView imageView3 = new ImageView(context);
        this.f = imageView3;
        imageView3.setColorFilter(new PorterDuffColorFilter(1694498815, PorterDuff.Mode.MULTIPLY));
        imageView3.setImageResource(2131231506);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(xtb.f0(436207615, 1, ol.M(18.0f)));
        addView(imageView3, tye.d(48, 48.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint paint = this.a;
        canvas.drawRect(0.0f, 0.0f, getWidth(), ol.f1(), paint);
        canvas.drawRect(0.0f, getHeight() - ol.f1(), getWidth(), getHeight(), paint);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), 1073741824));
    }
}
