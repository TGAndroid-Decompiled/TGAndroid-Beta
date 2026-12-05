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

    public hi2(Context context, hvb hvbVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 7:
                super(context);
                setOrientation(1);
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                apb apbVar = new apb(context, 70, 0);
                frameLayout.addView(apbVar, j0f.c(-1.0f, -1));
                vzc vzcVar = new vzc(170, context, false);
                this.b = vzcVar;
                vzcVar.setStarParticlesView(apbVar);
                frameLayout.addView(vzcVar, j0f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                vzcVar.setPaused(false);
                addView(frameLayout, j0f.c(180.0f, -1));
                TextView textView = new TextView(context);
                this.c = textView;
                zt2.s(textView, 1, 20.0f);
                int i = lvb.j5;
                jwb.X(textView, i, hvbVar);
                textView.setGravity(17);
                addView(textView, j0f.t(-2, -2, 1, 0, 2, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                jwb.X(textView2, i, hvbVar);
                textView2.setGravity(17);
                addView(textView2, j0f.t(-2, -2, 1, 0, 9, 0, 18));
                return;
            default:
                setOrientation(1);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.setClipChildren(false);
                frameLayout2.setClipToPadding(false);
                frameLayout2.addView(new y5b(context, 70, 0), j0f.c(-1.0f, -1));
                bf0 bf0Var = new bf0(context);
                this.b = bf0Var;
                bf0Var.setRoundRadius(pl.M(50.0f));
                frameLayout2.addView(bf0Var, j0f.d(100, 100.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                addView(frameLayout2, j0f.c(150.0f, -1));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                zt2.s(textView3, 1, 20.0f);
                int i2 = lvb.j5;
                jwb.X(textView3, i2, hvbVar);
                textView3.setGravity(17);
                addView(textView3, j0f.t(-2, -2, 1, 0, 2, 0, 0));
                ya6 ya6Var = new ya6(context, hvbVar);
                this.d = ya6Var;
                jwb.G(ya6Var, lvb.Xc, hvbVar);
                ya6Var.setTextSize(1, 14.0f);
                jwb.X(ya6Var, i2, hvbVar);
                ya6Var.setGravity(17);
                addView(ya6Var, j0f.t(-2, -2, 1, 0, 9, 0, 18));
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
                paint.setColor(lvb.v0(lvb.i5, pVar.e0));
                int left = pVar.F[0].getLeft() - pl.M(13.0f);
                float M = pl.M(91.0f);
                d7 d7Var = pVar.G;
                if (d7Var.getVisibility() == 0) {
                    f = d7Var.getAlpha() * pl.M(25.0f);
                } else {
                    f = 0.0f;
                }
                rectF.set(left, pl.M(5.0f), left + ((int) (M + f)), pl.M(37.0f));
                canvas.drawRoundRect(rectF, pl.M(16.0f), pl.M(16.0f), paint);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(32.0f), 1073741824));
                return;
            case 4:
                TextView textView = (TextView) this.c;
                TextView textView2 = (TextView) this.b;
                x89 x89Var = (x89) this.d;
                int size = View.MeasureSpec.getSize(i2);
                if (View.MeasureSpec.getMode(i2) != 0) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), Integer.MIN_VALUE);
                    textView2.measure(makeMeasureSpec, 0);
                    textView.measure(makeMeasureSpec, 0);
                    int y = a10.y(24.0f, (((size - getPaddingTop()) - getPaddingBottom()) - textView2.getMeasuredHeight()) - textView.getMeasuredHeight(), pl.M(130.0f));
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) x89Var.getLayoutParams();
                    if (y < pl.M(56.0f)) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    if (x89Var.getVisibility() != i3) {
                        x89Var.setVisibility(i3);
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
        int i2 = lvb.G6;
        hvb hvbVar = ii2Var.b;
        lvb.v0(i2, hvbVar);
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.b = imageView;
            jwb.s(imageView, i2, hvbVar, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(i);
        }
        vn vnVar = new vn(context, false, true, false);
        this.c = vnVar;
        vnVar.setTextSize(pl.M(13.0f));
        jwb.U(vnVar, i2, hvbVar);
        vnVar.setIncludeFontPadding(false);
        vnVar.setTypeface(pl.o());
        View view = new View(context);
        this.d = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230874).mutate();
        jwb.x(this, mutate, i2, hvbVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        if (ag6.a0) {
            addView(view, j0f.t(16, 16, 16, 11, 0, 3, 0));
            addView(vnVar, j0f.t(-2, 16, 16, 0, 0, ((ImageView) this.b) != null ? 3 : 11, 0));
            View view2 = (ImageView) this.b;
            if (view2 != null) {
                addView(view2, j0f.t(16, 16, 16, 0, 0, 11, 0));
            }
        } else {
            View view3 = (ImageView) this.b;
            if (view3 != null) {
                addView(view3, j0f.t(16, 16, 16, 11, 0, 3, 0));
            }
            addView(vnVar, j0f.t(-2, 16, 16, ((ImageView) this.b) == null ? 11 : 0, 0, 3, 0));
            addView(view, j0f.t(16, 16, 16, 0, 0, 11, 0));
        }
        int i3 = lvb.i6;
        Drawable Y = lvb.Y(lvb.v0(i3, hvbVar), 16, 16);
        fwb M = jwb.M(i3);
        setBackground(Y);
        jwb.j(this, Y, null, M, hvbVar);
        setClickable(true);
    }

    public hi2(Context context, TextView textView, TextView textView2, x89 x89Var) {
        super(context);
        this.a = (byte) 4;
        this.b = textView;
        this.c = textView2;
        this.d = x89Var;
    }

    public hi2(LaunchActivity launchActivity, int i, ox9 ox9Var, mm0 mm0Var, String str) {
        super(launchActivity);
        this.a = (byte) 5;
        setOrientation(1);
        setGravity(1);
        ImageView imageView = new ImageView(launchActivity);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setPadding(pl.M(17.0f), pl.M(17.0f), pl.M(17.0f), pl.M(17.0f));
        hm0 c = ox9Var.c(imageView, mm0Var, false);
        xq8.r(c, pl.M(26.0f), 3.0f);
        this.c = c;
        imageView.setBackground(c);
        imageView.setForeground(new InsetDrawable((Drawable) lvb.h0(pl.M(52.0f), 0, mo2.o(-1, 51)), pl.M(3.0f)));
        imageView.setColorFilter(-1);
        addView(imageView, j0f.t(58, 58, 1, 0, 3, 0, 0));
        TextView textView = new TextView(launchActivity);
        this.d = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine(true);
        textView.setGravity(1);
        addView(textView, j0f.t(-2, -2, 1, 0, 6, 0, 0));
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
                bf0 bf0Var = new bf0(context);
                this.b = bf0Var;
                bf0Var.setRoundRadius(pl.M(35.0f));
                addView(bf0Var, j0f.r(70, 70, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTypeface(pl.o());
                textView.setTextSize(1, 20.0f);
                textView.setGravity(17);
                addView(textView, j0f.s(-1, -2, 0, 0.0f, 11.33f, 0.0f, 7.0f));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(pl.M(2.0f), 1.0f);
                textView2.setGravity(17);
                addView(textView2, j0f.o(-1, -2));
                return;
            default:
                return;
        }
    }
}
