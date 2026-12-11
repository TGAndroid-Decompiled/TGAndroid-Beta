package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.p;
import org.telegram.ui.LaunchActivity;
public final class qi2 extends LinearLayout {
    public final byte a;
    public Object b;
    public Object c;
    public View d;

    public qi2(Context context, ewb ewbVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 7:
                super(context);
                setOrientation(1);
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                aqb aqbVar = new aqb(context, 70, 0);
                frameLayout.addView(aqbVar, b1f.c(-1.0f, -1));
                m0d m0dVar = new m0d(170, context, false);
                this.b = m0dVar;
                m0dVar.setStarParticlesView(aqbVar);
                frameLayout.addView(m0dVar, b1f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                m0dVar.setPaused(false);
                addView(frameLayout, b1f.c(180.0f, -1));
                TextView textView = new TextView(context);
                this.c = textView;
                ku2.s(textView, 1, 20.0f);
                int i = jwb.j5;
                hxb.X(textView, i, ewbVar);
                textView.setGravity(17);
                addView(textView, b1f.t(-2, -2, 1, 0, 2, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                hxb.X(textView2, i, ewbVar);
                textView2.setGravity(17);
                addView(textView2, b1f.t(-2, -2, 1, 0, 9, 0, 18));
                return;
            default:
                setOrientation(1);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.setClipChildren(false);
                frameLayout2.setClipToPadding(false);
                frameLayout2.addView(new z6b(context, 70, 0), b1f.c(-1.0f, -1));
                lf0 lf0Var = new lf0(context);
                this.b = lf0Var;
                lf0Var.setRoundRadius(am.M(50.0f));
                frameLayout2.addView(lf0Var, b1f.d(100, 100.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                addView(frameLayout2, b1f.c(150.0f, -1));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                ku2.s(textView3, 1, 20.0f);
                int i2 = jwb.j5;
                hxb.X(textView3, i2, ewbVar);
                textView3.setGravity(17);
                addView(textView3, b1f.t(-2, -2, 1, 0, 2, 0, 0));
                hc6 hc6Var = new hc6(context, ewbVar);
                this.d = hc6Var;
                hxb.G(hc6Var, jwb.Xc, ewbVar);
                hc6Var.setTextSize(1, 14.0f);
                hxb.X(hc6Var, i2, ewbVar);
                hc6Var.setGravity(17);
                addView(hc6Var, b1f.t(-2, -2, 1, 0, 9, 0, 18));
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        switch (this.a) {
            case 1:
                RectF rectF = (RectF) this.b;
                Paint paint = (Paint) this.c;
                p pVar = (p) this.d;
                paint.setColor(jwb.w0(jwb.i5, pVar.e0));
                int left = pVar.F[0].getLeft() - am.M(13.0f);
                float M = am.M(91.0f);
                e7 e7Var = pVar.G;
                if (e7Var.getVisibility() == 0) {
                    f = e7Var.getAlpha() * am.M(25.0f);
                } else {
                    f = 0.0f;
                }
                rectF.set(left, am.M(5.0f), left + ((int) (M + f)), am.M(37.0f));
                canvas.drawRoundRect(rectF, am.M(16.0f), am.M(16.0f), paint);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        switch (this.a) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(32.0f), 1073741824));
                return;
            case 4:
                TextView textView = (TextView) this.c;
                TextView textView2 = (TextView) this.b;
                ca9 ca9Var = (ca9) this.d;
                int size = View.MeasureSpec.getSize(i2);
                if (View.MeasureSpec.getMode(i2) != 0) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), Integer.MIN_VALUE);
                    textView2.measure(makeMeasureSpec, 0);
                    textView.measure(makeMeasureSpec, 0);
                    int y = j10.y(24.0f, (((size - getPaddingTop()) - getPaddingBottom()) - textView2.getMeasuredHeight()) - textView.getMeasuredHeight(), am.M(130.0f));
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ca9Var.getLayoutParams();
                    if (y < am.M(56.0f)) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    if (ca9Var.getVisibility() != i3) {
                        ca9Var.setVisibility(i3);
                    }
                    int max = Math.max(0, y);
                    layoutParams.height = max;
                    layoutParams.width = max;
                }
                super.onMeasure(i, i2);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        switch (this.a) {
            case 5:
                ((ImageView) this.b).setOnClickListener(onClickListener);
                return;
            default:
                super.setOnClickListener(onClickListener);
                return;
        }
    }

    public qi2(p pVar, Context context) {
        super(context);
        this.a = (byte) 1;
        this.d = pVar;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    public qi2(ri2 ri2Var, Context context, int i) {
        super(context);
        this.a = (byte) 0;
        int i2 = jwb.G6;
        ewb ewbVar = ri2Var.b;
        jwb.w0(i2, ewbVar);
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.b = imageView;
            hxb.s(imageView, i2, ewbVar, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(i);
        }
        io ioVar = new io(context, false, true, false);
        this.c = ioVar;
        ioVar.setTextSize(am.M(13.0f));
        hxb.U(ioVar, i2, ewbVar);
        ioVar.setIncludeFontPadding(false);
        ioVar.setTypeface(am.o());
        View view = new View(context);
        this.d = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230874).mutate();
        hxb.x(this, mutate, i2, ewbVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        if (jh6.a0) {
            addView(view, b1f.t(16, 16, 16, 11, 0, 3, 0));
            addView(ioVar, b1f.t(-2, 16, 16, 0, 0, ((ImageView) this.b) != null ? 3 : 11, 0));
            View view2 = (ImageView) this.b;
            if (view2 != null) {
                addView(view2, b1f.t(16, 16, 16, 0, 0, 11, 0));
            }
        } else {
            View view3 = (ImageView) this.b;
            if (view3 != null) {
                addView(view3, b1f.t(16, 16, 16, 11, 0, 3, 0));
            }
            addView(ioVar, b1f.t(-2, 16, 16, ((ImageView) this.b) == null ? 11 : 0, 0, 3, 0));
            addView(view, b1f.t(16, 16, 16, 0, 0, 11, 0));
        }
        int i3 = jwb.i6;
        Drawable Y = jwb.Y(jwb.w0(i3, ewbVar), 16, 16);
        dxb M = hxb.M(i3);
        setBackground(Y);
        hxb.j(this, Y, null, M, ewbVar);
        setClickable(true);
    }

    public qi2(Context context, TextView textView, TextView textView2, ca9 ca9Var) {
        super(context);
        this.a = (byte) 4;
        this.b = textView;
        this.c = textView2;
        this.d = ca9Var;
    }

    public qi2(LaunchActivity launchActivity, int i, my9 my9Var, xm0 xm0Var, String str) {
        super(launchActivity);
        this.a = (byte) 5;
        setOrientation(1);
        setGravity(1);
        ImageView imageView = new ImageView(launchActivity);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setPadding(am.M(17.0f), am.M(17.0f), am.M(17.0f), am.M(17.0f));
        rm0 c = my9Var.c(imageView, xm0Var, false);
        zr8.r(c, am.M(26.0f), 3.0f);
        this.c = c;
        imageView.setBackground(c);
        imageView.setForeground(new InsetDrawable((Drawable) jwb.h0(am.M(52.0f), 0, vo2.o(-1, 51)), am.M(3.0f)));
        imageView.setColorFilter(-1);
        addView(imageView, b1f.t(58, 58, 1, 0, 3, 0, 0));
        TextView textView = new TextView(launchActivity);
        this.d = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine(true);
        textView.setGravity(1);
        addView(textView, b1f.t(-2, -2, 1, 0, 6, 0, 0));
        imageView.setImageResource(i);
        textView.setText(str);
        setContentDescription(str);
    }

    public qi2(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 3:
                super(context);
                setOrientation(1);
                lf0 lf0Var = new lf0(context);
                this.b = lf0Var;
                lf0Var.setRoundRadius(am.M(35.0f));
                addView(lf0Var, b1f.r(70, 70, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTypeface(am.o());
                textView.setTextSize(1, 20.0f);
                textView.setGravity(17);
                addView(textView, b1f.s(-1, -2, 0, 0.0f, 11.33f, 0.0f, 7.0f));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(am.M(2.0f), 1.0f);
                textView2.setGravity(17);
                addView(textView2, b1f.o(-1, -2));
                return;
            default:
                return;
        }
    }
}
