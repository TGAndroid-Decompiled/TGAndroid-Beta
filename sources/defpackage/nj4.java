package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
public final class nj4 extends FrameLayout implements tue {
    public ValueAnimator H;
    public boolean I;
    public final un J;
    public final Paint K;
    public final FiltersSetupActivity L;
    public final kpa a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final mj4 n;
    public boolean r;
    public final ge6 s;
    public boolean w;
    public float x;
    public mf7 y;

    public nj4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        wue wueVar;
        int i4;
        float f;
        float f2;
        int i5;
        int i6;
        float f3;
        float f4;
        int i7;
        float f5;
        float f6;
        int i8;
        this.L = filtersSetupActivity;
        this.d = -2;
        this.e = -1;
        this.r = false;
        this.J = new un(this, 0L, 420L, t43.h);
        this.K = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231637);
        int i9 = ave.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        bwe.s(imageView, i9, null, mode);
        imageView.setContentDescription(rf6.M0(2131750628, null));
        imageView.setClickable(true);
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, g2i.d(48, 48.0f, i | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        if (rf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(view, g2i.d(20, 20.0f, i2 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        kpa kpaVar = new kpa(context);
        this.a = kpaVar;
        kpaVar.setPadding(0, pm.M(4.0f), 0, pm.M(4.0f));
        bwe.W(kpaVar, ave.A6, null);
        kpaVar.setTextSize(16);
        kpaVar.setMaxLines(1);
        if (rf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        kpaVar.setGravity(i3 | 16);
        Drawable drawable = getContext().getDrawable(2131232505);
        bwe.x(this, drawable, i9, null, mode);
        kpaVar.i(drawable);
        int i10 = ave.xi;
        wueVar = ((e) filtersSetupActivity).resourceProvider;
        kpaVar.setEmojiColor(ave.u0(i10, wueVar));
        boolean z = rf6.a0;
        if (z) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        int i11 = i4 | 48;
        if (z) {
            f = 80.0f;
        } else {
            f = 64.0f;
        }
        if (z) {
            f2 = 64.0f;
        } else {
            f2 = 80.0f;
        }
        addView(kpaVar, g2i.d(-1, -2.0f, i11, f, 10.0f, f2, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        bwe.X(textView, ave.t6, null);
        textView.setTextSize(1, 13.0f);
        if (rf6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        textView.setGravity(i5);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setPadding(0, 0, 0, 0);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z2 = rf6.a0;
        if (z2) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        int i12 = i6 | 48;
        if (z2) {
            f3 = 80.0f;
        } else {
            f3 = 64.0f;
        }
        if (z2) {
            f4 = 64.0f;
        } else {
            f4 = 80.0f;
        }
        addView(textView, g2i.d(-2, -2.0f, i12, f3, 35.0f, f4, 0.0f));
        textView.setVisibility(8);
        ge6 ge6Var = new ge6();
        this.s = ge6Var;
        ge6Var.D = true;
        ge6Var.t = 2.0f;
        int i13 = ave.c6;
        int v0 = ave.v0(null, i13, false);
        ge6Var.g(ave.q1(0.4f, v0), ave.q1(1.0f, v0), ave.q1(0.9f, v0), ave.q1(1.7f, v0));
        int M = pm.M(1.0f);
        ge6Var.x.setStrokeWidth(M);
        ge6Var.j(40.0f);
        mj4 mj4Var = new mj4(this, context, M, (byte) 0);
        this.n = mj4Var;
        ge6Var.setCallback(mj4Var);
        mj4Var.setFocusable(false);
        mj4Var.setScaleType(scaleType);
        rq9 d0 = ave.d0(v0, 1, -1);
        xve M2 = bwe.M(i13);
        mj4Var.setBackground(d0);
        bwe.j(mj4Var, d0, null, M2, null);
        bwe.s(mj4Var, i9, null, mode);
        mj4Var.setContentDescription(rf6.M0(2131750627, null));
        mj4Var.setVisibility(8);
        mj4Var.setImageResource(2131232222);
        bwe.s(mj4Var, i9, null, mode);
        boolean z3 = rf6.a0;
        if (z3) {
            i7 = 3;
        } else {
            i7 = 5;
        }
        int i14 = i7 | 16;
        if (z3) {
            f5 = 52.0f;
        } else {
            f5 = 6.0f;
        }
        if (z3) {
            f6 = 6.0f;
        } else {
            f6 = 52.0f;
        }
        addView(mj4Var, g2i.d(40, 40.0f, i14, f5, 0.0f, f6, 0.0f));
        mj4Var.setOnClickListener(new dg3(this, (byte) 18));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        rq9 d02 = ave.d0(ave.v0(null, i13, false), 1, -1);
        xve M3 = bwe.M(i13);
        imageView2.setBackground(d02);
        bwe.j(imageView2, d02, null, M3, null);
        bwe.s(imageView2, i9, null, mode);
        imageView2.setImageResource(2131232056);
        imageView2.setContentDescription(rf6.M0(2131754834, null));
        if (rf6.a0) {
            i8 = 3;
        } else {
            i8 = 5;
        }
        addView(imageView2, g2i.d(40, 40.0f, i8 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public mf7 getCurrentFilter() {
        return this.y;
    }

    public float getDraggingProgress() {
        return this.J.c;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        float e = this.J.e(this.I);
        int i = 0;
        if (e > 0.0f) {
            int v0 = ave.v0(null, ave.X5, false);
            Paint paint = this.K;
            paint.setColor(v0);
            paint.setAlpha((int) (255.0f * e));
            paint.setShadowLayer(pm.M(12.0f) * e, 0.0f, pm.M(3.0f), ave.q1(e, 301989888));
            float M2 = pm.M(8.0f) * e;
            float M3 = pm.M(12.0f) * e;
            canvas.drawRoundRect(M2, 0.0f, getWidth() - M2, getHeight(), M3, M3, paint);
        }
        if (this.w && e < 1.0f) {
            int alpha = ave.h0.getAlpha();
            ave.h0.setAlpha((int) ((1.0f - e) * alpha));
            if (rf6.a0) {
                M = 0.0f;
            } else {
                M = pm.M(62.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (rf6.a0) {
                i = pm.M(62.0f);
            }
            canvas.drawLine(M, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ave.h0);
            ave.h0.setAlpha(alpha);
        }
        mf7 mf7Var = this.y;
        if (mf7Var != null) {
            boolean z = mf7Var.p;
            float f = this.x;
            if (z) {
                if (f != 1.0f) {
                    this.x = f + 0.10666667f;
                    invalidate();
                }
            } else if (f != 0.0f) {
                this.x = f - 0.10666667f;
                invalidate();
            }
        }
        float i2 = Utilities.i(this.x, 1.0f, 0.0f);
        this.x = i2;
        kpa kpaVar = this.a;
        kpaVar.setRightDrawableScale(i2);
        kpaVar.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), 1073741824));
    }

    public void setDragging(boolean z) {
        if (this.I == z) {
            return;
        }
        this.I = z;
        invalidate();
    }

    public void setOnOptionsClick(View.OnClickListener onClickListener) {
        this.h.setOnClickListener(onClickListener);
    }

    public void setOnReorderButtonTouchListener(View.OnTouchListener onTouchListener) {
        this.c.setOnTouchListener(onTouchListener);
    }

    @Override
    public final void updateColors() {
        wue wueVar;
        try {
            kpa kpaVar = this.a;
            if (kpaVar != null) {
                int i = ave.xi;
                wueVar = ((e) this.L).resourceProvider;
                kpaVar.setEmojiColor(ave.u0(i, wueVar));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
