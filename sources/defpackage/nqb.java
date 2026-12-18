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
public final class nqb extends FrameLayout {
    public final Paint a;
    public final ImageView b;
    public final ImageView c;
    public final ko d;
    public final ko e;
    public final ImageView f;
    public final SpannableString h;
    public final SpannableString n;

    public nqb(Context context) {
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
        addView(imageView, zdf.d(48, 48.0f, 19, 9.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setBackground(new yj2(cm.M(20.0f), cm.M(2.4f), -15033089));
        addView(imageView2, zdf.d(48, 48.0f, 19, 9.0f, 0.0f, 0.0f, 0.0f));
        ko koVar = new ko(context, false, false, false);
        this.d = koVar;
        koVar.setTextColor(-15033089);
        koVar.setTextSize(cm.M(14.21f));
        koVar.setTypeface(cm.o());
        koVar.setEllipsizeByGradient(true);
        jo drawable = koVar.getDrawable();
        Point point = cm.q;
        drawable.N = point.x;
        addView(koVar, zdf.d(-1, 24.0f, 55, 57.0f, 2.33f, 48.0f, 0.0f));
        ko koVar2 = new ko(context, false, false, false);
        this.e = koVar2;
        koVar2.setTextColor(-8355712);
        koVar2.setTextSize(cm.M(14.21f));
        koVar2.setEllipsizeByGradient(true);
        koVar2.getDrawable().N = point.x;
        addView(koVar2, zdf.d(-1, 24.0f, 55, 57.0f, 20.66f, 48.0f, 0.0f));
        int textColor = koVar.getTextColor();
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        xm6 xm6Var = new xm6(cm.M(200.0f), koVar);
        xm6Var.e = 0.8f;
        xm6Var.a(j6c.p1(0.4f, textColor), j6c.p1(0.08f, textColor));
        spannableString.setSpan(xm6Var, 0, spannableString.length(), 33);
        int textColor2 = koVar2.getTextColor();
        SpannableString spannableString2 = new SpannableString("x");
        this.n = spannableString2;
        xm6 xm6Var2 = new xm6(cm.M(140.0f), koVar2);
        xm6Var2.e = 0.8f;
        xm6Var2.a(j6c.p1(0.4f, textColor2), j6c.p1(0.08f, textColor2));
        spannableString2.setSpan(xm6Var2, 0, spannableString2.length(), 33);
        ImageView imageView3 = new ImageView(context);
        this.f = imageView3;
        imageView3.setColorFilter(new PorterDuffColorFilter(1694498815, PorterDuff.Mode.MULTIPLY));
        imageView3.setImageResource(2131231508);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(j6c.c0(436207615, 1, cm.M(18.0f)));
        addView(imageView3, zdf.d(48, 48.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint paint = this.a;
        canvas.drawRect(0.0f, 0.0f, getWidth(), cm.h1(), paint);
        canvas.drawRect(0.0f, getHeight() - cm.h1(), getWidth(), getHeight(), paint);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), 1073741824));
    }
}
