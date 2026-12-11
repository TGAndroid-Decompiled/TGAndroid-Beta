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
public final class pk4 extends FrameLayout implements bwb {
    public ValueAnimator E;
    public boolean F;
    public final fn G;
    public final Paint H;
    public final FiltersSetupActivity I;
    public final kua a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final ok4 n;
    public boolean r;
    public final pg6 s;
    public boolean w;
    public float x;
    public qh7 y;

    public pk4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        ewb ewbVar;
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
        this.G = new fn(this, 0L, 420L, r63.h);
        this.H = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231634);
        int i9 = jwb.Ji;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hxb.s(imageView, i9, null, mode);
        imageView.setContentDescription(jh6.M0(2131750664, null));
        imageView.setClickable(true);
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, b1f.d(48, 48.0f, i | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        if (jh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(view, b1f.d(20, 20.0f, i2 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        kua kuaVar = new kua(context);
        this.a = kuaVar;
        kuaVar.setPadding(0, am.M(4.0f), 0, am.M(4.0f));
        hxb.W(kuaVar, jwb.G6, null);
        kuaVar.setTextSize(16);
        kuaVar.setMaxLines(1);
        if (jh6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        kuaVar.setGravity(i3 | 16);
        Drawable drawable = getContext().getDrawable(2131232500);
        hxb.x(this, drawable, i9, null, mode);
        kuaVar.i(drawable);
        int i10 = jwb.Di;
        ewbVar = ((e) filtersSetupActivity).resourceProvider;
        kuaVar.setEmojiColor(jwb.w0(i10, ewbVar));
        boolean z = jh6.a0;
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
        addView(kuaVar, b1f.d(-1, -2.0f, i11, f, 10.0f, f2, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        hxb.X(textView, jwb.z6, null);
        textView.setTextSize(1, 13.0f);
        if (jh6.a0) {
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
        boolean z2 = jh6.a0;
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
        addView(textView, b1f.d(-2, -2.0f, i12, f3, 35.0f, f4, 0.0f));
        textView.setVisibility(8);
        pg6 pg6Var = new pg6();
        this.s = pg6Var;
        pg6Var.D = true;
        pg6Var.t = 2.0f;
        int i13 = jwb.i6;
        int x0 = jwb.x0(null, i13, false);
        pg6Var.g(jwb.r1(0.4f, x0), jwb.r1(1.0f, x0), jwb.r1(0.9f, x0), jwb.r1(1.7f, x0));
        int M = am.M(1.0f);
        pg6Var.x.setStrokeWidth(M);
        pg6Var.j(40.0f);
        ok4 ok4Var = new ok4(this, context, M, (byte) 0);
        this.n = ok4Var;
        pg6Var.setCallback(ok4Var);
        ok4Var.setFocusable(false);
        ok4Var.setScaleType(scaleType);
        pg0 f0 = jwb.f0(x0, 1, -1);
        dxb M2 = hxb.M(i13);
        ok4Var.setBackground(f0);
        hxb.j(ok4Var, f0, null, M2, null);
        hxb.s(ok4Var, i9, null, mode);
        ok4Var.setContentDescription(jh6.M0(2131750663, null));
        ok4Var.setVisibility(8);
        ok4Var.setImageResource(2131232217);
        hxb.s(ok4Var, i9, null, mode);
        boolean z3 = jh6.a0;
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
        addView(ok4Var, b1f.d(40, 40.0f, i14, f5, 0.0f, f6, 0.0f));
        ok4Var.setOnClickListener(new jh3(this, (byte) 17));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        pg0 f02 = jwb.f0(jwb.x0(null, i13, false), 1, -1);
        dxb M3 = hxb.M(i13);
        imageView2.setBackground(f02);
        hxb.j(imageView2, f02, null, M3, null);
        hxb.s(imageView2, i9, null, mode);
        imageView2.setImageResource(2131232051);
        imageView2.setContentDescription(jh6.M0(2131754834, null));
        if (jh6.a0) {
            i8 = 3;
        } else {
            i8 = 5;
        }
        addView(imageView2, b1f.d(40, 40.0f, i8 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public qh7 getCurrentFilter() {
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
            int x0 = jwb.x0(null, jwb.d6, false);
            Paint paint = this.H;
            paint.setColor(x0);
            paint.setAlpha((int) (255.0f * d));
            paint.setShadowLayer(am.M(12.0f) * d, 0.0f, am.M(3.0f), jwb.r1(d, 301989888));
            float M2 = am.M(8.0f) * d;
            float M3 = am.M(12.0f) * d;
            canvas.drawRoundRect(M2, 0.0f, getWidth() - M2, getHeight(), M3, M3, paint);
        }
        if (this.w && d < 1.0f) {
            int alpha = jwb.j0.getAlpha();
            jwb.j0.setAlpha((int) ((1.0f - d) * alpha));
            if (jh6.a0) {
                M = 0.0f;
            } else {
                M = am.M(62.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (jh6.a0) {
                i = am.M(62.0f);
            }
            canvas.drawLine(M, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, jwb.j0);
            jwb.j0.setAlpha(alpha);
        }
        qh7 qh7Var = this.y;
        if (qh7Var != null) {
            boolean z = qh7Var.p;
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
        kua kuaVar = this.a;
        kuaVar.setRightDrawableScale(i2);
        kuaVar.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(50.0f), 1073741824));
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
        ewb ewbVar;
        try {
            kua kuaVar = this.a;
            if (kuaVar != null) {
                int i = jwb.Di;
                ewbVar = ((e) this.I).resourceProvider;
                kuaVar.setEmojiColor(jwb.w0(i, ewbVar));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
