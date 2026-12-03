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
    public ms6 I;
    public qs6 J;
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
    public final b66 b;
    public SpannableString b0;
    public final FrameLayout c;
    public SpannableString c0;
    public final ei2 d;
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
        b66 b66Var = new b66((byte) 8, context, this);
        this.b = b66Var;
        addView(b66Var, sye.c(80.0f, 80));
        zc8 zc8Var = new zc8(this, context);
        this.a = zc8Var;
        zc8Var.setBlurAllowed(true);
        b66Var.addView(zc8Var, sye.c(-1.0f, -1));
        ad8 ad8Var = new ad8(context, (byte) 0);
        ad8Var.b = new RectF();
        this.h = ad8Var;
        ad8Var.setWillNotDraw(false);
        ad8Var.setPadding(pl.M(5.0f), 0, pl.M(5.0f), 0);
        b66Var.addView(ad8Var, sye.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131232569);
        ad8Var.addView(imageView, sye.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(pl.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        ad8Var.addView(textView, sye.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        ei2 ei2Var = new ei2(24, stbVar, context);
        this.d = ei2Var;
        ei2Var.setDrawBackgroundAsArc(7);
        ei2Var.b(wtb.W9, wtb.X9, wtb.V9);
        addView(ei2Var, sye.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        ei2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, sye.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        this.F = pl.M(80.0f);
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
            b66 b66Var = this.b;
            if (z2) {
                this.L = new AnimatorSet();
                if (z) {
                    f2 = 0.787f;
                } else {
                    f2 = 1.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(b66Var, View.SCALE_X, f2);
                ofFloat.addUpdateListener(new mt7(this, (byte) 6));
                AnimatorSet animatorSet2 = this.L;
                if (z) {
                    f3 = 0.787f;
                }
                animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(b66Var, View.SCALE_Y, f3));
                this.L.setDuration(200L);
                this.L.addListener(new ai4((byte) 20, this, z));
                this.L.start();
            } else {
                if (z) {
                    f = 0.787f;
                } else {
                    f = 1.0f;
                }
                b66Var.setScaleX(f);
                if (z) {
                    f3 = 0.787f;
                }
                b66Var.setScaleY(f3);
                a();
            }
        }
        ms6 ms6Var = this.I;
        if (ms6Var != null && ms6Var.c() && b()) {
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
            ei2 ei2Var = this.d;
            float f2 = 1.0f;
            if (ei2Var.a.q) {
                f = 0.787f;
            } else {
                f = 1.0f;
            }
            b66 b66Var = this.b;
            b66Var.setScaleX(f);
            if (ei2Var.a.q) {
                f2 = 0.787f;
            }
            b66Var.setScaleY(f2);
            a();
        }
    }

    public final void d(boolean z, Float f) {
        if (this.P != z) {
            boolean isLaidOut = isLaidOut();
            Bitmap bitmap = this.U;
            zc8 zc8Var = this.a;
            if (isLaidOut) {
                this.U = pl.J3(zc8Var);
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

    public final void e(ms6 ms6Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        float f;
        bd8 bd8Var;
        ArrayList arrayList;
        boolean z6 = false;
        this.x = false;
        ms6 ms6Var2 = this.I;
        v58 v58Var = this.w;
        if (ms6Var2 != null && ms6Var2 != ms6Var) {
            ArrayList arrayList2 = ms6Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(v58Var);
            }
            if (ms6Var2.Z != null && ((arrayList = ms6Var2.a0) == null || arrayList.isEmpty())) {
                ms6.b0.cancelRunnable(ms6Var2.Z);
                ms6Var2.Z = null;
                ms6Var2.X = false;
            }
        }
        this.I = ms6Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((bd8Var = this.a0) == null || !((i72) ((se1) bd8Var).b).s)) {
            ms6Var.j(v58Var, false);
        }
        ms6 ms6Var3 = this.I;
        boolean z7 = ms6Var3.b;
        float f2 = 0.0f;
        ImageView imageView = this.e;
        TextView textView = this.f;
        ad8 ad8Var = this.h;
        zc8 zc8Var = this.a;
        if (z7 && !ms6Var3.d()) {
            zc8Var.r();
            ad8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = pl.M(13.0f);
            textView.setText(pl.h0(this.I.E, false, false));
        } else if (this.I.c() && b()) {
            ad8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = pl.M(0.0f);
            textView.setText(qf6.M0(2131745078, null));
        } else {
            imageView.setVisibility(8);
            ad8Var.setVisibility(4);
        }
        ms6 ms6Var4 = this.I;
        String str = ms6Var4.g;
        if (str != null) {
            zc8Var.p(str, null, wtb.R4);
        } else {
            String str2 = ms6Var4.c;
            if (str2 != null) {
                zc8Var.p(str2, null, wtb.R4);
            } else if (ms6Var4.I != null) {
                if (ms6Var4.b && !ms6Var4.d()) {
                    zc8Var.p("vthumb://" + this.I.C + ":" + this.I.I, null, wtb.R4);
                } else {
                    ms6 ms6Var5 = this.I;
                    zc8Var.s(ms6Var5.J, ms6Var5.K, true);
                    zc8Var.p("thumb://" + this.I.C + ":" + this.I.I, null, wtb.R4);
                }
            } else {
                zc8Var.setImageDrawable(wtb.R4);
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
        setHasSpoiler(ms6Var.M);
        if (ms6Var.c() && b()) {
            z6 = true;
        }
        setHighQuality(z6);
        g(ms6Var.N, z);
    }

    public final void f(defpackage.qs6 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd8.f(qs6):void");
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
                no2 no2Var = new no2(2131232779, 0);
                no2Var.I = 0.7f;
                no2Var.J = 0.7f;
                SpannableString spannableString = this.b0;
                spannableString.setSpan(no2Var, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.b0);
            spannableStringBuilder.append((CharSequence) "\u2009");
            if (z) {
                if (this.c0 == null) {
                    this.c0 = new SpannableString("l");
                    no2 no2Var2 = new no2(2131232250, 0);
                    SpannableString spannableString2 = this.c0;
                    spannableString2.setSpan(no2Var2, 0, spannableString2.length(), 33);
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

    public ei2 getCheckBox() {
        return this.d;
    }

    public FrameLayout getCheckFrame() {
        return this.c;
    }

    public int getGridSquareColor() {
        if (this.E && getVisibility() == 0 && getAlpha() == 1.0f && getScaleX() == 1.0f && getScaleY() == 1.0f && !getClipToOutline()) {
            b66 b66Var = this.b;
            if (b66Var.getScaleX() != 1.0f || b66Var.getScaleY() != 1.0f) {
                return mo2.k(wtb.v0(wtb.X9, this.M), this.d0);
            }
            return 0;
        }
        return 0;
    }

    public bf0 getImageView() {
        return this.a;
    }

    public ms6 getPhotoEntry() {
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
        ei2 ei2Var = this.d;
        float alpha = ei2Var.getAlpha();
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
        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(ei2Var, property, f2));
        this.n.addListener(new kb8(this, (byte) 1));
        this.n.start();
    }

    public final void i(boolean z) {
        zc8 zc8Var;
        b66 b66Var = this.b;
        if (b66Var != null && (zc8Var = this.a) != null && zc8Var.getMeasuredHeight() > 0 && zc8Var.getMeasuredWidth() > 0) {
            eva evaVar = this.O;
            if (z) {
                if (evaVar == null) {
                    this.O = eva.e(b66Var);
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
        ms6 ms6Var;
        qs6 qs6Var;
        if (!this.e0) {
            if (this.d.a.q || this.b.getScaleX() != 1.0f || (((ms6Var = this.I) != null && PhotoViewer.Q0(ms6Var.I)) || ((qs6Var = this.J) != null && PhotoViewer.Q0(qs6Var.g())))) {
                int v0 = wtb.v0(wtb.X9, this.M);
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
        ms6 ms6Var = this.I;
        if (ms6Var != null && ms6Var.h() && this.I.d()) {
            sb.append(qf6.M0(2131753947, null));
        } else {
            ms6 ms6Var2 = this.I;
            if (ms6Var2 != null && ms6Var2.b) {
                sb.append(qf6.M0(2131753918, null) + ", " + qf6.z(this.I.E));
            } else {
                sb.append(qf6.M0(2131753933, null));
            }
        }
        if (this.I != null) {
            sb.append(". ");
            sb.append(qf6.D0().y0().format(this.I.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296266, qf6.M0(2131747531, null)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.E) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.F, 1073741824), op8.E(2.0f, this.F, 1073741824));
            return;
        }
        int i3 = 6;
        if (this.G) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pl.M(80.0f), 1073741824);
            if (this.r) {
                i3 = 0;
            }
            super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(pl.M(i3 + 80), 1073741824));
            return;
        }
        if (this.r) {
            i3 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pl.M(i3 + 80), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(80.0f), 1073741824));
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
            ms6 ms6Var = this.I;
            if (ms6Var != null) {
                boolean z3 = ms6Var.b;
                ImageView imageView = this.e;
                ad8 ad8Var = this.h;
                TextView textView = this.f;
                if (z3 && !ms6Var.d()) {
                    this.a.r();
                    ad8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = pl.M(13.0f);
                    textView.setText(pl.h0(this.I.E, false, false));
                } else if (this.I.c()) {
                    ad8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = pl.M(0.0f);
                    textView.setText(qf6.M0(2131745078, null));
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
        ei2 ei2Var = this.d;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ei2Var.getLayoutParams();
        layoutParams3.gravity = 53;
        layoutParams3.leftMargin = 0;
        int M = pl.M(5.0f);
        layoutParams3.topMargin = M;
        layoutParams3.rightMargin = M;
        ei2Var.setDrawBackgroundAsArc(6);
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
