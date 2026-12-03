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
public final class hi2 extends LinearLayout {
    public final byte a;
    public Object b;
    public Object c;
    public View d;

    public hi2(Context context, rtb rtbVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 7:
                super(context);
                setOrientation(1);
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                mnb mnbVar = new mnb(context, 70, 0);
                frameLayout.addView(mnbVar, sye.c(-1.0f, -1));
                eyc eycVar = new eyc(170, context, false);
                this.b = eycVar;
                eycVar.setStarParticlesView(mnbVar);
                frameLayout.addView(eycVar, sye.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                eycVar.setPaused(false);
                addView(frameLayout, sye.c(180.0f, -1));
                TextView textView = new TextView(context);
                this.c = textView;
                wt2.t(textView, 1, 20.0f);
                int i = wtb.j5;
                uub.X(textView, i, rtbVar);
                textView.setGravity(17);
                addView(textView, sye.t(-2, -2, 1, 0, 2, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                uub.X(textView2, i, rtbVar);
                textView2.setGravity(17);
                addView(textView2, sye.t(-2, -2, 1, 0, 9, 0, 18));
                return;
            default:
                setOrientation(1);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.setClipChildren(false);
                frameLayout2.setClipToPadding(false);
                frameLayout2.addView(new l4b(context, 70, 0), sye.c(-1.0f, -1));
                af0 af0Var = new af0(context);
                this.b = af0Var;
                af0Var.setRoundRadius(ol.M(50.0f));
                frameLayout2.addView(af0Var, sye.d(100, 100.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                addView(frameLayout2, sye.c(150.0f, -1));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                wt2.t(textView3, 1, 20.0f);
                int i2 = wtb.j5;
                uub.X(textView3, i2, rtbVar);
                textView3.setGravity(17);
                addView(textView3, sye.t(-2, -2, 1, 0, 2, 0, 0));
                ma6 ma6Var = new ma6(context, rtbVar);
                this.d = ma6Var;
                uub.G(ma6Var, wtb.Xc, rtbVar);
                ma6Var.setTextSize(1, 14.0f);
                uub.X(ma6Var, i2, rtbVar);
                ma6Var.setGravity(17);
                addView(ma6Var, sye.t(-2, -2, 1, 0, 9, 0, 18));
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
                paint.setColor(wtb.v0(wtb.i5, pVar.e0));
                int left = pVar.F[0].getLeft() - ol.M(13.0f);
                float M = ol.M(91.0f);
                c7 c7Var = pVar.G;
                if (c7Var.getVisibility() == 0) {
                    f = c7Var.getAlpha() * ol.M(25.0f);
                } else {
                    f = 0.0f;
                }
                rectF.set(left, ol.M(5.0f), left + ((int) (M + f)), ol.M(37.0f));
                canvas.drawRoundRect(rectF, ol.M(16.0f), ol.M(16.0f), paint);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(32.0f), 1073741824));
                return;
            case 4:
                TextView textView = (TextView) this.c;
                TextView textView2 = (TextView) this.b;
                n79 n79Var = (n79) this.d;
                int size = View.MeasureSpec.getSize(i2);
                if (View.MeasureSpec.getMode(i2) != 0) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), Integer.MIN_VALUE);
                    textView2.measure(makeMeasureSpec, 0);
                    textView.measure(makeMeasureSpec, 0);
                    int y = z00.y(24.0f, (((size - getPaddingTop()) - getPaddingBottom()) - textView2.getMeasuredHeight()) - textView.getMeasuredHeight(), ol.M(130.0f));
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) n79Var.getLayoutParams();
                    if (y < ol.M(56.0f)) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    if (n79Var.getVisibility() != i3) {
                        n79Var.setVisibility(i3);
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

    public hi2(p pVar, Context context) {
        super(context);
        this.a = (byte) 1;
        this.d = pVar;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    public hi2(ii2 ii2Var, Context context, int i) {
        super(context);
        this.a = (byte) 0;
        int i2 = wtb.G6;
        rtb rtbVar = ii2Var.b;
        wtb.v0(i2, rtbVar);
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.b = imageView;
            uub.s(imageView, i2, rtbVar, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(i);
        }
        un unVar = new un(context, false, true, false);
        this.c = unVar;
        unVar.setTextSize(ol.M(13.0f));
        uub.U(unVar, i2, rtbVar);
        unVar.setIncludeFontPadding(false);
        unVar.setTypeface(ol.o());
        View view = new View(context);
        this.d = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230874).mutate();
        uub.x(this, mutate, i2, rtbVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        if (of6.a0) {
            addView(view, sye.t(16, 16, 16, 11, 0, 3, 0));
            addView(unVar, sye.t(-2, 16, 16, 0, 0, ((ImageView) this.b) != null ? 3 : 11, 0));
            View view2 = (ImageView) this.b;
            if (view2 != null) {
                addView(view2, sye.t(16, 16, 16, 0, 0, 11, 0));
            }
        } else {
            View view3 = (ImageView) this.b;
            if (view3 != null) {
                addView(view3, sye.t(16, 16, 16, 11, 0, 3, 0));
            }
            addView(unVar, sye.t(-2, 16, 16, ((ImageView) this.b) == null ? 11 : 0, 0, 3, 0));
            addView(view, sye.t(16, 16, 16, 0, 0, 11, 0));
        }
        int i3 = wtb.i6;
        Drawable Y = wtb.Y(wtb.v0(i3, rtbVar), 16, 16);
        qub M = uub.M(i3);
        setBackground(Y);
        uub.j(this, Y, null, M, rtbVar);
        setClickable(true);
    }

    public hi2(Context context, TextView textView, TextView textView2, n79 n79Var) {
        super(context);
        this.a = (byte) 4;
        this.b = textView;
        this.c = textView2;
        this.d = n79Var;
    }

    public hi2(LaunchActivity launchActivity, int i, fw9 fw9Var, lm0 lm0Var, String str) {
        super(launchActivity);
        this.a = (byte) 5;
        setOrientation(1);
        setGravity(1);
        ImageView imageView = new ImageView(launchActivity);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setPadding(ol.M(17.0f), ol.M(17.0f), ol.M(17.0f), ol.M(17.0f));
        gm0 c = fw9Var.c(imageView, lm0Var, false);
        np8.r(c, ol.M(26.0f), 3.0f);
        this.c = c;
        imageView.setBackground(c);
        imageView.setForeground(new InsetDrawable((Drawable) wtb.h0(ol.M(52.0f), 0, lo2.o(-1, 51)), ol.M(3.0f)));
        imageView.setColorFilter(-1);
        addView(imageView, sye.t(58, 58, 1, 0, 3, 0, 0));
        TextView textView = new TextView(launchActivity);
        this.d = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine(true);
        textView.setGravity(1);
        addView(textView, sye.t(-2, -2, 1, 0, 6, 0, 0));
        imageView.setImageResource(i);
        textView.setText(str);
        setContentDescription(str);
    }

    public hi2(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 3:
                super(context);
                setOrientation(1);
                af0 af0Var = new af0(context);
                this.b = af0Var;
                af0Var.setRoundRadius(ol.M(35.0f));
                addView(af0Var, sye.r(70, 70, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTypeface(ol.o());
                textView.setTextSize(1, 20.0f);
                textView.setGravity(17);
                addView(textView, sye.s(-1, -2, 0, 0.0f, 11.33f, 0.0f, 7.0f));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(ol.M(2.0f), 1.0f);
                textView2.setGravity(17);
                addView(textView2, sye.o(-1, -2));
                return;
            default:
                return;
        }
    }
}
