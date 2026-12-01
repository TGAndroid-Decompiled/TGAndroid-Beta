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
public final class ej4 extends FrameLayout implements xsb {
    public ValueAnimator E;
    public boolean F;
    public final lm G;
    public final Paint H;
    public final FiltersSetupActivity I;
    public final era a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final dj4 n;
    public boolean r;
    public final ae6 s;
    public boolean w;
    public float x;
    public lf7 y;

    public ej4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        atb atbVar;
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
        this.G = new lm(this, 0L, 420L, q53.h);
        this.H = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231634);
        int i9 = etb.Li;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cub.s(imageView, i9, null, mode);
        imageView.setContentDescription(ue6.M0(2131750662, null));
        imageView.setClickable(true);
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, vxe.d(48, 48.0f, i | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        if (ue6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(view, vxe.d(20, 20.0f, i2 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        era eraVar = new era(context);
        this.a = eraVar;
        eraVar.setPadding(0, gl.M(4.0f), 0, gl.M(4.0f));
        cub.W(eraVar, etb.G6, null);
        eraVar.setTextSize(16);
        eraVar.setMaxLines(1);
        if (ue6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        eraVar.setGravity(i3 | 16);
        Drawable drawable = getContext().getDrawable(2131232494);
        cub.x(this, drawable, i9, null, mode);
        eraVar.i(drawable);
        int i10 = etb.Fi;
        atbVar = ((e) filtersSetupActivity).resourceProvider;
        eraVar.setEmojiColor(etb.v0(i10, atbVar));
        boolean z = ue6.a0;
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
        addView(eraVar, vxe.d(-1, -2.0f, i11, f, 10.0f, f2, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        cub.X(textView, etb.z6, null);
        textView.setTextSize(1, 13.0f);
        if (ue6.a0) {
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
        boolean z2 = ue6.a0;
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
        addView(textView, vxe.d(-2, -2.0f, i12, f3, 35.0f, f4, 0.0f));
        textView.setVisibility(8);
        ae6 ae6Var = new ae6();
        this.s = ae6Var;
        ae6Var.D = true;
        ae6Var.t = 2.0f;
        int i13 = etb.i6;
        int w0 = etb.w0(null, i13, false);
        ae6Var.g(etb.p1(0.4f, w0), etb.p1(1.0f, w0), etb.p1(0.9f, w0), etb.p1(1.7f, w0));
        int M = gl.M(1.0f);
        ae6Var.x.setStrokeWidth(M);
        ae6Var.j(40.0f);
        dj4 dj4Var = new dj4(this, context, M, (byte) 0);
        this.n = dj4Var;
        ae6Var.setCallback(dj4Var);
        dj4Var.setFocusable(false);
        dj4Var.setScaleType(scaleType);
        rf0 f0 = etb.f0(w0, 1, -1);
        ytb M2 = cub.M(i13);
        dj4Var.setBackground(f0);
        cub.j(dj4Var, f0, null, M2, null);
        cub.s(dj4Var, i9, null, mode);
        dj4Var.setContentDescription(ue6.M0(2131750661, null));
        dj4Var.setVisibility(8);
        dj4Var.setImageResource(2131232215);
        cub.s(dj4Var, i9, null, mode);
        boolean z3 = ue6.a0;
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
        addView(dj4Var, vxe.d(40, 40.0f, i14, f5, 0.0f, f6, 0.0f));
        dj4Var.setOnClickListener(new ri3(this, (byte) 16));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        rf0 f02 = etb.f0(etb.w0(null, i13, false), 1, -1);
        ytb M3 = cub.M(i13);
        imageView2.setBackground(f02);
        cub.j(imageView2, f02, null, M3, null);
        cub.s(imageView2, i9, null, mode);
        imageView2.setImageResource(2131232049);
        imageView2.setContentDescription(ue6.M0(2131754834, null));
        if (ue6.a0) {
            i8 = 3;
        } else {
            i8 = 5;
        }
        addView(imageView2, vxe.d(40, 40.0f, i8 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public lf7 getCurrentFilter() {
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
            int w0 = etb.w0(null, etb.d6, false);
            Paint paint = this.H;
            paint.setColor(w0);
            paint.setAlpha((int) (255.0f * d));
            paint.setShadowLayer(gl.M(12.0f) * d, 0.0f, gl.M(3.0f), etb.p1(d, 301989888));
            float M2 = gl.M(8.0f) * d;
            float M3 = gl.M(12.0f) * d;
            canvas.drawRoundRect(M2, 0.0f, getWidth() - M2, getHeight(), M3, M3, paint);
        }
        if (this.w && d < 1.0f) {
            int alpha = etb.j0.getAlpha();
            etb.j0.setAlpha((int) ((1.0f - d) * alpha));
            if (ue6.a0) {
                M = 0.0f;
            } else {
                M = gl.M(62.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ue6.a0) {
                i = gl.M(62.0f);
            }
            canvas.drawLine(M, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, etb.j0);
            etb.j0.setAlpha(alpha);
        }
        lf7 lf7Var = this.y;
        if (lf7Var != null) {
            boolean z = lf7Var.p;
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
        era eraVar = this.a;
        eraVar.setRightDrawableScale(i2);
        eraVar.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), 1073741824));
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
        atb atbVar;
        try {
            era eraVar = this.a;
            if (eraVar != null) {
                int i = etb.Fi;
                atbVar = ((e) this.I).resourceProvider;
                eraVar.setEmojiColor(etb.v0(i, atbVar));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
