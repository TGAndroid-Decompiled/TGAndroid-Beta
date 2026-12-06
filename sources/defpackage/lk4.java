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
public final class lk4 extends FrameLayout implements kvb {
    public ValueAnimator E;
    public boolean F;
    public final zm G;
    public final Paint H;
    public final FiltersSetupActivity I;
    public final tta a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final kk4 n;
    public boolean r;
    public final lf6 s;
    public boolean w;
    public float x;
    public wg7 y;

    public lk4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        nvb nvbVar;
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
        this.G = new zm(this, 0L, 420L, n63.h);
        this.H = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231634);
        int i9 = svb.Ji;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qwb.s(imageView, i9, null, mode);
        imageView.setContentDescription(fg6.M0(2131750663, null));
        imageView.setClickable(true);
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, n0f.d(48, 48.0f, i | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        if (fg6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(view, n0f.d(20, 20.0f, i2 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        tta ttaVar = new tta(context);
        this.a = ttaVar;
        ttaVar.setPadding(0, ul.M(4.0f), 0, ul.M(4.0f));
        qwb.W(ttaVar, svb.G6, null);
        ttaVar.setTextSize(16);
        ttaVar.setMaxLines(1);
        if (fg6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        ttaVar.setGravity(i3 | 16);
        Drawable drawable = getContext().getDrawable(2131232498);
        qwb.x(this, drawable, i9, null, mode);
        ttaVar.i(drawable);
        int i10 = svb.Di;
        nvbVar = ((e) filtersSetupActivity).resourceProvider;
        ttaVar.setEmojiColor(svb.w0(i10, nvbVar));
        boolean z = fg6.a0;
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
        addView(ttaVar, n0f.d(-1, -2.0f, i11, f, 10.0f, f2, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        qwb.X(textView, svb.z6, null);
        textView.setTextSize(1, 13.0f);
        if (fg6.a0) {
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
        boolean z2 = fg6.a0;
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
        addView(textView, n0f.d(-2, -2.0f, i12, f3, 35.0f, f4, 0.0f));
        textView.setVisibility(8);
        lf6 lf6Var = new lf6();
        this.s = lf6Var;
        lf6Var.D = true;
        lf6Var.t = 2.0f;
        int i13 = svb.i6;
        int x0 = svb.x0(null, i13, false);
        lf6Var.g(svb.r1(0.4f, x0), svb.r1(1.0f, x0), svb.r1(0.9f, x0), svb.r1(1.7f, x0));
        int M = ul.M(1.0f);
        lf6Var.x.setStrokeWidth(M);
        lf6Var.j(40.0f);
        kk4 kk4Var = new kk4(this, context, M, (byte) 0);
        this.n = kk4Var;
        lf6Var.setCallback(kk4Var);
        kk4Var.setFocusable(false);
        kk4Var.setScaleType(scaleType);
        kg0 f0 = svb.f0(x0, 1, -1);
        mwb M2 = qwb.M(i13);
        kk4Var.setBackground(f0);
        qwb.j(kk4Var, f0, null, M2, null);
        qwb.s(kk4Var, i9, null, mode);
        kk4Var.setContentDescription(fg6.M0(2131750662, null));
        kk4Var.setVisibility(8);
        kk4Var.setImageResource(2131232215);
        qwb.s(kk4Var, i9, null, mode);
        boolean z3 = fg6.a0;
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
        addView(kk4Var, n0f.d(40, 40.0f, i14, f5, 0.0f, f6, 0.0f));
        kk4Var.setOnClickListener(new qj3(this, (byte) 16));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        kg0 f02 = svb.f0(svb.x0(null, i13, false), 1, -1);
        mwb M3 = qwb.M(i13);
        imageView2.setBackground(f02);
        qwb.j(imageView2, f02, null, M3, null);
        qwb.s(imageView2, i9, null, mode);
        imageView2.setImageResource(2131232049);
        imageView2.setContentDescription(fg6.M0(2131754834, null));
        if (fg6.a0) {
            i8 = 3;
        } else {
            i8 = 5;
        }
        addView(imageView2, n0f.d(40, 40.0f, i8 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public wg7 getCurrentFilter() {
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
            int x0 = svb.x0(null, svb.d6, false);
            Paint paint = this.H;
            paint.setColor(x0);
            paint.setAlpha((int) (255.0f * d));
            paint.setShadowLayer(ul.M(12.0f) * d, 0.0f, ul.M(3.0f), svb.r1(d, 301989888));
            float M2 = ul.M(8.0f) * d;
            float M3 = ul.M(12.0f) * d;
            canvas.drawRoundRect(M2, 0.0f, getWidth() - M2, getHeight(), M3, M3, paint);
        }
        if (this.w && d < 1.0f) {
            int alpha = svb.j0.getAlpha();
            svb.j0.setAlpha((int) ((1.0f - d) * alpha));
            if (fg6.a0) {
                M = 0.0f;
            } else {
                M = ul.M(62.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fg6.a0) {
                i = ul.M(62.0f);
            }
            canvas.drawLine(M, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, svb.j0);
            svb.j0.setAlpha(alpha);
        }
        wg7 wg7Var = this.y;
        if (wg7Var != null) {
            boolean z = wg7Var.p;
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
        tta ttaVar = this.a;
        ttaVar.setRightDrawableScale(i2);
        ttaVar.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(50.0f), 1073741824));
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
        nvb nvbVar;
        try {
            tta ttaVar = this.a;
            if (ttaVar != null) {
                int i = svb.Di;
                nvbVar = ((e) this.I).resourceProvider;
                ttaVar.setEmojiColor(svb.w0(i, nvbVar));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
