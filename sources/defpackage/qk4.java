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
public final class qk4 extends FrameLayout implements fwb {
    public ValueAnimator E;
    public boolean F;
    public final gn G;
    public final Paint H;
    public final FiltersSetupActivity I;
    public final qua a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final pk4 n;
    public boolean r;
    public final qg6 s;
    public boolean w;
    public float x;
    public di7 y;

    public qk4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        iwb iwbVar;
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
        this.G = new gn(this, 0L, 420L, t63.h);
        this.H = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231634);
        int i9 = nwb.Ji;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        lxb.s(imageView, i9, null, mode);
        imageView.setContentDescription(kh6.M0(2131750663, null));
        imageView.setClickable(true);
        if (kh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, k1f.d(48, 48.0f, i | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        if (kh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(view, k1f.d(20, 20.0f, i2 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        qua quaVar = new qua(context);
        this.a = quaVar;
        quaVar.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
        lxb.W(quaVar, nwb.G6, null);
        quaVar.setTextSize(16);
        quaVar.setMaxLines(1);
        if (kh6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        quaVar.setGravity(i3 | 16);
        Drawable drawable = getContext().getDrawable(2131232500);
        lxb.x(this, drawable, i9, null, mode);
        quaVar.i(drawable);
        int i10 = nwb.Di;
        iwbVar = ((e) filtersSetupActivity).resourceProvider;
        quaVar.setEmojiColor(nwb.w0(i10, iwbVar));
        boolean z = kh6.a0;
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
        addView(quaVar, k1f.d(-1, -2.0f, i11, f, 10.0f, f2, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        lxb.X(textView, nwb.z6, null);
        textView.setTextSize(1, 13.0f);
        if (kh6.a0) {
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
        boolean z2 = kh6.a0;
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
        addView(textView, k1f.d(-2, -2.0f, i12, f3, 35.0f, f4, 0.0f));
        textView.setVisibility(8);
        qg6 qg6Var = new qg6();
        this.s = qg6Var;
        qg6Var.D = true;
        qg6Var.t = 2.0f;
        int i13 = nwb.i6;
        int x0 = nwb.x0(null, i13, false);
        qg6Var.g(nwb.r1(0.4f, x0), nwb.r1(1.0f, x0), nwb.r1(0.9f, x0), nwb.r1(1.7f, x0));
        int M = bm.M(1.0f);
        qg6Var.x.setStrokeWidth(M);
        qg6Var.j(40.0f);
        pk4 pk4Var = new pk4(this, context, M, (byte) 0);
        this.n = pk4Var;
        qg6Var.setCallback(pk4Var);
        pk4Var.setFocusable(false);
        pk4Var.setScaleType(scaleType);
        pg0 f0 = nwb.f0(x0, 1, -1);
        hxb M2 = lxb.M(i13);
        pk4Var.setBackground(f0);
        lxb.j(pk4Var, f0, null, M2, null);
        lxb.s(pk4Var, i9, null, mode);
        pk4Var.setContentDescription(kh6.M0(2131750662, null));
        pk4Var.setVisibility(8);
        pk4Var.setImageResource(2131232217);
        lxb.s(pk4Var, i9, null, mode);
        boolean z3 = kh6.a0;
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
        addView(pk4Var, k1f.d(40, 40.0f, i14, f5, 0.0f, f6, 0.0f));
        pk4Var.setOnClickListener(new kh3(this, (byte) 17));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        pg0 f02 = nwb.f0(nwb.x0(null, i13, false), 1, -1);
        hxb M3 = lxb.M(i13);
        imageView2.setBackground(f02);
        lxb.j(imageView2, f02, null, M3, null);
        lxb.s(imageView2, i9, null, mode);
        imageView2.setImageResource(2131232051);
        imageView2.setContentDescription(kh6.M0(2131754834, null));
        if (kh6.a0) {
            i8 = 3;
        } else {
            i8 = 5;
        }
        addView(imageView2, k1f.d(40, 40.0f, i8 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public di7 getCurrentFilter() {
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
            int x0 = nwb.x0(null, nwb.d6, false);
            Paint paint = this.H;
            paint.setColor(x0);
            paint.setAlpha((int) (255.0f * d));
            paint.setShadowLayer(bm.M(12.0f) * d, 0.0f, bm.M(3.0f), nwb.r1(d, 301989888));
            float M2 = bm.M(8.0f) * d;
            float M3 = bm.M(12.0f) * d;
            canvas.drawRoundRect(M2, 0.0f, getWidth() - M2, getHeight(), M3, M3, paint);
        }
        if (this.w && d < 1.0f) {
            int alpha = nwb.j0.getAlpha();
            nwb.j0.setAlpha((int) ((1.0f - d) * alpha));
            if (kh6.a0) {
                M = 0.0f;
            } else {
                M = bm.M(62.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (kh6.a0) {
                i = bm.M(62.0f);
            }
            canvas.drawLine(M, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, nwb.j0);
            nwb.j0.setAlpha(alpha);
        }
        di7 di7Var = this.y;
        if (di7Var != null) {
            boolean z = di7Var.p;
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
        qua quaVar = this.a;
        quaVar.setRightDrawableScale(i2);
        quaVar.invalidate();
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
        iwb iwbVar;
        try {
            qua quaVar = this.a;
            if (quaVar != null) {
                int i = nwb.Di;
                iwbVar = ((e) this.I).resourceProvider;
                quaVar.setEmojiColor(nwb.w0(i, iwbVar));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
