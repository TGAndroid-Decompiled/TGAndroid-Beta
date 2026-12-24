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
public final class cj2 extends LinearLayout {
    public final byte a;
    public Object b;
    public Object c;
    public View d;

    public cj2(Context context, k0c k0cVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 7:
                super(context);
                setOrientation(1);
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                fub fubVar = new fub(context, 70, 0);
                frameLayout.addView(fubVar, n6f.c(-1.0f, -1));
                y5d y5dVar = new y5d(170, context, false);
                this.b = y5dVar;
                y5dVar.setStarParticlesView(fubVar);
                frameLayout.addView(y5dVar, n6f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                y5dVar.setPaused(false);
                addView(frameLayout, n6f.c(180.0f, -1));
                TextView textView = new TextView(context);
                this.c = textView;
                xu2.r(textView, 1, 20.0f);
                int i = p0c.d5;
                r1c.X(textView, i, k0cVar);
                textView.setGravity(17);
                addView(textView, n6f.t(-2, -2, 1, 0, 2, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                r1c.X(textView2, i, k0cVar);
                textView2.setGravity(17);
                addView(textView2, n6f.t(-2, -2, 1, 0, 9, 0, 18));
                return;
            default:
                setOrientation(1);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.setClipChildren(false);
                frameLayout2.setClipToPadding(false);
                frameLayout2.addView(new lab(context, 70, 0), n6f.c(-1.0f, -1));
                mf0 mf0Var = new mf0(context);
                this.b = mf0Var;
                mf0Var.setRoundRadius(bm.M(50.0f));
                frameLayout2.addView(mf0Var, n6f.d(100, 100.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                addView(frameLayout2, n6f.c(150.0f, -1));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                xu2.r(textView3, 1, 20.0f);
                int i2 = p0c.d5;
                r1c.X(textView3, i2, k0cVar);
                textView3.setGravity(17);
                addView(textView3, n6f.t(-2, -2, 1, 0, 2, 0, 0));
                ud6 ud6Var = new ud6(context, k0cVar);
                this.d = ud6Var;
                r1c.G(ud6Var, p0c.Rc, k0cVar);
                ud6Var.setTextSize(1, 14.0f);
                r1c.X(ud6Var, i2, k0cVar);
                ud6Var.setGravity(17);
                addView(ud6Var, n6f.t(-2, -2, 1, 0, 9, 0, 18));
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
                paint.setColor(p0c.u0(p0c.c5, pVar.e0));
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
                fd9 fd9Var = (fd9) this.d;
                int size = View.MeasureSpec.getSize(i2);
                if (View.MeasureSpec.getMode(i2) != 0) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), Integer.MIN_VALUE);
                    textView2.measure(makeMeasureSpec, 0);
                    textView.measure(makeMeasureSpec, 0);
                    int z = o40.z(24.0f, (((size - getPaddingTop()) - getPaddingBottom()) - textView2.getMeasuredHeight()) - textView.getMeasuredHeight(), bm.M(130.0f));
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) fd9Var.getLayoutParams();
                    if (z < bm.M(56.0f)) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    if (fd9Var.getVisibility() != i3) {
                        fd9Var.setVisibility(i3);
                    }
                    int max = Math.max(0, z);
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

    public cj2(p pVar, Context context) {
        super(context);
        this.a = (byte) 1;
        this.d = pVar;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    public cj2(dj2 dj2Var, Context context, int i) {
        super(context);
        this.a = (byte) 0;
        int i2 = p0c.A6;
        k0c k0cVar = dj2Var.b;
        p0c.u0(i2, k0cVar);
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.b = imageView;
            r1c.s(imageView, i2, k0cVar, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(i);
        }
        jo joVar = new jo(context, false, true, false);
        this.c = joVar;
        joVar.setTextSize(bm.M(13.0f));
        r1c.U(joVar, i2, k0cVar);
        joVar.setIncludeFontPadding(false);
        joVar.setTypeface(bm.o());
        View view = new View(context);
        this.d = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230874).mutate();
        r1c.x(this, mutate, i2, k0cVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        if (wi6.a0) {
            addView(view, n6f.t(16, 16, 16, 11, 0, 3, 0));
            addView(joVar, n6f.t(-2, 16, 16, 0, 0, ((ImageView) this.b) != null ? 3 : 11, 0));
            View view2 = (ImageView) this.b;
            if (view2 != null) {
                addView(view2, n6f.t(16, 16, 16, 0, 0, 11, 0));
            }
        } else {
            View view3 = (ImageView) this.b;
            if (view3 != null) {
                addView(view3, n6f.t(16, 16, 16, 11, 0, 3, 0));
            }
            addView(joVar, n6f.t(-2, 16, 16, ((ImageView) this.b) == null ? 11 : 0, 0, 3, 0));
            addView(view, n6f.t(16, 16, 16, 0, 0, 11, 0));
        }
        int i3 = p0c.c6;
        Drawable W = p0c.W(p0c.u0(i3, k0cVar), 16, 16);
        n1c M = r1c.M(i3);
        setBackground(W);
        r1c.j(this, W, null, M, k0cVar);
        setClickable(true);
    }

    public cj2(Context context, TextView textView, TextView textView2, fd9 fd9Var) {
        super(context);
        this.a = (byte) 4;
        this.b = textView;
        this.c = textView2;
        this.d = fd9Var;
    }

    public cj2(LaunchActivity launchActivity, int i, q1a q1aVar, vm0 vm0Var, String str) {
        super(launchActivity);
        this.a = (byte) 5;
        setOrientation(1);
        setGravity(1);
        ImageView imageView = new ImageView(launchActivity);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setPadding(bm.M(17.0f), bm.M(17.0f), bm.M(17.0f), bm.M(17.0f));
        qm0 c = q1aVar.c(imageView, vm0Var, false);
        vu8.s(c, bm.M(26.0f), 3.0f);
        this.c = c;
        imageView.setBackground(c);
        imageView.setForeground(new InsetDrawable((Drawable) p0c.g0(bm.M(52.0f), 0, fp2.p(-1, 51)), bm.M(3.0f)));
        imageView.setColorFilter(-1);
        addView(imageView, n6f.t(58, 58, 1, 0, 3, 0, 0));
        TextView textView = new TextView(launchActivity);
        this.d = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine(true);
        textView.setGravity(1);
        addView(textView, n6f.t(-2, -2, 1, 0, 6, 0, 0));
        imageView.setImageResource(i);
        textView.setText(str);
        setContentDescription(str);
    }

    public cj2(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 3:
                super(context);
                setOrientation(1);
                mf0 mf0Var = new mf0(context);
                this.b = mf0Var;
                mf0Var.setRoundRadius(bm.M(35.0f));
                addView(mf0Var, n6f.r(70, 70, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTypeface(bm.o());
                textView.setTextSize(1, 20.0f);
                textView.setGravity(17);
                addView(textView, n6f.s(-1, -2, 0, 0.0f, 11.33f, 0.0f, 7.0f));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(bm.M(2.0f), 1.0f);
                textView2.setGravity(17);
                addView(textView2, n6f.o(-1, -2));
                return;
            default:
                return;
        }
    }
}
