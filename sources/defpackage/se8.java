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
public final class se8 extends FrameLayout {
    public static final Rect f0 = new Rect();
    public boolean E;
    public int F;
    public boolean G;
    public final boolean H;
    public ct6 I;
    public gt6 J;
    public final Paint K;
    public AnimatorSet L;
    public final nvb M;
    public axa N;
    public zwa O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    private Path T;
    public Bitmap U;
    public Float V;
    public float W;
    public final oe8 a;
    public qe8 a0;
    public final p66 b;
    public SpannableString b0;
    public final FrameLayout c;
    public SpannableString c0;
    public final ii2 d;
    public int d0;
    public final ImageView e;
    public boolean e0;
    public final TextView f;
    public final pe8 h;
    public AnimatorSet n;
    public boolean r;
    public boolean s;
    public final k58 w;
    public boolean x;
    public re8 y;

    public se8(Context context, nvb nvbVar) {
        super(context);
        this.w = new k58(this, (byte) 14);
        this.H = true;
        this.K = new Paint();
        this.T = new Path();
        this.W = 1.0f;
        this.d0 = -1;
        this.M = nvbVar;
        setWillNotDraw(false);
        p66 p66Var = new p66((byte) 8, context, this);
        this.b = p66Var;
        addView(p66Var, n0f.c(80.0f, 80));
        oe8 oe8Var = new oe8(this, context);
        this.a = oe8Var;
        oe8Var.setBlurAllowed(true);
        p66Var.addView(oe8Var, n0f.c(-1.0f, -1));
        pe8 pe8Var = new pe8(context, (byte) 0);
        pe8Var.b = new RectF();
        this.h = pe8Var;
        pe8Var.setWillNotDraw(false);
        pe8Var.setPadding(ul.M(5.0f), 0, ul.M(5.0f), 0);
        p66Var.addView(pe8Var, n0f.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131232573);
        pe8Var.addView(imageView, n0f.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(ul.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        pe8Var.addView(textView, n0f.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        ii2 ii2Var = new ii2(24, nvbVar, context);
        this.d = ii2Var;
        ii2Var.setDrawBackgroundAsArc(7);
        ii2Var.b(svb.W9, svb.X9, svb.V9);
        addView(ii2Var, n0f.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        ii2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, n0f.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        this.F = ul.M(80.0f);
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
            p66 p66Var = this.b;
            if (z2) {
                this.L = new AnimatorSet();
                if (z) {
                    f2 = 0.787f;
                } else {
                    f2 = 1.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(p66Var, View.SCALE_X, f2);
                ofFloat.addUpdateListener(new ud6(this, (byte) 10));
                AnimatorSet animatorSet2 = this.L;
                if (z) {
                    f3 = 0.787f;
                }
                animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(p66Var, View.SCALE_Y, f3));
                this.L.setDuration(200L);
                this.L.addListener(new oi4((byte) 20, this, z));
                this.L.start();
            } else {
                if (z) {
                    f = 0.787f;
                } else {
                    f = 1.0f;
                }
                p66Var.setScaleX(f);
                if (z) {
                    f3 = 0.787f;
                }
                p66Var.setScaleY(f3);
                a();
            }
        }
        ct6 ct6Var = this.I;
        if (ct6Var != null && ct6Var.c() && b()) {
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
            ii2 ii2Var = this.d;
            float f2 = 1.0f;
            if (ii2Var.a.q) {
                f = 0.787f;
            } else {
                f = 1.0f;
            }
            p66 p66Var = this.b;
            p66Var.setScaleX(f);
            if (ii2Var.a.q) {
                f2 = 0.787f;
            }
            p66Var.setScaleY(f2);
            a();
        }
    }

    public final void d(boolean z, Float f) {
        if (this.P != z) {
            boolean isLaidOut = isLaidOut();
            Bitmap bitmap = this.U;
            oe8 oe8Var = this.a;
            if (isLaidOut) {
                this.U = ul.J3(oe8Var);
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
            oe8Var.setHasBlur(z);
            oe8Var.invalidate();
            if (z) {
                i(z);
            }
        }
    }

    public final void e(ct6 ct6Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        float f;
        qe8 qe8Var;
        ArrayList arrayList;
        boolean z6 = false;
        this.x = false;
        ct6 ct6Var2 = this.I;
        k58 k58Var = this.w;
        if (ct6Var2 != null && ct6Var2 != ct6Var) {
            ArrayList arrayList2 = ct6Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(k58Var);
            }
            if (ct6Var2.Z != null && ((arrayList = ct6Var2.a0) == null || arrayList.isEmpty())) {
                ct6.b0.cancelRunnable(ct6Var2.Z);
                ct6Var2.Z = null;
                ct6Var2.X = false;
            }
        }
        this.I = ct6Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((qe8Var = this.a0) == null || !((m72) ((gf1) qe8Var).b).s)) {
            ct6Var.j(k58Var, false);
        }
        ct6 ct6Var3 = this.I;
        boolean z7 = ct6Var3.b;
        float f2 = 0.0f;
        ImageView imageView = this.e;
        TextView textView = this.f;
        pe8 pe8Var = this.h;
        oe8 oe8Var = this.a;
        if (z7 && !ct6Var3.d()) {
            oe8Var.r();
            pe8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = ul.M(13.0f);
            textView.setText(ul.h0(this.I.E, false, false));
        } else if (this.I.c() && b()) {
            pe8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = ul.M(0.0f);
            textView.setText(fg6.M0(2131745038, null));
        } else {
            imageView.setVisibility(8);
            pe8Var.setVisibility(4);
        }
        ct6 ct6Var4 = this.I;
        String str = ct6Var4.g;
        if (str != null) {
            oe8Var.p(str, null, svb.R4);
        } else {
            String str2 = ct6Var4.c;
            if (str2 != null) {
                oe8Var.p(str2, null, svb.R4);
            } else if (ct6Var4.I != null) {
                if (ct6Var4.b && !ct6Var4.d()) {
                    oe8Var.p("vthumb://" + this.I.C + ":" + this.I.I, null, svb.R4);
                } else {
                    ct6 ct6Var5 = this.I;
                    oe8Var.s(ct6Var5.J, ct6Var5.K, true);
                    oe8Var.p("thumb://" + this.I.C + ":" + this.I.I, null, svb.R4);
                }
            } else {
                oe8Var.setImageDrawable(svb.R4);
            }
        }
        if (z2 && PhotoViewer.Q0(this.I.I)) {
            z5 = true;
        } else {
            z5 = false;
        }
        oe8Var.getImageReceiver().v0(!z5, true);
        if (z5) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.d.setAlpha(f);
        if (!z5) {
            f2 = 1.0f;
        }
        pe8Var.setAlpha(f2);
        requestLayout();
        setHasSpoiler(ct6Var.M);
        if (ct6Var.c() && b()) {
            z6 = true;
        }
        setHighQuality(z6);
        g(ct6Var.N, z);
    }

    public final void f(defpackage.gt6 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.se8.f(gt6):void");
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
                ro2 ro2Var = new ro2(2131232783, 0);
                ro2Var.I = 0.7f;
                ro2Var.J = 0.7f;
                SpannableString spannableString = this.b0;
                spannableString.setSpan(ro2Var, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.b0);
            spannableStringBuilder.append((CharSequence) "\u2009");
            if (z) {
                if (this.c0 == null) {
                    this.c0 = new SpannableString("l");
                    ro2 ro2Var2 = new ro2(2131232250, 0);
                    SpannableString spannableString2 = this.c0;
                    spannableString2.setSpan(ro2Var2, 0, spannableString2.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) this.c0);
            } else {
                spannableStringBuilder.append((CharSequence) Long.toString(j));
            }
        } else {
            spannableStringBuilder = null;
        }
        oe8 oe8Var = this.a;
        oe8Var.setBlurredText(spannableStringBuilder);
        oe8Var.invalidate();
        this.b.invalidate();
    }

    public ii2 getCheckBox() {
        return this.d;
    }

    public FrameLayout getCheckFrame() {
        return this.c;
    }

    public int getGridSquareColor() {
        if (this.E && getVisibility() == 0 && getAlpha() == 1.0f && getScaleX() == 1.0f && getScaleY() == 1.0f && !getClipToOutline()) {
            p66 p66Var = this.b;
            if (p66Var.getScaleX() != 1.0f || p66Var.getScaleY() != 1.0f) {
                return qo2.k(svb.w0(svb.X9, this.M), this.d0);
            }
            return 0;
        }
        return 0;
    }

    public gf0 getImageView() {
        return this.a;
    }

    public ct6 getPhotoEntry() {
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
        ii2 ii2Var = this.d;
        float alpha = ii2Var.getAlpha();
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
        pe8 pe8Var = this.h;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(pe8Var, property, fArr);
        if (z) {
            f2 = 1.0f;
        }
        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(ii2Var, property, f2));
        this.n.addListener(new m58(this, (byte) 5));
        this.n.start();
    }

    public final void i(boolean z) {
        oe8 oe8Var;
        p66 p66Var = this.b;
        if (p66Var != null && (oe8Var = this.a) != null && oe8Var.getMeasuredHeight() > 0 && oe8Var.getMeasuredWidth() > 0) {
            zwa zwaVar = this.O;
            if (z) {
                if (zwaVar == null) {
                    this.O = zwa.e(p66Var);
                }
            } else if (zwaVar != null) {
                zwaVar.b(this);
                this.O = null;
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        zwa zwaVar = this.O;
        if (zwaVar != null) {
            if (zwaVar.i) {
                this.O = zwa.e(this);
            } else {
                zwaVar.a(this);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zwa zwaVar = this.O;
        if (zwaVar != null) {
            zwaVar.b(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ct6 ct6Var;
        gt6 gt6Var;
        if (!this.e0) {
            if (this.d.a.q || this.b.getScaleX() != 1.0f || (((ct6Var = this.I) != null && PhotoViewer.Q0(ct6Var.I)) || ((gt6Var = this.J) != null && PhotoViewer.Q0(gt6Var.g())))) {
                int w0 = svb.w0(svb.X9, this.M);
                Paint paint = this.K;
                paint.setColor(w0);
                oe8 oe8Var = this.a;
                canvas.drawRect(0.0f, 0.0f, oe8Var.getMeasuredWidth(), oe8Var.getMeasuredHeight(), paint);
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder();
        ct6 ct6Var = this.I;
        if (ct6Var != null && ct6Var.h() && this.I.d()) {
            sb.append(fg6.M0(2131753947, null));
        } else {
            ct6 ct6Var2 = this.I;
            if (ct6Var2 != null && ct6Var2.b) {
                sb.append(fg6.M0(2131753918, null) + ", " + fg6.z(this.I.E));
            } else {
                sb.append(fg6.M0(2131753933, null));
            }
        }
        if (this.I != null) {
            sb.append(". ");
            sb.append(fg6.D0().y0().format(this.I.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296266, fg6.M0(2131747492, null)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.E) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.F, 1073741824), er8.B(2.0f, this.F, 1073741824));
            return;
        }
        int i3 = 6;
        if (this.G) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(ul.M(80.0f), 1073741824);
            if (this.r) {
                i3 = 0;
            }
            super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(ul.M(i3 + 80), 1073741824));
            return;
        }
        if (this.r) {
            i3 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ul.M(i3 + 80), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(80.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.se8.onTouchEvent(android.view.MotionEvent):boolean");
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

    public void setDelegate(re8 re8Var) {
        this.y = re8Var;
    }

    public void setFastScrollDelegate(qe8 qe8Var) {
        this.a0 = qe8Var;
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
            ct6 ct6Var = this.I;
            if (ct6Var != null) {
                boolean z3 = ct6Var.b;
                ImageView imageView = this.e;
                pe8 pe8Var = this.h;
                TextView textView = this.f;
                if (z3 && !ct6Var.d()) {
                    this.a.r();
                    pe8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = ul.M(13.0f);
                    textView.setText(ul.h0(this.I.E, false, false));
                } else if (this.I.c()) {
                    pe8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = ul.M(0.0f);
                    textView.setText(fg6.M0(2131745038, null));
                } else {
                    imageView.setVisibility(8);
                    pe8Var.setVisibility(4);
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
        ii2 ii2Var = this.d;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ii2Var.getLayoutParams();
        layoutParams3.gravity = 53;
        layoutParams3.leftMargin = 0;
        int M = ul.M(5.0f);
        layoutParams3.topMargin = M;
        layoutParams3.rightMargin = M;
        ii2Var.setDrawBackgroundAsArc(6);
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
