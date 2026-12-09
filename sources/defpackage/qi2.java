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

    public qi2(Context context, iwb iwbVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 7:
                super(context);
                setOrientation(1);
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                eqb eqbVar = new eqb(context, 70, 0);
                frameLayout.addView(eqbVar, k1f.c(-1.0f, -1));
                v0d v0dVar = new v0d(170, context, false);
                this.b = v0dVar;
                v0dVar.setStarParticlesView(eqbVar);
                frameLayout.addView(v0dVar, k1f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                v0dVar.setPaused(false);
                addView(frameLayout, k1f.c(180.0f, -1));
                TextView textView = new TextView(context);
                this.c = textView;
                lu2.s(textView, 1, 20.0f);
                int i = nwb.j5;
                lxb.X(textView, i, iwbVar);
                textView.setGravity(17);
                addView(textView, k1f.t(-2, -2, 1, 0, 2, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                lxb.X(textView2, i, iwbVar);
                textView2.setGravity(17);
                addView(textView2, k1f.t(-2, -2, 1, 0, 9, 0, 18));
                return;
            default:
                setOrientation(1);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.setClipChildren(false);
                frameLayout2.setClipToPadding(false);
                frameLayout2.addView(new d7b(context, 70, 0), k1f.c(-1.0f, -1));
                lf0 lf0Var = new lf0(context);
                this.b = lf0Var;
                lf0Var.setRoundRadius(bm.M(50.0f));
                frameLayout2.addView(lf0Var, k1f.d(100, 100.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                addView(frameLayout2, k1f.c(150.0f, -1));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                lu2.s(textView3, 1, 20.0f);
                int i2 = nwb.j5;
                lxb.X(textView3, i2, iwbVar);
                textView3.setGravity(17);
                addView(textView3, k1f.t(-2, -2, 1, 0, 2, 0, 0));
                ic6 ic6Var = new ic6(context, iwbVar);
                this.d = ic6Var;
                lxb.G(ic6Var, nwb.Xc, iwbVar);
                ic6Var.setTextSize(1, 14.0f);
                lxb.X(ic6Var, i2, iwbVar);
                ic6Var.setGravity(17);
                addView(ic6Var, k1f.t(-2, -2, 1, 0, 9, 0, 18));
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
                paint.setColor(nwb.w0(nwb.i5, pVar.e0));
                int left = pVar.F[0].getLeft() - bm.M(13.0f);
                float M = bm.M(91.0f);
                e7 e7Var = pVar.G;
                if (e7Var.getVisibility() == 0) {
                    f = e7Var.getAlpha() * bm.M(25.0f);
                } else {
                    f = 0.0f;
                }
                rectF.set(left, bm.M(5.0f), left + ((int) (M + f)), bm.M(37.0f));
                canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), paint);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), 1073741824));
                return;
            case 4:
                TextView textView = (TextView) this.c;
                TextView textView2 = (TextView) this.b;
                la9 la9Var = (la9) this.d;
                int size = View.MeasureSpec.getSize(i2);
                if (View.MeasureSpec.getMode(i2) != 0) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), Integer.MIN_VALUE);
                    textView2.measure(makeMeasureSpec, 0);
                    textView.measure(makeMeasureSpec, 0);
                    int y = k10.y(24.0f, (((size - getPaddingTop()) - getPaddingBottom()) - textView2.getMeasuredHeight()) - textView.getMeasuredHeight(), bm.M(130.0f));
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) la9Var.getLayoutParams();
                    if (y < bm.M(56.0f)) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    if (la9Var.getVisibility() != i3) {
                        la9Var.setVisibility(i3);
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
        int i2 = nwb.G6;
        iwb iwbVar = ri2Var.b;
        nwb.w0(i2, iwbVar);
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.b = imageView;
            lxb.s(imageView, i2, iwbVar, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(i);
        }
        io ioVar = new io(context, false, true, false);
        this.c = ioVar;
        ioVar.setTextSize(bm.M(13.0f));
        lxb.U(ioVar, i2, iwbVar);
        ioVar.setIncludeFontPadding(false);
        ioVar.setTypeface(bm.o());
        View view = new View(context);
        this.d = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230874).mutate();
        lxb.x(this, mutate, i2, iwbVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        if (kh6.a0) {
            addView(view, k1f.t(16, 16, 16, 11, 0, 3, 0));
            addView(ioVar, k1f.t(-2, 16, 16, 0, 0, ((ImageView) this.b) != null ? 3 : 11, 0));
            View view2 = (ImageView) this.b;
            if (view2 != null) {
                addView(view2, k1f.t(16, 16, 16, 0, 0, 11, 0));
            }
        } else {
            View view3 = (ImageView) this.b;
            if (view3 != null) {
                addView(view3, k1f.t(16, 16, 16, 11, 0, 3, 0));
            }
            addView(ioVar, k1f.t(-2, 16, 16, ((ImageView) this.b) == null ? 11 : 0, 0, 3, 0));
            addView(view, k1f.t(16, 16, 16, 0, 0, 11, 0));
        }
        int i3 = nwb.i6;
        Drawable Y = nwb.Y(nwb.w0(i3, iwbVar), 16, 16);
        hxb M = lxb.M(i3);
        setBackground(Y);
        lxb.j(this, Y, null, M, iwbVar);
        setClickable(true);
    }

    public qi2(Context context, TextView textView, TextView textView2, la9 la9Var) {
        super(context);
        this.a = (byte) 4;
        this.b = textView;
        this.c = textView2;
        this.d = la9Var;
    }

    public qi2(LaunchActivity launchActivity, int i, vy9 vy9Var, wm0 wm0Var, String str) {
        super(launchActivity);
        this.a = (byte) 5;
        setOrientation(1);
        setGravity(1);
        ImageView imageView = new ImageView(launchActivity);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setPadding(bm.M(17.0f), bm.M(17.0f), bm.M(17.0f), bm.M(17.0f));
        qm0 c = vy9Var.c(imageView, wm0Var, false);
        js8.r(c, bm.M(26.0f), 3.0f);
        this.c = c;
        imageView.setBackground(c);
        imageView.setForeground(new InsetDrawable((Drawable) nwb.h0(bm.M(52.0f), 0, vo2.o(-1, 51)), bm.M(3.0f)));
        imageView.setColorFilter(-1);
        addView(imageView, k1f.t(58, 58, 1, 0, 3, 0, 0));
        TextView textView = new TextView(launchActivity);
        this.d = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine(true);
        textView.setGravity(1);
        addView(textView, k1f.t(-2, -2, 1, 0, 6, 0, 0));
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
                lf0Var.setRoundRadius(bm.M(35.0f));
                addView(lf0Var, k1f.r(70, 70, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTypeface(bm.o());
                textView.setTextSize(1, 20.0f);
                textView.setGravity(17);
                addView(textView, k1f.s(-1, -2, 0, 0.0f, 11.33f, 0.0f, 7.0f));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(bm.M(2.0f), 1.0f);
                textView2.setGravity(17);
                addView(textView2, k1f.o(-1, -2));
                return;
            default:
                return;
        }
    }
}
