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
public final class ug8 extends FrameLayout implements ec5 {
    public static final Rect l0 = new Rect();
    public boolean E;
    public int F;
    public int G;
    public boolean H;
    public boolean I;
    public final boolean J;
    public uu6 K;
    public yu6 L;
    public final Paint M;
    public AnimatorSet N;
    public final ayb O;
    public dza P;
    public cza Q;
    public boolean R;
    public boolean S;
    public long T;
    public boolean U;
    private Path V;
    public Bitmap W;
    public final qg8 a;
    public Float a0;
    public final t86 b;
    public float b0;
    public final FrameLayout c;
    public float c0;
    public final yi2 d;
    public float d0;
    public final ImageView e;
    public final ba e0;
    public final TextView f;
    public float f0;
    public sg8 g0;
    public final rg8 h;
    public SpannableString h0;
    public SpannableString i0;
    public int j0;
    public boolean k0;
    public AnimatorSet n;
    public boolean r;
    public boolean s;
    public final j38 w;
    public boolean x;
    public tg8 y;

    public ug8(Context context, ayb aybVar) {
        super(context);
        this.w = new j38(this, (byte) 18);
        this.J = true;
        this.M = new Paint();
        this.V = new Path();
        this.b0 = 1.0f;
        this.c0 = 1.0f;
        this.d0 = 1.0f;
        this.e0 = new ba(this);
        this.f0 = 1.0f;
        this.j0 = -1;
        this.O = aybVar;
        setWillNotDraw(false);
        t86 t86Var = new t86((byte) 8, context, this);
        this.b = t86Var;
        addView(t86Var, j3f.c(80.0f, 80));
        qg8 qg8Var = new qg8(this, context);
        this.a = qg8Var;
        qg8Var.setBlurAllowed(true);
        t86Var.addView(qg8Var, j3f.c(-1.0f, -1));
        rg8 rg8Var = new rg8(context, (byte) 0);
        rg8Var.b = new RectF();
        this.h = rg8Var;
        rg8Var.setWillNotDraw(false);
        rg8Var.setPadding(bm.M(5.0f), 0, bm.M(5.0f), 0);
        t86Var.addView(rg8Var, j3f.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131232575);
        rg8Var.addView(imageView, j3f.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        rg8Var.addView(textView, j3f.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        yi2 yi2Var = new yi2(24, aybVar, context);
        this.d = yi2Var;
        yi2Var.setDrawBackgroundAsArc(7);
        yi2Var.b(eyb.Q9, eyb.R9, eyb.P9);
        addView(yi2Var, j3f.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        yi2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, j3f.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        this.F = bm.M(80.0f);
    }

    private void setSquareLayout(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.height = i;
        layoutParams.width = i;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams2.gravity = 53;
        layoutParams2.leftMargin = 0;
        yi2 yi2Var = this.d;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) yi2Var.getLayoutParams();
        layoutParams3.gravity = 53;
        layoutParams3.leftMargin = 0;
        int M = bm.M(5.0f);
        layoutParams3.topMargin = M;
        layoutParams3.rightMargin = M;
        yi2Var.setDrawBackgroundAsArc(6);
        this.E = true;
        requestLayout();
    }

    public final void a() {
        float f = 1.0f / this.b0;
        int width = getWidth();
        yi2 yi2Var = this.d;
        float right = width - yi2Var.getRight();
        float top = yi2Var.getTop();
        yi2Var.setPivotX(yi2Var.getWidth());
        yi2Var.setPivotY(0.0f);
        yi2Var.setScaleX(this.c0 * this.d0 * f);
        yi2Var.setScaleY(this.c0 * this.d0 * f);
        yi2Var.setTranslationX(right - (right * f));
        yi2Var.setTranslationY((top * f) - top);
        rg8 rg8Var = this.h;
        float left = rg8Var.getLeft();
        float height = this.b.getHeight() - rg8Var.getBottom();
        rg8Var.setPivotX(0.0f);
        rg8Var.setPivotY(rg8Var.getHeight());
        rg8Var.setScaleX(f);
        rg8Var.setScaleY(f);
        rg8Var.setTranslationX((left * f) - left);
        rg8Var.setTranslationY(height - (f * height));
    }

    public final void b() {
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final boolean c() {
        return this.d.a.q;
    }

    @Override
    public final void clearAnimation() {
        float f;
        super.clearAnimation();
        AnimatorSet animatorSet = this.N;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.N = null;
            yi2 yi2Var = this.d;
            float f2 = 1.0f;
            if (yi2Var.a.q) {
                f = 0.787f;
            } else {
                f = 1.0f;
            }
            t86 t86Var = this.b;
            t86Var.setScaleX(f);
            if (yi2Var.a.q) {
                f2 = 0.787f;
            }
            t86Var.setScaleY(f2);
            b();
        }
    }

    public final void d(int i, boolean z, boolean z2) {
        float f;
        float f2;
        this.d.a.f(i, z, z2);
        boolean z3 = false;
        if (this.E) {
            AnimatorSet animatorSet = this.N;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.N = null;
            }
            float f3 = 1.0f;
            t86 t86Var = this.b;
            if (z2) {
                this.N = new AnimatorSet();
                if (z) {
                    f2 = 0.787f;
                } else {
                    f2 = 1.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(t86Var, View.SCALE_X, f2);
                ofFloat.addUpdateListener(new tf6(this, (byte) 13));
                AnimatorSet animatorSet2 = this.N;
                if (z) {
                    f3 = 0.787f;
                }
                animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(t86Var, View.SCALE_Y, f3));
                this.N.setDuration(200L);
                this.N.addListener(new gj4((byte) 20, this, z));
                this.N.start();
            } else {
                if (z) {
                    f = 0.787f;
                } else {
                    f = 1.0f;
                }
                t86Var.setScaleX(f);
                if (z) {
                    f3 = 0.787f;
                }
                t86Var.setScaleY(f3);
                b();
            }
        }
        uu6 uu6Var = this.K;
        if (uu6Var != null && uu6Var.c() && c()) {
            z3 = true;
        }
        setHighQuality(z3);
    }

    public final void e() {
        if (this.H) {
            return;
        }
        this.G = 0;
        this.H = true;
        setSquareLayout(-1);
    }

    public final void f(boolean z, Float f) {
        if (this.R != z) {
            boolean isLaidOut = isLaidOut();
            Bitmap bitmap = this.W;
            qg8 qg8Var = this.a;
            if (isLaidOut) {
                this.W = bm.K3(qg8Var);
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.f0 = 0.0f;
            } else {
                if (bitmap != null) {
                    bitmap.recycle();
                    this.W = null;
                }
                this.f0 = 1.0f;
            }
            this.R = z;
            this.a0 = f;
            qg8Var.setHasBlur(z);
            qg8Var.invalidate();
            if (z) {
                l(z);
            }
        }
    }

    public final void g(uu6 uu6Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        float f;
        sg8 sg8Var;
        ArrayList arrayList;
        boolean z6 = false;
        this.x = false;
        uu6 uu6Var2 = this.K;
        j38 j38Var = this.w;
        if (uu6Var2 != null && uu6Var2 != uu6Var) {
            ArrayList arrayList2 = uu6Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(j38Var);
            }
            if (uu6Var2.Z != null && ((arrayList = uu6Var2.a0) == null || arrayList.isEmpty())) {
                uu6.b0.cancelRunnable(uu6Var2.Z);
                uu6Var2.Z = null;
                uu6Var2.X = false;
            }
        }
        this.K = uu6Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((sg8Var = this.g0) == null || !((n72) ((ff1) sg8Var).b).w)) {
            uu6Var.j(j38Var, false);
        }
        uu6 uu6Var3 = this.K;
        boolean z7 = uu6Var3.b;
        float f2 = 0.0f;
        ImageView imageView = this.e;
        TextView textView = this.f;
        rg8 rg8Var = this.h;
        qg8 qg8Var = this.a;
        if (z7 && !uu6Var3.d()) {
            qg8Var.r();
            rg8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = bm.M(13.0f);
            textView.setText(bm.h0(this.K.E, false, false));
        } else if (this.K.c() && c()) {
            rg8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = bm.M(0.0f);
            textView.setText(ii6.M0(2131744999, null));
        } else {
            imageView.setVisibility(8);
            rg8Var.setVisibility(4);
        }
        uu6 uu6Var4 = this.K;
        String str = uu6Var4.g;
        ba baVar = this.e0;
        if (str != null) {
            qg8Var.p(str, null, baVar);
        } else {
            String str2 = uu6Var4.c;
            if (str2 != null) {
                qg8Var.p(str2, null, baVar);
            } else if (uu6Var4.I != null) {
                if (uu6Var4.b && !uu6Var4.d()) {
                    qg8Var.p("vthumb://" + this.K.C + ":" + this.K.I, null, baVar);
                } else {
                    uu6 uu6Var5 = this.K;
                    qg8Var.s(uu6Var5.J, uu6Var5.K, true);
                    qg8Var.p("thumb://" + this.K.C + ":" + this.K.I, null, baVar);
                }
            } else {
                qg8Var.setImageDrawable(baVar);
            }
        }
        if (z2 && PhotoViewer.Q0(this.K.I)) {
            z5 = true;
        } else {
            z5 = false;
        }
        qg8Var.getImageReceiver().v0(!z5, true);
        if (z5) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.d.setAlpha(f);
        if (!z5) {
            f2 = 1.0f;
        }
        rg8Var.setAlpha(f2);
        requestLayout();
        setHasSpoiler(uu6Var.M);
        if (uu6Var.c() && c()) {
            z6 = true;
        }
        setHighQuality(z6);
        i(uu6Var.N, z);
    }

    public yi2 getCheckBox() {
        return this.d;
    }

    public FrameLayout getCheckFrame() {
        return this.c;
    }

    public int getGridSquareColor() {
        if (this.E && getVisibility() == 0 && getAlpha() == 1.0f && getScaleX() == 1.0f && getScaleY() == 1.0f && !getClipToOutline()) {
            t86 t86Var = this.b;
            if (t86Var.getScaleX() != 1.0f || t86Var.getScaleY() != 1.0f) {
                return hp2.k(eyb.u0(eyb.R9, this.O), this.j0);
            }
            return 0;
        }
        return 0;
    }

    public mf0 getImageView() {
        return this.a;
    }

    public uu6 getPhotoEntry() {
        return this.K;
    }

    public Drawable getPlaceholder() {
        return this.e0;
    }

    public float getScale() {
        return this.b.getScaleX();
    }

    public View getVideoInfoContainer() {
        return this.h;
    }

    public final void h(defpackage.yu6 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ug8.h(yu6):void");
    }

    public final void i(long j, boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        if (z == this.U && j == this.T) {
            return;
        }
        this.T = j;
        this.U = z;
        if (j > 0) {
            spannableStringBuilder = new SpannableStringBuilder();
            if (this.h0 == null) {
                this.h0 = new SpannableString("⭐");
                ip2 ip2Var = new ip2(2131232786, 0);
                ip2Var.I = 0.7f;
                ip2Var.J = 0.7f;
                SpannableString spannableString = this.h0;
                spannableString.setSpan(ip2Var, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.h0);
            spannableStringBuilder.append((CharSequence) "\u2009");
            if (z) {
                if (this.i0 == null) {
                    this.i0 = new SpannableString("l");
                    ip2 ip2Var2 = new ip2(2131232252, 0);
                    SpannableString spannableString2 = this.i0;
                    spannableString2.setSpan(ip2Var2, 0, spannableString2.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) this.i0);
            } else {
                spannableStringBuilder.append((CharSequence) Long.toString(j));
            }
        } else {
            spannableStringBuilder = null;
        }
        qg8 qg8Var = this.a;
        qg8Var.setBlurredText(spannableStringBuilder);
        qg8Var.invalidate();
        this.b.invalidate();
    }

    public final void j(float f, float f2) {
        if (f > 0.0f) {
            if (this.b0 != f || this.c0 != f2) {
                this.b0 = f;
                this.c0 = f2;
                a();
                qg8 qg8Var = this.a;
                if (!qg8Var.getImageReceiver().C()) {
                    qg8Var.invalidate();
                }
            }
        }
    }

    public final void k(boolean z) {
        float f;
        float f2 = 0.0f;
        yi2 yi2Var = this.d;
        float alpha = yi2Var.getAlpha();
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
        rg8 rg8Var = this.h;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(rg8Var, property, fArr);
        if (z) {
            f2 = 1.0f;
        }
        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(yi2Var, property, f2));
        this.n.addListener(new c48(this, (byte) 8));
        this.n.start();
    }

    public final void l(boolean z) {
        qg8 qg8Var;
        t86 t86Var = this.b;
        if (t86Var != null && (qg8Var = this.a) != null && qg8Var.getMeasuredHeight() > 0 && qg8Var.getMeasuredWidth() > 0) {
            cza czaVar = this.Q;
            if (z) {
                if (czaVar == null) {
                    this.Q = cza.e(t86Var);
                }
            } else if (czaVar != null) {
                czaVar.b(this);
                this.Q = null;
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cza czaVar = this.Q;
        if (czaVar != null) {
            if (czaVar.i) {
                this.Q = cza.e(this);
            } else {
                czaVar.a(this);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cza czaVar = this.Q;
        if (czaVar != null) {
            czaVar.b(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        uu6 uu6Var;
        yu6 yu6Var;
        if (!this.k0) {
            if (this.d.a.q || this.b.getScaleX() != 1.0f || (((uu6Var = this.K) != null && PhotoViewer.Q0(uu6Var.I)) || ((yu6Var = this.L) != null && PhotoViewer.Q0(yu6Var.g())))) {
                int u0 = eyb.u0(eyb.R9, this.O);
                Paint paint = this.M;
                paint.setColor(u0);
                qg8 qg8Var = this.a;
                canvas.drawRect(0.0f, 0.0f, qg8Var.getMeasuredWidth(), qg8Var.getMeasuredHeight(), paint);
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder();
        uu6 uu6Var = this.K;
        if (uu6Var != null && uu6Var.h() && this.K.d()) {
            sb.append(ii6.M0(2131753947, null));
        } else {
            uu6 uu6Var2 = this.K;
            if (uu6Var2 != null && uu6Var2.b) {
                sb.append(ii6.M0(2131753918, null) + ", " + ii6.z(this.K.E));
            } else {
                sb.append(ii6.M0(2131753933, null));
            }
        }
        if (this.K != null) {
            sb.append(". ");
            sb.append(ii6.D0().y0().format(this.K.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296266, ii6.M0(2131747459, null)));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.E) {
            if (this.H) {
                this.F = View.MeasureSpec.getSize(i);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.F, 1073741824), View.MeasureSpec.makeMeasureSpec(this.F + this.G, 1073741824));
            return;
        }
        int i3 = 6;
        if (this.I) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(80.0f), 1073741824);
            if (this.r) {
                i3 = 0;
            }
            super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(bm.M(i3 + 80), 1073741824));
            return;
        }
        if (this.r) {
            i3 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(i3 + 80), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(80.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ug8.onTouchEvent(android.view.MotionEvent):boolean");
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

    public void setDelegate(tg8 tg8Var) {
        this.y = tg8Var;
    }

    public void setFastScrollDelegate(sg8 sg8Var) {
        this.g0 = sg8Var;
    }

    public void setHasSpoiler(boolean z) {
        f(z, null);
    }

    public void setHighQuality(boolean z) {
        boolean z2;
        if (z && c()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.S != z2) {
            this.S = z2;
            uu6 uu6Var = this.K;
            if (uu6Var != null) {
                boolean z3 = uu6Var.b;
                ImageView imageView = this.e;
                rg8 rg8Var = this.h;
                TextView textView = this.f;
                if (z3 && !uu6Var.d()) {
                    this.a.r();
                    rg8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = bm.M(13.0f);
                    textView.setText(bm.h0(this.K.E, false, false));
                } else if (this.K.c()) {
                    rg8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = bm.M(0.0f);
                    textView.setText(ii6.M0(2131744999, null));
                } else {
                    imageView.setVisibility(8);
                    rg8Var.setVisibility(4);
                }
            }
        }
    }

    public void setIsVertical(boolean z) {
        this.I = z;
    }

    public void setItemSize(int i) {
        this.F = i;
        this.G = bm.M(2.0f);
        this.H = false;
        setSquareLayout(this.F);
    }

    public void setMarkPulse(float f) {
        if (this.d0 != f) {
            this.d0 = f;
            a();
        }
    }

    public void setNum(int i) {
        this.d.setNum(i);
    }

    public void setOnCheckClickListener(View.OnClickListener onClickListener) {
        this.c.setOnClickListener(onClickListener);
    }

    public void setSquareFilledByGrid(boolean z) {
        if (this.k0 != z) {
            this.k0 = z;
            invalidate();
            this.a.invalidate();
        }
    }

    public void setUnderColor(int i) {
        if (this.j0 != i) {
            this.j0 = i;
            this.a.invalidate();
        }
    }
}
