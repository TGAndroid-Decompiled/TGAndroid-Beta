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
public final class tp4 extends FrameLayout implements hrd {
    public ValueAnimator H;
    public boolean I;
    public final go J;
    public final Paint K;
    public final FiltersSetupActivity L;
    public final i5b a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final sp4 n;
    public boolean r;
    public final wn6 s;
    public boolean w;
    public float x;
    public qp7 y;

    public tp4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        krd krdVar;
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
        this.J = new go(this, 0L, 420L, d93.h);
        this.K = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231637);
        int i9 = ord.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qsd.s(imageView, i9, null, mode);
        imageView.setContentDescription(qo6.M0(2131750628, null));
        imageView.setClickable(true);
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, tzg.d(48, 48.0f, i | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        if (qo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(view, tzg.d(20, 20.0f, i2 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        i5b i5bVar = new i5b(context);
        this.a = i5bVar;
        i5bVar.setPadding(0, an.M(4.0f), 0, an.M(4.0f));
        qsd.W(i5bVar, ord.A6, null);
        i5bVar.setTextSize(16);
        i5bVar.setMaxLines(1);
        if (qo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        i5bVar.setGravity(i3 | 16);
        Drawable drawable = getContext().getDrawable(2131232505);
        qsd.x(this, drawable, i9, null, mode);
        i5bVar.i(drawable);
        int i10 = ord.xi;
        krdVar = ((e) filtersSetupActivity).resourceProvider;
        i5bVar.setEmojiColor(ord.u0(i10, krdVar));
        boolean z = qo6.a0;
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
        addView(i5bVar, tzg.d(-1, -2.0f, i11, f, 10.0f, f2, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        qsd.X(textView, ord.t6, null);
        textView.setTextSize(1, 13.0f);
        if (qo6.a0) {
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
        boolean z2 = qo6.a0;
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
        addView(textView, tzg.d(-2, -2.0f, i12, f3, 35.0f, f4, 0.0f));
        textView.setVisibility(8);
        wn6 wn6Var = new wn6();
        this.s = wn6Var;
        wn6Var.D = true;
        wn6Var.t = 2.0f;
        int i13 = ord.c6;
        int v0 = ord.v0(null, i13, false);
        wn6Var.h(ord.q1(0.4f, v0), ord.q1(1.0f, v0), ord.q1(0.9f, v0), ord.q1(1.7f, v0));
        int M = an.M(1.0f);
        wn6Var.x.setStrokeWidth(M);
        wn6Var.k(40.0f);
        sp4 sp4Var = new sp4(this, context, M, (byte) 0);
        this.n = sp4Var;
        wn6Var.setCallback(sp4Var);
        sp4Var.setFocusable(false);
        sp4Var.setScaleType(scaleType);
        e4a d0 = ord.d0(v0, 1, -1);
        msd M2 = qsd.M(i13);
        sp4Var.setBackground(d0);
        qsd.j(sp4Var, d0, null, M2, null);
        qsd.s(sp4Var, i9, null, mode);
        sp4Var.setContentDescription(qo6.M0(2131750627, null));
        sp4Var.setVisibility(8);
        sp4Var.setImageResource(2131232222);
        qsd.s(sp4Var, i9, null, mode);
        boolean z3 = qo6.a0;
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
        addView(sp4Var, tzg.d(40, 40.0f, i14, f5, 0.0f, f6, 0.0f));
        sp4Var.setOnClickListener(new pk3(this, (byte) 18));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        e4a d02 = ord.d0(ord.v0(null, i13, false), 1, -1);
        msd M3 = qsd.M(i13);
        imageView2.setBackground(d02);
        qsd.j(imageView2, d02, null, M3, null);
        qsd.s(imageView2, i9, null, mode);
        imageView2.setImageResource(2131232056);
        imageView2.setContentDescription(qo6.M0(2131754834, null));
        if (qo6.a0) {
            i8 = 3;
        } else {
            i8 = 5;
        }
        addView(imageView2, tzg.d(40, 40.0f, i8 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public qp7 getCurrentFilter() {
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
            int v0 = ord.v0(null, ord.X5, false);
            Paint paint = this.K;
            paint.setColor(v0);
            paint.setAlpha((int) (255.0f * e));
            paint.setShadowLayer(an.M(12.0f) * e, 0.0f, an.M(3.0f), ord.q1(e, 301989888));
            float M2 = an.M(8.0f) * e;
            float M3 = an.M(12.0f) * e;
            canvas.drawRoundRect(M2, 0.0f, getWidth() - M2, getHeight(), M3, M3, paint);
        }
        if (this.w && e < 1.0f) {
            int alpha = ord.h0.getAlpha();
            ord.h0.setAlpha((int) ((1.0f - e) * alpha));
            if (qo6.a0) {
                M = 0.0f;
            } else {
                M = an.M(62.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (qo6.a0) {
                i = an.M(62.0f);
            }
            canvas.drawLine(M, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ord.h0);
            ord.h0.setAlpha(alpha);
        }
        qp7 qp7Var = this.y;
        if (qp7Var != null) {
            boolean z = qp7Var.p;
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
        i5b i5bVar = this.a;
        i5bVar.setRightDrawableScale(i2);
        i5bVar.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), 1073741824));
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
        krd krdVar;
        try {
            i5b i5bVar = this.a;
            if (i5bVar != null) {
                int i = ord.xi;
                krdVar = ((e) this.L).resourceProvider;
                i5bVar.setEmojiColor(ord.u0(i, krdVar));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
