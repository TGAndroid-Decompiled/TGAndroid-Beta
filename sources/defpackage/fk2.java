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
import org.telegram.ui.Components.q;
import org.telegram.ui.LaunchActivity;
public final class fk2 extends LinearLayout {
    public final byte a;
    public Object b;
    public Object c;
    public View d;

    public fk2(Context context, f6c f6cVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 7:
                super(context);
                setOrientation(1);
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                a0c a0cVar = new a0c(context, 70, 0);
                frameLayout.addView(a0cVar, zdf.c(-1.0f, -1));
                add addVar = new add(170, context, false);
                this.b = addVar;
                addVar.setStarParticlesView(a0cVar);
                frameLayout.addView(addVar, zdf.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                addVar.setPaused(false);
                addView(frameLayout, zdf.c(180.0f, -1));
                TextView textView = new TextView(context);
                this.c = textView;
                xv2.t(textView, 1, 20.0f);
                int i = j6c.d5;
                m7c.X(textView, i, f6cVar);
                textView.setGravity(17);
                addView(textView, zdf.t(-2, -2, 1, 0, 2, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                m7c.X(textView2, i, f6cVar);
                textView2.setGravity(17);
                addView(textView2, zdf.t(-2, -2, 1, 0, 9, 0, 18));
                return;
            default:
                setOrientation(1);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.setClipChildren(false);
                frameLayout2.setClipToPadding(false);
                frameLayout2.addView(new lgb(context, 70, 0), zdf.c(-1.0f, -1));
                xf0 xf0Var = new xf0(context);
                this.b = xf0Var;
                xf0Var.setRoundRadius(cm.M(50.0f));
                frameLayout2.addView(xf0Var, zdf.d(100, 100.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                addView(frameLayout2, zdf.c(150.0f, -1));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                xv2.t(textView3, 1, 20.0f);
                int i2 = j6c.d5;
                m7c.X(textView3, i2, f6cVar);
                textView3.setGravity(17);
                addView(textView3, zdf.t(-2, -2, 1, 0, 2, 0, 0));
                mi6 mi6Var = new mi6(context, f6cVar);
                this.d = mi6Var;
                m7c.G(mi6Var, j6c.Rc, f6cVar);
                mi6Var.setTextSize(1, 14.0f);
                m7c.X(mi6Var, i2, f6cVar);
                mi6Var.setGravity(17);
                addView(mi6Var, zdf.t(-2, -2, 1, 0, 9, 0, 18));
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
                q qVar = (q) this.d;
                paint.setColor(j6c.u0(j6c.c5, qVar.h0));
                int left = qVar.I[0].getLeft() - cm.M(13.0f);
                float M = cm.M(91.0f);
                e7 e7Var = qVar.J;
                if (e7Var.getVisibility() == 0) {
                    f = e7Var.getAlpha() * cm.M(25.0f);
                } else {
                    f = 0.0f;
                }
                rectF.set(left, cm.M(5.0f), left + ((int) (M + f)), cm.M(37.0f));
                canvas.drawRoundRect(rectF, cm.M(16.0f), cm.M(16.0f), paint);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(32.0f), 1073741824));
                return;
            case 4:
                TextView textView = (TextView) this.c;
                TextView textView2 = (TextView) this.b;
                ei9 ei9Var = (ei9) this.d;
                int size = View.MeasureSpec.getSize(i2);
                if (View.MeasureSpec.getMode(i2) != 0) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), Integer.MIN_VALUE);
                    textView2.measure(makeMeasureSpec, 0);
                    textView.measure(makeMeasureSpec, 0);
                    int z = y40.z(24.0f, (((size - getPaddingTop()) - getPaddingBottom()) - textView2.getMeasuredHeight()) - textView.getMeasuredHeight(), cm.M(130.0f));
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ei9Var.getLayoutParams();
                    if (z < cm.M(56.0f)) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    if (ei9Var.getVisibility() != i3) {
                        ei9Var.setVisibility(i3);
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

    public fk2(q qVar, Context context) {
        super(context);
        this.a = (byte) 1;
        this.d = qVar;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    public fk2(gk2 gk2Var, Context context, int i) {
        super(context);
        this.a = (byte) 0;
        int i2 = j6c.A6;
        f6c f6cVar = gk2Var.b;
        j6c.u0(i2, f6cVar);
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.b = imageView;
            m7c.s(imageView, i2, f6cVar, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(i);
        }
        ko koVar = new ko(context, false, true, false);
        this.c = koVar;
        koVar.setTextSize(cm.M(13.0f));
        m7c.U(koVar, i2, f6cVar);
        koVar.setIncludeFontPadding(false);
        koVar.setTypeface(cm.o());
        View view = new View(context);
        this.d = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230874).mutate();
        m7c.x(this, mutate, i2, f6cVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        if (on6.a0) {
            addView(view, zdf.t(16, 16, 16, 11, 0, 3, 0));
            addView(koVar, zdf.t(-2, 16, 16, 0, 0, ((ImageView) this.b) != null ? 3 : 11, 0));
            View view2 = (ImageView) this.b;
            if (view2 != null) {
                addView(view2, zdf.t(16, 16, 16, 0, 0, 11, 0));
            }
        } else {
            View view3 = (ImageView) this.b;
            if (view3 != null) {
                addView(view3, zdf.t(16, 16, 16, 11, 0, 3, 0));
            }
            addView(koVar, zdf.t(-2, 16, 16, ((ImageView) this.b) == null ? 11 : 0, 0, 3, 0));
            addView(view, zdf.t(16, 16, 16, 0, 0, 11, 0));
        }
        int i3 = j6c.c6;
        Drawable V = j6c.V(j6c.u0(i3, f6cVar), 16, 16);
        i7c M = m7c.M(i3);
        setBackground(V);
        m7c.j(this, V, null, M, f6cVar);
        setClickable(true);
    }

    public fk2(Context context, TextView textView, TextView textView2, ei9 ei9Var) {
        super(context);
        this.a = (byte) 4;
        this.b = textView;
        this.c = textView2;
        this.d = ei9Var;
    }

    public fk2(LaunchActivity launchActivity, int i, j7a j7aVar, nn0 nn0Var, String str) {
        super(launchActivity);
        this.a = (byte) 5;
        setOrientation(1);
        setGravity(1);
        ImageView imageView = new ImageView(launchActivity);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setPadding(cm.M(17.0f), cm.M(17.0f), cm.M(17.0f), cm.M(17.0f));
        hn0 c = j7aVar.c(imageView, nn0Var, false);
        wz8.s(c, cm.M(26.0f), 3.0f);
        this.c = c;
        imageView.setBackground(c);
        imageView.setForeground(new InsetDrawable((Drawable) j6c.f0(cm.M(52.0f), 0, lq2.o(-1, 51)), cm.M(3.0f)));
        imageView.setColorFilter(-1);
        addView(imageView, zdf.t(58, 58, 1, 0, 3, 0, 0));
        TextView textView = new TextView(launchActivity);
        this.d = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine(true);
        textView.setGravity(1);
        addView(textView, zdf.t(-2, -2, 1, 0, 6, 0, 0));
        imageView.setImageResource(i);
        textView.setText(str);
        setContentDescription(str);
    }

    public fk2(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 3:
                super(context);
                setOrientation(1);
                xf0 xf0Var = new xf0(context);
                this.b = xf0Var;
                xf0Var.setRoundRadius(cm.M(35.0f));
                addView(xf0Var, zdf.r(70, 70, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTypeface(cm.o());
                textView.setTextSize(1, 20.0f);
                textView.setGravity(17);
                addView(textView, zdf.s(-1, -2, 0, 0.0f, 11.33f, 0.0f, 7.0f));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(cm.M(2.0f), 1.0f);
                textView2.setGravity(17);
                addView(textView2, zdf.o(-1, -2));
                return;
            default:
                return;
        }
    }
}
