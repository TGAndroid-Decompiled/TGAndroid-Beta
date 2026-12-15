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

    public cj2(Context context, cyb cybVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 7:
                super(context);
                setOrientation(1);
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                zrb zrbVar = new zrb(context, 70, 0);
                frameLayout.addView(zrbVar, l3f.c(-1.0f, -1));
                t2d t2dVar = new t2d(170, context, false);
                this.b = t2dVar;
                t2dVar.setStarParticlesView(zrbVar);
                frameLayout.addView(t2dVar, l3f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                t2dVar.setPaused(false);
                addView(frameLayout, l3f.c(180.0f, -1));
                TextView textView = new TextView(context);
                this.c = textView;
                zu2.r(textView, 1, 20.0f);
                int i = gyb.d5;
                izb.X(textView, i, cybVar);
                textView.setGravity(17);
                addView(textView, l3f.t(-2, -2, 1, 0, 2, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                izb.X(textView2, i, cybVar);
                textView2.setGravity(17);
                addView(textView2, l3f.t(-2, -2, 1, 0, 9, 0, 18));
                return;
            default:
                setOrientation(1);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.setClipChildren(false);
                frameLayout2.setClipToPadding(false);
                frameLayout2.addView(new s8b(context, 70, 0), l3f.c(-1.0f, -1));
                mf0 mf0Var = new mf0(context);
                this.b = mf0Var;
                mf0Var.setRoundRadius(bm.M(50.0f));
                frameLayout2.addView(mf0Var, l3f.d(100, 100.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                addView(frameLayout2, l3f.c(150.0f, -1));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                zu2.r(textView3, 1, 20.0f);
                int i2 = gyb.d5;
                izb.X(textView3, i2, cybVar);
                textView3.setGravity(17);
                addView(textView3, l3f.t(-2, -2, 1, 0, 2, 0, 0));
                id6 id6Var = new id6(context, cybVar);
                this.d = id6Var;
                izb.G(id6Var, gyb.Rc, cybVar);
                id6Var.setTextSize(1, 14.0f);
                izb.X(id6Var, i2, cybVar);
                id6Var.setGravity(17);
                addView(id6Var, l3f.t(-2, -2, 1, 0, 9, 0, 18));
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
                paint.setColor(gyb.u0(gyb.c5, pVar.e0));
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
                jb9 jb9Var = (jb9) this.d;
                int size = View.MeasureSpec.getSize(i2);
                if (View.MeasureSpec.getMode(i2) != 0) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), Integer.MIN_VALUE);
                    textView2.measure(makeMeasureSpec, 0);
                    textView.measure(makeMeasureSpec, 0);
                    int z = o40.z(24.0f, (((size - getPaddingTop()) - getPaddingBottom()) - textView2.getMeasuredHeight()) - textView.getMeasuredHeight(), bm.M(130.0f));
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) jb9Var.getLayoutParams();
                    if (z < bm.M(56.0f)) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    if (jb9Var.getVisibility() != i3) {
                        jb9Var.setVisibility(i3);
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
        int i2 = gyb.A6;
        cyb cybVar = dj2Var.b;
        gyb.u0(i2, cybVar);
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.b = imageView;
            izb.s(imageView, i2, cybVar, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(i);
        }
        jo joVar = new jo(context, false, true, false);
        this.c = joVar;
        joVar.setTextSize(bm.M(13.0f));
        izb.U(joVar, i2, cybVar);
        joVar.setIncludeFontPadding(false);
        joVar.setTypeface(bm.o());
        View view = new View(context);
        this.d = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230874).mutate();
        izb.x(this, mutate, i2, cybVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        if (ki6.a0) {
            addView(view, l3f.t(16, 16, 16, 11, 0, 3, 0));
            addView(joVar, l3f.t(-2, 16, 16, 0, 0, ((ImageView) this.b) != null ? 3 : 11, 0));
            View view2 = (ImageView) this.b;
            if (view2 != null) {
                addView(view2, l3f.t(16, 16, 16, 0, 0, 11, 0));
            }
        } else {
            View view3 = (ImageView) this.b;
            if (view3 != null) {
                addView(view3, l3f.t(16, 16, 16, 11, 0, 3, 0));
            }
            addView(joVar, l3f.t(-2, 16, 16, ((ImageView) this.b) == null ? 11 : 0, 0, 3, 0));
            addView(view, l3f.t(16, 16, 16, 0, 0, 11, 0));
        }
        int i3 = gyb.c6;
        Drawable V = gyb.V(gyb.u0(i3, cybVar), 16, 16);
        ezb M = izb.M(i3);
        setBackground(V);
        izb.j(this, V, null, M, cybVar);
        setClickable(true);
    }

    public cj2(Context context, TextView textView, TextView textView2, jb9 jb9Var) {
        super(context);
        this.a = (byte) 4;
        this.b = textView;
        this.c = textView2;
        this.d = jb9Var;
    }

    public cj2(LaunchActivity launchActivity, int i, xz9 xz9Var, xm0 xm0Var, String str) {
        super(launchActivity);
        this.a = (byte) 5;
        setOrientation(1);
        setGravity(1);
        ImageView imageView = new ImageView(launchActivity);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setPadding(bm.M(17.0f), bm.M(17.0f), bm.M(17.0f), bm.M(17.0f));
        rm0 c = xz9Var.c(imageView, xm0Var, false);
        ft8.s(c, bm.M(26.0f), 3.0f);
        this.c = c;
        imageView.setBackground(c);
        imageView.setForeground(new InsetDrawable((Drawable) gyb.f0(bm.M(52.0f), 0, hp2.o(-1, 51)), bm.M(3.0f)));
        imageView.setColorFilter(-1);
        addView(imageView, l3f.t(58, 58, 1, 0, 3, 0, 0));
        TextView textView = new TextView(launchActivity);
        this.d = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine(true);
        textView.setGravity(1);
        addView(textView, l3f.t(-2, -2, 1, 0, 6, 0, 0));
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
                addView(mf0Var, l3f.r(70, 70, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTypeface(bm.o());
                textView.setTextSize(1, 20.0f);
                textView.setGravity(17);
                addView(textView, l3f.s(-1, -2, 0, 0.0f, 11.33f, 0.0f, 7.0f));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(bm.M(2.0f), 1.0f);
                textView2.setGravity(17);
                addView(textView2, l3f.o(-1, -2));
                return;
            default:
                return;
        }
    }
}
