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
public final class il2 extends LinearLayout {
    public final byte a;
    public Object b;
    public Object c;
    public View d;

    public il2(Context context, h8c h8cVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 7:
                super(context);
                setOrientation(1);
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                b2c b2cVar = new b2c(context, 70, 0);
                frameLayout.addView(b2cVar, mgf.c(-1.0f, -1));
                ofd ofdVar = new ofd(170, context, false);
                this.b = ofdVar;
                ofdVar.setStarParticlesView(b2cVar);
                frameLayout.addView(ofdVar, mgf.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                ofdVar.setPaused(false);
                addView(frameLayout, mgf.c(180.0f, -1));
                TextView textView = new TextView(context);
                this.c = textView;
                ax2.t(textView, 1, 20.0f);
                int i = l8c.d5;
                n9c.X(textView, i, h8cVar);
                textView.setGravity(17);
                addView(textView, mgf.t(-2, -2, 1, 0, 2, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                n9c.X(textView2, i, h8cVar);
                textView2.setGravity(17);
                addView(textView2, mgf.t(-2, -2, 1, 0, 9, 0, 18));
                return;
            default:
                setOrientation(1);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.setClipChildren(false);
                frameLayout2.setClipToPadding(false);
                frameLayout2.addView(new iib(context, 70, 0), mgf.c(-1.0f, -1));
                yg0 yg0Var = new yg0(context);
                this.b = yg0Var;
                yg0Var.setRoundRadius(cn.M(50.0f));
                frameLayout2.addView(yg0Var, mgf.d(100, 100.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                addView(frameLayout2, mgf.c(150.0f, -1));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                ax2.t(textView3, 1, 20.0f);
                int i2 = l8c.d5;
                n9c.X(textView3, i2, h8cVar);
                textView3.setGravity(17);
                addView(textView3, mgf.t(-2, -2, 1, 0, 2, 0, 0));
                vj6 vj6Var = new vj6(context, h8cVar);
                this.d = vj6Var;
                n9c.G(vj6Var, l8c.Rc, h8cVar);
                vj6Var.setTextSize(1, 14.0f);
                n9c.X(vj6Var, i2, h8cVar);
                vj6Var.setGravity(17);
                addView(vj6Var, mgf.t(-2, -2, 1, 0, 9, 0, 18));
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
                paint.setColor(l8c.u0(l8c.c5, qVar.h0));
                int left = qVar.I[0].getLeft() - cn.M(13.0f);
                float M = cn.M(91.0f);
                e7 e7Var = qVar.J;
                if (e7Var.getVisibility() == 0) {
                    f = e7Var.getAlpha() * cn.M(25.0f);
                } else {
                    f = 0.0f;
                }
                rectF.set(left, cn.M(5.0f), left + ((int) (M + f)), cn.M(37.0f));
                canvas.drawRoundRect(rectF, cn.M(16.0f), cn.M(16.0f), paint);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), 1073741824));
                return;
            case 4:
                TextView textView = (TextView) this.c;
                TextView textView2 = (TextView) this.b;
                yj9 yj9Var = (yj9) this.d;
                int size = View.MeasureSpec.getSize(i2);
                if (View.MeasureSpec.getMode(i2) != 0) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), Integer.MIN_VALUE);
                    textView2.measure(makeMeasureSpec, 0);
                    textView.measure(makeMeasureSpec, 0);
                    int z = y50.z(24.0f, (((size - getPaddingTop()) - getPaddingBottom()) - textView2.getMeasuredHeight()) - textView.getMeasuredHeight(), cn.M(130.0f));
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) yj9Var.getLayoutParams();
                    if (z < cn.M(56.0f)) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    if (yj9Var.getVisibility() != i3) {
                        yj9Var.setVisibility(i3);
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

    public il2(q qVar, Context context) {
        super(context);
        this.a = (byte) 1;
        this.d = qVar;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    public il2(jl2 jl2Var, Context context, int i) {
        super(context);
        this.a = (byte) 0;
        int i2 = l8c.A6;
        h8c h8cVar = jl2Var.b;
        l8c.u0(i2, h8cVar);
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.b = imageView;
            n9c.s(imageView, i2, h8cVar, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(i);
        }
        kp kpVar = new kp(context, false, true, false);
        this.c = kpVar;
        kpVar.setTextSize(cn.M(13.0f));
        n9c.U(kpVar, i2, h8cVar);
        kpVar.setIncludeFontPadding(false);
        kpVar.setTypeface(cn.o());
        View view = new View(context);
        this.d = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230875).mutate();
        n9c.x(this, mutate, i2, h8cVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        if (xo6.a0) {
            addView(view, mgf.t(16, 16, 16, 11, 0, 3, 0));
            addView(kpVar, mgf.t(-2, 16, 16, 0, 0, ((ImageView) this.b) != null ? 3 : 11, 0));
            View view2 = (ImageView) this.b;
            if (view2 != null) {
                addView(view2, mgf.t(16, 16, 16, 0, 0, 11, 0));
            }
        } else {
            View view3 = (ImageView) this.b;
            if (view3 != null) {
                addView(view3, mgf.t(16, 16, 16, 11, 0, 3, 0));
            }
            addView(kpVar, mgf.t(-2, 16, 16, ((ImageView) this.b) == null ? 11 : 0, 0, 3, 0));
            addView(view, mgf.t(16, 16, 16, 0, 0, 11, 0));
        }
        int i3 = l8c.c6;
        Drawable W = l8c.W(l8c.u0(i3, h8cVar), 16, 16);
        j9c M = n9c.M(i3);
        setBackground(W);
        n9c.j(this, W, null, M, h8cVar);
        setClickable(true);
    }

    public il2(Context context, TextView textView, TextView textView2, yj9 yj9Var) {
        super(context);
        this.a = (byte) 4;
        this.b = textView;
        this.c = textView2;
        this.d = yj9Var;
    }

    public il2(LaunchActivity launchActivity, int i, x8a x8aVar, no0 no0Var, String str) {
        super(launchActivity);
        this.a = (byte) 5;
        setOrientation(1);
        setGravity(1);
        ImageView imageView = new ImageView(launchActivity);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setPadding(cn.M(17.0f), cn.M(17.0f), cn.M(17.0f), cn.M(17.0f));
        io0 c = x8aVar.c(imageView, no0Var, false);
        j19.s(c, cn.M(26.0f), 3.0f);
        this.c = c;
        imageView.setBackground(c);
        imageView.setForeground(new InsetDrawable((Drawable) l8c.g0(cn.M(52.0f), 0, or2.p(-1, 51)), cn.M(3.0f)));
        imageView.setColorFilter(-1);
        addView(imageView, mgf.t(58, 58, 1, 0, 3, 0, 0));
        TextView textView = new TextView(launchActivity);
        this.d = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine(true);
        textView.setGravity(1);
        addView(textView, mgf.t(-2, -2, 1, 0, 6, 0, 0));
        imageView.setImageResource(i);
        textView.setText(str);
        setContentDescription(str);
    }

    public il2(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 3:
                super(context);
                setOrientation(1);
                yg0 yg0Var = new yg0(context);
                this.b = yg0Var;
                yg0Var.setRoundRadius(cn.M(35.0f));
                addView(yg0Var, mgf.r(70, 70, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTypeface(cn.o());
                textView.setTextSize(1, 20.0f);
                textView.setGravity(17);
                addView(textView, mgf.s(-1, -2, 0, 0.0f, 11.33f, 0.0f, 7.0f));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(cn.M(2.0f), 1.0f);
                textView2.setGravity(17);
                addView(textView2, mgf.o(-1, -2));
                return;
            default:
                return;
        }
    }
}
