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
public final class el4 extends FrameLayout implements zxb {
    public ValueAnimator E;
    public boolean F;
    public final gn G;
    public final Paint H;
    public final FiltersSetupActivity I;
    public final yva a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final dl4 n;
    public boolean r;
    public final qh6 s;
    public boolean w;
    public float x;
    public ti7 y;

    public el4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        cyb cybVar;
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
        this.G = new gn(this, 0L, 420L, f73.h);
        this.H = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231634);
        int i9 = gyb.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        izb.s(imageView, i9, null, mode);
        imageView.setContentDescription(ki6.M0(2131750664, null));
        imageView.setClickable(true);
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, l3f.d(48, 48.0f, i | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        if (ki6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(view, l3f.d(20, 20.0f, i2 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        yva yvaVar = new yva(context);
        this.a = yvaVar;
        yvaVar.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
        izb.W(yvaVar, gyb.A6, null);
        yvaVar.setTextSize(16);
        yvaVar.setMaxLines(1);
        if (ki6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        yvaVar.setGravity(i3 | 16);
        Drawable drawable = getContext().getDrawable(2131232500);
        izb.x(this, drawable, i9, null, mode);
        yvaVar.i(drawable);
        int i10 = gyb.xi;
        cybVar = ((e) filtersSetupActivity).resourceProvider;
        yvaVar.setEmojiColor(gyb.u0(i10, cybVar));
        boolean z = ki6.a0;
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
        addView(yvaVar, l3f.d(-1, -2.0f, i11, f, 10.0f, f2, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        izb.X(textView, gyb.t6, null);
        textView.setTextSize(1, 13.0f);
        if (ki6.a0) {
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
        boolean z2 = ki6.a0;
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
        addView(textView, l3f.d(-2, -2.0f, i12, f3, 35.0f, f4, 0.0f));
        textView.setVisibility(8);
        qh6 qh6Var = new qh6();
        this.s = qh6Var;
        qh6Var.D = true;
        qh6Var.t = 2.0f;
        int i13 = gyb.c6;
        int v0 = gyb.v0(null, i13, false);
        qh6Var.h(gyb.p1(0.4f, v0), gyb.p1(1.0f, v0), gyb.p1(0.9f, v0), gyb.p1(1.7f, v0));
        int M = bm.M(1.0f);
        qh6Var.x.setStrokeWidth(M);
        qh6Var.k(40.0f);
        dl4 dl4Var = new dl4(this, context, M, (byte) 0);
        this.n = dl4Var;
        qh6Var.setCallback(dl4Var);
        dl4Var.setFocusable(false);
        dl4Var.setScaleType(scaleType);
        zv9 c0 = gyb.c0(v0, 1, -1);
        ezb M2 = izb.M(i13);
        dl4Var.setBackground(c0);
        izb.j(dl4Var, c0, null, M2, null);
        izb.s(dl4Var, i9, null, mode);
        dl4Var.setContentDescription(ki6.M0(2131750663, null));
        dl4Var.setVisibility(8);
        dl4Var.setImageResource(2131232217);
        izb.s(dl4Var, i9, null, mode);
        boolean z3 = ki6.a0;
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
        addView(dl4Var, l3f.d(40, 40.0f, i14, f5, 0.0f, f6, 0.0f));
        dl4Var.setOnClickListener(new vh3(this, (byte) 17));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        zv9 c02 = gyb.c0(gyb.v0(null, i13, false), 1, -1);
        ezb M3 = izb.M(i13);
        imageView2.setBackground(c02);
        izb.j(imageView2, c02, null, M3, null);
        izb.s(imageView2, i9, null, mode);
        imageView2.setImageResource(2131232051);
        imageView2.setContentDescription(ki6.M0(2131754834, null));
        if (ki6.a0) {
            i8 = 3;
        } else {
            i8 = 5;
        }
        addView(imageView2, l3f.d(40, 40.0f, i8 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public ti7 getCurrentFilter() {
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
            int v0 = gyb.v0(null, gyb.X5, false);
            Paint paint = this.H;
            paint.setColor(v0);
            paint.setAlpha((int) (255.0f * d));
            paint.setShadowLayer(bm.M(12.0f) * d, 0.0f, bm.M(3.0f), gyb.p1(d, 301989888));
            float M2 = bm.M(8.0f) * d;
            float M3 = bm.M(12.0f) * d;
            canvas.drawRoundRect(M2, 0.0f, getWidth() - M2, getHeight(), M3, M3, paint);
        }
        if (this.w && d < 1.0f) {
            int alpha = gyb.h0.getAlpha();
            gyb.h0.setAlpha((int) ((1.0f - d) * alpha));
            if (ki6.a0) {
                M = 0.0f;
            } else {
                M = bm.M(62.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ki6.a0) {
                i = bm.M(62.0f);
            }
            canvas.drawLine(M, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, gyb.h0);
            gyb.h0.setAlpha(alpha);
        }
        ti7 ti7Var = this.y;
        if (ti7Var != null) {
            boolean z = ti7Var.p;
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
        yva yvaVar = this.a;
        yvaVar.setRightDrawableScale(i2);
        yvaVar.invalidate();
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
        cyb cybVar;
        try {
            yva yvaVar = this.a;
            if (yvaVar != null) {
                int i = gyb.xi;
                cybVar = ((e) this.I).resourceProvider;
                yvaVar.setEmojiColor(gyb.u0(i, cybVar));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
