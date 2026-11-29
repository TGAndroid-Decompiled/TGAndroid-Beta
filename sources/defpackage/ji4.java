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
public final class ji4 extends FrameLayout implements tqb {
    public ValueAnimator E;
    public boolean F;
    public final mn G;
    public final Paint H;
    public final FiltersSetupActivity I;
    public final yoa a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final ii4 n;
    public boolean r;
    public final uc6 s;
    public boolean w;
    public float x;
    public ee7 y;

    public ji4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        wqb wqbVar;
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
        this.G = new mn(this, 0L, 420L, r53.h);
        this.H = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231632);
        int i9 = brb.Li;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        asb.s(imageView, i9, null, mode);
        imageView.setContentDescription(nd6.M0(2131750638, null));
        imageView.setClickable(true);
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, dve.d(48, 48.0f, i | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        if (nd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(view, dve.d(20, 20.0f, i2 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        yoa yoaVar = new yoa(context);
        this.a = yoaVar;
        yoaVar.setPadding(0, hm.L(4.0f), 0, hm.L(4.0f));
        asb.W(yoaVar, brb.G6, null);
        yoaVar.setTextSize(16);
        yoaVar.setMaxLines(1);
        if (nd6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        yoaVar.setGravity(i3 | 16);
        Drawable drawable = getContext().getDrawable(2131232491);
        asb.x(this, drawable, i9, null, mode);
        yoaVar.i(drawable);
        int i10 = brb.Fi;
        wqbVar = ((e) filtersSetupActivity).resourceProvider;
        yoaVar.setEmojiColor(brb.v0(i10, wqbVar));
        boolean z = nd6.a0;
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
        addView(yoaVar, dve.d(-1, -2.0f, i11, f, 10.0f, f2, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        asb.X(textView, brb.z6, null);
        textView.setTextSize(1, 13.0f);
        if (nd6.a0) {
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
        boolean z2 = nd6.a0;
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
        addView(textView, dve.d(-2, -2.0f, i12, f3, 35.0f, f4, 0.0f));
        textView.setVisibility(8);
        uc6 uc6Var = new uc6();
        this.s = uc6Var;
        uc6Var.D = true;
        uc6Var.t = 2.0f;
        int i13 = brb.i6;
        int w0 = brb.w0(null, i13, false);
        uc6Var.g(brb.p1(0.4f, w0), brb.p1(1.0f, w0), brb.p1(0.9f, w0), brb.p1(1.7f, w0));
        int L = hm.L(1.0f);
        uc6Var.x.setStrokeWidth(L);
        uc6Var.j(40.0f);
        ii4 ii4Var = new ii4(this, context, L, (byte) 0);
        this.n = ii4Var;
        uc6Var.setCallback(ii4Var);
        ii4Var.setFocusable(false);
        ii4Var.setScaleType(scaleType);
        hg0 f0 = brb.f0(w0, 1, -1);
        wrb M = asb.M(i13);
        ii4Var.setBackground(f0);
        asb.j(ii4Var, f0, null, M, null);
        asb.s(ii4Var, i9, null, mode);
        ii4Var.setContentDescription(nd6.M0(2131750637, null));
        ii4Var.setVisibility(8);
        ii4Var.setImageResource(2131232213);
        asb.s(ii4Var, i9, null, mode);
        boolean z3 = nd6.a0;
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
        addView(ii4Var, dve.d(40, 40.0f, i14, f5, 0.0f, f6, 0.0f));
        ii4Var.setOnClickListener(new jg3(this, (byte) 17));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        hg0 f02 = brb.f0(brb.w0(null, i13, false), 1, -1);
        wrb M2 = asb.M(i13);
        imageView2.setBackground(f02);
        asb.j(imageView2, f02, null, M2, null);
        asb.s(imageView2, i9, null, mode);
        imageView2.setImageResource(2131232047);
        imageView2.setContentDescription(nd6.M0(2131754834, null));
        if (nd6.a0) {
            i8 = 3;
        } else {
            i8 = 5;
        }
        addView(imageView2, dve.d(40, 40.0f, i8 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public ee7 getCurrentFilter() {
        return this.y;
    }

    public float getDraggingProgress() {
        return this.G.c;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float L;
        float d = this.G.d(this.F);
        int i = 0;
        if (d > 0.0f) {
            int w0 = brb.w0(null, brb.d6, false);
            Paint paint = this.H;
            paint.setColor(w0);
            paint.setAlpha((int) (255.0f * d));
            paint.setShadowLayer(hm.L(12.0f) * d, 0.0f, hm.L(3.0f), brb.p1(d, 301989888));
            float L2 = hm.L(8.0f) * d;
            float L3 = hm.L(12.0f) * d;
            canvas.drawRoundRect(L2, 0.0f, getWidth() - L2, getHeight(), L3, L3, paint);
        }
        if (this.w && d < 1.0f) {
            int alpha = brb.j0.getAlpha();
            brb.j0.setAlpha((int) ((1.0f - d) * alpha));
            if (nd6.a0) {
                L = 0.0f;
            } else {
                L = hm.L(62.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (nd6.a0) {
                i = hm.L(62.0f);
            }
            canvas.drawLine(L, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, brb.j0);
            brb.j0.setAlpha(alpha);
        }
        ee7 ee7Var = this.y;
        if (ee7Var != null) {
            boolean z = ee7Var.p;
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
        yoa yoaVar = this.a;
        yoaVar.setRightDrawableScale(i2);
        yoaVar.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(50.0f), 1073741824));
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
        wqb wqbVar;
        try {
            yoa yoaVar = this.a;
            if (yoaVar != null) {
                int i = brb.Fi;
                wqbVar = ((e) this.I).resourceProvider;
                yoaVar.setEmojiColor(brb.v0(i, wqbVar));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
