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
public final class dhb extends FrameLayout {
    public final Paint a;
    public final ImageView b;
    public final ImageView c;
    public final io d;
    public final io e;
    public final ImageView f;
    public final SpannableString h;
    public final SpannableString n;

    public dhb(Context context) {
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
        addView(imageView, k1f.d(48, 48.0f, 19, 9.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setBackground(new ji2(bm.M(20.0f), bm.M(2.4f), -15033089));
        addView(imageView2, k1f.d(48, 48.0f, 19, 9.0f, 0.0f, 0.0f, 0.0f));
        io ioVar = new io(context, false, false, false);
        this.d = ioVar;
        ioVar.setTextColor(-15033089);
        ioVar.setTextSize(bm.M(14.21f));
        ioVar.setTypeface(bm.o());
        ioVar.setEllipsizeByGradient(true);
        ho drawable = ioVar.getDrawable();
        Point point = bm.q;
        drawable.N = point.x;
        addView(ioVar, k1f.d(-1, 24.0f, 55, 57.0f, 2.33f, 48.0f, 0.0f));
        io ioVar2 = new io(context, false, false, false);
        this.e = ioVar2;
        ioVar2.setTextColor(-8355712);
        ioVar2.setTextSize(bm.M(14.21f));
        ioVar2.setEllipsizeByGradient(true);
        ioVar2.getDrawable().N = point.x;
        addView(ioVar2, k1f.d(-1, 24.0f, 55, 57.0f, 20.66f, 48.0f, 0.0f));
        int textColor = ioVar.getTextColor();
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        tg6 tg6Var = new tg6(bm.M(200.0f), ioVar);
        tg6Var.e = 0.8f;
        tg6Var.a(nwb.r1(0.4f, textColor), nwb.r1(0.08f, textColor));
        spannableString.setSpan(tg6Var, 0, spannableString.length(), 33);
        int textColor2 = ioVar2.getTextColor();
        SpannableString spannableString2 = new SpannableString("x");
        this.n = spannableString2;
        tg6 tg6Var2 = new tg6(bm.M(140.0f), ioVar2);
        tg6Var2.e = 0.8f;
        tg6Var2.a(nwb.r1(0.4f, textColor2), nwb.r1(0.08f, textColor2));
        spannableString2.setSpan(tg6Var2, 0, spannableString2.length(), 33);
        ImageView imageView3 = new ImageView(context);
        this.f = imageView3;
        imageView3.setColorFilter(new PorterDuffColorFilter(1694498815, PorterDuff.Mode.MULTIPLY));
        imageView3.setImageResource(2131231506);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(nwb.f0(436207615, 1, bm.M(18.0f)));
        addView(imageView3, k1f.d(48, 48.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint paint = this.a;
        canvas.drawRect(0.0f, 0.0f, getWidth(), bm.h1(), paint);
        canvas.drawRect(0.0f, getHeight() - bm.h1(), getWidth(), getHeight(), paint);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
    }
}
