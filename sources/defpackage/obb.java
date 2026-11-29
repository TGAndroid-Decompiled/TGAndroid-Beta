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
public final class obb extends FrameLayout {
    public final Paint a;
    public final ImageView b;
    public final ImageView c;
    public final jo d;
    public final jo e;
    public final ImageView f;
    public final SpannableString h;
    public final SpannableString n;

    public obb(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        setWillNotDraw(false);
        paint.setColor(-16777216);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231131);
        imageView.setColorFilter(new PorterDuffColorFilter(-15033089, PorterDuff.Mode.SRC_IN));
        addView(imageView, dve.d(48, 48.0f, 19, 9.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setBackground(new rh2(hm.L(20.0f), hm.L(2.4f), -15033089));
        addView(imageView2, dve.d(48, 48.0f, 19, 9.0f, 0.0f, 0.0f, 0.0f));
        jo joVar = new jo(context, false, false, false);
        this.d = joVar;
        joVar.setTextColor(-15033089);
        joVar.setTextSize(hm.L(14.21f));
        joVar.setTypeface(hm.o());
        joVar.setEllipsizeByGradient(true);
        io drawable = joVar.getDrawable();
        Point point = hm.q;
        drawable.N = point.x;
        addView(joVar, dve.d(-1, 24.0f, 55, 57.0f, 2.33f, 48.0f, 0.0f));
        jo joVar2 = new jo(context, false, false, false);
        this.e = joVar2;
        joVar2.setTextColor(-8355712);
        joVar2.setTextSize(hm.L(14.21f));
        joVar2.setEllipsizeByGradient(true);
        joVar2.getDrawable().N = point.x;
        addView(joVar2, dve.d(-1, 24.0f, 55, 57.0f, 20.66f, 48.0f, 0.0f));
        int textColor = joVar.getTextColor();
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        xc6 xc6Var = new xc6(hm.L(200.0f), joVar);
        xc6Var.e = 0.8f;
        xc6Var.a(brb.p1(0.4f, textColor), brb.p1(0.08f, textColor));
        spannableString.setSpan(xc6Var, 0, spannableString.length(), 33);
        int textColor2 = joVar2.getTextColor();
        SpannableString spannableString2 = new SpannableString("x");
        this.n = spannableString2;
        xc6 xc6Var2 = new xc6(hm.L(140.0f), joVar2);
        xc6Var2.e = 0.8f;
        xc6Var2.a(brb.p1(0.4f, textColor2), brb.p1(0.08f, textColor2));
        spannableString2.setSpan(xc6Var2, 0, spannableString2.length(), 33);
        ImageView imageView3 = new ImageView(context);
        this.f = imageView3;
        imageView3.setColorFilter(new PorterDuffColorFilter(1694498815, PorterDuff.Mode.MULTIPLY));
        imageView3.setImageResource(2131231504);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(brb.f0(436207615, 1, hm.L(18.0f)));
        addView(imageView3, dve.d(48, 48.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint paint = this.a;
        canvas.drawRect(0.0f, 0.0f, getWidth(), hm.e1(), paint);
        canvas.drawRect(0.0f, getHeight() - hm.e1(), getWidth(), getHeight(), paint);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), 1073741824));
    }
}
