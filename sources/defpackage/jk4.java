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
public final class jk4 extends FrameLayout implements evb {
    public ValueAnimator E;
    public boolean F;
    public final um G;
    public final Paint H;
    public final FiltersSetupActivity I;
    public final gta a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final ik4 n;
    public boolean r;
    public final gf6 s;
    public boolean w;
    public float x;
    public qg7 y;

    public jk4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        hvb hvbVar;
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
        this.G = new um(this, 0L, 420L, j63.h);
        this.H = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231634);
        int i9 = lvb.Li;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        jwb.s(imageView, i9, null, mode);
        imageView.setContentDescription(ag6.M0(2131750662, null));
        imageView.setClickable(true);
        if (ag6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, j0f.d(48, 48.0f, i | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        if (ag6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(view, j0f.d(20, 20.0f, i2 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        gta gtaVar = new gta(context);
        this.a = gtaVar;
        gtaVar.setPadding(0, pl.M(4.0f), 0, pl.M(4.0f));
        jwb.W(gtaVar, lvb.G6, null);
        gtaVar.setTextSize(16);
        gtaVar.setMaxLines(1);
        if (ag6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        gtaVar.setGravity(i3 | 16);
        Drawable drawable = getContext().getDrawable(2131232498);
        jwb.x(this, drawable, i9, null, mode);
        gtaVar.i(drawable);
        int i10 = lvb.Fi;
        hvbVar = ((e) filtersSetupActivity).resourceProvider;
        gtaVar.setEmojiColor(lvb.v0(i10, hvbVar));
        boolean z = ag6.a0;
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
        addView(gtaVar, j0f.d(-1, -2.0f, i11, f, 10.0f, f2, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        jwb.X(textView, lvb.z6, null);
        textView.setTextSize(1, 13.0f);
        if (ag6.a0) {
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
        boolean z2 = ag6.a0;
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
        addView(textView, j0f.d(-2, -2.0f, i12, f3, 35.0f, f4, 0.0f));
        textView.setVisibility(8);
        gf6 gf6Var = new gf6();
        this.s = gf6Var;
        gf6Var.D = true;
        gf6Var.t = 2.0f;
        int i13 = lvb.i6;
        int w0 = lvb.w0(null, i13, false);
        gf6Var.g(lvb.p1(0.4f, w0), lvb.p1(1.0f, w0), lvb.p1(0.9f, w0), lvb.p1(1.7f, w0));
        int M = pl.M(1.0f);
        gf6Var.x.setStrokeWidth(M);
        gf6Var.j(40.0f);
        ik4 ik4Var = new ik4(this, context, M, (byte) 0);
        this.n = ik4Var;
        gf6Var.setCallback(ik4Var);
        ik4Var.setFocusable(false);
        ik4Var.setScaleType(scaleType);
        fg0 f0 = lvb.f0(w0, 1, -1);
        fwb M2 = jwb.M(i13);
        ik4Var.setBackground(f0);
        jwb.j(ik4Var, f0, null, M2, null);
        jwb.s(ik4Var, i9, null, mode);
        ik4Var.setContentDescription(ag6.M0(2131750661, null));
        ik4Var.setVisibility(8);
        ik4Var.setImageResource(2131232215);
        jwb.s(ik4Var, i9, null, mode);
        boolean z3 = ag6.a0;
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
        addView(ik4Var, j0f.d(40, 40.0f, i14, f5, 0.0f, f6, 0.0f));
        ik4Var.setOnClickListener(new kj3(this, (byte) 16));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        fg0 f02 = lvb.f0(lvb.w0(null, i13, false), 1, -1);
        fwb M3 = jwb.M(i13);
        imageView2.setBackground(f02);
        jwb.j(imageView2, f02, null, M3, null);
        jwb.s(imageView2, i9, null, mode);
        imageView2.setImageResource(2131232049);
        imageView2.setContentDescription(ag6.M0(2131754834, null));
        if (ag6.a0) {
            i8 = 3;
        } else {
            i8 = 5;
        }
        addView(imageView2, j0f.d(40, 40.0f, i8 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public qg7 getCurrentFilter() {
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
            int w0 = lvb.w0(null, lvb.d6, false);
            Paint paint = this.H;
            paint.setColor(w0);
            paint.setAlpha((int) (255.0f * d));
            paint.setShadowLayer(pl.M(12.0f) * d, 0.0f, pl.M(3.0f), lvb.p1(d, 301989888));
            float M2 = pl.M(8.0f) * d;
            float M3 = pl.M(12.0f) * d;
            canvas.drawRoundRect(M2, 0.0f, getWidth() - M2, getHeight(), M3, M3, paint);
        }
        if (this.w && d < 1.0f) {
            int alpha = lvb.j0.getAlpha();
            lvb.j0.setAlpha((int) ((1.0f - d) * alpha));
            if (ag6.a0) {
                M = 0.0f;
            } else {
                M = pl.M(62.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ag6.a0) {
                i = pl.M(62.0f);
            }
            canvas.drawLine(M, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, lvb.j0);
            lvb.j0.setAlpha(alpha);
        }
        qg7 qg7Var = this.y;
        if (qg7Var != null) {
            boolean z = qg7Var.p;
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
        gta gtaVar = this.a;
        gtaVar.setRightDrawableScale(i2);
        gtaVar.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), 1073741824));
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
        hvb hvbVar;
        try {
            gta gtaVar = this.a;
            if (gtaVar != null) {
                int i = lvb.Fi;
                hvbVar = ((e) this.I).resourceProvider;
                gtaVar.setEmojiColor(lvb.v0(i, hvbVar));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
