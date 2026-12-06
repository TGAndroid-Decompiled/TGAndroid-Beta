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
public final class mi2 extends LinearLayout {
    public final byte a;
    public Object b;
    public Object c;
    public View d;

    public mi2(Context context, nvb nvbVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 7:
                super(context);
                setOrientation(1);
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                ipb ipbVar = new ipb(context, 70, 0);
                frameLayout.addView(ipbVar, n0f.c(-1.0f, -1));
                c0d c0dVar = new c0d(170, context, false);
                this.b = c0dVar;
                c0dVar.setStarParticlesView(ipbVar);
                frameLayout.addView(c0dVar, n0f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                c0dVar.setPaused(false);
                addView(frameLayout, n0f.c(180.0f, -1));
                TextView textView = new TextView(context);
                this.c = textView;
                gu2.s(textView, 1, 20.0f);
                int i = svb.j5;
                qwb.X(textView, i, nvbVar);
                textView.setGravity(17);
                addView(textView, n0f.t(-2, -2, 1, 0, 2, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                qwb.X(textView2, i, nvbVar);
                textView2.setGravity(17);
                addView(textView2, n0f.t(-2, -2, 1, 0, 9, 0, 18));
                return;
            default:
                setOrientation(1);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.setClipChildren(false);
                frameLayout2.setClipToPadding(false);
                frameLayout2.addView(new h6b(context, 70, 0), n0f.c(-1.0f, -1));
                gf0 gf0Var = new gf0(context);
                this.b = gf0Var;
                gf0Var.setRoundRadius(ul.M(50.0f));
                frameLayout2.addView(gf0Var, n0f.d(100, 100.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                addView(frameLayout2, n0f.c(150.0f, -1));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                gu2.s(textView3, 1, 20.0f);
                int i2 = svb.j5;
                qwb.X(textView3, i2, nvbVar);
                textView3.setGravity(17);
                addView(textView3, n0f.t(-2, -2, 1, 0, 2, 0, 0));
                db6 db6Var = new db6(context, nvbVar);
                this.d = db6Var;
                qwb.G(db6Var, svb.Xc, nvbVar);
                db6Var.setTextSize(1, 14.0f);
                qwb.X(db6Var, i2, nvbVar);
                db6Var.setGravity(17);
                addView(db6Var, n0f.t(-2, -2, 1, 0, 9, 0, 18));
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
                paint.setColor(svb.w0(svb.i5, pVar.e0));
                int left = pVar.F[0].getLeft() - ul.M(13.0f);
                float M = ul.M(91.0f);
                e7 e7Var = pVar.G;
                if (e7Var.getVisibility() == 0) {
                    f = e7Var.getAlpha() * ul.M(25.0f);
                } else {
                    f = 0.0f;
                }
                rectF.set(left, ul.M(5.0f), left + ((int) (M + f)), ul.M(37.0f));
                canvas.drawRoundRect(rectF, ul.M(16.0f), ul.M(16.0f), paint);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(32.0f), 1073741824));
                return;
            case 4:
                TextView textView = (TextView) this.c;
                TextView textView2 = (TextView) this.b;
                g99 g99Var = (g99) this.d;
                int size = View.MeasureSpec.getSize(i2);
                if (View.MeasureSpec.getMode(i2) != 0) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), Integer.MIN_VALUE);
                    textView2.measure(makeMeasureSpec, 0);
                    textView.measure(makeMeasureSpec, 0);
                    int y = f10.y(24.0f, (((size - getPaddingTop()) - getPaddingBottom()) - textView2.getMeasuredHeight()) - textView.getMeasuredHeight(), ul.M(130.0f));
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) g99Var.getLayoutParams();
                    if (y < ul.M(56.0f)) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    if (g99Var.getVisibility() != i3) {
                        g99Var.setVisibility(i3);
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

    public mi2(p pVar, Context context) {
        super(context);
        this.a = (byte) 1;
        this.d = pVar;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    public mi2(ni2 ni2Var, Context context, int i) {
        super(context);
        this.a = (byte) 0;
        int i2 = svb.G6;
        nvb nvbVar = ni2Var.b;
        svb.w0(i2, nvbVar);
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.b = imageView;
            qwb.s(imageView, i2, nvbVar, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(i);
        }
        ao aoVar = new ao(context, false, true, false);
        this.c = aoVar;
        aoVar.setTextSize(ul.M(13.0f));
        qwb.U(aoVar, i2, nvbVar);
        aoVar.setIncludeFontPadding(false);
        aoVar.setTypeface(ul.o());
        View view = new View(context);
        this.d = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230874).mutate();
        qwb.x(this, mutate, i2, nvbVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        if (fg6.a0) {
            addView(view, n0f.t(16, 16, 16, 11, 0, 3, 0));
            addView(aoVar, n0f.t(-2, 16, 16, 0, 0, ((ImageView) this.b) != null ? 3 : 11, 0));
            View view2 = (ImageView) this.b;
            if (view2 != null) {
                addView(view2, n0f.t(16, 16, 16, 0, 0, 11, 0));
            }
        } else {
            View view3 = (ImageView) this.b;
            if (view3 != null) {
                addView(view3, n0f.t(16, 16, 16, 11, 0, 3, 0));
            }
            addView(aoVar, n0f.t(-2, 16, 16, ((ImageView) this.b) == null ? 11 : 0, 0, 3, 0));
            addView(view, n0f.t(16, 16, 16, 0, 0, 11, 0));
        }
        int i3 = svb.i6;
        Drawable Y = svb.Y(svb.w0(i3, nvbVar), 16, 16);
        mwb M = qwb.M(i3);
        setBackground(Y);
        qwb.j(this, Y, null, M, nvbVar);
        setClickable(true);
    }

    public mi2(Context context, TextView textView, TextView textView2, g99 g99Var) {
        super(context);
        this.a = (byte) 4;
        this.b = textView;
        this.c = textView2;
        this.d = g99Var;
    }

    public mi2(LaunchActivity launchActivity, int i, zx9 zx9Var, rm0 rm0Var, String str) {
        super(launchActivity);
        this.a = (byte) 5;
        setOrientation(1);
        setGravity(1);
        ImageView imageView = new ImageView(launchActivity);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setPadding(ul.M(17.0f), ul.M(17.0f), ul.M(17.0f), ul.M(17.0f));
        lm0 c = zx9Var.c(imageView, rm0Var, false);
        er8.r(c, ul.M(26.0f), 3.0f);
        this.c = c;
        imageView.setBackground(c);
        imageView.setForeground(new InsetDrawable((Drawable) svb.h0(ul.M(52.0f), 0, qo2.o(-1, 51)), ul.M(3.0f)));
        imageView.setColorFilter(-1);
        addView(imageView, n0f.t(58, 58, 1, 0, 3, 0, 0));
        TextView textView = new TextView(launchActivity);
        this.d = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine(true);
        textView.setGravity(1);
        addView(textView, n0f.t(-2, -2, 1, 0, 6, 0, 0));
        imageView.setImageResource(i);
        textView.setText(str);
        setContentDescription(str);
    }

    public mi2(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 3:
                super(context);
                setOrientation(1);
                gf0 gf0Var = new gf0(context);
                this.b = gf0Var;
                gf0Var.setRoundRadius(ul.M(35.0f));
                addView(gf0Var, n0f.r(70, 70, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTypeface(ul.o());
                textView.setTextSize(1, 20.0f);
                textView.setGravity(17);
                addView(textView, n0f.s(-1, -2, 0, 0.0f, 11.33f, 0.0f, 7.0f));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(ul.M(2.0f), 1.0f);
                textView2.setGravity(17);
                addView(textView2, n0f.o(-1, -2));
                return;
            default:
                return;
        }
    }
}
