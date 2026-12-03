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
public final class cd8 extends FrameLayout {
    public static final Rect f0 = new Rect();
    public boolean E;
    public int F;
    public boolean G;
    public final boolean H;
    public ks6 I;
    public os6 J;
    public final Paint K;
    public AnimatorSet L;
    public final rtb M;
    public eva N;
    public dva O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    private Path T;
    public Bitmap U;
    public Float V;
    public float W;
    public final yc8 a;
    public ad8 a0;
    public final z56 b;
    public SpannableString b0;
    public final FrameLayout c;
    public SpannableString c0;
    public final di2 d;
    public int d0;
    public final ImageView e;
    public boolean e0;
    public final TextView f;
    public final zc8 h;
    public AnimatorSet n;
    public boolean r;
    public boolean s;
    public final u58 w;
    public boolean x;
    public bd8 y;

    public cd8(Context context, rtb rtbVar) {
        super(context);
        this.w = new u58(this, (byte) 9);
        this.H = true;
        this.K = new Paint();
        this.T = new Path();
        this.W = 1.0f;
        this.d0 = -1;
        this.M = rtbVar;
        setWillNotDraw(false);
        z56 z56Var = new z56((byte) 8, context, this);
        this.b = z56Var;
        addView(z56Var, sye.c(80.0f, 80));
        yc8 yc8Var = new yc8(this, context);
        this.a = yc8Var;
        yc8Var.setBlurAllowed(true);
        z56Var.addView(yc8Var, sye.c(-1.0f, -1));
        zc8 zc8Var = new zc8(context, (byte) 0);
        zc8Var.b = new RectF();
        this.h = zc8Var;
        zc8Var.setWillNotDraw(false);
        zc8Var.setPadding(ol.M(5.0f), 0, ol.M(5.0f), 0);
        z56Var.addView(zc8Var, sye.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131232569);
        zc8Var.addView(imageView, sye.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(ol.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        zc8Var.addView(textView, sye.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        di2 di2Var = new di2(24, rtbVar, context);
        this.d = di2Var;
        di2Var.setDrawBackgroundAsArc(7);
        di2Var.b(wtb.W9, wtb.X9, wtb.V9);
        addView(di2Var, sye.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        di2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, sye.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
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
            z56 z56Var = this.b;
            if (z2) {
                this.L = new AnimatorSet();
                if (z) {
                    f2 = 0.787f;
                } else {
                    f2 = 1.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(z56Var, View.SCALE_X, f2);
                ofFloat.addUpdateListener(new lt7(this, (byte) 6));
                AnimatorSet animatorSet2 = this.L;
                if (z) {
                    f3 = 0.787f;
                }
                animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(z56Var, View.SCALE_Y, f3));
                this.L.setDuration(200L);
                this.L.addListener(new zh4((byte) 20, this, z));
                this.L.start();
            } else {
                if (z) {
                    f = 0.787f;
                } else {
                    f = 1.0f;
                }
                z56Var.setScaleX(f);
                if (z) {
                    f3 = 0.787f;
                }
                z56Var.setScaleY(f3);
                a();
            }
        }
        ks6 ks6Var = this.I;
        if (ks6Var != null && ks6Var.c() && b()) {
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
            z56 z56Var = this.b;
            z56Var.setScaleX(f);
            if (di2Var.a.q) {
                f2 = 0.787f;
            }
            z56Var.setScaleY(f2);
            a();
        }
    }

    public final void d(boolean z, Float f) {
        if (this.P != z) {
            boolean isLaidOut = isLaidOut();
            Bitmap bitmap = this.U;
            yc8 yc8Var = this.a;
            if (isLaidOut) {
                this.U = ol.I3(yc8Var);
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
            yc8Var.setHasBlur(z);
            yc8Var.invalidate();
            if (z) {
                i(z);
            }
        }
    }

    public final void e(ks6 ks6Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        float f;
        ad8 ad8Var;
        ArrayList arrayList;
        boolean z6 = false;
        this.x = false;
        ks6 ks6Var2 = this.I;
        u58 u58Var = this.w;
        if (ks6Var2 != null && ks6Var2 != ks6Var) {
            ArrayList arrayList2 = ks6Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(u58Var);
            }
            if (ks6Var2.Z != null && ((arrayList = ks6Var2.a0) == null || arrayList.isEmpty())) {
                ks6.b0.cancelRunnable(ks6Var2.Z);
                ks6Var2.Z = null;
                ks6Var2.X = false;
            }
        }
        this.I = ks6Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((ad8Var = this.a0) == null || !((h72) ((re1) ad8Var).b).s)) {
            ks6Var.j(u58Var, false);
        }
        ks6 ks6Var3 = this.I;
        boolean z7 = ks6Var3.b;
        float f2 = 0.0f;
        ImageView imageView = this.e;
        TextView textView = this.f;
        zc8 zc8Var = this.h;
        yc8 yc8Var = this.a;
        if (z7 && !ks6Var3.d()) {
            yc8Var.r();
            zc8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = ol.M(13.0f);
            textView.setText(ol.h0(this.I.E, false, false));
        } else if (this.I.c() && b()) {
            zc8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = ol.M(0.0f);
            textView.setText(of6.M0(2131745080, null));
        } else {
            imageView.setVisibility(8);
            zc8Var.setVisibility(4);
        }
        ks6 ks6Var4 = this.I;
        String str = ks6Var4.g;
        if (str != null) {
            yc8Var.p(str, null, wtb.R4);
        } else {
            String str2 = ks6Var4.c;
            if (str2 != null) {
                yc8Var.p(str2, null, wtb.R4);
            } else if (ks6Var4.I != null) {
                if (ks6Var4.b && !ks6Var4.d()) {
                    yc8Var.p("vthumb://" + this.I.C + ":" + this.I.I, null, wtb.R4);
                } else {
                    ks6 ks6Var5 = this.I;
                    yc8Var.s(ks6Var5.J, ks6Var5.K, true);
                    yc8Var.p("thumb://" + this.I.C + ":" + this.I.I, null, wtb.R4);
                }
            } else {
                yc8Var.setImageDrawable(wtb.R4);
            }
        }
        if (z2 && PhotoViewer.Q0(this.I.I)) {
            z5 = true;
        } else {
            z5 = false;
        }
        yc8Var.getImageReceiver().v0(!z5, true);
        if (z5) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.d.setAlpha(f);
        if (!z5) {
            f2 = 1.0f;
        }
        zc8Var.setAlpha(f2);
        requestLayout();
        setHasSpoiler(ks6Var.M);
        if (ks6Var.c() && b()) {
            z6 = true;
        }
        setHighQuality(z6);
        g(ks6Var.N, z);
    }

    public final void f(defpackage.os6 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd8.f(os6):void");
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
        yc8 yc8Var = this.a;
        yc8Var.setBlurredText(spannableStringBuilder);
        yc8Var.invalidate();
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
            z56 z56Var = this.b;
            if (z56Var.getScaleX() != 1.0f || z56Var.getScaleY() != 1.0f) {
                return lo2.k(wtb.v0(wtb.X9, this.M), this.d0);
            }
            return 0;
        }
        return 0;
    }

    public af0 getImageView() {
        return this.a;
    }

    public ks6 getPhotoEntry() {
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
        zc8 zc8Var = this.h;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(zc8Var, property, fArr);
        if (z) {
            f2 = 1.0f;
        }
        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(di2Var, property, f2));
        this.n.addListener(new jb8(this, (byte) 1));
        this.n.start();
    }

    public final void i(boolean z) {
        yc8 yc8Var;
        z56 z56Var = this.b;
        if (z56Var != null && (yc8Var = this.a) != null && yc8Var.getMeasuredHeight() > 0 && yc8Var.getMeasuredWidth() > 0) {
            dva dvaVar = this.O;
            if (z) {
                if (dvaVar == null) {
                    this.O = dva.e(z56Var);
                }
            } else if (dvaVar != null) {
                dvaVar.b(this);
                this.O = null;
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dva dvaVar = this.O;
        if (dvaVar != null) {
            if (dvaVar.i) {
                this.O = dva.e(this);
            } else {
                dvaVar.a(this);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dva dvaVar = this.O;
        if (dvaVar != null) {
            dvaVar.b(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ks6 ks6Var;
        os6 os6Var;
        if (!this.e0) {
            if (this.d.a.q || this.b.getScaleX() != 1.0f || (((ks6Var = this.I) != null && PhotoViewer.Q0(ks6Var.I)) || ((os6Var = this.J) != null && PhotoViewer.Q0(os6Var.g())))) {
                int v0 = wtb.v0(wtb.X9, this.M);
                Paint paint = this.K;
                paint.setColor(v0);
                yc8 yc8Var = this.a;
                canvas.drawRect(0.0f, 0.0f, yc8Var.getMeasuredWidth(), yc8Var.getMeasuredHeight(), paint);
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder();
        ks6 ks6Var = this.I;
        if (ks6Var != null && ks6Var.h() && this.I.d()) {
            sb.append(of6.M0(2131753947, null));
        } else {
            ks6 ks6Var2 = this.I;
            if (ks6Var2 != null && ks6Var2.b) {
                sb.append(of6.M0(2131753918, null) + ", " + of6.z(this.I.E));
            } else {
                sb.append(of6.M0(2131753933, null));
            }
        }
        if (this.I != null) {
            sb.append(". ");
            sb.append(of6.D0().y0().format(this.I.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296266, of6.M0(2131747531, null)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.E) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.F, 1073741824), np8.E(2.0f, this.F, 1073741824));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd8.onTouchEvent(android.view.MotionEvent):boolean");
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

    public void setDelegate(bd8 bd8Var) {
        this.y = bd8Var;
    }

    public void setFastScrollDelegate(ad8 ad8Var) {
        this.a0 = ad8Var;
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
            ks6 ks6Var = this.I;
            if (ks6Var != null) {
                boolean z3 = ks6Var.b;
                ImageView imageView = this.e;
                zc8 zc8Var = this.h;
                TextView textView = this.f;
                if (z3 && !ks6Var.d()) {
                    this.a.r();
                    zc8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = ol.M(13.0f);
                    textView.setText(ol.h0(this.I.E, false, false));
                } else if (this.I.c()) {
                    zc8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = ol.M(0.0f);
                    textView.setText(of6.M0(2131745080, null));
                } else {
                    imageView.setVisibility(8);
                    zc8Var.setVisibility(4);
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
