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
public final class ba8 extends FrameLayout {
    public static final Rect d0 = new Rect();
    public boolean E;
    public int F;
    public boolean G;
    public final boolean H;
    public rp6 I;
    public vp6 J;
    public final Paint K;
    public AnimatorSet L;
    public final kqb M;
    public zra N;
    public yra O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    private Path T;
    public Bitmap U;
    public Float V;
    public float W;
    public final x98 a;
    public z98 a0;
    public final f36 b;
    public SpannableString b0;
    public final FrameLayout c;
    public SpannableString c0;
    public final xg2 d;
    public final ImageView e;
    public final TextView f;
    public final y98 h;
    public AnimatorSet n;
    public boolean r;
    public boolean s;
    public final h58 w;
    public boolean x;
    public aa8 y;

    public ba8(Context context, kqb kqbVar) {
        super(context);
        this.w = new h58(this, (byte) 5);
        this.H = true;
        this.K = new Paint();
        this.T = new Path();
        this.W = 1.0f;
        this.M = kqbVar;
        setWillNotDraw(false);
        f36 f36Var = new f36((byte) 8, context, this);
        this.b = f36Var;
        addView(f36Var, que.c(80.0f, 80));
        x98 x98Var = new x98(this, context);
        this.a = x98Var;
        x98Var.setBlurAllowed(true);
        f36Var.addView(x98Var, que.c(-1.0f, -1));
        y98 y98Var = new y98(context, (byte) 0);
        y98Var.b = new RectF();
        this.h = y98Var;
        y98Var.setWillNotDraw(false);
        y98Var.setPadding(gl.M(5.0f), 0, gl.M(5.0f), 0);
        f36Var.addView(y98Var, que.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131232568);
        y98Var.addView(imageView, que.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        y98Var.addView(textView, que.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        xg2 xg2Var = new xg2(24, kqbVar, context);
        this.d = xg2Var;
        xg2Var.setDrawBackgroundAsArc(7);
        xg2Var.b(pqb.W9, pqb.X9, pqb.V9);
        addView(xg2Var, que.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        xg2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, que.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        this.F = gl.M(80.0f);
    }

    public final boolean a() {
        return this.d.a.q;
    }

    public final void b(int i, boolean z, boolean z2) {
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
            f36 f36Var = this.b;
            if (z2) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.L = animatorSet2;
                if (z) {
                    f2 = 0.787f;
                } else {
                    f2 = 1.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(f36Var, View.SCALE_X, f2);
                if (z) {
                    f3 = 0.787f;
                }
                animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(f36Var, View.SCALE_Y, f3));
                this.L.setDuration(200L);
                this.L.addListener(new dg4((byte) 20, this, z));
                this.L.start();
            } else {
                if (z) {
                    f = 0.787f;
                } else {
                    f = 1.0f;
                }
                f36Var.setScaleX(f);
                if (z) {
                    f3 = 0.787f;
                }
                f36Var.setScaleY(f3);
            }
        }
        rp6 rp6Var = this.I;
        if (rp6Var != null && rp6Var.c() && a()) {
            z3 = true;
        }
        setHighQuality(z3);
    }

    public final void c(boolean z, Float f) {
        if (this.P != z) {
            boolean isLaidOut = isLaidOut();
            Bitmap bitmap = this.U;
            x98 x98Var = this.a;
            if (isLaidOut) {
                this.U = gl.I3(x98Var);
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
            x98Var.setHasBlur(z);
            x98Var.invalidate();
            if (z) {
                h(z);
            }
        }
    }

    @Override
    public final void clearAnimation() {
        float f;
        super.clearAnimation();
        AnimatorSet animatorSet = this.L;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.L = null;
            xg2 xg2Var = this.d;
            float f2 = 1.0f;
            if (xg2Var.a.q) {
                f = 0.787f;
            } else {
                f = 1.0f;
            }
            f36 f36Var = this.b;
            f36Var.setScaleX(f);
            if (xg2Var.a.q) {
                f2 = 0.787f;
            }
            f36Var.setScaleY(f2);
        }
    }

    public final void d(rp6 rp6Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        float f;
        z98 z98Var;
        ArrayList arrayList;
        boolean z6 = false;
        this.x = false;
        rp6 rp6Var2 = this.I;
        h58 h58Var = this.w;
        if (rp6Var2 != null && rp6Var2 != rp6Var) {
            ArrayList arrayList2 = rp6Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(h58Var);
            }
            if (rp6Var2.Z != null && ((arrayList = rp6Var2.a0) == null || arrayList.isEmpty())) {
                rp6.b0.cancelRunnable(rp6Var2.Z);
                rp6Var2.Z = null;
                rp6Var2.X = false;
            }
        }
        this.I = rp6Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((z98Var = this.a0) == null || !((a62) ((td1) z98Var).b).s)) {
            rp6Var.k(h58Var, false);
        }
        rp6 rp6Var3 = this.I;
        boolean z7 = rp6Var3.b;
        float f2 = 0.0f;
        ImageView imageView = this.e;
        TextView textView = this.f;
        y98 y98Var = this.h;
        x98 x98Var = this.a;
        if (z7 && !rp6Var3.d()) {
            x98Var.r();
            y98Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = gl.M(13.0f);
            textView.setText(gl.h0(this.I.E, false, false));
        } else if (this.I.c() && a()) {
            y98Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = gl.M(0.0f);
            textView.setText(sc6.M0(2131745085, null));
        } else {
            imageView.setVisibility(8);
            y98Var.setVisibility(4);
        }
        rp6 rp6Var4 = this.I;
        String str = rp6Var4.g;
        if (str != null) {
            x98Var.p(str, null, pqb.R4);
        } else {
            String str2 = rp6Var4.c;
            if (str2 != null) {
                x98Var.p(str2, null, pqb.R4);
            } else if (rp6Var4.I != null) {
                if (rp6Var4.b && !rp6Var4.d()) {
                    x98Var.p("vthumb://" + this.I.C + ":" + this.I.I, null, pqb.R4);
                } else {
                    rp6 rp6Var5 = this.I;
                    x98Var.s(rp6Var5.J, rp6Var5.K, true);
                    x98Var.p("thumb://" + this.I.C + ":" + this.I.I, null, pqb.R4);
                }
            } else {
                x98Var.setImageDrawable(pqb.R4);
            }
        }
        if (z2 && PhotoViewer.Q0(this.I.I)) {
            z5 = true;
        } else {
            z5 = false;
        }
        x98Var.getImageReceiver().v0(!z5, true);
        if (z5) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.d.setAlpha(f);
        if (!z5) {
            f2 = 1.0f;
        }
        y98Var.setAlpha(f2);
        requestLayout();
        setHasSpoiler(rp6Var.M);
        if (rp6Var.c() && a()) {
            z6 = true;
        }
        setHighQuality(z6);
        f(rp6Var.N, z);
    }

    public final void e(defpackage.vp6 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba8.e(vp6):void");
    }

    public final void f(long j, boolean z) {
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
                fn2 fn2Var = new fn2(2131232778, 0);
                fn2Var.I = 0.7f;
                fn2Var.J = 0.7f;
                SpannableString spannableString = this.b0;
                spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.b0);
            spannableStringBuilder.append((CharSequence) "\u2009");
            if (z) {
                if (this.c0 == null) {
                    this.c0 = new SpannableString("l");
                    fn2 fn2Var2 = new fn2(2131232250, 0);
                    SpannableString spannableString2 = this.c0;
                    spannableString2.setSpan(fn2Var2, 0, spannableString2.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) this.c0);
            } else {
                spannableStringBuilder.append((CharSequence) Long.toString(j));
            }
        } else {
            spannableStringBuilder = null;
        }
        x98 x98Var = this.a;
        x98Var.setBlurredText(spannableStringBuilder);
        x98Var.invalidate();
        this.b.invalidate();
    }

    public final void g(boolean z) {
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
        y98 y98Var = this.h;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(y98Var, property, fArr);
        if (z) {
            f2 = 1.0f;
        }
        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(xg2Var, property, f2));
        this.n.addListener(new yd5(this, (byte) 29));
        this.n.start();
    }

    public xg2 getCheckBox() {
        return this.d;
    }

    public FrameLayout getCheckFrame() {
        return this.c;
    }

    public de0 getImageView() {
        return this.a;
    }

    public rp6 getPhotoEntry() {
        return this.I;
    }

    public float getScale() {
        return this.b.getScaleX();
    }

    public View getVideoInfoContainer() {
        return this.h;
    }

    public final void h(boolean z) {
        x98 x98Var;
        f36 f36Var = this.b;
        if (f36Var != null && (x98Var = this.a) != null && x98Var.getMeasuredHeight() > 0 && x98Var.getMeasuredWidth() > 0) {
            yra yraVar = this.O;
            if (z) {
                if (yraVar == null) {
                    this.O = yra.e(f36Var);
                }
            } else if (yraVar != null) {
                yraVar.b(this);
                this.O = null;
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yra yraVar = this.O;
        if (yraVar != null) {
            if (yraVar.i) {
                this.O = yra.e(this);
            } else {
                yraVar.a(this);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yra yraVar = this.O;
        if (yraVar != null) {
            yraVar.b(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        rp6 rp6Var;
        vp6 vp6Var;
        boolean z = this.d.a.q;
        x98 x98Var = this.a;
        if (!z && this.b.getScaleX() == 1.0f && x98Var.getImageReceiver().E() && x98Var.getImageReceiver().i1 == 1.0f && (((rp6Var = this.I) == null || !PhotoViewer.Q0(rp6Var.I)) && ((vp6Var = this.J) == null || !PhotoViewer.Q0(vp6Var.g())))) {
            return;
        }
        int v0 = pqb.v0(pqb.X9, this.M);
        Paint paint = this.K;
        paint.setColor(v0);
        canvas.drawRect(0.0f, 0.0f, x98Var.getMeasuredWidth(), x98Var.getMeasuredHeight(), paint);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder();
        rp6 rp6Var = this.I;
        if (rp6Var != null && rp6Var.i() && this.I.d()) {
            sb.append(sc6.M0(2131753947, null));
        } else {
            rp6 rp6Var2 = this.I;
            if (rp6Var2 != null && rp6Var2.b) {
                sb.append(sc6.M0(2131753918, null) + ", " + sc6.z(this.I.E));
            } else {
                sb.append(sc6.M0(2131753933, null));
            }
        }
        if (this.I != null) {
            sb.append(". ");
            sb.append(sc6.D0().y0().format(this.I.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296266, sc6.M0(2131747536, null)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.E) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.F, 1073741824), km8.E(2.0f, this.F, 1073741824));
            return;
        }
        int i3 = 6;
        if (this.G) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(gl.M(80.0f), 1073741824);
            if (this.r) {
                i3 = 0;
            }
            super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(gl.M(i3 + 80), 1073741824));
            return;
        }
        if (this.r) {
            i3 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(gl.M(i3 + 80), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(80.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba8.onTouchEvent(android.view.MotionEvent):boolean");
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

    public void setDelegate(aa8 aa8Var) {
        this.y = aa8Var;
    }

    public void setFastScrollDelegate(z98 z98Var) {
        this.a0 = z98Var;
    }

    public void setHasSpoiler(boolean z) {
        c(z, null);
    }

    public void setHighQuality(boolean z) {
        boolean z2;
        if (z && a()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.Q != z2) {
            this.Q = z2;
            rp6 rp6Var = this.I;
            if (rp6Var != null) {
                boolean z3 = rp6Var.b;
                ImageView imageView = this.e;
                y98 y98Var = this.h;
                TextView textView = this.f;
                if (z3 && !rp6Var.d()) {
                    this.a.r();
                    y98Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = gl.M(13.0f);
                    textView.setText(gl.h0(this.I.E, false, false));
                } else if (this.I.c()) {
                    y98Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = gl.M(0.0f);
                    textView.setText(sc6.M0(2131745085, null));
                } else {
                    imageView.setVisibility(8);
                    y98Var.setVisibility(4);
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
        xg2 xg2Var = this.d;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) xg2Var.getLayoutParams();
        layoutParams3.gravity = 53;
        layoutParams3.leftMargin = 0;
        int M = gl.M(5.0f);
        layoutParams3.topMargin = M;
        layoutParams3.rightMargin = M;
        xg2Var.setDrawBackgroundAsArc(6);
        this.E = true;
    }

    public void setNum(int i) {
        this.d.setNum(i);
    }

    public void setOnCheckClickListener(View.OnClickListener onClickListener) {
        this.c.setOnClickListener(onClickListener);
    }
}
