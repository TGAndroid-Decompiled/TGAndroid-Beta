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
public final class dd8 extends FrameLayout {
    public static final Rect f0 = new Rect();
    public boolean E;
    public int F;
    public boolean G;
    public final boolean H;
    public ls6 I;
    public ps6 J;
    public final Paint K;
    public AnimatorSet L;
    public final stb M;
    public fva N;
    public eva O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    private Path T;
    public Bitmap U;
    public Float V;
    public float W;
    public final zc8 a;
    public bd8 a0;
    public final a66 b;
    public SpannableString b0;
    public final FrameLayout c;
    public SpannableString c0;
    public final di2 d;
    public int d0;
    public final ImageView e;
    public boolean e0;
    public final TextView f;
    public final ad8 h;
    public AnimatorSet n;
    public boolean r;
    public boolean s;
    public final v58 w;
    public boolean x;
    public cd8 y;

    public dd8(Context context, stb stbVar) {
        super(context);
        this.w = new v58(this, (byte) 9);
        this.H = true;
        this.K = new Paint();
        this.T = new Path();
        this.W = 1.0f;
        this.d0 = -1;
        this.M = stbVar;
        setWillNotDraw(false);
        a66 a66Var = new a66((byte) 8, context, this);
        this.b = a66Var;
        addView(a66Var, tye.c(80.0f, 80));
        zc8 zc8Var = new zc8(this, context);
        this.a = zc8Var;
        zc8Var.setBlurAllowed(true);
        a66Var.addView(zc8Var, tye.c(-1.0f, -1));
        ad8 ad8Var = new ad8(context, (byte) 0);
        ad8Var.b = new RectF();
        this.h = ad8Var;
        ad8Var.setWillNotDraw(false);
        ad8Var.setPadding(ol.M(5.0f), 0, ol.M(5.0f), 0);
        a66Var.addView(ad8Var, tye.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131232569);
        ad8Var.addView(imageView, tye.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(ol.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        ad8Var.addView(textView, tye.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        di2 di2Var = new di2(24, stbVar, context);
        this.d = di2Var;
        di2Var.setDrawBackgroundAsArc(7);
        di2Var.b(xtb.W9, xtb.X9, xtb.V9);
        addView(di2Var, tye.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        di2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, tye.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        this.F = ol.M(80.0f);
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
            a66 a66Var = this.b;
            if (z2) {
                this.L = new AnimatorSet();
                if (z) {
                    f2 = 0.787f;
                } else {
                    f2 = 1.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(a66Var, View.SCALE_X, f2);
                ofFloat.addUpdateListener(new mt7(this, (byte) 6));
                AnimatorSet animatorSet2 = this.L;
                if (z) {
                    f3 = 0.787f;
                }
                animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(a66Var, View.SCALE_Y, f3));
                this.L.setDuration(200L);
                this.L.addListener(new ai4((byte) 20, this, z));
                this.L.start();
            } else {
                if (z) {
                    f = 0.787f;
                } else {
                    f = 1.0f;
                }
                a66Var.setScaleX(f);
                if (z) {
                    f3 = 0.787f;
                }
                a66Var.setScaleY(f3);
                a();
            }
        }
        ls6 ls6Var = this.I;
        if (ls6Var != null && ls6Var.c() && b()) {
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
            di2 di2Var = this.d;
            float f2 = 1.0f;
            if (di2Var.a.q) {
                f = 0.787f;
            } else {
                f = 1.0f;
            }
            a66 a66Var = this.b;
            a66Var.setScaleX(f);
            if (di2Var.a.q) {
                f2 = 0.787f;
            }
            a66Var.setScaleY(f2);
            a();
        }
    }

    public final void d(boolean z, Float f) {
        if (this.P != z) {
            boolean isLaidOut = isLaidOut();
            Bitmap bitmap = this.U;
            zc8 zc8Var = this.a;
            if (isLaidOut) {
                this.U = ol.I3(zc8Var);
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
            zc8Var.setHasBlur(z);
            zc8Var.invalidate();
            if (z) {
                i(z);
            }
        }
    }

    public final void e(ls6 ls6Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        float f;
        bd8 bd8Var;
        ArrayList arrayList;
        boolean z6 = false;
        this.x = false;
        ls6 ls6Var2 = this.I;
        v58 v58Var = this.w;
        if (ls6Var2 != null && ls6Var2 != ls6Var) {
            ArrayList arrayList2 = ls6Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(v58Var);
            }
            if (ls6Var2.Z != null && ((arrayList = ls6Var2.a0) == null || arrayList.isEmpty())) {
                ls6.b0.cancelRunnable(ls6Var2.Z);
                ls6Var2.Z = null;
                ls6Var2.X = false;
            }
        }
        this.I = ls6Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((bd8Var = this.a0) == null || !((h72) ((re1) bd8Var).b).s)) {
            ls6Var.j(v58Var, false);
        }
        ls6 ls6Var3 = this.I;
        boolean z7 = ls6Var3.b;
        float f2 = 0.0f;
        ImageView imageView = this.e;
        TextView textView = this.f;
        ad8 ad8Var = this.h;
        zc8 zc8Var = this.a;
        if (z7 && !ls6Var3.d()) {
            zc8Var.r();
            ad8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = ol.M(13.0f);
            textView.setText(ol.h0(this.I.E, false, false));
        } else if (this.I.c() && b()) {
            ad8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = ol.M(0.0f);
            textView.setText(pf6.M0(2131745080, null));
        } else {
            imageView.setVisibility(8);
            ad8Var.setVisibility(4);
        }
        ls6 ls6Var4 = this.I;
        String str = ls6Var4.g;
        if (str != null) {
            zc8Var.p(str, null, xtb.R4);
        } else {
            String str2 = ls6Var4.c;
            if (str2 != null) {
                zc8Var.p(str2, null, xtb.R4);
            } else if (ls6Var4.I != null) {
                if (ls6Var4.b && !ls6Var4.d()) {
                    zc8Var.p("vthumb://" + this.I.C + ":" + this.I.I, null, xtb.R4);
                } else {
                    ls6 ls6Var5 = this.I;
                    zc8Var.s(ls6Var5.J, ls6Var5.K, true);
                    zc8Var.p("thumb://" + this.I.C + ":" + this.I.I, null, xtb.R4);
                }
            } else {
                zc8Var.setImageDrawable(xtb.R4);
            }
        }
        if (z2 && PhotoViewer.Q0(this.I.I)) {
            z5 = true;
        } else {
            z5 = false;
        }
        zc8Var.getImageReceiver().v0(!z5, true);
        if (z5) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.d.setAlpha(f);
        if (!z5) {
            f2 = 1.0f;
        }
        ad8Var.setAlpha(f2);
        requestLayout();
        setHasSpoiler(ls6Var.M);
        if (ls6Var.c() && b()) {
            z6 = true;
        }
        setHighQuality(z6);
        g(ls6Var.N, z);
    }

    public final void f(defpackage.ps6 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd8.f(ps6):void");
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
                mo2 mo2Var = new mo2(2131232779, 0);
                mo2Var.I = 0.7f;
                mo2Var.J = 0.7f;
                SpannableString spannableString = this.b0;
                spannableString.setSpan(mo2Var, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.b0);
            spannableStringBuilder.append((CharSequence) "\u2009");
            if (z) {
                if (this.c0 == null) {
                    this.c0 = new SpannableString("l");
                    mo2 mo2Var2 = new mo2(2131232250, 0);
                    SpannableString spannableString2 = this.c0;
                    spannableString2.setSpan(mo2Var2, 0, spannableString2.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) this.c0);
            } else {
                spannableStringBuilder.append((CharSequence) Long.toString(j));
            }
        } else {
            spannableStringBuilder = null;
        }
        zc8 zc8Var = this.a;
        zc8Var.setBlurredText(spannableStringBuilder);
        zc8Var.invalidate();
        this.b.invalidate();
    }

    public di2 getCheckBox() {
        return this.d;
    }

    public FrameLayout getCheckFrame() {
        return this.c;
    }

    public int getGridSquareColor() {
        if (this.E && getVisibility() == 0 && getAlpha() == 1.0f && getScaleX() == 1.0f && getScaleY() == 1.0f && !getClipToOutline()) {
            a66 a66Var = this.b;
            if (a66Var.getScaleX() != 1.0f || a66Var.getScaleY() != 1.0f) {
                return lo2.k(xtb.v0(xtb.X9, this.M), this.d0);
            }
            return 0;
        }
        return 0;
    }

    public af0 getImageView() {
        return this.a;
    }

    public ls6 getPhotoEntry() {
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
        di2 di2Var = this.d;
        float alpha = di2Var.getAlpha();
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
        ad8 ad8Var = this.h;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ad8Var, property, fArr);
        if (z) {
            f2 = 1.0f;
        }
        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(di2Var, property, f2));
        this.n.addListener(new kb8(this, (byte) 1));
        this.n.start();
    }

    public final void i(boolean z) {
        zc8 zc8Var;
        a66 a66Var = this.b;
        if (a66Var != null && (zc8Var = this.a) != null && zc8Var.getMeasuredHeight() > 0 && zc8Var.getMeasuredWidth() > 0) {
            eva evaVar = this.O;
            if (z) {
                if (evaVar == null) {
                    this.O = eva.e(a66Var);
                }
            } else if (evaVar != null) {
                evaVar.b(this);
                this.O = null;
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        eva evaVar = this.O;
        if (evaVar != null) {
            if (evaVar.i) {
                this.O = eva.e(this);
            } else {
                evaVar.a(this);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        eva evaVar = this.O;
        if (evaVar != null) {
            evaVar.b(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ls6 ls6Var;
        ps6 ps6Var;
        if (!this.e0) {
            if (this.d.a.q || this.b.getScaleX() != 1.0f || (((ls6Var = this.I) != null && PhotoViewer.Q0(ls6Var.I)) || ((ps6Var = this.J) != null && PhotoViewer.Q0(ps6Var.g())))) {
                int v0 = xtb.v0(xtb.X9, this.M);
                Paint paint = this.K;
                paint.setColor(v0);
                zc8 zc8Var = this.a;
                canvas.drawRect(0.0f, 0.0f, zc8Var.getMeasuredWidth(), zc8Var.getMeasuredHeight(), paint);
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder();
        ls6 ls6Var = this.I;
        if (ls6Var != null && ls6Var.h() && this.I.d()) {
            sb.append(pf6.M0(2131753947, null));
        } else {
            ls6 ls6Var2 = this.I;
            if (ls6Var2 != null && ls6Var2.b) {
                sb.append(pf6.M0(2131753918, null) + ", " + pf6.z(this.I.E));
            } else {
                sb.append(pf6.M0(2131753933, null));
            }
        }
        if (this.I != null) {
            sb.append(". ");
            sb.append(pf6.D0().y0().format(this.I.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296266, pf6.M0(2131747531, null)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.E) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.F, 1073741824), op8.E(2.0f, this.F, 1073741824));
            return;
        }
        int i3 = 6;
        if (this.G) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(ol.M(80.0f), 1073741824);
            if (this.r) {
                i3 = 0;
            }
            super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(ol.M(i3 + 80), 1073741824));
            return;
        }
        if (this.r) {
            i3 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M(i3 + 80), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(80.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd8.onTouchEvent(android.view.MotionEvent):boolean");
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

    public void setDelegate(cd8 cd8Var) {
        this.y = cd8Var;
    }

    public void setFastScrollDelegate(bd8 bd8Var) {
        this.a0 = bd8Var;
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
            ls6 ls6Var = this.I;
            if (ls6Var != null) {
                boolean z3 = ls6Var.b;
                ImageView imageView = this.e;
                ad8 ad8Var = this.h;
                TextView textView = this.f;
                if (z3 && !ls6Var.d()) {
                    this.a.r();
                    ad8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = ol.M(13.0f);
                    textView.setText(ol.h0(this.I.E, false, false));
                } else if (this.I.c()) {
                    ad8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = ol.M(0.0f);
                    textView.setText(pf6.M0(2131745080, null));
                } else {
                    imageView.setVisibility(8);
                    ad8Var.setVisibility(4);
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
        di2 di2Var = this.d;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) di2Var.getLayoutParams();
        layoutParams3.gravity = 53;
        layoutParams3.leftMargin = 0;
        int M = ol.M(5.0f);
        layoutParams3.topMargin = M;
        layoutParams3.rightMargin = M;
        di2Var.setDrawBackgroundAsArc(6);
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
