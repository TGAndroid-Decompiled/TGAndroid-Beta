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
public final class psb extends FrameLayout {
    public final Paint a;
    public final ImageView b;
    public final ImageView c;
    public final kp d;
    public final kp e;
    public final ImageView f;
    public final SpannableString h;
    public final SpannableString n;

    public psb(Context context) {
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
        addView(imageView, mgf.d(48, 48.0f, 19, 9.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setBackground(new cl2(cn.M(20.0f), cn.M(2.4f), -15033089));
        addView(imageView2, mgf.d(48, 48.0f, 19, 9.0f, 0.0f, 0.0f, 0.0f));
        kp kpVar = new kp(context, false, false, false);
        this.d = kpVar;
        kpVar.setTextColor(-15033089);
        kpVar.setTextSize(cn.M(14.21f));
        kpVar.setTypeface(cn.o());
        kpVar.setEllipsizeByGradient(true);
        jp drawable = kpVar.getDrawable();
        Point point = cn.q;
        drawable.N = point.x;
        addView(kpVar, mgf.d(-1, 24.0f, 55, 57.0f, 2.33f, 48.0f, 0.0f));
        kp kpVar2 = new kp(context, false, false, false);
        this.e = kpVar2;
        kpVar2.setTextColor(-8355712);
        kpVar2.setTextSize(cn.M(14.21f));
        kpVar2.setEllipsizeByGradient(true);
        kpVar2.getDrawable().N = point.x;
        addView(kpVar2, mgf.d(-1, 24.0f, 55, 57.0f, 20.66f, 48.0f, 0.0f));
        int textColor = kpVar.getTextColor();
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        go6 go6Var = new go6(cn.M(200.0f), kpVar);
        go6Var.e = 0.8f;
        go6Var.a(l8c.q1(0.4f, textColor), l8c.q1(0.08f, textColor));
        spannableString.setSpan(go6Var, 0, spannableString.length(), 33);
        int textColor2 = kpVar2.getTextColor();
        SpannableString spannableString2 = new SpannableString("x");
        this.n = spannableString2;
        go6 go6Var2 = new go6(cn.M(140.0f), kpVar2);
        go6Var2.e = 0.8f;
        go6Var2.a(l8c.q1(0.4f, textColor2), l8c.q1(0.08f, textColor2));
        spannableString2.setSpan(go6Var2, 0, spannableString2.length(), 33);
        ImageView imageView3 = new ImageView(context);
        this.f = imageView3;
        imageView3.setColorFilter(new PorterDuffColorFilter(1694498815, PorterDuff.Mode.MULTIPLY));
        imageView3.setImageResource(2131231509);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(l8c.d0(436207615, 1, cn.M(18.0f)));
        addView(imageView3, mgf.d(48, 48.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint paint = this.a;
        canvas.drawRect(0.0f, 0.0f, getWidth(), cn.i1(), paint);
        canvas.drawRect(0.0f, getHeight() - cn.i1(), getWidth(), getHeight(), paint);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824));
    }
}
