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
public final class vo4 extends FrameLayout implements c6c {
    public ValueAnimator H;
    public boolean I;
    public final hn J;
    public final Paint K;
    public final FiltersSetupActivity L;
    public final t3b a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final uo4 n;
    public boolean r;
    public final um6 s;
    public boolean w;
    public float x;
    public ko7 y;

    public vo4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        f6c f6cVar;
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
        this.J = new hn(this, 0L, 420L, i83.h);
        this.K = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231636);
        int i9 = j6c.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        m7c.s(imageView, i9, null, mode);
        imageView.setContentDescription(on6.M0(2131750664, null));
        imageView.setClickable(true);
        if (on6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, zdf.d(48, 48.0f, i | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        if (on6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(view, zdf.d(20, 20.0f, i2 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        t3b t3bVar = new t3b(context);
        this.a = t3bVar;
        t3bVar.setPadding(0, cm.M(4.0f), 0, cm.M(4.0f));
        m7c.W(t3bVar, j6c.A6, null);
        t3bVar.setTextSize(16);
        t3bVar.setMaxLines(1);
        if (on6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        t3bVar.setGravity(i3 | 16);
        Drawable drawable = getContext().getDrawable(2131232504);
        m7c.x(this, drawable, i9, null, mode);
        t3bVar.i(drawable);
        int i10 = j6c.xi;
        f6cVar = ((e) filtersSetupActivity).resourceProvider;
        t3bVar.setEmojiColor(j6c.u0(i10, f6cVar));
        boolean z = on6.a0;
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
        addView(t3bVar, zdf.d(-1, -2.0f, i11, f, 10.0f, f2, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        m7c.X(textView, j6c.t6, null);
        textView.setTextSize(1, 13.0f);
        if (on6.a0) {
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
        boolean z2 = on6.a0;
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
        addView(textView, zdf.d(-2, -2.0f, i12, f3, 35.0f, f4, 0.0f));
        textView.setVisibility(8);
        um6 um6Var = new um6();
        this.s = um6Var;
        um6Var.D = true;
        um6Var.t = 2.0f;
        int i13 = j6c.c6;
        int v0 = j6c.v0(null, i13, false);
        um6Var.h(j6c.p1(0.4f, v0), j6c.p1(1.0f, v0), j6c.p1(0.9f, v0), j6c.p1(1.7f, v0));
        int M = cm.M(1.0f);
        um6Var.x.setStrokeWidth(M);
        um6Var.k(40.0f);
        uo4 uo4Var = new uo4(this, context, M, (byte) 0);
        this.n = uo4Var;
        um6Var.setCallback(uo4Var);
        uo4Var.setFocusable(false);
        uo4Var.setScaleType(scaleType);
        w2a c0 = j6c.c0(v0, 1, -1);
        i7c M2 = m7c.M(i13);
        uo4Var.setBackground(c0);
        m7c.j(uo4Var, c0, null, M2, null);
        m7c.s(uo4Var, i9, null, mode);
        uo4Var.setContentDescription(on6.M0(2131750663, null));
        uo4Var.setVisibility(8);
        uo4Var.setImageResource(2131232221);
        m7c.s(uo4Var, i9, null, mode);
        boolean z3 = on6.a0;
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
        addView(uo4Var, zdf.d(40, 40.0f, i14, f5, 0.0f, f6, 0.0f));
        uo4Var.setOnClickListener(new kk3(this, (byte) 17));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        w2a c02 = j6c.c0(j6c.v0(null, i13, false), 1, -1);
        i7c M3 = m7c.M(i13);
        imageView2.setBackground(c02);
        m7c.j(imageView2, c02, null, M3, null);
        m7c.s(imageView2, i9, null, mode);
        imageView2.setImageResource(2131232055);
        imageView2.setContentDescription(on6.M0(2131754834, null));
        if (on6.a0) {
            i8 = 3;
        } else {
            i8 = 5;
        }
        addView(imageView2, zdf.d(40, 40.0f, i8 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public ko7 getCurrentFilter() {
        return this.y;
    }

    public float getDraggingProgress() {
        return this.J.c;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        float d = this.J.d(this.I);
        int i = 0;
        if (d > 0.0f) {
            int v0 = j6c.v0(null, j6c.X5, false);
            Paint paint = this.K;
            paint.setColor(v0);
            paint.setAlpha((int) (255.0f * d));
            paint.setShadowLayer(cm.M(12.0f) * d, 0.0f, cm.M(3.0f), j6c.p1(d, 301989888));
            float M2 = cm.M(8.0f) * d;
            float M3 = cm.M(12.0f) * d;
            canvas.drawRoundRect(M2, 0.0f, getWidth() - M2, getHeight(), M3, M3, paint);
        }
        if (this.w && d < 1.0f) {
            int alpha = j6c.h0.getAlpha();
            j6c.h0.setAlpha((int) ((1.0f - d) * alpha));
            if (on6.a0) {
                M = 0.0f;
            } else {
                M = cm.M(62.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (on6.a0) {
                i = cm.M(62.0f);
            }
            canvas.drawLine(M, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, j6c.h0);
            j6c.h0.setAlpha(alpha);
        }
        ko7 ko7Var = this.y;
        if (ko7Var != null) {
            boolean z = ko7Var.p;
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
        t3b t3bVar = this.a;
        t3bVar.setRightDrawableScale(i2);
        t3bVar.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(50.0f), 1073741824));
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
        f6c f6cVar;
        try {
            t3b t3bVar = this.a;
            if (t3bVar != null) {
                int i = j6c.xi;
                f6cVar = ((e) this.L).resourceProvider;
                t3bVar.setEmojiColor(j6c.u0(i, f6cVar));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
