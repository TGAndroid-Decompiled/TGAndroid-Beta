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
public final class mi2 extends LinearLayout {
    public final byte a;
    public Object b;
    public Object c;
    public View d;

    public mi2(Context context, wie wieVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 7:
                super(context);
                setOrientation(1);
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                yce yceVar = new yce(context, 70, 0);
                frameLayout.addView(yceVar, nqh.c(-1.0f, -1));
                hpf hpfVar = new hpf(170, context, false);
                this.b = hpfVar;
                hpfVar.setStarParticlesView(yceVar);
                frameLayout.addView(hpfVar, nqh.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                hpfVar.setPaused(false);
                addView(frameLayout, nqh.c(180.0f, -1));
                TextView textView = new TextView(context);
                this.c = textView;
                du2.t(textView, 1, 20.0f);
                int i = aje.d5;
                cke.X(textView, i, wieVar);
                textView.setGravity(17);
                addView(textView, nqh.t(-2, -2, 1, 0, 2, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                cke.X(textView2, i, wieVar);
                textView2.setGravity(17);
                addView(textView2, nqh.t(-2, -2, 1, 0, 9, 0, 18));
                return;
            default:
                setOrientation(1);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.setClipChildren(false);
                frameLayout2.setClipToPadding(false);
                frameLayout2.addView(new y6b(context, 70, 0), nqh.c(-1.0f, -1));
                cg0 cg0Var = new cg0(context);
                this.b = cg0Var;
                cg0Var.setRoundRadius(nm.M(50.0f));
                frameLayout2.addView(cg0Var, nqh.d(100, 100.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                addView(frameLayout2, nqh.c(150.0f, -1));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                du2.t(textView3, 1, 20.0f);
                int i2 = aje.d5;
                cke.X(textView3, i2, wieVar);
                textView3.setGravity(17);
                addView(textView3, nqh.t(-2, -2, 1, 0, 2, 0, 0));
                kd6 kd6Var = new kd6(context, wieVar);
                this.d = kd6Var;
                cke.G(kd6Var, aje.Rc, wieVar);
                kd6Var.setTextSize(1, 14.0f);
                cke.X(kd6Var, i2, wieVar);
                kd6Var.setGravity(17);
                addView(kd6Var, nqh.t(-2, -2, 1, 0, 9, 0, 18));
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
                paint.setColor(aje.u0(aje.c5, qVar.h0));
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
                sa9 sa9Var = (sa9) this.d;
                int size = View.MeasureSpec.getSize(i2);
                if (View.MeasureSpec.getMode(i2) != 0) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), Integer.MIN_VALUE);
                    textView2.measure(makeMeasureSpec, 0);
                    textView.measure(makeMeasureSpec, 0);
                    int z = h50.z(24.0f, (((size - getPaddingTop()) - getPaddingBottom()) - textView2.getMeasuredHeight()) - textView.getMeasuredHeight(), nm.M(130.0f));
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) sa9Var.getLayoutParams();
                    if (z < nm.M(56.0f)) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    if (sa9Var.getVisibility() != i3) {
                        sa9Var.setVisibility(i3);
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

    public mi2(q qVar, Context context) {
        super(context);
        this.a = (byte) 1;
        this.d = qVar;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    public mi2(ni2 ni2Var, Context context, int i) {
        super(context);
        this.a = (byte) 0;
        int i2 = aje.A6;
        wie wieVar = ni2Var.b;
        aje.u0(i2, wieVar);
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.b = imageView;
            cke.s(imageView, i2, wieVar, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(i);
        }
        vo voVar = new vo(context, false, true, false);
        this.c = voVar;
        voVar.setTextSize(nm.M(13.0f));
        cke.U(voVar, i2, wieVar);
        voVar.setIncludeFontPadding(false);
        voVar.setTypeface(nm.o());
        View view = new View(context);
        this.d = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230875).mutate();
        cke.x(this, mutate, i2, wieVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        if (ki6.a0) {
            addView(view, nqh.t(16, 16, 16, 11, 0, 3, 0));
            addView(voVar, nqh.t(-2, 16, 16, 0, 0, ((ImageView) this.b) != null ? 3 : 11, 0));
            View view2 = (ImageView) this.b;
            if (view2 != null) {
                addView(view2, nqh.t(16, 16, 16, 0, 0, 11, 0));
            }
        } else {
            View view3 = (ImageView) this.b;
            if (view3 != null) {
                addView(view3, nqh.t(16, 16, 16, 11, 0, 3, 0));
            }
            addView(voVar, nqh.t(-2, 16, 16, ((ImageView) this.b) == null ? 11 : 0, 0, 3, 0));
            addView(view, nqh.t(16, 16, 16, 0, 0, 11, 0));
        }
        int i3 = aje.c6;
        Drawable W = aje.W(aje.u0(i3, wieVar), 16, 16);
        yje M = cke.M(i3);
        setBackground(W);
        cke.j(this, W, null, M, wieVar);
        setClickable(true);
    }

    public mi2(Context context, TextView textView, TextView textView2, sa9 sa9Var) {
        super(context);
        this.a = (byte) 4;
        this.b = textView;
        this.c = textView2;
        this.d = sa9Var;
    }

    public mi2(LaunchActivity launchActivity, int i, dz9 dz9Var, nn0 nn0Var, String str) {
        super(launchActivity);
        this.a = (byte) 5;
        setOrientation(1);
        setGravity(1);
        ImageView imageView = new ImageView(launchActivity);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setPadding(nm.M(17.0f), nm.M(17.0f), nm.M(17.0f), nm.M(17.0f));
        in0 c = dz9Var.c(imageView, nn0Var, false);
        vs8.s(c, nm.M(26.0f), 3.0f);
        this.c = c;
        imageView.setBackground(c);
        imageView.setForeground(new InsetDrawable((Drawable) aje.g0(nm.M(52.0f), 0, ro2.p(-1, 51)), nm.M(3.0f)));
        imageView.setColorFilter(-1);
        addView(imageView, nqh.t(58, 58, 1, 0, 3, 0, 0));
        TextView textView = new TextView(launchActivity);
        this.d = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine(true);
        textView.setGravity(1);
        addView(textView, nqh.t(-2, -2, 1, 0, 6, 0, 0));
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
                cg0 cg0Var = new cg0(context);
                this.b = cg0Var;
                cg0Var.setRoundRadius(nm.M(35.0f));
                addView(cg0Var, nqh.r(70, 70, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTypeface(nm.o());
                textView.setTextSize(1, 20.0f);
                textView.setGravity(17);
                addView(textView, nqh.s(-1, -2, 0, 0.0f, 11.33f, 0.0f, 7.0f));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(nm.M(2.0f), 1.0f);
                textView2.setGravity(17);
                addView(textView2, nqh.o(-1, -2));
                return;
            default:
                return;
        }
    }
}
