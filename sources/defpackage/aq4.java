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
public final class aq4 extends FrameLayout implements w6c {
    public ValueAnimator H;
    public boolean I;
    public final io J;
    public final Paint K;
    public final FiltersSetupActivity L;
    public final q4b a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final zp4 n;
    public boolean r;
    public final ao6 s;
    public boolean w;
    public float x;
    public ip7 y;

    public aq4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        z6c z6cVar;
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
        this.J = new io(this, 0L, 420L, k93.h);
        this.K = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231637);
        int i9 = d7c.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        f8c.s(imageView, i9, null, mode);
        imageView.setContentDescription(uo6.M0(2131750628, null));
        imageView.setClickable(true);
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, eff.d(48, 48.0f, i | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        if (uo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(view, eff.d(20, 20.0f, i2 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        q4b q4bVar = new q4b(context);
        this.a = q4bVar;
        q4bVar.setPadding(0, cn.M(4.0f), 0, cn.M(4.0f));
        f8c.W(q4bVar, d7c.A6, null);
        q4bVar.setTextSize(16);
        q4bVar.setMaxLines(1);
        if (uo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        q4bVar.setGravity(i3 | 16);
        Drawable drawable = getContext().getDrawable(2131232505);
        f8c.x(this, drawable, i9, null, mode);
        q4bVar.i(drawable);
        int i10 = d7c.xi;
        z6cVar = ((e) filtersSetupActivity).resourceProvider;
        q4bVar.setEmojiColor(d7c.u0(i10, z6cVar));
        boolean z = uo6.a0;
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
        addView(q4bVar, eff.d(-1, -2.0f, i11, f, 10.0f, f2, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        f8c.X(textView, d7c.t6, null);
        textView.setTextSize(1, 13.0f);
        if (uo6.a0) {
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
        boolean z2 = uo6.a0;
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
        addView(textView, eff.d(-2, -2.0f, i12, f3, 35.0f, f4, 0.0f));
        textView.setVisibility(8);
        ao6 ao6Var = new ao6();
        this.s = ao6Var;
        ao6Var.D = true;
        ao6Var.t = 2.0f;
        int i13 = d7c.c6;
        int v0 = d7c.v0(null, i13, false);
        ao6Var.h(d7c.q1(0.4f, v0), d7c.q1(1.0f, v0), d7c.q1(0.9f, v0), d7c.q1(1.7f, v0));
        int M = cn.M(1.0f);
        ao6Var.x.setStrokeWidth(M);
        ao6Var.k(40.0f);
        zp4 zp4Var = new zp4(this, context, M, (byte) 0);
        this.n = zp4Var;
        ao6Var.setCallback(zp4Var);
        zp4Var.setFocusable(false);
        zp4Var.setScaleType(scaleType);
        k3a d0 = d7c.d0(v0, 1, -1);
        b8c M2 = f8c.M(i13);
        zp4Var.setBackground(d0);
        f8c.j(zp4Var, d0, null, M2, null);
        f8c.s(zp4Var, i9, null, mode);
        zp4Var.setContentDescription(uo6.M0(2131750627, null));
        zp4Var.setVisibility(8);
        zp4Var.setImageResource(2131232222);
        f8c.s(zp4Var, i9, null, mode);
        boolean z3 = uo6.a0;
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
        addView(zp4Var, eff.d(40, 40.0f, i14, f5, 0.0f, f6, 0.0f));
        zp4Var.setOnClickListener(new vk3(this, (byte) 18));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        k3a d02 = d7c.d0(d7c.v0(null, i13, false), 1, -1);
        b8c M3 = f8c.M(i13);
        imageView2.setBackground(d02);
        f8c.j(imageView2, d02, null, M3, null);
        f8c.s(imageView2, i9, null, mode);
        imageView2.setImageResource(2131232056);
        imageView2.setContentDescription(uo6.M0(2131754834, null));
        if (uo6.a0) {
            i8 = 3;
        } else {
            i8 = 5;
        }
        addView(imageView2, eff.d(40, 40.0f, i8 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public ip7 getCurrentFilter() {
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
            int v0 = d7c.v0(null, d7c.X5, false);
            Paint paint = this.K;
            paint.setColor(v0);
            paint.setAlpha((int) (255.0f * e));
            paint.setShadowLayer(cn.M(12.0f) * e, 0.0f, cn.M(3.0f), d7c.q1(e, 301989888));
            float M2 = cn.M(8.0f) * e;
            float M3 = cn.M(12.0f) * e;
            canvas.drawRoundRect(M2, 0.0f, getWidth() - M2, getHeight(), M3, M3, paint);
        }
        if (this.w && e < 1.0f) {
            int alpha = d7c.h0.getAlpha();
            d7c.h0.setAlpha((int) ((1.0f - e) * alpha));
            if (uo6.a0) {
                M = 0.0f;
            } else {
                M = cn.M(62.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (uo6.a0) {
                i = cn.M(62.0f);
            }
            canvas.drawLine(M, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, d7c.h0);
            d7c.h0.setAlpha(alpha);
        }
        ip7 ip7Var = this.y;
        if (ip7Var != null) {
            boolean z = ip7Var.p;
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
        q4b q4bVar = this.a;
        q4bVar.setRightDrawableScale(i2);
        q4bVar.invalidate();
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
        z6c z6cVar;
        try {
            q4b q4bVar = this.a;
            if (q4bVar != null) {
                int i = d7c.xi;
                z6cVar = ((e) this.L).resourceProvider;
                q4bVar.setEmojiColor(d7c.u0(i, z6cVar));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
