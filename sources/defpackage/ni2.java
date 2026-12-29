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
public final class ni2 extends LinearLayout {
    public final byte a;
    public Object b;
    public Object c;
    public View d;

    public ni2(Context context, ule uleVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 7:
                super(context);
                setOrientation(1);
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                ufe ufeVar = new ufe(context, 70, 0);
                frameLayout.addView(ufeVar, euh.c(-1.0f, -1));
                btf btfVar = new btf(170, context, false);
                this.b = btfVar;
                btfVar.setStarParticlesView(ufeVar);
                frameLayout.addView(btfVar, euh.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                btfVar.setPaused(false);
                addView(frameLayout, euh.c(180.0f, -1));
                TextView textView = new TextView(context);
                this.c = textView;
                eu2.t(textView, 1, 20.0f);
                int i = yle.d5;
                ane.X(textView, i, uleVar);
                textView.setGravity(17);
                addView(textView, euh.t(-2, -2, 1, 0, 2, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                ane.X(textView2, i, uleVar);
                textView2.setGravity(17);
                addView(textView2, euh.t(-2, -2, 1, 0, 9, 0, 18));
                return;
            default:
                setOrientation(1);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.setClipChildren(false);
                frameLayout2.setClipToPadding(false);
                frameLayout2.addView(new r8b(context, 70, 0), euh.c(-1.0f, -1));
                cg0 cg0Var = new cg0(context);
                this.b = cg0Var;
                cg0Var.setRoundRadius(nm.M(50.0f));
                frameLayout2.addView(cg0Var, euh.d(100, 100.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                addView(frameLayout2, euh.c(150.0f, -1));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                eu2.t(textView3, 1, 20.0f);
                int i2 = yle.d5;
                ane.X(textView3, i2, uleVar);
                textView3.setGravity(17);
                addView(textView3, euh.t(-2, -2, 1, 0, 2, 0, 0));
                od6 od6Var = new od6(context, uleVar);
                this.d = od6Var;
                ane.G(od6Var, yle.Rc, uleVar);
                od6Var.setTextSize(1, 14.0f);
                ane.X(od6Var, i2, uleVar);
                od6Var.setGravity(17);
                addView(od6Var, euh.t(-2, -2, 1, 0, 9, 0, 18));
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
                paint.setColor(yle.u0(yle.c5, qVar.h0));
                int left = qVar.I[0].getLeft() - nm.M(13.0f);
                float M = nm.M(91.0f);
                c7 c7Var = qVar.J;
                if (c7Var.getVisibility() == 0) {
                    f = c7Var.getAlpha() * nm.M(25.0f);
                } else {
                    f = 0.0f;
                }
                rectF.set(left, nm.M(5.0f), left + ((int) (M + f)), nm.M(37.0f));
                canvas.drawRoundRect(rectF, nm.M(16.0f), nm.M(16.0f), paint);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(32.0f), 1073741824));
                return;
            case 4:
                TextView textView = (TextView) this.c;
                TextView textView2 = (TextView) this.b;
                lc9 lc9Var = (lc9) this.d;
                int size = View.MeasureSpec.getSize(i2);
                if (View.MeasureSpec.getMode(i2) != 0) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), Integer.MIN_VALUE);
                    textView2.measure(makeMeasureSpec, 0);
                    textView.measure(makeMeasureSpec, 0);
                    int z = h50.z(24.0f, (((size - getPaddingTop()) - getPaddingBottom()) - textView2.getMeasuredHeight()) - textView.getMeasuredHeight(), nm.M(130.0f));
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) lc9Var.getLayoutParams();
                    if (z < nm.M(56.0f)) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    if (lc9Var.getVisibility() != i3) {
                        lc9Var.setVisibility(i3);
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

    public ni2(q qVar, Context context) {
        super(context);
        this.a = (byte) 1;
        this.d = qVar;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    public ni2(oi2 oi2Var, Context context, int i) {
        super(context);
        this.a = (byte) 0;
        int i2 = yle.A6;
        ule uleVar = oi2Var.b;
        yle.u0(i2, uleVar);
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.b = imageView;
            ane.s(imageView, i2, uleVar, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(i);
        }
        vo voVar = new vo(context, false, true, false);
        this.c = voVar;
        voVar.setTextSize(nm.M(13.0f));
        ane.U(voVar, i2, uleVar);
        voVar.setIncludeFontPadding(false);
        voVar.setTypeface(nm.o());
        View view = new View(context);
        this.d = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230875).mutate();
        ane.x(this, mutate, i2, uleVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        if (fj6.a0) {
            addView(view, euh.t(16, 16, 16, 11, 0, 3, 0));
            addView(voVar, euh.t(-2, 16, 16, 0, 0, ((ImageView) this.b) != null ? 3 : 11, 0));
            View view2 = (ImageView) this.b;
            if (view2 != null) {
                addView(view2, euh.t(16, 16, 16, 0, 0, 11, 0));
            }
        } else {
            View view3 = (ImageView) this.b;
            if (view3 != null) {
                addView(view3, euh.t(16, 16, 16, 11, 0, 3, 0));
            }
            addView(voVar, euh.t(-2, 16, 16, ((ImageView) this.b) == null ? 11 : 0, 0, 3, 0));
            addView(view, euh.t(16, 16, 16, 0, 0, 11, 0));
        }
        int i3 = yle.c6;
        Drawable W = yle.W(yle.u0(i3, uleVar), 16, 16);
        wme M = ane.M(i3);
        setBackground(W);
        ane.j(this, W, null, M, uleVar);
        setClickable(true);
    }

    public ni2(Context context, TextView textView, TextView textView2, lc9 lc9Var) {
        super(context);
        this.a = (byte) 4;
        this.b = textView;
        this.c = textView2;
        this.d = lc9Var;
    }

    public ni2(LaunchActivity launchActivity, int i, w0a w0aVar, nn0 nn0Var, String str) {
        super(launchActivity);
        this.a = (byte) 5;
        setOrientation(1);
        setGravity(1);
        ImageView imageView = new ImageView(launchActivity);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setPadding(nm.M(17.0f), nm.M(17.0f), nm.M(17.0f), nm.M(17.0f));
        in0 c = w0aVar.c(imageView, nn0Var, false);
        nu8.s(c, nm.M(26.0f), 3.0f);
        this.c = c;
        imageView.setBackground(c);
        imageView.setForeground(new InsetDrawable((Drawable) yle.g0(nm.M(52.0f), 0, so2.p(-1, 51)), nm.M(3.0f)));
        imageView.setColorFilter(-1);
        addView(imageView, euh.t(58, 58, 1, 0, 3, 0, 0));
        TextView textView = new TextView(launchActivity);
        this.d = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine(true);
        textView.setGravity(1);
        addView(textView, euh.t(-2, -2, 1, 0, 6, 0, 0));
        imageView.setImageResource(i);
        textView.setText(str);
        setContentDescription(str);
    }

    public ni2(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 3:
                super(context);
                setOrientation(1);
                cg0 cg0Var = new cg0(context);
                this.b = cg0Var;
                cg0Var.setRoundRadius(nm.M(35.0f));
                addView(cg0Var, euh.r(70, 70, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTypeface(nm.o());
                textView.setTextSize(1, 20.0f);
                textView.setGravity(17);
                addView(textView, euh.s(-1, -2, 0, 0.0f, 11.33f, 0.0f, 7.0f));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(nm.M(2.0f), 1.0f);
                textView2.setGravity(17);
                addView(textView2, euh.o(-1, -2));
                return;
            default:
                return;
        }
    }
}
