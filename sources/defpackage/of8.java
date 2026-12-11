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
public final class of8 extends FrameLayout {
    public static final Rect f0 = new Rect();
    public boolean E;
    public int F;
    public boolean G;
    public final boolean H;
    public vt6 I;
    public zt6 J;
    public final Paint K;
    public AnimatorSet L;
    public final ewb M;
    public qxa N;
    public pxa O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    private Path T;
    public Bitmap U;
    public Float V;
    public float W;
    public final kf8 a;
    public mf8 a0;
    public final u76 b;
    public SpannableString b0;
    public final FrameLayout c;
    public SpannableString c0;
    public final mi2 d;
    public int d0;
    public final ImageView e;
    public boolean e0;
    public final TextView f;
    public final lf8 h;
    public AnimatorSet n;
    public boolean r;
    public boolean s;
    public final w48 w;
    public boolean x;
    public nf8 y;

    public of8(Context context, ewb ewbVar) {
        super(context);
        this.w = new w48(this, (byte) 16);
        this.H = true;
        this.K = new Paint();
        this.T = new Path();
        this.W = 1.0f;
        this.d0 = -1;
        this.M = ewbVar;
        setWillNotDraw(false);
        u76 u76Var = new u76((byte) 8, context, this);
        this.b = u76Var;
        addView(u76Var, b1f.c(80.0f, 80));
        kf8 kf8Var = new kf8(this, context);
        this.a = kf8Var;
        kf8Var.setBlurAllowed(true);
        u76Var.addView(kf8Var, b1f.c(-1.0f, -1));
        lf8 lf8Var = new lf8(context, (byte) 0);
        lf8Var.b = new RectF();
        this.h = lf8Var;
        lf8Var.setWillNotDraw(false);
        lf8Var.setPadding(am.M(5.0f), 0, am.M(5.0f), 0);
        u76Var.addView(lf8Var, b1f.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131232575);
        lf8Var.addView(imageView, b1f.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(am.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        lf8Var.addView(textView, b1f.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        mi2 mi2Var = new mi2(24, ewbVar, context);
        this.d = mi2Var;
        mi2Var.setDrawBackgroundAsArc(7);
        mi2Var.b(jwb.W9, jwb.X9, jwb.V9);
        addView(mi2Var, b1f.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        mi2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, b1f.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        this.F = am.M(80.0f);
    }

    public final void a() {
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final boolean b() {
        return this.d.a.q;
    }

    public final void c(int i, boolean z, boolean z2) {
        float f;
        float f2;
        this.d.a.f(i, z, z2);
        boolean z3 = false;
        if (this.E) {
            AnimatorSet animatorSet = this.L;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.L = null;
            }
            float f3 = 1.0f;
            u76 u76Var = this.b;
            if (z2) {
                this.L = new AnimatorSet();
                if (z) {
                    f2 = 0.787f;
                } else {
                    f2 = 1.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(u76Var, View.SCALE_X, f2);
                ofFloat.addUpdateListener(new ue6(this, (byte) 12));
                AnimatorSet animatorSet2 = this.L;
                if (z) {
                    f3 = 0.787f;
                }
                animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(u76Var, View.SCALE_Y, f3));
                this.L.setDuration(200L);
                this.L.addListener(new ri4((byte) 20, this, z));
                this.L.start();
            } else {
                if (z) {
                    f = 0.787f;
                } else {
                    f = 1.0f;
                }
                u76Var.setScaleX(f);
                if (z) {
                    f3 = 0.787f;
                }
                u76Var.setScaleY(f3);
                a();
            }
        }
        vt6 vt6Var = this.I;
        if (vt6Var != null && vt6Var.c() && b()) {
            z3 = true;
        }
        setHighQuality(z3);
    }

    @Override
    public final void clearAnimation() {
        float f;
        super.clearAnimation();
        AnimatorSet animatorSet = this.L;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.L = null;
            mi2 mi2Var = this.d;
            float f2 = 1.0f;
            if (mi2Var.a.q) {
                f = 0.787f;
            } else {
                f = 1.0f;
            }
            u76 u76Var = this.b;
            u76Var.setScaleX(f);
            if (mi2Var.a.q) {
                f2 = 0.787f;
            }
            u76Var.setScaleY(f2);
            a();
        }
    }

    public final void d(boolean z, Float f) {
        if (this.P != z) {
            boolean isLaidOut = isLaidOut();
            Bitmap bitmap = this.U;
            kf8 kf8Var = this.a;
            if (isLaidOut) {
                this.U = am.K3(kf8Var);
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.W = 0.0f;
            } else {
                if (bitmap != null) {
                    bitmap.recycle();
                    this.U = null;
                }
                this.W = 1.0f;
            }
            this.P = z;
            this.V = f;
            kf8Var.setHasBlur(z);
            kf8Var.invalidate();
            if (z) {
                i(z);
            }
        }
    }

    public final void e(vt6 vt6Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        float f;
        mf8 mf8Var;
        ArrayList arrayList;
        boolean z6 = false;
        this.x = false;
        vt6 vt6Var2 = this.I;
        w48 w48Var = this.w;
        if (vt6Var2 != null && vt6Var2 != vt6Var) {
            ArrayList arrayList2 = vt6Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(w48Var);
            }
            if (vt6Var2.Z != null && ((arrayList = vt6Var2.a0) == null || arrayList.isEmpty())) {
                vt6.b0.cancelRunnable(vt6Var2.Z);
                vt6Var2.Z = null;
                vt6Var2.X = false;
            }
        }
        this.I = vt6Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((mf8Var = this.a0) == null || !((n72) ((bf1) mf8Var).b).s)) {
            vt6Var.j(w48Var, false);
        }
        vt6 vt6Var3 = this.I;
        boolean z7 = vt6Var3.b;
        float f2 = 0.0f;
        ImageView imageView = this.e;
        TextView textView = this.f;
        lf8 lf8Var = this.h;
        kf8 kf8Var = this.a;
        if (z7 && !vt6Var3.d()) {
            kf8Var.r();
            lf8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = am.M(13.0f);
            textView.setText(am.h0(this.I.E, false, false));
        } else if (this.I.c() && b()) {
            lf8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = am.M(0.0f);
            textView.setText(jh6.M0(2131745015, null));
        } else {
            imageView.setVisibility(8);
            lf8Var.setVisibility(4);
        }
        vt6 vt6Var4 = this.I;
        String str = vt6Var4.g;
        if (str != null) {
            kf8Var.p(str, null, jwb.R4);
        } else {
            String str2 = vt6Var4.c;
            if (str2 != null) {
                kf8Var.p(str2, null, jwb.R4);
            } else if (vt6Var4.I != null) {
                if (vt6Var4.b && !vt6Var4.d()) {
                    kf8Var.p("vthumb://" + this.I.C + ":" + this.I.I, null, jwb.R4);
                } else {
                    vt6 vt6Var5 = this.I;
                    kf8Var.s(vt6Var5.J, vt6Var5.K, true);
                    kf8Var.p("thumb://" + this.I.C + ":" + this.I.I, null, jwb.R4);
                }
            } else {
                kf8Var.setImageDrawable(jwb.R4);
            }
        }
        if (z2 && PhotoViewer.Q0(this.I.I)) {
            z5 = true;
        } else {
            z5 = false;
        }
        kf8Var.getImageReceiver().v0(!z5, true);
        if (z5) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.d.setAlpha(f);
        if (!z5) {
            f2 = 1.0f;
        }
        lf8Var.setAlpha(f2);
        requestLayout();
        setHasSpoiler(vt6Var.M);
        if (vt6Var.c() && b()) {
            z6 = true;
        }
        setHighQuality(z6);
        g(vt6Var.N, z);
    }

    public final void f(defpackage.zt6 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.of8.f(zt6):void");
    }

    public final void g(long j, boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        if (z == this.S && j == this.R) {
            return;
        }
        this.R = j;
        this.S = z;
        if (j > 0) {
            spannableStringBuilder = new SpannableStringBuilder();
            if (this.b0 == null) {
                this.b0 = new SpannableString("⭐");
                wo2 wo2Var = new wo2(2131232786, 0);
                wo2Var.I = 0.7f;
                wo2Var.J = 0.7f;
                SpannableString spannableString = this.b0;
                spannableString.setSpan(wo2Var, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.b0);
            spannableStringBuilder.append((CharSequence) "\u2009");
            if (z) {
                if (this.c0 == null) {
                    this.c0 = new SpannableString("l");
                    wo2 wo2Var2 = new wo2(2131232252, 0);
                    SpannableString spannableString2 = this.c0;
                    spannableString2.setSpan(wo2Var2, 0, spannableString2.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) this.c0);
            } else {
                spannableStringBuilder.append((CharSequence) Long.toString(j));
            }
        } else {
            spannableStringBuilder = null;
        }
        kf8 kf8Var = this.a;
        kf8Var.setBlurredText(spannableStringBuilder);
        kf8Var.invalidate();
        this.b.invalidate();
    }

    public mi2 getCheckBox() {
        return this.d;
    }

    public FrameLayout getCheckFrame() {
        return this.c;
    }

    public int getGridSquareColor() {
        if (this.E && getVisibility() == 0 && getAlpha() == 1.0f && getScaleX() == 1.0f && getScaleY() == 1.0f && !getClipToOutline()) {
            u76 u76Var = this.b;
            if (u76Var.getScaleX() != 1.0f || u76Var.getScaleY() != 1.0f) {
                return vo2.k(jwb.w0(jwb.X9, this.M), this.d0);
            }
            return 0;
        }
        return 0;
    }

    public lf0 getImageView() {
        return this.a;
    }

    public vt6 getPhotoEntry() {
        return this.I;
    }

    public float getScale() {
        return this.b.getScaleX();
    }

    public View getVideoInfoContainer() {
        return this.h;
    }

    public final void h(boolean z) {
        float f;
        float f2 = 0.0f;
        mi2 mi2Var = this.d;
        float alpha = mi2Var.getAlpha();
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
        lf8 lf8Var = this.h;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(lf8Var, property, fArr);
        if (z) {
            f2 = 1.0f;
        }
        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(mi2Var, property, f2));
        this.n.addListener(new j48(this, (byte) 7));
        this.n.start();
    }

    public final void i(boolean z) {
        kf8 kf8Var;
        u76 u76Var = this.b;
        if (u76Var != null && (kf8Var = this.a) != null && kf8Var.getMeasuredHeight() > 0 && kf8Var.getMeasuredWidth() > 0) {
            pxa pxaVar = this.O;
            if (z) {
                if (pxaVar == null) {
                    this.O = pxa.e(u76Var);
                }
            } else if (pxaVar != null) {
                pxaVar.b(this);
                this.O = null;
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pxa pxaVar = this.O;
        if (pxaVar != null) {
            if (pxaVar.i) {
                this.O = pxa.e(this);
            } else {
                pxaVar.a(this);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pxa pxaVar = this.O;
        if (pxaVar != null) {
            pxaVar.b(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        vt6 vt6Var;
        zt6 zt6Var;
        if (!this.e0) {
            if (this.d.a.q || this.b.getScaleX() != 1.0f || (((vt6Var = this.I) != null && PhotoViewer.Q0(vt6Var.I)) || ((zt6Var = this.J) != null && PhotoViewer.Q0(zt6Var.g())))) {
                int w0 = jwb.w0(jwb.X9, this.M);
                Paint paint = this.K;
                paint.setColor(w0);
                kf8 kf8Var = this.a;
                canvas.drawRect(0.0f, 0.0f, kf8Var.getMeasuredWidth(), kf8Var.getMeasuredHeight(), paint);
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder();
        vt6 vt6Var = this.I;
        if (vt6Var != null && vt6Var.h() && this.I.d()) {
            sb.append(jh6.M0(2131753947, null));
        } else {
            vt6 vt6Var2 = this.I;
            if (vt6Var2 != null && vt6Var2.b) {
                sb.append(jh6.M0(2131753918, null) + ", " + jh6.z(this.I.E));
            } else {
                sb.append(jh6.M0(2131753933, null));
            }
        }
        if (this.I != null) {
            sb.append(". ");
            sb.append(jh6.D0().y0().format(this.I.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296266, jh6.M0(2131747475, null)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.E) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.F, 1073741824), zr8.B(2.0f, this.F, 1073741824));
            return;
        }
        int i3 = 6;
        if (this.G) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(am.M(80.0f), 1073741824);
            if (this.r) {
                i3 = 0;
            }
            super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(am.M(i3 + 80), 1073741824));
            return;
        }
        if (this.r) {
            i3 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(am.M(i3 + 80), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(80.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.of8.onTouchEvent(android.view.MotionEvent):boolean");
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

    public void setDelegate(nf8 nf8Var) {
        this.y = nf8Var;
    }

    public void setFastScrollDelegate(mf8 mf8Var) {
        this.a0 = mf8Var;
    }

    public void setHasSpoiler(boolean z) {
        d(z, null);
    }

    public void setHighQuality(boolean z) {
        boolean z2;
        if (z && b()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.Q != z2) {
            this.Q = z2;
            vt6 vt6Var = this.I;
            if (vt6Var != null) {
                boolean z3 = vt6Var.b;
                ImageView imageView = this.e;
                lf8 lf8Var = this.h;
                TextView textView = this.f;
                if (z3 && !vt6Var.d()) {
                    this.a.r();
                    lf8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = am.M(13.0f);
                    textView.setText(am.h0(this.I.E, false, false));
                } else if (this.I.c()) {
                    lf8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = am.M(0.0f);
                    textView.setText(jh6.M0(2131745015, null));
                } else {
                    imageView.setVisibility(8);
                    lf8Var.setVisibility(4);
                }
            }
        }
    }

    public void setIsVertical(boolean z) {
        this.G = z;
    }

    public void setItemSize(int i) {
        this.F = i;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        int i2 = this.F;
        layoutParams.height = i2;
        layoutParams.width = i2;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams2.gravity = 53;
        layoutParams2.leftMargin = 0;
        mi2 mi2Var = this.d;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) mi2Var.getLayoutParams();
        layoutParams3.gravity = 53;
        layoutParams3.leftMargin = 0;
        int M = am.M(5.0f);
        layoutParams3.topMargin = M;
        layoutParams3.rightMargin = M;
        mi2Var.setDrawBackgroundAsArc(6);
        this.E = true;
    }

    public void setNum(int i) {
        this.d.setNum(i);
    }

    public void setOnCheckClickListener(View.OnClickListener onClickListener) {
        this.c.setOnClickListener(onClickListener);
    }

    public void setSquareFilledByGrid(boolean z) {
        if (this.e0 != z) {
            this.e0 = z;
            invalidate();
            this.a.invalidate();
        }
    }

    public void setUnderColor(int i) {
        if (this.d0 != i) {
            this.d0 = i;
            this.a.invalidate();
        }
    }
}
