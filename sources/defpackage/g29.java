package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ProxyListActivity;
public final class g29 extends FrameLayout implements tue {
    public final TextView a;
    public final TextView b;
    public final ImageView c;
    public nia d;
    public Drawable e;
    public final xg2 f;
    public boolean h;
    public boolean n;
    public int r;
    public final ProxyListActivity s;

    public g29(ProxyListActivity proxyListActivity, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        this.s = proxyListActivity;
        TextView textView = new TextView(context);
        this.a = textView;
        bwe.X(textView, ave.A6, null);
        qp8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        boolean z = rf6.a0;
        if (z) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        int i9 = i2 | 48;
        if (z) {
            i3 = 56;
        } else {
            i3 = 21;
        }
        float f = i3;
        if (z) {
            i4 = 21;
        } else {
            i4 = 56;
        }
        addView(textView, g2i.d(-2, -2.0f, i9, f, 10.0f, i4, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextSize(1, 13.0f);
        if (rf6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        textView2.setGravity(i5);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setCompoundDrawablePadding(pm.M(6.0f));
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = rf6.a0;
        if (z2) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        int i10 = i6 | 48;
        if (z2) {
            i7 = 56;
        } else {
            i7 = 21;
        }
        addView(textView2, g2i.d(-2, -2.0f, i10, i7, 35.0f, z2 ? 21 : 56, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(2131232200);
        bwe.s(imageView, ave.u6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(rf6.M0(2131751258, null));
        if (rf6.a0) {
            i8 = 3;
        } else {
            i8 = 5;
        }
        addView(imageView, g2i.d(48, 48.0f, i8 | 48, 8.0f, 8.0f, 8.0f, 0.0f));
        imageView.setOnClickListener(new bo8(this, (byte) 11));
        xg2 xg2Var = new xg2(21, null, context);
        this.f = xg2Var;
        xg2Var.b(ave.c7, ave.a7, ave.e7);
        xg2Var.setDrawBackgroundAsArc(14);
        xg2Var.setVisibility(8);
        addView(xg2Var, g2i.d(24, 24.0f, (rf6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 8.0f, 0.0f));
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        int M;
        int i;
        if (this.n == z && z2) {
            return;
        }
        this.n = z;
        if (rf6.a0) {
            M = -pm.M(32.0f);
        } else {
            M = pm.M(32.0f);
        }
        float f = M;
        int i2 = 0;
        float f2 = 0.0f;
        float f3 = 1.0f;
        if (!z2) {
            if (!z) {
                f = 0.0f;
            }
            this.a.setTranslationX(f);
            this.b.setTranslationX(f);
            ImageView imageView = this.c;
            imageView.setTranslationX(f);
            boolean z3 = rf6.a0;
            int M2 = pm.M(32.0f);
            if (!z3) {
                M2 = -M2;
            }
            xg2 xg2Var = this.f;
            xg2Var.setTranslationX(M2 + f);
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            imageView.setVisibility(i);
            imageView.setAlpha(1.0f);
            imageView.setScaleX(1.0f);
            imageView.setScaleY(1.0f);
            if (!z) {
                i2 = 8;
            }
            xg2Var.setVisibility(i2);
            xg2Var.setAlpha(1.0f);
            xg2Var.setScaleX(1.0f);
            xg2Var.setScaleY(1.0f);
            return;
        }
        if (z) {
            f3 = 0.0f;
            f2 = 1.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(f3, f2).setDuration(200L);
        duration.setInterpolator(t43.f);
        duration.addUpdateListener(new gn1(this, f, (byte) 8));
        duration.addListener(new ij4(this, z, (byte) 25));
        duration.start();
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g29.b():void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (rf6.a0) {
            M = 0.0f;
        } else {
            M = pm.M(20.0f);
        }
        float f = M;
        float measuredHeight = getMeasuredHeight() - 1;
        int measuredWidth = getMeasuredWidth();
        if (rf6.a0) {
            i = pm.M(20.0f);
        } else {
            i = 0;
        }
        canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ave.h0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(64.0f) + 1, 1073741824));
    }

    public void setChecked(boolean z) {
        TextView textView = this.b;
        if (z) {
            Drawable drawable = this.e;
            if (drawable == null) {
                drawable = getResources().getDrawable(2131232656).mutate();
                this.e = drawable;
            }
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(this.r, PorterDuff.Mode.MULTIPLY));
            }
            boolean z2 = rf6.a0;
            Drawable drawable2 = this.e;
            if (z2) {
                textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable2, (Drawable) null);
                return;
            } else {
                textView.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            }
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public void setProxy(nia niaVar) {
        String str;
        i29 i29Var = niaVar.a;
        if (i29Var.a == 3) {
            str = c50.k(new StringBuilder(), i29Var.b, " (WEB)");
        } else {
            str = i29Var.b + ":" + niaVar.a.c;
        }
        this.a.setText(str);
        this.d = niaVar;
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    @Override
    public final void updateColors() {
        int v0;
        TextView textView = this.b;
        if (textView != null) {
            try {
                if ((textView.getTag() instanceof Integer) && (v0 = ave.v0(null, ((Integer) textView.getTag()).intValue(), false)) != this.r) {
                    this.r = v0;
                    textView.setTextColor(v0);
                    Drawable drawable = this.e;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(this.r, PorterDuff.Mode.MULTIPLY));
                    }
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
