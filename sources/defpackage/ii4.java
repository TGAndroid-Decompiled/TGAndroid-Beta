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
public final class ii4 extends FrameLayout implements qrb {
    public ValueAnimator E;
    public boolean F;
    public final mm G;
    public final Paint H;
    public final FiltersSetupActivity I;
    public final xpa a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final hi4 n;
    public boolean r;
    public final dd6 s;
    public boolean w;
    public float x;
    public ke7 y;

    public ii4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        trb trbVar;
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
        this.G = new mm(this, 0L, 420L, v43.h);
        this.H = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231634);
        int i9 = xrb.Li;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        vsb.s(imageView, i9, null, mode);
        imageView.setContentDescription(xd6.M0(2131750662, null));
        imageView.setClickable(true);
        if (xd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, rwe.d(48, 48.0f, i | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        if (xd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(view, rwe.d(20, 20.0f, i2 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        xpa xpaVar = new xpa(context);
        this.a = xpaVar;
        xpaVar.setPadding(0, hl.M(4.0f), 0, hl.M(4.0f));
        vsb.W(xpaVar, xrb.G6, null);
        xpaVar.setTextSize(16);
        xpaVar.setMaxLines(1);
        if (xd6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        xpaVar.setGravity(i3 | 16);
        Drawable drawable = getContext().getDrawable(2131232493);
        vsb.x(this, drawable, i9, null, mode);
        xpaVar.i(drawable);
        int i10 = xrb.Fi;
        trbVar = ((e) filtersSetupActivity).resourceProvider;
        xpaVar.setEmojiColor(xrb.v0(i10, trbVar));
        boolean z = xd6.a0;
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
        addView(xpaVar, rwe.d(-1, -2.0f, i11, f, 10.0f, f2, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        vsb.X(textView, xrb.z6, null);
        textView.setTextSize(1, 13.0f);
        if (xd6.a0) {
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
        boolean z2 = xd6.a0;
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
        addView(textView, rwe.d(-2, -2.0f, i12, f3, 35.0f, f4, 0.0f));
        textView.setVisibility(8);
        dd6 dd6Var = new dd6();
        this.s = dd6Var;
        dd6Var.D = true;
        dd6Var.t = 2.0f;
        int i13 = xrb.i6;
        int w0 = xrb.w0(null, i13, false);
        dd6Var.g(xrb.p1(0.4f, w0), xrb.p1(1.0f, w0), xrb.p1(0.9f, w0), xrb.p1(1.7f, w0));
        int M = hl.M(1.0f);
        dd6Var.x.setStrokeWidth(M);
        dd6Var.j(40.0f);
        hi4 hi4Var = new hi4(this, context, M, (byte) 0);
        this.n = hi4Var;
        dd6Var.setCallback(hi4Var);
        hi4Var.setFocusable(false);
        hi4Var.setScaleType(scaleType);
        hf0 f0 = xrb.f0(w0, 1, -1);
        rsb M2 = vsb.M(i13);
        hi4Var.setBackground(f0);
        vsb.j(hi4Var, f0, null, M2, null);
        vsb.s(hi4Var, i9, null, mode);
        hi4Var.setContentDescription(xd6.M0(2131750661, null));
        hi4Var.setVisibility(8);
        hi4Var.setImageResource(2131232215);
        vsb.s(hi4Var, i9, null, mode);
        boolean z3 = xd6.a0;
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
        addView(hi4Var, rwe.d(40, 40.0f, i14, f5, 0.0f, f6, 0.0f));
        hi4Var.setOnClickListener(new yh3(this, (byte) 16));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        hf0 f02 = xrb.f0(xrb.w0(null, i13, false), 1, -1);
        rsb M3 = vsb.M(i13);
        imageView2.setBackground(f02);
        vsb.j(imageView2, f02, null, M3, null);
        vsb.s(imageView2, i9, null, mode);
        imageView2.setImageResource(2131232049);
        imageView2.setContentDescription(xd6.M0(2131754834, null));
        if (xd6.a0) {
            i8 = 3;
        } else {
            i8 = 5;
        }
        addView(imageView2, rwe.d(40, 40.0f, i8 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public ke7 getCurrentFilter() {
        return this.y;
    }

    public float getDraggingProgress() {
        return this.G.c;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        float d = this.G.d(this.F);
        int i = 0;
        if (d > 0.0f) {
            int w0 = xrb.w0(null, xrb.d6, false);
            Paint paint = this.H;
            paint.setColor(w0);
            paint.setAlpha((int) (255.0f * d));
            paint.setShadowLayer(hl.M(12.0f) * d, 0.0f, hl.M(3.0f), xrb.p1(d, 301989888));
            float M2 = hl.M(8.0f) * d;
            float M3 = hl.M(12.0f) * d;
            canvas.drawRoundRect(M2, 0.0f, getWidth() - M2, getHeight(), M3, M3, paint);
        }
        if (this.w && d < 1.0f) {
            int alpha = xrb.j0.getAlpha();
            xrb.j0.setAlpha((int) ((1.0f - d) * alpha));
            if (xd6.a0) {
                M = 0.0f;
            } else {
                M = hl.M(62.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (xd6.a0) {
                i = hl.M(62.0f);
            }
            canvas.drawLine(M, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, xrb.j0);
            xrb.j0.setAlpha(alpha);
        }
        ke7 ke7Var = this.y;
        if (ke7Var != null) {
            boolean z = ke7Var.p;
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
        xpa xpaVar = this.a;
        xpaVar.setRightDrawableScale(i2);
        xpaVar.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(50.0f), 1073741824));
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
        trb trbVar;
        try {
            xpa xpaVar = this.a;
            if (xpaVar != null) {
                int i = xrb.Fi;
                trbVar = ((e) this.I).resourceProvider;
                xpaVar.setEmojiColor(xrb.v0(i, trbVar));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
