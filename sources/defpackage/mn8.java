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
public final class mn8 extends FrameLayout implements wg5 {
    public static final Rect o0 = new Rect();
    public boolean H;
    public int I;
    public int J;
    public boolean K;
    public boolean L;
    public final boolean M;
    public p07 N;
    public t07 O;
    public final Paint P;
    public AnimatorSet Q;
    public final f6c R;
    public b7b S;
    public a7b T;
    public boolean U;
    public boolean V;
    public long W;
    public final in8 a;
    public boolean a0;
    public final la6 b;
    private Path b0;
    public final FrameLayout c;
    public Bitmap c0;
    public final ck2 d;
    public Float d0;
    public final ImageView e;
    public float e0;
    public final TextView f;
    public float f0;
    public float g0;
    public final jn8 h;
    public final ba h0;
    public float i0;
    public kn8 j0;
    public SpannableString k0;
    public SpannableString l0;
    public int m0;
    public AnimatorSet n;
    public boolean n0;
    public boolean r;
    public boolean s;
    public final p88 w;
    public boolean x;
    public ln8 y;

    public mn8(Context context, f6c f6cVar) {
        super(context);
        this.w = new p88(this, (byte) 20);
        this.M = true;
        this.P = new Paint();
        this.b0 = new Path();
        this.e0 = 1.0f;
        this.f0 = 1.0f;
        this.g0 = 1.0f;
        this.h0 = new ba(this);
        this.i0 = 1.0f;
        this.m0 = -1;
        this.R = f6cVar;
        setWillNotDraw(false);
        la6 la6Var = new la6((byte) 9, context, this);
        this.b = la6Var;
        addView(la6Var, zdf.c(80.0f, 80));
        in8 in8Var = new in8(this, context);
        this.a = in8Var;
        in8Var.setBlurAllowed(true);
        la6Var.addView(in8Var, zdf.c(-1.0f, -1));
        jn8 jn8Var = new jn8(context, (byte) 0);
        jn8Var.b = new RectF();
        this.h = jn8Var;
        jn8Var.setWillNotDraw(false);
        jn8Var.setPadding(cm.M(5.0f), 0, cm.M(5.0f), 0);
        la6Var.addView(jn8Var, zdf.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131232579);
        jn8Var.addView(imageView, zdf.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(cm.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        jn8Var.addView(textView, zdf.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        ck2 ck2Var = new ck2(24, f6cVar, context);
        this.d = ck2Var;
        ck2Var.setDrawBackgroundAsArc(7);
        ck2Var.b(j6c.Q9, j6c.R9, j6c.P9);
        addView(ck2Var, zdf.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        ck2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, zdf.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        this.I = cm.M(80.0f);
    }

    private void setSquareLayout(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.height = i;
        layoutParams.width = i;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams2.gravity = 53;
        layoutParams2.leftMargin = 0;
        ck2 ck2Var = this.d;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ck2Var.getLayoutParams();
        layoutParams3.gravity = 53;
        layoutParams3.leftMargin = 0;
        int M = cm.M(5.0f);
        layoutParams3.topMargin = M;
        layoutParams3.rightMargin = M;
        ck2Var.setDrawBackgroundAsArc(6);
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
                in8 in8Var = this.a;
                if (!in8Var.getImageReceiver().B()) {
                    in8Var.invalidate();
                }
            }
        }
    }

    public final void b() {
        float f = 1.0f / this.e0;
        int width = getWidth();
        ck2 ck2Var = this.d;
        float right = width - ck2Var.getRight();
        float top = ck2Var.getTop();
        ck2Var.setPivotX(ck2Var.getWidth());
        ck2Var.setPivotY(0.0f);
        ck2Var.setScaleX(this.f0 * this.g0 * f);
        ck2Var.setScaleY(this.f0 * this.g0 * f);
        ck2Var.setTranslationX(right - (right * f));
        ck2Var.setTranslationY((top * f) - top);
        jn8 jn8Var = this.h;
        float left = jn8Var.getLeft();
        float height = this.b.getHeight() - jn8Var.getBottom();
        jn8Var.setPivotX(0.0f);
        jn8Var.setPivotY(jn8Var.getHeight());
        jn8Var.setScaleX(f);
        jn8Var.setScaleY(f);
        jn8Var.setTranslationX((left * f) - left);
        jn8Var.setTranslationY(height - (f * height));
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
            ck2 ck2Var = this.d;
            float f2 = 1.0f;
            if (ck2Var.a.q) {
                f = 0.787f;
            } else {
                f = 1.0f;
            }
            la6 la6Var = this.b;
            la6Var.setScaleX(f);
            if (ck2Var.a.q) {
                f2 = 0.787f;
            }
            la6Var.setScaleY(f2);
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
            la6 la6Var = this.b;
            if (z2) {
                this.Q = new AnimatorSet();
                if (z) {
                    f2 = 0.787f;
                } else {
                    f2 = 1.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(la6Var, View.SCALE_X, f2);
                ofFloat.addUpdateListener(new yk6(this, (byte) 14));
                AnimatorSet animatorSet2 = this.Q;
                if (z) {
                    f3 = 0.787f;
                }
                animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(la6Var, View.SCALE_Y, f3));
                this.Q.setDuration(200L);
                this.Q.addListener(new ro4((byte) 19, this, z));
                this.Q.start();
            } else {
                if (z) {
                    f = 0.787f;
                } else {
                    f = 1.0f;
                }
                la6Var.setScaleX(f);
                if (z) {
                    f3 = 0.787f;
                }
                la6Var.setScaleY(f3);
                c();
            }
        }
        p07 p07Var = this.N;
        if (p07Var != null && p07Var.c() && d()) {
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
            in8 in8Var = this.a;
            if (isLaidOut) {
                this.c0 = cm.K3(in8Var);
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
            in8Var.setHasBlur(z);
            in8Var.invalidate();
            if (z) {
                l(z);
            }
        }
    }

    public ck2 getCheckBox() {
        return this.d;
    }

    public FrameLayout getCheckFrame() {
        return this.c;
    }

    public int getGridSquareColor() {
        if (this.H && getVisibility() == 0 && getAlpha() == 1.0f && getScaleX() == 1.0f && getScaleY() == 1.0f && !getClipToOutline()) {
            la6 la6Var = this.b;
            if (la6Var.getScaleX() != 1.0f || la6Var.getScaleY() != 1.0f) {
                return lq2.k(j6c.u0(j6c.R9, this.R), this.m0);
            }
            return 0;
        }
        return 0;
    }

    public xf0 getImageView() {
        return this.a;
    }

    public p07 getPhotoEntry() {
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

    public final void h(p07 p07Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        float f;
        kn8 kn8Var;
        ArrayList arrayList;
        boolean z6 = false;
        this.x = false;
        p07 p07Var2 = this.N;
        p88 p88Var = this.w;
        if (p07Var2 != null && p07Var2 != p07Var) {
            ArrayList arrayList2 = p07Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(p88Var);
            }
            if (p07Var2.Z != null && ((arrayList = p07Var2.a0) == null || arrayList.isEmpty())) {
                p07.b0.cancelRunnable(p07Var2.Z);
                p07Var2.Z = null;
                p07Var2.X = false;
            }
        }
        this.N = p07Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((kn8Var = this.j0) == null || !((q82) ((wf1) kn8Var).b).w)) {
            p07Var.j(p88Var, false);
        }
        p07 p07Var3 = this.N;
        boolean z7 = p07Var3.b;
        float f2 = 0.0f;
        ImageView imageView = this.e;
        TextView textView = this.f;
        jn8 jn8Var = this.h;
        in8 in8Var = this.a;
        if (z7 && !p07Var3.d()) {
            in8Var.r();
            jn8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = cm.M(13.0f);
            textView.setText(cm.h0(this.N.E, false, false));
        } else if (this.N.c() && d()) {
            jn8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = cm.M(0.0f);
            textView.setText(on6.M0(2131744963, null));
        } else {
            imageView.setVisibility(8);
            jn8Var.setVisibility(4);
        }
        p07 p07Var4 = this.N;
        String str = p07Var4.g;
        ba baVar = this.h0;
        if (str != null) {
            in8Var.p(str, null, baVar);
        } else {
            String str2 = p07Var4.c;
            if (str2 != null) {
                in8Var.p(str2, null, baVar);
            } else if (p07Var4.I != null) {
                if (p07Var4.b && !p07Var4.d()) {
                    in8Var.p("vthumb://" + this.N.C + ":" + this.N.I, null, baVar);
                } else {
                    p07 p07Var5 = this.N;
                    in8Var.s(p07Var5.J, p07Var5.K, true);
                    in8Var.p("thumb://" + this.N.C + ":" + this.N.I, null, baVar);
                }
            } else {
                in8Var.setImageDrawable(baVar);
            }
        }
        if (z2 && PhotoViewer.Q0(this.N.I)) {
            z5 = true;
        } else {
            z5 = false;
        }
        in8Var.getImageReceiver().u0(!z5, true);
        if (z5) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.d.setAlpha(f);
        if (!z5) {
            f2 = 1.0f;
        }
        jn8Var.setAlpha(f2);
        requestLayout();
        setHasSpoiler(p07Var.M);
        if (p07Var.c() && d()) {
            z6 = true;
        }
        setHighQuality(z6);
        j(p07Var.N, z);
    }

    public final void i(defpackage.t07 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mn8.i(t07):void");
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
                mq2 mq2Var = new mq2(2131232790, 0);
                mq2Var.L = 0.7f;
                mq2Var.M = 0.7f;
                SpannableString spannableString = this.k0;
                spannableString.setSpan(mq2Var, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.k0);
            spannableStringBuilder.append((CharSequence) "\u2009");
            if (z) {
                if (this.l0 == null) {
                    this.l0 = new SpannableString("l");
                    mq2 mq2Var2 = new mq2(2131232256, 0);
                    SpannableString spannableString2 = this.l0;
                    spannableString2.setSpan(mq2Var2, 0, spannableString2.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) this.l0);
            } else {
                spannableStringBuilder.append((CharSequence) Long.toString(j));
            }
        } else {
            spannableStringBuilder = null;
        }
        in8 in8Var = this.a;
        in8Var.setBlurredText(spannableStringBuilder);
        in8Var.invalidate();
        this.b.invalidate();
    }

    public final void k(boolean z) {
        float f;
        float f2 = 0.0f;
        ck2 ck2Var = this.d;
        float alpha = ck2Var.getAlpha();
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
        jn8 jn8Var = this.h;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(jn8Var, property, fArr);
        if (z) {
            f2 = 1.0f;
        }
        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(ck2Var, property, f2));
        this.n.addListener(new ra8(this, (byte) 8));
        this.n.start();
    }

    public final void l(boolean z) {
        in8 in8Var;
        la6 la6Var = this.b;
        if (la6Var != null && (in8Var = this.a) != null && in8Var.getMeasuredHeight() > 0 && in8Var.getMeasuredWidth() > 0) {
            a7b a7bVar = this.T;
            if (z) {
                if (a7bVar == null) {
                    this.T = a7b.e(la6Var);
                }
            } else if (a7bVar != null) {
                a7bVar.b(this);
                this.T = null;
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a7b a7bVar = this.T;
        if (a7bVar != null) {
            if (a7bVar.i) {
                this.T = a7b.e(this);
            } else {
                a7bVar.a(this);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a7b a7bVar = this.T;
        if (a7bVar != null) {
            a7bVar.b(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        p07 p07Var;
        t07 t07Var;
        if (!this.n0) {
            if (this.d.a.q || this.b.getScaleX() != 1.0f || (((p07Var = this.N) != null && PhotoViewer.Q0(p07Var.I)) || ((t07Var = this.O) != null && PhotoViewer.Q0(t07Var.g())))) {
                int k = lq2.k(j6c.u0(j6c.R9, this.R), this.m0);
                Paint paint = this.P;
                paint.setColor(k);
                in8 in8Var = this.a;
                canvas.drawRect(0.0f, 0.0f, in8Var.getMeasuredWidth(), in8Var.getMeasuredHeight(), paint);
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder();
        p07 p07Var = this.N;
        if (p07Var != null && p07Var.h() && this.N.d()) {
            sb.append(on6.M0(2131753947, null));
        } else {
            p07 p07Var2 = this.N;
            if (p07Var2 != null && p07Var2.b) {
                sb.append(on6.M0(2131753918, null) + ", " + on6.z(this.N.E));
            } else {
                sb.append(on6.M0(2131753933, null));
            }
        }
        if (this.N != null) {
            sb.append(". ");
            sb.append(on6.D0().y0().format(this.N.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296266, on6.M0(2131747423, null)));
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
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cm.M(80.0f), 1073741824);
            if (this.r) {
                i3 = 0;
            }
            super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(cm.M(i3 + 80), 1073741824));
            return;
        }
        if (this.r) {
            i3 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cm.M(i3 + 80), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(80.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mn8.onTouchEvent(android.view.MotionEvent):boolean");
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

    public void setDelegate(ln8 ln8Var) {
        this.y = ln8Var;
    }

    public void setFastScrollDelegate(kn8 kn8Var) {
        this.j0 = kn8Var;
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
            p07 p07Var = this.N;
            if (p07Var != null) {
                boolean z3 = p07Var.b;
                ImageView imageView = this.e;
                jn8 jn8Var = this.h;
                TextView textView = this.f;
                if (z3 && !p07Var.d()) {
                    this.a.r();
                    jn8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = cm.M(13.0f);
                    textView.setText(cm.h0(this.N.E, false, false));
                } else if (this.N.c()) {
                    jn8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = cm.M(0.0f);
                    textView.setText(on6.M0(2131744963, null));
                } else {
                    imageView.setVisibility(8);
                    jn8Var.setVisibility(4);
                }
            }
        }
    }

    public void setIsVertical(boolean z) {
        this.L = z;
    }

    public void setItemSize(int i) {
        this.I = i;
        this.J = cm.M(2.0f);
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
