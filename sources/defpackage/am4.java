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
public final class am4 extends FrameLayout implements rle {
    public ValueAnimator H;
    public boolean I;
    public final sn J;
    public final Paint K;
    public final FiltersSetupActivity L;
    public final bwa a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final zl4 n;
    public boolean r;
    public final uh6 s;
    public boolean w;
    public float x;
    public sj7 y;

    public am4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        ule uleVar;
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
        this.J = new sn(this, 0L, 420L, i63.h);
        this.K = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231637);
        int i9 = yle.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ane.s(imageView, i9, null, mode);
        imageView.setContentDescription(fj6.M0(2131750628, null));
        imageView.setClickable(true);
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, euh.d(48, 48.0f, i | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        if (fj6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(view, euh.d(20, 20.0f, i2 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        bwa bwaVar = new bwa(context);
        this.a = bwaVar;
        bwaVar.setPadding(0, nm.M(4.0f), 0, nm.M(4.0f));
        ane.W(bwaVar, yle.A6, null);
        bwaVar.setTextSize(16);
        bwaVar.setMaxLines(1);
        if (fj6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        bwaVar.setGravity(i3 | 16);
        Drawable drawable = getContext().getDrawable(2131232505);
        ane.x(this, drawable, i9, null, mode);
        bwaVar.i(drawable);
        int i10 = yle.xi;
        uleVar = ((e) filtersSetupActivity).resourceProvider;
        bwaVar.setEmojiColor(yle.u0(i10, uleVar));
        boolean z = fj6.a0;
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
        addView(bwaVar, euh.d(-1, -2.0f, i11, f, 10.0f, f2, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        ane.X(textView, yle.t6, null);
        textView.setTextSize(1, 13.0f);
        if (fj6.a0) {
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
        boolean z2 = fj6.a0;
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
        addView(textView, euh.d(-2, -2.0f, i12, f3, 35.0f, f4, 0.0f));
        textView.setVisibility(8);
        uh6 uh6Var = new uh6();
        this.s = uh6Var;
        uh6Var.D = true;
        uh6Var.t = 2.0f;
        int i13 = yle.c6;
        int v0 = yle.v0(null, i13, false);
        uh6Var.g(yle.q1(0.4f, v0), yle.q1(1.0f, v0), yle.q1(0.9f, v0), yle.q1(1.7f, v0));
        int M = nm.M(1.0f);
        uh6Var.x.setStrokeWidth(M);
        uh6Var.j(40.0f);
        zl4 zl4Var = new zl4(this, context, M, (byte) 0);
        this.n = zl4Var;
        uh6Var.setCallback(zl4Var);
        zl4Var.setFocusable(false);
        zl4Var.setScaleType(scaleType);
        qw9 d0 = yle.d0(v0, 1, -1);
        wme M2 = ane.M(i13);
        zl4Var.setBackground(d0);
        ane.j(zl4Var, d0, null, M2, null);
        ane.s(zl4Var, i9, null, mode);
        zl4Var.setContentDescription(fj6.M0(2131750627, null));
        zl4Var.setVisibility(8);
        zl4Var.setImageResource(2131232222);
        ane.s(zl4Var, i9, null, mode);
        boolean z3 = fj6.a0;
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
        addView(zl4Var, euh.d(40, 40.0f, i14, f5, 0.0f, f6, 0.0f));
        zl4Var.setOnClickListener(new uh3(this, (byte) 18));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        qw9 d02 = yle.d0(yle.v0(null, i13, false), 1, -1);
        wme M3 = ane.M(i13);
        imageView2.setBackground(d02);
        ane.j(imageView2, d02, null, M3, null);
        ane.s(imageView2, i9, null, mode);
        imageView2.setImageResource(2131232056);
        imageView2.setContentDescription(fj6.M0(2131754834, null));
        if (fj6.a0) {
            i8 = 3;
        } else {
            i8 = 5;
        }
        addView(imageView2, euh.d(40, 40.0f, i8 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public sj7 getCurrentFilter() {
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
            int v0 = yle.v0(null, yle.X5, false);
            Paint paint = this.K;
            paint.setColor(v0);
            paint.setAlpha((int) (255.0f * e));
            paint.setShadowLayer(nm.M(12.0f) * e, 0.0f, nm.M(3.0f), yle.q1(e, 301989888));
            float M2 = nm.M(8.0f) * e;
            float M3 = nm.M(12.0f) * e;
            canvas.drawRoundRect(M2, 0.0f, getWidth() - M2, getHeight(), M3, M3, paint);
        }
        if (this.w && e < 1.0f) {
            int alpha = yle.h0.getAlpha();
            yle.h0.setAlpha((int) ((1.0f - e) * alpha));
            if (fj6.a0) {
                M = 0.0f;
            } else {
                M = nm.M(62.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fj6.a0) {
                i = nm.M(62.0f);
            }
            canvas.drawLine(M, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, yle.h0);
            yle.h0.setAlpha(alpha);
        }
        sj7 sj7Var = this.y;
        if (sj7Var != null) {
            boolean z = sj7Var.p;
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
        bwa bwaVar = this.a;
        bwaVar.setRightDrawableScale(i2);
        bwaVar.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), 1073741824));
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
        ule uleVar;
        try {
            bwa bwaVar = this.a;
            if (bwaVar != null) {
                int i = yle.xi;
                uleVar = ((e) this.L).resourceProvider;
                bwaVar.setEmojiColor(yle.u0(i, uleVar));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
