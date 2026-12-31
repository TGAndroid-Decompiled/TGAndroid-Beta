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
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class id8 extends FrameLayout implements ya5 {
    public static final Rect o0 = new Rect();
    public boolean H;
    public int I;
    public int J;
    public boolean K;
    public boolean L;
    public final boolean M;
    public ds6 N;
    public hs6 O;
    public final Paint P;
    public AnimatorSet Q;
    public final wue R;
    public ssa S;
    public rsa T;
    public boolean U;
    public boolean V;
    public long W;
    public final ed8 a;
    public boolean a0;
    public final ju5 b;
    private Path b0;
    public final FrameLayout c;
    public Bitmap c0;
    public final xg2 d;
    public Float d0;
    public final ImageView e;
    public float e0;
    public final TextView f;
    public float f0;
    public float g0;
    public final fd8 h;
    public final ba h0;
    public float i0;
    public gd8 j0;
    public SpannableString k0;
    public SpannableString l0;
    public int m0;
    public AnimatorSet n;
    public boolean n0;
    public boolean r;
    public boolean s;
    public final sr7 w;
    public boolean x;
    public hd8 y;

    public id8(Context context, wue wueVar) {
        super(context);
        this.w = new sr7(this, (byte) 27);
        this.M = true;
        this.P = new Paint();
        this.b0 = new Path();
        this.e0 = 1.0f;
        this.f0 = 1.0f;
        this.g0 = 1.0f;
        this.h0 = new ba(this);
        this.i0 = 1.0f;
        this.m0 = -1;
        this.R = wueVar;
        setWillNotDraw(false);
        ju5 ju5Var = new ju5((byte) 11, context, this);
        this.b = ju5Var;
        addView(ju5Var, g2i.c(80.0f, 80));
        ed8 ed8Var = new ed8(this, context);
        this.a = ed8Var;
        ed8Var.setBlurAllowed(true);
        ju5Var.addView(ed8Var, g2i.c(-1.0f, -1));
        fd8 fd8Var = new fd8(context, (byte) 0);
        fd8Var.b = new RectF();
        this.h = fd8Var;
        fd8Var.setWillNotDraw(false);
        fd8Var.setPadding(pm.M(5.0f), 0, pm.M(5.0f), 0);
        ju5Var.addView(fd8Var, g2i.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131232580);
        fd8Var.addView(imageView, g2i.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        fd8Var.addView(textView, g2i.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        xg2 xg2Var = new xg2(24, wueVar, context);
        this.d = xg2Var;
        xg2Var.setDrawBackgroundAsArc(7);
        xg2Var.b(ave.Q9, ave.R9, ave.P9);
        addView(xg2Var, g2i.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        xg2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, g2i.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        this.I = pm.M(80.0f);
    }

    private void setSquareLayout(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.height = i;
        layoutParams.width = i;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams2.gravity = 53;
        layoutParams2.leftMargin = 0;
        xg2 xg2Var = this.d;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) xg2Var.getLayoutParams();
        layoutParams3.gravity = 53;
        layoutParams3.leftMargin = 0;
        int M = pm.M(5.0f);
        layoutParams3.topMargin = M;
        layoutParams3.rightMargin = M;
        xg2Var.setDrawBackgroundAsArc(6);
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
                ed8 ed8Var = this.a;
                if (!ed8Var.getImageReceiver().B()) {
                    ed8Var.invalidate();
                }
            }
        }
    }

    public final void b() {
        float f = 1.0f / this.e0;
        int width = getWidth();
        xg2 xg2Var = this.d;
        float right = width - xg2Var.getRight();
        float top = xg2Var.getTop();
        xg2Var.setPivotX(xg2Var.getWidth());
        xg2Var.setPivotY(0.0f);
        xg2Var.setScaleX(this.f0 * this.g0 * f);
        xg2Var.setScaleY(this.f0 * this.g0 * f);
        xg2Var.setTranslationX(right - (right * f));
        xg2Var.setTranslationY((top * f) - top);
        fd8 fd8Var = this.h;
        float left = fd8Var.getLeft();
        float height = this.b.getHeight() - fd8Var.getBottom();
        fd8Var.setPivotX(0.0f);
        fd8Var.setPivotY(fd8Var.getHeight());
        fd8Var.setScaleX(f);
        fd8Var.setScaleY(f);
        fd8Var.setTranslationX((left * f) - left);
        fd8Var.setTranslationY(height - (f * height));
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
            xg2 xg2Var = this.d;
            float f2 = 1.0f;
            if (xg2Var.a.q) {
                f = 0.787f;
            } else {
                f = 1.0f;
            }
            ju5 ju5Var = this.b;
            ju5Var.setScaleX(f);
            if (xg2Var.a.q) {
                f2 = 0.787f;
            }
            ju5Var.setScaleY(f2);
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
            ju5 ju5Var = this.b;
            if (z2) {
                this.Q = new AnimatorSet();
                if (z) {
                    f2 = 0.787f;
                } else {
                    f2 = 1.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ju5Var, View.SCALE_X, f2);
                ofFloat.addUpdateListener(new c76(this, (byte) 16));
                AnimatorSet animatorSet2 = this.Q;
                if (z) {
                    f3 = 0.787f;
                }
                animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(ju5Var, View.SCALE_Y, f3));
                this.Q.setDuration(200L);
                this.Q.addListener(new ij4(this, z, (byte) 19));
                this.Q.start();
            } else {
                if (z) {
                    f = 0.787f;
                } else {
                    f = 1.0f;
                }
                ju5Var.setScaleX(f);
                if (z) {
                    f3 = 0.787f;
                }
                ju5Var.setScaleY(f3);
                c();
            }
        }
        ds6 ds6Var = this.N;
        if (ds6Var != null && ds6Var.c() && d()) {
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
            ed8 ed8Var = this.a;
            if (isLaidOut) {
                this.c0 = pm.M3(ed8Var);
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
            ed8Var.setHasBlur(z);
            ed8Var.invalidate();
            if (z) {
                l(z);
            }
        }
    }

    public xg2 getCheckBox() {
        return this.d;
    }

    public FrameLayout getCheckFrame() {
        return this.c;
    }

    public int getGridSquareColor() {
        if (this.H && getVisibility() == 0 && getAlpha() == 1.0f && getScaleX() == 1.0f && getScaleY() == 1.0f && !getClipToOutline()) {
            ju5 ju5Var = this.b;
            if (ju5Var.getScaleX() != 1.0f || ju5Var.getScaleY() != 1.0f) {
                return en2.l(ave.u0(ave.R9, this.R), this.m0);
            }
            return 0;
        }
        return 0;
    }

    public wf0 getImageView() {
        return this.a;
    }

    public ds6 getPhotoEntry() {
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

    public final void h(ds6 ds6Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        float f;
        gd8 gd8Var;
        ArrayList arrayList;
        boolean z6 = false;
        this.x = false;
        ds6 ds6Var2 = this.N;
        sr7 sr7Var = this.w;
        if (ds6Var2 != null && ds6Var2 != ds6Var) {
            ArrayList arrayList2 = ds6Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(sr7Var);
            }
            if (ds6Var2.Z != null && ((arrayList = ds6Var2.a0) == null || arrayList.isEmpty())) {
                ds6.b0.cancelRunnable(ds6Var2.Z);
                ds6Var2.Z = null;
                ds6Var2.X = false;
            }
        }
        this.N = ds6Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((gd8Var = this.j0) == null || !((c62) ((xc1) gd8Var).b).w)) {
            ds6Var.j(sr7Var, false);
        }
        ds6 ds6Var3 = this.N;
        boolean z7 = ds6Var3.b;
        float f2 = 0.0f;
        ImageView imageView = this.e;
        TextView textView = this.f;
        fd8 fd8Var = this.h;
        ed8 ed8Var = this.a;
        if (z7 && !ds6Var3.d()) {
            ed8Var.r();
            fd8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = pm.M(13.0f);
            textView.setText(pm.h0(this.N.E, false, false));
        } else if (this.N.c() && d()) {
            fd8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = pm.M(0.0f);
            textView.setText(rf6.M0(2131744888, null));
        } else {
            imageView.setVisibility(8);
            fd8Var.setVisibility(4);
        }
        ds6 ds6Var4 = this.N;
        String str = ds6Var4.g;
        ba baVar = this.h0;
        if (str != null) {
            ed8Var.p(str, null, baVar);
        } else {
            String str2 = ds6Var4.c;
            if (str2 != null) {
                ed8Var.p(str2, null, baVar);
            } else if (ds6Var4.I != null) {
                if (ds6Var4.b && !ds6Var4.d()) {
                    ed8Var.p("vthumb://" + this.N.C + ":" + this.N.I, null, baVar);
                } else {
                    ds6 ds6Var5 = this.N;
                    ed8Var.s(ds6Var5.J, ds6Var5.K, true);
                    ed8Var.p("thumb://" + this.N.C + ":" + this.N.I, null, baVar);
                }
            } else {
                ed8Var.setImageDrawable(baVar);
            }
        }
        if (z2 && PhotoViewer.R0(this.N.I)) {
            z5 = true;
        } else {
            z5 = false;
        }
        ed8Var.getImageReceiver().t0(!z5, true);
        if (z5) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.d.setAlpha(f);
        if (!z5) {
            f2 = 1.0f;
        }
        fd8Var.setAlpha(f2);
        requestLayout();
        setHasSpoiler(ds6Var.M);
        if (ds6Var.c() && d()) {
            z6 = true;
        }
        setHighQuality(z6);
        j(ds6Var.N, z);
    }

    public final void i(hs6 hs6Var) {
        Drawable drawable;
        float f;
        this.x = false;
        this.O = hs6Var;
        this.r = false;
        if (this.M) {
            drawable = this.h0;
        } else {
            drawable = getResources().getDrawable(2131232481);
        }
        TLRPC.PhotoSize photoSize = hs6Var.M;
        ed8 ed8Var = this.a;
        if (photoSize != null) {
            ed8Var.n(tq5.j(photoSize, hs6Var.K), null, drawable, hs6Var);
        } else {
            TLRPC.PhotoSize photoSize2 = hs6Var.L;
            if (photoSize2 != null) {
                ed8Var.n(tq5.j(photoSize2, hs6Var.K), "80_80", drawable, hs6Var);
            } else {
                String str = hs6Var.c;
                if (str != null) {
                    ed8Var.p(str, null, drawable);
                } else if (!TextUtils.isEmpty(hs6Var.D)) {
                    tq5 g = tq5.g(hs6Var.D);
                    if (hs6Var.H && hs6Var.D.endsWith("mp4")) {
                        g.p = (byte) 2;
                    }
                    ed8Var.n(g, null, drawable, hs6Var);
                } else {
                    TLRPC.Document document = hs6Var.J;
                    if (document != null) {
                        z77.N0(document);
                        dbd N0 = z77.N0(hs6Var.J);
                        TLRPC.Document document2 = hs6Var.J;
                        if (N0 != null) {
                            this.a.h(1, -1L, tq5.b(N0, hs6Var.J), tq5.d(le4.y(document2.thumbs, 90, false, null, false), hs6Var.J), hs6Var, null, "52_52", null);
                        } else {
                            ed8Var.n(tq5.d(le4.y(document2.thumbs, 320, false, null, false), hs6Var.J), null, drawable, hs6Var);
                        }
                    } else {
                        ed8Var.setImageDrawable(drawable);
                    }
                }
            }
        }
        boolean R0 = PhotoViewer.R0(hs6Var.g());
        ed8Var.getImageReceiver().t0(!R0, true);
        float f2 = 1.0f;
        if (R0) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.d.setAlpha(f);
        if (R0) {
            f2 = 0.0f;
        }
        this.h.setAlpha(f2);
        requestLayout();
        setHasSpoiler(false);
        setHighQuality(false);
        j(0L, false);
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
                fn2 fn2Var = new fn2(2131232791, 0);
                fn2Var.L = 0.7f;
                fn2Var.M = 0.7f;
                SpannableString spannableString = this.k0;
                spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.k0);
            spannableStringBuilder.append((CharSequence) "\u2009");
            if (z) {
                if (this.l0 == null) {
                    this.l0 = new SpannableString("l");
                    fn2 fn2Var2 = new fn2(2131232257, 0);
                    SpannableString spannableString2 = this.l0;
                    spannableString2.setSpan(fn2Var2, 0, spannableString2.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) this.l0);
            } else {
                spannableStringBuilder.append((CharSequence) Long.toString(j));
            }
        } else {
            spannableStringBuilder = null;
        }
        ed8 ed8Var = this.a;
        ed8Var.setBlurredText(spannableStringBuilder);
        ed8Var.invalidate();
        this.b.invalidate();
    }

    public final void k(boolean z) {
        float f;
        float f2 = 0.0f;
        xg2 xg2Var = this.d;
        float alpha = xg2Var.getAlpha();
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
        fd8 fd8Var = this.h;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fd8Var, property, fArr);
        if (z) {
            f2 = 1.0f;
        }
        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(xg2Var, property, f2));
        this.n.addListener(new eu7(this, (byte) 11));
        this.n.start();
    }

    public final void l(boolean z) {
        ed8 ed8Var;
        ju5 ju5Var = this.b;
        if (ju5Var != null && (ed8Var = this.a) != null && ed8Var.getMeasuredHeight() > 0 && ed8Var.getMeasuredWidth() > 0) {
            rsa rsaVar = this.T;
            if (z) {
                if (rsaVar == null) {
                    this.T = rsa.e(ju5Var);
                }
            } else if (rsaVar != null) {
                rsaVar.b(this);
                this.T = null;
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rsa rsaVar = this.T;
        if (rsaVar != null) {
            if (rsaVar.i) {
                this.T = rsa.e(this);
            } else {
                rsaVar.a(this);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rsa rsaVar = this.T;
        if (rsaVar != null) {
            rsaVar.b(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ds6 ds6Var;
        hs6 hs6Var;
        if (!this.n0) {
            if (this.d.a.q || this.b.getScaleX() != 1.0f || (((ds6Var = this.N) != null && PhotoViewer.R0(ds6Var.I)) || ((hs6Var = this.O) != null && PhotoViewer.R0(hs6Var.g())))) {
                int l = en2.l(ave.u0(ave.R9, this.R), this.m0);
                Paint paint = this.P;
                paint.setColor(l);
                ed8 ed8Var = this.a;
                canvas.drawRect(0.0f, 0.0f, ed8Var.getMeasuredWidth(), ed8Var.getMeasuredHeight(), paint);
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder();
        ds6 ds6Var = this.N;
        if (ds6Var != null && ds6Var.h() && this.N.d()) {
            sb.append(rf6.M0(2131753915, null));
        } else {
            ds6 ds6Var2 = this.N;
            if (ds6Var2 != null && ds6Var2.b) {
                sb.append(rf6.M0(2131753886, null) + ", " + rf6.z(this.N.E));
            } else {
                sb.append(rf6.M0(2131753901, null));
            }
        }
        if (this.N != null) {
            sb.append(". ");
            sb.append(rf6.D0().y0().format(this.N.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296266, rf6.M0(2131747349, null)));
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
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pm.M(80.0f), 1073741824);
            if (this.r) {
                i3 = 0;
            }
            super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(pm.M(i3 + 80), 1073741824));
            return;
        }
        if (this.r) {
            i3 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M(i3 + 80), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(80.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.id8.onTouchEvent(android.view.MotionEvent):boolean");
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

    public void setDelegate(hd8 hd8Var) {
        this.y = hd8Var;
    }

    public void setFastScrollDelegate(gd8 gd8Var) {
        this.j0 = gd8Var;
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
            ds6 ds6Var = this.N;
            if (ds6Var != null) {
                boolean z3 = ds6Var.b;
                ImageView imageView = this.e;
                fd8 fd8Var = this.h;
                TextView textView = this.f;
                if (z3 && !ds6Var.d()) {
                    this.a.r();
                    fd8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = pm.M(13.0f);
                    textView.setText(pm.h0(this.N.E, false, false));
                } else if (this.N.c()) {
                    fd8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = pm.M(0.0f);
                    textView.setText(rf6.M0(2131744888, null));
                } else {
                    imageView.setVisibility(8);
                    fd8Var.setVisibility(4);
                }
            }
        }
    }

    public void setIsVertical(boolean z) {
        this.L = z;
    }

    public void setItemSize(int i) {
        this.I = i;
        this.J = pm.M(2.0f);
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
