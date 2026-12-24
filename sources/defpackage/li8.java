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
public final class li8 extends FrameLayout implements mc5 {
    public static final Rect l0 = new Rect();
    public boolean E;
    public int F;
    public int G;
    public boolean H;
    public boolean I;
    public final boolean J;
    public xv6 K;
    public bw6 L;
    public final Paint M;
    public AnimatorSet N;
    public final k0c O;
    public d1b P;
    public c1b Q;
    public boolean R;
    public boolean S;
    public long T;
    public boolean U;
    private Path V;
    public Bitmap W;
    public final hi8 a;
    public Float a0;
    public final bm6 b;
    public float b0;
    public final FrameLayout c;
    public float c0;
    public final yi2 d;
    public float d0;
    public final ImageView e;
    public final ba e0;
    public final TextView f;
    public float f0;
    public ji8 g0;
    public final ii8 h;
    public SpannableString h0;
    public SpannableString i0;
    public int j0;
    public boolean k0;
    public AnimatorSet n;
    public boolean r;
    public boolean s;
    public final a58 w;
    public boolean x;
    public ki8 y;

    public li8(Context context, k0c k0cVar) {
        super(context);
        this.w = new a58(this, (byte) 18);
        this.J = true;
        this.M = new Paint();
        this.V = new Path();
        this.b0 = 1.0f;
        this.c0 = 1.0f;
        this.d0 = 1.0f;
        this.e0 = new ba(this);
        this.f0 = 1.0f;
        this.j0 = -1;
        this.O = k0cVar;
        setWillNotDraw(false);
        bm6 bm6Var = new bm6((byte) 7, context, this);
        this.b = bm6Var;
        addView(bm6Var, n6f.c(80.0f, 80));
        hi8 hi8Var = new hi8(this, context);
        this.a = hi8Var;
        hi8Var.setBlurAllowed(true);
        bm6Var.addView(hi8Var, n6f.c(-1.0f, -1));
        ii8 ii8Var = new ii8(context, (byte) 0);
        ii8Var.b = new RectF();
        this.h = ii8Var;
        ii8Var.setWillNotDraw(false);
        ii8Var.setPadding(bm.M(5.0f), 0, bm.M(5.0f), 0);
        bm6Var.addView(ii8Var, n6f.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131232579);
        ii8Var.addView(imageView, n6f.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        ii8Var.addView(textView, n6f.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        yi2 yi2Var = new yi2(24, k0cVar, context);
        this.d = yi2Var;
        yi2Var.setDrawBackgroundAsArc(7);
        yi2Var.b(p0c.Q9, p0c.R9, p0c.P9);
        addView(yi2Var, n6f.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        yi2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, n6f.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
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

    @Override
    public final void a(float f, float f2) {
        if (f > 0.0f) {
            if (this.b0 != f || this.c0 != f2) {
                this.b0 = f;
                this.c0 = f2;
                b();
                hi8 hi8Var = this.a;
                if (!hi8Var.getImageReceiver().B()) {
                    hi8Var.invalidate();
                }
            }
        }
    }

    public final void b() {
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
        ii8 ii8Var = this.h;
        float left = ii8Var.getLeft();
        float height = this.b.getHeight() - ii8Var.getBottom();
        ii8Var.setPivotX(0.0f);
        ii8Var.setPivotY(ii8Var.getHeight());
        ii8Var.setScaleX(f);
        ii8Var.setScaleY(f);
        ii8Var.setTranslationX((left * f) - left);
        ii8Var.setTranslationY(height - (f * height));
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
            bm6 bm6Var = this.b;
            bm6Var.setScaleX(f);
            if (yi2Var.a.q) {
                f2 = 0.787f;
            }
            bm6Var.setScaleY(f2);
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
        if (this.E) {
            AnimatorSet animatorSet = this.N;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.N = null;
            }
            float f3 = 1.0f;
            bm6 bm6Var = this.b;
            if (z2) {
                this.N = new AnimatorSet();
                if (z) {
                    f2 = 0.787f;
                } else {
                    f2 = 1.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(bm6Var, View.SCALE_X, f2);
                ofFloat.addUpdateListener(new hg6(this, (byte) 13));
                AnimatorSet animatorSet2 = this.N;
                if (z) {
                    f3 = 0.787f;
                }
                animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(bm6Var, View.SCALE_Y, f3));
                this.N.setDuration(200L);
                this.N.addListener(new xk4((byte) 19, this, z));
                this.N.start();
            } else {
                if (z) {
                    f = 0.787f;
                } else {
                    f = 1.0f;
                }
                bm6Var.setScaleX(f);
                if (z) {
                    f3 = 0.787f;
                }
                bm6Var.setScaleY(f3);
                c();
            }
        }
        xv6 xv6Var = this.K;
        if (xv6Var != null && xv6Var.c() && d()) {
            z3 = true;
        }
        setHighQuality(z3);
    }

    public final void f() {
        if (this.H) {
            return;
        }
        this.G = 0;
        this.H = true;
        setSquareLayout(-1);
    }

    public final void g(boolean z, Float f) {
        if (this.R != z) {
            boolean isLaidOut = isLaidOut();
            Bitmap bitmap = this.W;
            hi8 hi8Var = this.a;
            if (isLaidOut) {
                this.W = bm.L3(hi8Var);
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
            hi8Var.setHasBlur(z);
            hi8Var.invalidate();
            if (z) {
                l(z);
            }
        }
    }

    public yi2 getCheckBox() {
        return this.d;
    }

    public FrameLayout getCheckFrame() {
        return this.c;
    }

    public int getGridSquareColor() {
        if (this.E && getVisibility() == 0 && getAlpha() == 1.0f && getScaleX() == 1.0f && getScaleY() == 1.0f && !getClipToOutline()) {
            bm6 bm6Var = this.b;
            if (bm6Var.getScaleX() != 1.0f || bm6Var.getScaleY() != 1.0f) {
                return fp2.l(p0c.u0(p0c.R9, this.O), this.j0);
            }
            return 0;
        }
        return 0;
    }

    public mf0 getImageView() {
        return this.a;
    }

    public xv6 getPhotoEntry() {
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

    public final void h(xv6 xv6Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        float f;
        ji8 ji8Var;
        ArrayList arrayList;
        boolean z6 = false;
        this.x = false;
        xv6 xv6Var2 = this.K;
        a58 a58Var = this.w;
        if (xv6Var2 != null && xv6Var2 != xv6Var) {
            ArrayList arrayList2 = xv6Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(a58Var);
            }
            if (xv6Var2.Z != null && ((arrayList = xv6Var2.a0) == null || arrayList.isEmpty())) {
                xv6.b0.cancelRunnable(xv6Var2.Z);
                xv6Var2.Z = null;
                xv6Var2.X = false;
            }
        }
        this.K = xv6Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((ji8Var = this.g0) == null || !((i72) ((bf1) ji8Var).b).w)) {
            xv6Var.j(a58Var, false);
        }
        xv6 xv6Var3 = this.K;
        boolean z7 = xv6Var3.b;
        float f2 = 0.0f;
        ImageView imageView = this.e;
        TextView textView = this.f;
        ii8 ii8Var = this.h;
        hi8 hi8Var = this.a;
        if (z7 && !xv6Var3.d()) {
            hi8Var.r();
            ii8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = bm.M(13.0f);
            textView.setText(bm.h0(this.K.E, false, false));
        } else if (this.K.c() && d()) {
            ii8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = bm.M(0.0f);
            textView.setText(wi6.M0(2131744949, null));
        } else {
            imageView.setVisibility(8);
            ii8Var.setVisibility(4);
        }
        xv6 xv6Var4 = this.K;
        String str = xv6Var4.g;
        ba baVar = this.e0;
        if (str != null) {
            hi8Var.p(str, null, baVar);
        } else {
            String str2 = xv6Var4.c;
            if (str2 != null) {
                hi8Var.p(str2, null, baVar);
            } else if (xv6Var4.I != null) {
                if (xv6Var4.b && !xv6Var4.d()) {
                    hi8Var.p("vthumb://" + this.K.C + ":" + this.K.I, null, baVar);
                } else {
                    xv6 xv6Var5 = this.K;
                    hi8Var.s(xv6Var5.J, xv6Var5.K, true);
                    hi8Var.p("thumb://" + this.K.C + ":" + this.K.I, null, baVar);
                }
            } else {
                hi8Var.setImageDrawable(baVar);
            }
        }
        if (z2 && PhotoViewer.R0(this.K.I)) {
            z5 = true;
        } else {
            z5 = false;
        }
        hi8Var.getImageReceiver().t0(!z5, true);
        if (z5) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.d.setAlpha(f);
        if (!z5) {
            f2 = 1.0f;
        }
        ii8Var.setAlpha(f2);
        requestLayout();
        setHasSpoiler(xv6Var.M);
        if (xv6Var.c() && d()) {
            z6 = true;
        }
        setHighQuality(z6);
        j(xv6Var.N, z);
    }

    public final void i(bw6 bw6Var) {
        Drawable drawable;
        float f;
        this.x = false;
        this.L = bw6Var;
        this.r = false;
        if (this.J) {
            drawable = this.e0;
        } else {
            drawable = getResources().getDrawable(2131232480);
        }
        TLRPC.PhotoSize photoSize = bw6Var.M;
        hi8 hi8Var = this.a;
        if (photoSize != null) {
            hi8Var.n(gu5.i(photoSize, bw6Var.K), null, drawable, bw6Var);
        } else {
            TLRPC.PhotoSize photoSize2 = bw6Var.L;
            if (photoSize2 != null) {
                hi8Var.n(gu5.i(photoSize2, bw6Var.K), "80_80", drawable, bw6Var);
            } else {
                String str = bw6Var.c;
                if (str != null) {
                    hi8Var.p(str, null, drawable);
                } else if (!TextUtils.isEmpty(bw6Var.D)) {
                    gu5 g = gu5.g(bw6Var.D);
                    if (bw6Var.H && bw6Var.D.endsWith("mp4")) {
                        g.p = (byte) 2;
                    }
                    hi8Var.n(g, null, drawable, bw6Var);
                } else {
                    TLRPC.Document document = bw6Var.J;
                    if (document != null) {
                        fc7.N0(document);
                        TLRPC.VideoSize N0 = fc7.N0(bw6Var.J);
                        TLRPC.Document document2 = bw6Var.J;
                        if (N0 != null) {
                            this.a.i(1, -1L, gu5.d(N0, bw6Var.J), gu5.c(uf4.y(document2.thumbs, 90, false, null, false), bw6Var.J), bw6Var, null, "52_52", null);
                        } else {
                            hi8Var.n(gu5.c(uf4.y(document2.thumbs, 320, false, null, false), bw6Var.J), null, drawable, bw6Var);
                        }
                    } else {
                        hi8Var.setImageDrawable(drawable);
                    }
                }
            }
        }
        boolean R0 = PhotoViewer.R0(bw6Var.g());
        hi8Var.getImageReceiver().t0(!R0, true);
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
        if (z == this.U && j == this.T) {
            return;
        }
        this.T = j;
        this.U = z;
        if (j > 0) {
            spannableStringBuilder = new SpannableStringBuilder();
            if (this.h0 == null) {
                this.h0 = new SpannableString("⭐");
                gp2 gp2Var = new gp2(2131232790, 0);
                gp2Var.I = 0.7f;
                gp2Var.J = 0.7f;
                SpannableString spannableString = this.h0;
                spannableString.setSpan(gp2Var, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.h0);
            spannableStringBuilder.append((CharSequence) "\u2009");
            if (z) {
                if (this.i0 == null) {
                    this.i0 = new SpannableString("l");
                    gp2 gp2Var2 = new gp2(2131232256, 0);
                    SpannableString spannableString2 = this.i0;
                    spannableString2.setSpan(gp2Var2, 0, spannableString2.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) this.i0);
            } else {
                spannableStringBuilder.append((CharSequence) Long.toString(j));
            }
        } else {
            spannableStringBuilder = null;
        }
        hi8 hi8Var = this.a;
        hi8Var.setBlurredText(spannableStringBuilder);
        hi8Var.invalidate();
        this.b.invalidate();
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
        ii8 ii8Var = this.h;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ii8Var, property, fArr);
        if (z) {
            f2 = 1.0f;
        }
        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(yi2Var, property, f2));
        this.n.addListener(new t58(this, (byte) 8));
        this.n.start();
    }

    public final void l(boolean z) {
        hi8 hi8Var;
        bm6 bm6Var = this.b;
        if (bm6Var != null && (hi8Var = this.a) != null && hi8Var.getMeasuredHeight() > 0 && hi8Var.getMeasuredWidth() > 0) {
            c1b c1bVar = this.Q;
            if (z) {
                if (c1bVar == null) {
                    this.Q = c1b.e(bm6Var);
                }
            } else if (c1bVar != null) {
                c1bVar.b(this);
                this.Q = null;
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c1b c1bVar = this.Q;
        if (c1bVar != null) {
            if (c1bVar.i) {
                this.Q = c1b.e(this);
            } else {
                c1bVar.a(this);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c1b c1bVar = this.Q;
        if (c1bVar != null) {
            c1bVar.b(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        xv6 xv6Var;
        bw6 bw6Var;
        if (!this.k0) {
            if (this.d.a.q || this.b.getScaleX() != 1.0f || (((xv6Var = this.K) != null && PhotoViewer.R0(xv6Var.I)) || ((bw6Var = this.L) != null && PhotoViewer.R0(bw6Var.g())))) {
                int l = fp2.l(p0c.u0(p0c.R9, this.O), this.j0);
                Paint paint = this.M;
                paint.setColor(l);
                hi8 hi8Var = this.a;
                canvas.drawRect(0.0f, 0.0f, hi8Var.getMeasuredWidth(), hi8Var.getMeasuredHeight(), paint);
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder();
        xv6 xv6Var = this.K;
        if (xv6Var != null && xv6Var.h() && this.K.d()) {
            sb.append(wi6.M0(2131753947, null));
        } else {
            xv6 xv6Var2 = this.K;
            if (xv6Var2 != null && xv6Var2.b) {
                sb.append(wi6.M0(2131753918, null) + ", " + wi6.z(this.K.E));
            } else {
                sb.append(wi6.M0(2131753933, null));
            }
        }
        if (this.K != null) {
            sb.append(". ");
            sb.append(wi6.D0().y0().format(this.K.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296266, wi6.M0(2131747410, null)));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        b();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.li8.onTouchEvent(android.view.MotionEvent):boolean");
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

    public void setDelegate(ki8 ki8Var) {
        this.y = ki8Var;
    }

    public void setFastScrollDelegate(ji8 ji8Var) {
        this.g0 = ji8Var;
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
        if (this.S != z2) {
            this.S = z2;
            xv6 xv6Var = this.K;
            if (xv6Var != null) {
                boolean z3 = xv6Var.b;
                ImageView imageView = this.e;
                ii8 ii8Var = this.h;
                TextView textView = this.f;
                if (z3 && !xv6Var.d()) {
                    this.a.r();
                    ii8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = bm.M(13.0f);
                    textView.setText(bm.h0(this.K.E, false, false));
                } else if (this.K.c()) {
                    ii8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = bm.M(0.0f);
                    textView.setText(wi6.M0(2131744949, null));
                } else {
                    imageView.setVisibility(8);
                    ii8Var.setVisibility(4);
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
            invalidate();
        }
    }
}
