package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;
public final class ei8 extends FrameLayout implements sd5 {
    public static final Rect o0 = new Rect();
    public boolean H;
    public int I;
    public int J;
    public boolean K;
    public boolean L;
    public final boolean M;
    public bw6 N;
    public fw6 O;
    public final Paint P;
    public AnimatorSet Q;
    public final ule R;
    public kza S;
    public jza T;
    public boolean U;
    public boolean V;
    public long W;
    public final ai8 a;
    public boolean a0;
    public final tx5 b;
    private Path b0;
    public final FrameLayout c;
    public Bitmap c0;
    public final ki2 d;
    public Float d0;
    public final ImageView e;
    public float e0;
    public final TextView f;
    public float f0;
    public float g0;
    public final bi8 h;
    public final z9 h0;
    public float i0;
    public ci8 j0;
    public SpannableString k0;
    public SpannableString l0;
    public int m0;
    public AnimatorSet n;
    public boolean n0;
    public boolean r;
    public boolean s;
    public final zh8 w;
    public boolean x;
    public di8 y;

    public ei8(Context context, ule uleVar) {
        super(context);
        this.w = new zh8(this, (byte) 0);
        this.M = true;
        this.P = new Paint();
        this.b0 = new Path();
        this.e0 = 1.0f;
        this.f0 = 1.0f;
        this.g0 = 1.0f;
        this.h0 = new z9(this);
        this.i0 = 1.0f;
        this.m0 = -1;
        this.R = uleVar;
        setWillNotDraw(false);
        tx5 tx5Var = new tx5((byte) 11, context, this);
        this.b = tx5Var;
        addView(tx5Var, euh.c(80.0f, 80));
        ai8 ai8Var = new ai8(this, context);
        this.a = ai8Var;
        ai8Var.setBlurAllowed(true);
        tx5Var.addView(ai8Var, euh.c(-1.0f, -1));
        bi8 bi8Var = new bi8(context, (byte) 0);
        bi8Var.b = new RectF();
        this.h = bi8Var;
        bi8Var.setWillNotDraw(false);
        bi8Var.setPadding(nm.M(5.0f), 0, nm.M(5.0f), 0);
        tx5Var.addView(bi8Var, euh.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131232580);
        bi8Var.addView(imageView, euh.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        bi8Var.addView(textView, euh.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        ki2 ki2Var = new ki2(24, uleVar, context);
        this.d = ki2Var;
        ki2Var.setDrawBackgroundAsArc(7);
        ki2Var.b(yle.Q9, yle.R9, yle.P9);
        addView(ki2Var, euh.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        ki2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, euh.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        this.I = nm.M(80.0f);
    }

    private void setSquareLayout(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.height = i;
        layoutParams.width = i;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams2.gravity = 53;
        layoutParams2.leftMargin = 0;
        ki2 ki2Var = this.d;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ki2Var.getLayoutParams();
        layoutParams3.gravity = 53;
        layoutParams3.leftMargin = 0;
        int M = nm.M(5.0f);
        layoutParams3.topMargin = M;
        layoutParams3.rightMargin = M;
        ki2Var.setDrawBackgroundAsArc(6);
        this.H = true;
        requestLayout();
    }

    @Override
    public final void a(float f, float f2) {
        if (f > 0.0f) {
            if (this.e0 != f || this.f0 != f2) {
                this.e0 = f;
                this.f0 = f2;
                b();
                ai8 ai8Var = this.a;
                if (!ai8Var.getImageReceiver().B()) {
                    ai8Var.invalidate();
                }
            }
        }
    }

    public final void b() {
        float f = 1.0f / this.e0;
        int width = getWidth();
        ki2 ki2Var = this.d;
        float right = width - ki2Var.getRight();
        float top = ki2Var.getTop();
        ki2Var.setPivotX(ki2Var.getWidth());
        ki2Var.setPivotY(0.0f);
        ki2Var.setScaleX(this.f0 * this.g0 * f);
        ki2Var.setScaleY(this.f0 * this.g0 * f);
        ki2Var.setTranslationX(right - (right * f));
        ki2Var.setTranslationY((top * f) - top);
        bi8 bi8Var = this.h;
        float left = bi8Var.getLeft();
        float height = this.b.getHeight() - bi8Var.getBottom();
        bi8Var.setPivotX(0.0f);
        bi8Var.setPivotY(bi8Var.getHeight());
        bi8Var.setScaleX(f);
        bi8Var.setScaleY(f);
        bi8Var.setTranslationX((left * f) - left);
        bi8Var.setTranslationY(height - (f * height));
    }

    public final void c() {
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    @Override
    public final void clearAnimation() {
        float f;
        super.clearAnimation();
        AnimatorSet animatorSet = this.Q;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.Q = null;
            ki2 ki2Var = this.d;
            float f2 = 1.0f;
            if (ki2Var.a.q) {
                f = 0.787f;
            } else {
                f = 1.0f;
            }
            tx5 tx5Var = this.b;
            tx5Var.setScaleX(f);
            if (ki2Var.a.q) {
                f2 = 0.787f;
            }
            tx5Var.setScaleY(f2);
            c();
        }
    }

    public final boolean d() {
        return this.d.a.q;
    }

    public final void e(int i, boolean z, boolean z2) {
        float f;
        float f2;
        this.d.a.f(i, z, z2);
        boolean z3 = false;
        if (this.H) {
            AnimatorSet animatorSet = this.Q;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.Q = null;
            }
            float f3 = 1.0f;
            tx5 tx5Var = this.b;
            if (z2) {
                this.Q = new AnimatorSet();
                if (z) {
                    f2 = 0.787f;
                } else {
                    f2 = 1.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(tx5Var, View.SCALE_X, f2);
                ofFloat.addUpdateListener(new na6(this, (byte) 16));
                AnimatorSet animatorSet2 = this.Q;
                if (z) {
                    f3 = 0.787f;
                }
                animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(tx5Var, View.SCALE_Y, f3));
                this.Q.setDuration(200L);
                this.Q.addListener(new wl4(this, z, (byte) 19));
                this.Q.start();
            } else {
                if (z) {
                    f = 0.787f;
                } else {
                    f = 1.0f;
                }
                tx5Var.setScaleX(f);
                if (z) {
                    f3 = 0.787f;
                }
                tx5Var.setScaleY(f3);
                c();
            }
        }
        bw6 bw6Var = this.N;
        if (bw6Var != null && bw6Var.c() && d()) {
            z3 = true;
        }
        setHighQuality(z3);
    }

    public final void f() {
        if (this.K) {
            return;
        }
        this.J = 0;
        this.K = true;
        setSquareLayout(-1);
    }

    public final void g(boolean z, Float f) {
        if (this.U != z) {
            boolean isLaidOut = isLaidOut();
            Bitmap bitmap = this.c0;
            ai8 ai8Var = this.a;
            if (isLaidOut) {
                this.c0 = nm.M3(ai8Var);
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.i0 = 0.0f;
            } else {
                if (bitmap != null) {
                    bitmap.recycle();
                    this.c0 = null;
                }
                this.i0 = 1.0f;
            }
            this.U = z;
            this.d0 = f;
            ai8Var.setHasBlur(z);
            ai8Var.invalidate();
            if (z) {
                l(z);
            }
        }
    }

    public ki2 getCheckBox() {
        return this.d;
    }

    public FrameLayout getCheckFrame() {
        return this.c;
    }

    public int getGridSquareColor() {
        if (this.H && getVisibility() == 0 && getAlpha() == 1.0f && getScaleX() == 1.0f && getScaleY() == 1.0f && !getClipToOutline()) {
            tx5 tx5Var = this.b;
            if (tx5Var.getScaleX() != 1.0f || tx5Var.getScaleY() != 1.0f) {
                return so2.l(yle.u0(yle.R9, this.R), this.m0);
            }
            return 0;
        }
        return 0;
    }

    public cg0 getImageView() {
        return this.a;
    }

    public bw6 getPhotoEntry() {
        return this.N;
    }

    public Drawable getPlaceholder() {
        return this.h0;
    }

    public float getScale() {
        return this.b.getScaleX();
    }

    public View getVideoInfoContainer() {
        return this.h;
    }

    public final void h(bw6 bw6Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        float f;
        ci8 ci8Var;
        ArrayList arrayList;
        boolean z6 = false;
        this.x = false;
        bw6 bw6Var2 = this.N;
        zh8 zh8Var = this.w;
        if (bw6Var2 != null && bw6Var2 != bw6Var) {
            ArrayList arrayList2 = bw6Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(zh8Var);
            }
            if (bw6Var2.Z != null && ((arrayList = bw6Var2.a0) == null || arrayList.isEmpty())) {
                bw6.b0.cancelRunnable(bw6Var2.Z);
                bw6Var2.Z = null;
                bw6Var2.X = false;
            }
        }
        this.N = bw6Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((ci8Var = this.j0) == null || !((h72) ((md1) ci8Var).b).w)) {
            bw6Var.j(zh8Var, false);
        }
        bw6 bw6Var3 = this.N;
        boolean z7 = bw6Var3.b;
        float f2 = 0.0f;
        ImageView imageView = this.e;
        TextView textView = this.f;
        bi8 bi8Var = this.h;
        ai8 ai8Var = this.a;
        if (z7 && !bw6Var3.d()) {
            ai8Var.r();
            bi8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = nm.M(13.0f);
            textView.setText(nm.h0(this.N.E, false, false));
        } else if (this.N.c() && d()) {
            bi8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = nm.M(0.0f);
            textView.setText(fj6.M0(2131744888, null));
        } else {
            imageView.setVisibility(8);
            bi8Var.setVisibility(4);
        }
        bw6 bw6Var4 = this.N;
        String str = bw6Var4.g;
        z9 z9Var = this.h0;
        if (str != null) {
            ai8Var.p(str, null, z9Var);
        } else {
            String str2 = bw6Var4.c;
            if (str2 != null) {
                ai8Var.p(str2, null, z9Var);
            } else if (bw6Var4.I != null) {
                if (bw6Var4.b && !bw6Var4.d()) {
                    ai8Var.p("vthumb://" + this.N.C + ":" + this.N.I, null, z9Var);
                } else {
                    bw6 bw6Var5 = this.N;
                    ai8Var.s(bw6Var5.J, bw6Var5.K, true);
                    ai8Var.p("thumb://" + this.N.C + ":" + this.N.I, null, z9Var);
                }
            } else {
                ai8Var.setImageDrawable(z9Var);
            }
        }
        if (z2 && PhotoViewer.S0(this.N.I)) {
            z5 = true;
        } else {
            z5 = false;
        }
        ai8Var.getImageReceiver().t0(!z5, true);
        if (z5) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.d.setAlpha(f);
        if (!z5) {
            f2 = 1.0f;
        }
        bi8Var.setAlpha(f2);
        requestLayout();
        setHasSpoiler(bw6Var.M);
        if (bw6Var.c() && d()) {
            z6 = true;
        }
        setHighQuality(z6);
        j(bw6Var.N, z);
    }

    public final void i(defpackage.fw6 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ei8.i(fw6):void");
    }

    public final void j(long j, boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        if (z == this.a0 && j == this.W) {
            return;
        }
        this.W = j;
        this.a0 = z;
        if (j > 0) {
            spannableStringBuilder = new SpannableStringBuilder();
            if (this.k0 == null) {
                this.k0 = new SpannableString("⭐");
                to2 to2Var = new to2(2131232791, 0);
                to2Var.L = 0.7f;
                to2Var.M = 0.7f;
                SpannableString spannableString = this.k0;
                spannableString.setSpan(to2Var, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.k0);
            spannableStringBuilder.append((CharSequence) "\u2009");
            if (z) {
                if (this.l0 == null) {
                    this.l0 = new SpannableString("l");
                    to2 to2Var2 = new to2(2131232257, 0);
                    SpannableString spannableString2 = this.l0;
                    spannableString2.setSpan(to2Var2, 0, spannableString2.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) this.l0);
            } else {
                spannableStringBuilder.append((CharSequence) Long.toString(j));
            }
        } else {
            spannableStringBuilder = null;
        }
        ai8 ai8Var = this.a;
        ai8Var.setBlurredText(spannableStringBuilder);
        ai8Var.invalidate();
        this.b.invalidate();
    }

    public final void k(boolean z) {
        float f;
        float f2 = 0.0f;
        ki2 ki2Var = this.d;
        float alpha = ki2Var.getAlpha();
        if (z) {
            if (alpha == 1.0f) {
                return;
            }
        } else if (alpha == 0.0f) {
            return;
        }
        AnimatorSet animatorSet = this.n;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.n = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.n = animatorSet2;
        animatorSet2.setInterpolator(new DecelerateInterpolator());
        this.n.setDuration(180L);
        AnimatorSet animatorSet3 = this.n;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float[] fArr = {f};
        bi8 bi8Var = this.h;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(bi8Var, property, fArr);
        if (z) {
            f2 = 1.0f;
        }
        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(ki2Var, property, f2));
        this.n.addListener(new my7(this, (byte) 11));
        this.n.start();
    }

    public final void l(boolean z) {
        ai8 ai8Var;
        tx5 tx5Var = this.b;
        if (tx5Var != null && (ai8Var = this.a) != null && ai8Var.getMeasuredHeight() > 0 && ai8Var.getMeasuredWidth() > 0) {
            jza jzaVar = this.T;
            if (z) {
                if (jzaVar == null) {
                    this.T = jza.e(tx5Var);
                }
            } else if (jzaVar != null) {
                jzaVar.b(this);
                this.T = null;
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jza jzaVar = this.T;
        if (jzaVar != null) {
            if (jzaVar.i) {
                this.T = jza.e(this);
            } else {
                jzaVar.a(this);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jza jzaVar = this.T;
        if (jzaVar != null) {
            jzaVar.b(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        bw6 bw6Var;
        fw6 fw6Var;
        if (!this.n0) {
            if (this.d.a.q || this.b.getScaleX() != 1.0f || (((bw6Var = this.N) != null && PhotoViewer.S0(bw6Var.I)) || ((fw6Var = this.O) != null && PhotoViewer.S0(fw6Var.g())))) {
                int l = so2.l(yle.u0(yle.R9, this.R), this.m0);
                Paint paint = this.P;
                paint.setColor(l);
                ai8 ai8Var = this.a;
                canvas.drawRect(0.0f, 0.0f, ai8Var.getMeasuredWidth(), ai8Var.getMeasuredHeight(), paint);
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder();
        bw6 bw6Var = this.N;
        if (bw6Var != null && bw6Var.h() && this.N.d()) {
            sb.append(fj6.M0(2131753915, null));
        } else {
            bw6 bw6Var2 = this.N;
            if (bw6Var2 != null && bw6Var2.b) {
                sb.append(fj6.M0(2131753886, null) + ", " + fj6.z(this.N.E));
            } else {
                sb.append(fj6.M0(2131753901, null));
            }
        }
        if (this.N != null) {
            sb.append(". ");
            sb.append(fj6.D0().y0().format(this.N.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296266, fj6.M0(2131747349, null)));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.H) {
            if (this.K) {
                this.I = View.MeasureSpec.getSize(i);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.I, 1073741824), View.MeasureSpec.makeMeasureSpec(this.I + this.J, 1073741824));
            return;
        }
        int i3 = 6;
        if (this.L) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(nm.M(80.0f), 1073741824);
            if (this.r) {
                i3 = 0;
            }
            super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(nm.M(i3 + 80), 1073741824));
            return;
        }
        if (this.r) {
            i3 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(nm.M(i3 + 80), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(80.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ei8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (i == 2131296266) {
            View view = (View) getParent();
            view.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, getLeft(), (getHeight() + getTop()) - 1, 0));
            view.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 1, getLeft(), (getHeight() + getTop()) - 1, 0));
        }
        return super.performAccessibilityAction(i, bundle);
    }

    public void setDelegate(di8 di8Var) {
        this.y = di8Var;
    }

    public void setFastScrollDelegate(ci8 ci8Var) {
        this.j0 = ci8Var;
    }

    public void setHasSpoiler(boolean z) {
        g(z, null);
    }

    public void setHighQuality(boolean z) {
        boolean z2;
        if (z && d()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.V != z2) {
            this.V = z2;
            bw6 bw6Var = this.N;
            if (bw6Var != null) {
                boolean z3 = bw6Var.b;
                ImageView imageView = this.e;
                bi8 bi8Var = this.h;
                TextView textView = this.f;
                if (z3 && !bw6Var.d()) {
                    this.a.r();
                    bi8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = nm.M(13.0f);
                    textView.setText(nm.h0(this.N.E, false, false));
                } else if (this.N.c()) {
                    bi8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = nm.M(0.0f);
                    textView.setText(fj6.M0(2131744888, null));
                } else {
                    imageView.setVisibility(8);
                    bi8Var.setVisibility(4);
                }
            }
        }
    }

    public void setIsVertical(boolean z) {
        this.L = z;
    }

    public void setItemSize(int i) {
        this.I = i;
        this.J = nm.M(2.0f);
        this.K = false;
        setSquareLayout(this.I);
    }

    public void setMarkPulse(float f) {
        if (this.g0 != f) {
            this.g0 = f;
            b();
        }
    }

    public void setNum(int i) {
        this.d.setNum(i);
    }

    public void setOnCheckClickListener(View.OnClickListener onClickListener) {
        this.c.setOnClickListener(onClickListener);
    }

    public void setSquareFilledByGrid(boolean z) {
        if (this.n0 != z) {
            this.n0 = z;
            invalidate();
            this.a.invalidate();
        }
    }

    public void setUnderColor(int i) {
        if (this.m0 != i) {
            this.m0 = i;
            this.a.invalidate();
            invalidate();
        }
    }
}
