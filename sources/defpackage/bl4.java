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
public final class bl4 extends FrameLayout implements h0c {
    public ValueAnimator E;
    public boolean F;
    public final gn G;
    public final Paint H;
    public final FiltersSetupActivity I;
    public final xxa a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final al4 n;
    public boolean r;
    public final ci6 s;
    public boolean w;
    public float x;
    public vj7 y;

    public bl4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        k0c k0cVar;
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
        this.I = filtersSetupActivity;
        this.d = -2;
        this.e = -1;
        this.r = false;
        this.G = new gn(this, 0L, 420L, a73.h);
        this.H = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231636);
        int i9 = p0c.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        r1c.s(imageView, i9, null, mode);
        imageView.setContentDescription(wi6.M0(2131750661, null));
        imageView.setClickable(true);
        if (wi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, n6f.d(48, 48.0f, i | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        if (wi6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(view, n6f.d(20, 20.0f, i2 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        xxa xxaVar = new xxa(context);
        this.a = xxaVar;
        xxaVar.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
        r1c.W(xxaVar, p0c.A6, null);
        xxaVar.setTextSize(16);
        xxaVar.setMaxLines(1);
        if (wi6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        xxaVar.setGravity(i3 | 16);
        Drawable drawable = getContext().getDrawable(2131232504);
        r1c.x(this, drawable, i9, null, mode);
        xxaVar.i(drawable);
        int i10 = p0c.xi;
        k0cVar = ((e) filtersSetupActivity).resourceProvider;
        xxaVar.setEmojiColor(p0c.u0(i10, k0cVar));
        boolean z = wi6.a0;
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
        addView(xxaVar, n6f.d(-1, -2.0f, i11, f, 10.0f, f2, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        r1c.X(textView, p0c.t6, null);
        textView.setTextSize(1, 13.0f);
        if (wi6.a0) {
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
        boolean z2 = wi6.a0;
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
        addView(textView, n6f.d(-2, -2.0f, i12, f3, 35.0f, f4, 0.0f));
        textView.setVisibility(8);
        ci6 ci6Var = new ci6();
        this.s = ci6Var;
        ci6Var.D = true;
        ci6Var.t = 2.0f;
        int i13 = p0c.c6;
        int v0 = p0c.v0(null, i13, false);
        ci6Var.h(p0c.p1(0.4f, v0), p0c.p1(1.0f, v0), p0c.p1(0.9f, v0), p0c.p1(1.7f, v0));
        int M = bm.M(1.0f);
        ci6Var.x.setStrokeWidth(M);
        ci6Var.k(40.0f);
        al4 al4Var = new al4(this, context, M, (byte) 0);
        this.n = al4Var;
        ci6Var.setCallback(al4Var);
        al4Var.setFocusable(false);
        al4Var.setScaleType(scaleType);
        tx9 d0 = p0c.d0(v0, 1, -1);
        n1c M2 = r1c.M(i13);
        al4Var.setBackground(d0);
        r1c.j(al4Var, d0, null, M2, null);
        r1c.s(al4Var, i9, null, mode);
        al4Var.setContentDescription(wi6.M0(2131750660, null));
        al4Var.setVisibility(8);
        al4Var.setImageResource(2131232221);
        r1c.s(al4Var, i9, null, mode);
        boolean z3 = wi6.a0;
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
        addView(al4Var, n6f.d(40, 40.0f, i14, f5, 0.0f, f6, 0.0f));
        al4Var.setOnClickListener(new th3(this, (byte) 17));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        tx9 d02 = p0c.d0(p0c.v0(null, i13, false), 1, -1);
        n1c M3 = r1c.M(i13);
        imageView2.setBackground(d02);
        r1c.j(imageView2, d02, null, M3, null);
        r1c.s(imageView2, i9, null, mode);
        imageView2.setImageResource(2131232055);
        imageView2.setContentDescription(wi6.M0(2131754834, null));
        if (wi6.a0) {
            i8 = 3;
        } else {
            i8 = 5;
        }
        addView(imageView2, n6f.d(40, 40.0f, i8 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public vj7 getCurrentFilter() {
        return this.y;
    }

    public float getDraggingProgress() {
        return this.G.c;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        float e = this.G.e(this.F);
        int i = 0;
        if (e > 0.0f) {
            int v0 = p0c.v0(null, p0c.X5, false);
            Paint paint = this.H;
            paint.setColor(v0);
            paint.setAlpha((int) (255.0f * e));
            paint.setShadowLayer(bm.M(12.0f) * e, 0.0f, bm.M(3.0f), p0c.p1(e, 301989888));
            float M2 = bm.M(8.0f) * e;
            float M3 = bm.M(12.0f) * e;
            canvas.drawRoundRect(M2, 0.0f, getWidth() - M2, getHeight(), M3, M3, paint);
        }
        if (this.w && e < 1.0f) {
            int alpha = p0c.h0.getAlpha();
            p0c.h0.setAlpha((int) ((1.0f - e) * alpha));
            if (wi6.a0) {
                M = 0.0f;
            } else {
                M = bm.M(62.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (wi6.a0) {
                i = bm.M(62.0f);
            }
            canvas.drawLine(M, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, p0c.h0);
            p0c.h0.setAlpha(alpha);
        }
        vj7 vj7Var = this.y;
        if (vj7Var != null) {
            boolean z = vj7Var.p;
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
        xxa xxaVar = this.a;
        xxaVar.setRightDrawableScale(i2);
        xxaVar.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), 1073741824));
    }

    public void setDragging(boolean z) {
        if (this.F == z) {
            return;
        }
        this.F = z;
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
        k0c k0cVar;
        try {
            xxa xxaVar = this.a;
            if (xxaVar != null) {
                int i = p0c.xi;
                k0cVar = ((e) this.I).resourceProvider;
                xxaVar.setEmojiColor(p0c.u0(i, k0cVar));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
