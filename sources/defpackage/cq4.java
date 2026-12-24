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
public final class cq4 extends FrameLayout implements e8c {
    public ValueAnimator H;
    public boolean I;
    public final io J;
    public final Paint K;
    public final FiltersSetupActivity L;
    public final p5b a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final bq4 n;
    public boolean r;
    public final do6 s;
    public boolean w;
    public float x;
    public vp7 y;

    public cq4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        h8c h8cVar;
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
        this.J = new io(this, 0L, 420L, m93.h);
        this.K = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231637);
        int i9 = l8c.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        n9c.s(imageView, i9, null, mode);
        imageView.setContentDescription(xo6.M0(2131750628, null));
        imageView.setClickable(true);
        if (xo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, mgf.d(48, 48.0f, i | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        if (xo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(view, mgf.d(20, 20.0f, i2 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        p5b p5bVar = new p5b(context);
        this.a = p5bVar;
        p5bVar.setPadding(0, cn.M(4.0f), 0, cn.M(4.0f));
        n9c.W(p5bVar, l8c.A6, null);
        p5bVar.setTextSize(16);
        p5bVar.setMaxLines(1);
        if (xo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        p5bVar.setGravity(i3 | 16);
        Drawable drawable = getContext().getDrawable(2131232505);
        n9c.x(this, drawable, i9, null, mode);
        p5bVar.i(drawable);
        int i10 = l8c.xi;
        h8cVar = ((e) filtersSetupActivity).resourceProvider;
        p5bVar.setEmojiColor(l8c.u0(i10, h8cVar));
        boolean z = xo6.a0;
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
        addView(p5bVar, mgf.d(-1, -2.0f, i11, f, 10.0f, f2, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        n9c.X(textView, l8c.t6, null);
        textView.setTextSize(1, 13.0f);
        if (xo6.a0) {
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
        boolean z2 = xo6.a0;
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
        addView(textView, mgf.d(-2, -2.0f, i12, f3, 35.0f, f4, 0.0f));
        textView.setVisibility(8);
        do6 do6Var = new do6();
        this.s = do6Var;
        do6Var.D = true;
        do6Var.t = 2.0f;
        int i13 = l8c.c6;
        int v0 = l8c.v0(null, i13, false);
        do6Var.h(l8c.q1(0.4f, v0), l8c.q1(1.0f, v0), l8c.q1(0.9f, v0), l8c.q1(1.7f, v0));
        int M = cn.M(1.0f);
        do6Var.x.setStrokeWidth(M);
        do6Var.k(40.0f);
        bq4 bq4Var = new bq4(this, context, M, (byte) 0);
        this.n = bq4Var;
        do6Var.setCallback(bq4Var);
        bq4Var.setFocusable(false);
        bq4Var.setScaleType(scaleType);
        l4a d0 = l8c.d0(v0, 1, -1);
        j9c M2 = n9c.M(i13);
        bq4Var.setBackground(d0);
        n9c.j(bq4Var, d0, null, M2, null);
        n9c.s(bq4Var, i9, null, mode);
        bq4Var.setContentDescription(xo6.M0(2131750627, null));
        bq4Var.setVisibility(8);
        bq4Var.setImageResource(2131232222);
        n9c.s(bq4Var, i9, null, mode);
        boolean z3 = xo6.a0;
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
        addView(bq4Var, mgf.d(40, 40.0f, i14, f5, 0.0f, f6, 0.0f));
        bq4Var.setOnClickListener(new xk3(this, (byte) 18));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        l4a d02 = l8c.d0(l8c.v0(null, i13, false), 1, -1);
        j9c M3 = n9c.M(i13);
        imageView2.setBackground(d02);
        n9c.j(imageView2, d02, null, M3, null);
        n9c.s(imageView2, i9, null, mode);
        imageView2.setImageResource(2131232056);
        imageView2.setContentDescription(xo6.M0(2131754834, null));
        if (xo6.a0) {
            i8 = 3;
        } else {
            i8 = 5;
        }
        addView(imageView2, mgf.d(40, 40.0f, i8 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public vp7 getCurrentFilter() {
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
            int v0 = l8c.v0(null, l8c.X5, false);
            Paint paint = this.K;
            paint.setColor(v0);
            paint.setAlpha((int) (255.0f * e));
            paint.setShadowLayer(cn.M(12.0f) * e, 0.0f, cn.M(3.0f), l8c.q1(e, 301989888));
            float M2 = cn.M(8.0f) * e;
            float M3 = cn.M(12.0f) * e;
            canvas.drawRoundRect(M2, 0.0f, getWidth() - M2, getHeight(), M3, M3, paint);
        }
        if (this.w && e < 1.0f) {
            int alpha = l8c.h0.getAlpha();
            l8c.h0.setAlpha((int) ((1.0f - e) * alpha));
            if (xo6.a0) {
                M = 0.0f;
            } else {
                M = cn.M(62.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (xo6.a0) {
                i = cn.M(62.0f);
            }
            canvas.drawLine(M, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, l8c.h0);
            l8c.h0.setAlpha(alpha);
        }
        vp7 vp7Var = this.y;
        if (vp7Var != null) {
            boolean z = vp7Var.p;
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
        p5b p5bVar = this.a;
        p5bVar.setRightDrawableScale(i2);
        p5bVar.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), 1073741824));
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
        h8c h8cVar;
        try {
            p5b p5bVar = this.a;
            if (p5bVar != null) {
                int i = l8c.xi;
                h8cVar = ((e) this.L).resourceProvider;
                p5bVar.setEmojiColor(l8c.u0(i, h8cVar));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
