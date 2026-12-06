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
public final class igb extends FrameLayout {
    public final Paint a;
    public final ImageView b;
    public final ImageView c;
    public final ao d;
    public final ao e;
    public final ImageView f;
    public final SpannableString h;
    public final SpannableString n;

    public igb(Context context) {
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
        addView(imageView, n0f.d(48, 48.0f, 19, 9.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setBackground(new fi2(ul.M(20.0f), ul.M(2.4f), -15033089));
        addView(imageView2, n0f.d(48, 48.0f, 19, 9.0f, 0.0f, 0.0f, 0.0f));
        ao aoVar = new ao(context, false, false, false);
        this.d = aoVar;
        aoVar.setTextColor(-15033089);
        aoVar.setTextSize(ul.M(14.21f));
        aoVar.setTypeface(ul.o());
        aoVar.setEllipsizeByGradient(true);
        zn drawable = aoVar.getDrawable();
        Point point = ul.q;
        drawable.N = point.x;
        addView(aoVar, n0f.d(-1, 24.0f, 55, 57.0f, 2.33f, 48.0f, 0.0f));
        ao aoVar2 = new ao(context, false, false, false);
        this.e = aoVar2;
        aoVar2.setTextColor(-8355712);
        aoVar2.setTextSize(ul.M(14.21f));
        aoVar2.setEllipsizeByGradient(true);
        aoVar2.getDrawable().N = point.x;
        addView(aoVar2, n0f.d(-1, 24.0f, 55, 57.0f, 20.66f, 48.0f, 0.0f));
        int textColor = aoVar.getTextColor();
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        of6 of6Var = new of6(ul.M(200.0f), aoVar);
        of6Var.e = 0.8f;
        of6Var.a(svb.r1(0.4f, textColor), svb.r1(0.08f, textColor));
        spannableString.setSpan(of6Var, 0, spannableString.length(), 33);
        int textColor2 = aoVar2.getTextColor();
        SpannableString spannableString2 = new SpannableString("x");
        this.n = spannableString2;
        of6 of6Var2 = new of6(ul.M(140.0f), aoVar2);
        of6Var2.e = 0.8f;
        of6Var2.a(svb.r1(0.4f, textColor2), svb.r1(0.08f, textColor2));
        spannableString2.setSpan(of6Var2, 0, spannableString2.length(), 33);
        ImageView imageView3 = new ImageView(context);
        this.f = imageView3;
        imageView3.setColorFilter(new PorterDuffColorFilter(1694498815, PorterDuff.Mode.MULTIPLY));
        imageView3.setImageResource(2131231506);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(svb.f0(436207615, 1, ul.M(18.0f)));
        addView(imageView3, n0f.d(48, 48.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint paint = this.a;
        canvas.drawRect(0.0f, 0.0f, getWidth(), ul.g1(), paint);
        canvas.drawRect(0.0f, getHeight() - ul.g1(), getWidth(), getHeight(), paint);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824));
    }
}
