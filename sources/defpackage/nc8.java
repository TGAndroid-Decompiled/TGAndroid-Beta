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
public final class nc8 extends FrameLayout {
    public static final Rect f0 = new Rect();
    public boolean E;
    public int F;
    public boolean G;
    public final boolean H;
    public rr6 I;
    public vr6 J;
    public final Paint K;
    public AnimatorSet L;
    public final atb M;
    public mua N;
    public lua O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    private Path T;
    public Bitmap U;
    public Float V;
    public float W;
    public final jc8 a;
    public lc8 a0;
    public final f56 b;
    public SpannableString b0;
    public final FrameLayout c;
    public SpannableString c0;
    public final qh2 d;
    public int d0;
    public final ImageView e;
    public boolean e0;
    public final TextView f;
    public final kc8 h;
    public AnimatorSet n;
    public boolean r;
    public boolean s;
    public final f58 w;
    public boolean x;
    public mc8 y;

    public nc8(Context context, atb atbVar) {
        super(context);
        this.w = new f58(this, (byte) 10);
        this.H = true;
        this.K = new Paint();
        this.T = new Path();
        this.W = 1.0f;
        this.d0 = -1;
        this.M = atbVar;
        setWillNotDraw(false);
        f56 f56Var = new f56((byte) 8, context, this);
        this.b = f56Var;
        addView(f56Var, vxe.c(80.0f, 80));
        jc8 jc8Var = new jc8(this, context);
        this.a = jc8Var;
        jc8Var.setBlurAllowed(true);
        f56Var.addView(jc8Var, vxe.c(-1.0f, -1));
        kc8 kc8Var = new kc8(context, (byte) 0);
        kc8Var.b = new RectF();
        this.h = kc8Var;
        kc8Var.setWillNotDraw(false);
        kc8Var.setPadding(gl.M(5.0f), 0, gl.M(5.0f), 0);
        f56Var.addView(kc8Var, vxe.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131232569);
        kc8Var.addView(imageView, vxe.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        kc8Var.addView(textView, vxe.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        qh2 qh2Var = new qh2(24, atbVar, context);
        this.d = qh2Var;
        qh2Var.setDrawBackgroundAsArc(7);
        qh2Var.b(etb.W9, etb.X9, etb.V9);
        addView(qh2Var, vxe.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        qh2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, vxe.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        this.F = gl.M(80.0f);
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
            f56 f56Var = this.b;
            if (z2) {
                this.L = new AnimatorSet();
                if (z) {
                    f2 = 0.787f;
                } else {
                    f2 = 1.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(f56Var, View.SCALE_X, f2);
                ofFloat.addUpdateListener(new ws7(this, (byte) 6));
                AnimatorSet animatorSet2 = this.L;
                if (z) {
                    f3 = 0.787f;
                }
                animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(f56Var, View.SCALE_Y, f3));
                this.L.setDuration(200L);
                this.L.addListener(new eh4((byte) 20, this, z));
                this.L.start();
            } else {
                if (z) {
                    f = 0.787f;
                } else {
                    f = 1.0f;
                }
                f56Var.setScaleX(f);
                if (z) {
                    f3 = 0.787f;
                }
                f56Var.setScaleY(f3);
                a();
            }
        }
        rr6 rr6Var = this.I;
        if (rr6Var != null && rr6Var.c() && b()) {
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
            qh2 qh2Var = this.d;
            float f2 = 1.0f;
            if (qh2Var.a.q) {
                f = 0.787f;
            } else {
                f = 1.0f;
            }
            f56 f56Var = this.b;
            f56Var.setScaleX(f);
            if (qh2Var.a.q) {
                f2 = 0.787f;
            }
            f56Var.setScaleY(f2);
            a();
        }
    }

    public final void d(boolean z, Float f) {
        if (this.P != z) {
            boolean isLaidOut = isLaidOut();
            Bitmap bitmap = this.U;
            jc8 jc8Var = this.a;
            if (isLaidOut) {
                this.U = gl.I3(jc8Var);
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
            jc8Var.setHasBlur(z);
            jc8Var.invalidate();
            if (z) {
                i(z);
            }
        }
    }

    public final void e(rr6 rr6Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        float f;
        lc8 lc8Var;
        ArrayList arrayList;
        boolean z6 = false;
        this.x = false;
        rr6 rr6Var2 = this.I;
        f58 f58Var = this.w;
        if (rr6Var2 != null && rr6Var2 != rr6Var) {
            ArrayList arrayList2 = rr6Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(f58Var);
            }
            if (rr6Var2.Z != null && ((arrayList = rr6Var2.a0) == null || arrayList.isEmpty())) {
                rr6.b0.cancelRunnable(rr6Var2.Z);
                rr6Var2.Z = null;
                rr6Var2.X = false;
            }
        }
        this.I = rr6Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((lc8Var = this.a0) == null || !((u62) ((fe1) lc8Var).b).s)) {
            rr6Var.j(f58Var, false);
        }
        rr6 rr6Var3 = this.I;
        boolean z7 = rr6Var3.b;
        float f2 = 0.0f;
        ImageView imageView = this.e;
        TextView textView = this.f;
        kc8 kc8Var = this.h;
        jc8 jc8Var = this.a;
        if (z7 && !rr6Var3.d()) {
            jc8Var.r();
            kc8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = gl.M(13.0f);
            textView.setText(gl.h0(this.I.E, false, false));
        } else if (this.I.c() && b()) {
            kc8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = gl.M(0.0f);
            textView.setText(ue6.M0(2131745083, null));
        } else {
            imageView.setVisibility(8);
            kc8Var.setVisibility(4);
        }
        rr6 rr6Var4 = this.I;
        String str = rr6Var4.g;
        if (str != null) {
            jc8Var.p(str, null, etb.R4);
        } else {
            String str2 = rr6Var4.c;
            if (str2 != null) {
                jc8Var.p(str2, null, etb.R4);
            } else if (rr6Var4.I != null) {
                if (rr6Var4.b && !rr6Var4.d()) {
                    jc8Var.p("vthumb://" + this.I.C + ":" + this.I.I, null, etb.R4);
                } else {
                    rr6 rr6Var5 = this.I;
                    jc8Var.s(rr6Var5.J, rr6Var5.K, true);
                    jc8Var.p("thumb://" + this.I.C + ":" + this.I.I, null, etb.R4);
                }
            } else {
                jc8Var.setImageDrawable(etb.R4);
            }
        }
        if (z2 && PhotoViewer.Q0(this.I.I)) {
            z5 = true;
        } else {
            z5 = false;
        }
        jc8Var.getImageReceiver().v0(!z5, true);
        if (z5) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.d.setAlpha(f);
        if (!z5) {
            f2 = 1.0f;
        }
        kc8Var.setAlpha(f2);
        requestLayout();
        setHasSpoiler(rr6Var.M);
        if (rr6Var.c() && b()) {
            z6 = true;
        }
        setHighQuality(z6);
        g(rr6Var.N, z);
    }

    public final void f(defpackage.vr6 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nc8.f(vr6):void");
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
                zn2 zn2Var = new zn2(2131232779, 0);
                zn2Var.I = 0.7f;
                zn2Var.J = 0.7f;
                SpannableString spannableString = this.b0;
                spannableString.setSpan(zn2Var, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.b0);
            spannableStringBuilder.append((CharSequence) "\u2009");
            if (z) {
                if (this.c0 == null) {
                    this.c0 = new SpannableString("l");
                    zn2 zn2Var2 = new zn2(2131232250, 0);
                    SpannableString spannableString2 = this.c0;
                    spannableString2.setSpan(zn2Var2, 0, spannableString2.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) this.c0);
            } else {
                spannableStringBuilder.append((CharSequence) Long.toString(j));
            }
        } else {
            spannableStringBuilder = null;
        }
        jc8 jc8Var = this.a;
        jc8Var.setBlurredText(spannableStringBuilder);
        jc8Var.invalidate();
        this.b.invalidate();
    }

    public qh2 getCheckBox() {
        return this.d;
    }

    public FrameLayout getCheckFrame() {
        return this.c;
    }

    public int getGridSquareColor() {
        if (this.E && getVisibility() == 0 && getAlpha() == 1.0f && getScaleX() == 1.0f && getScaleY() == 1.0f && !getClipToOutline()) {
            f56 f56Var = this.b;
            if (f56Var.getScaleX() != 1.0f || f56Var.getScaleY() != 1.0f) {
                return yn2.k(etb.v0(etb.X9, this.M), this.d0);
            }
            return 0;
        }
        return 0;
    }

    public ne0 getImageView() {
        return this.a;
    }

    public rr6 getPhotoEntry() {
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
        qh2 qh2Var = this.d;
        float alpha = qh2Var.getAlpha();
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
        kc8 kc8Var = this.h;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(kc8Var, property, fArr);
        if (z) {
            f2 = 1.0f;
        }
        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(qh2Var, property, f2));
        this.n.addListener(new ua8(this, (byte) 1));
        this.n.start();
    }

    public final void i(boolean z) {
        jc8 jc8Var;
        f56 f56Var = this.b;
        if (f56Var != null && (jc8Var = this.a) != null && jc8Var.getMeasuredHeight() > 0 && jc8Var.getMeasuredWidth() > 0) {
            lua luaVar = this.O;
            if (z) {
                if (luaVar == null) {
                    this.O = lua.e(f56Var);
                }
            } else if (luaVar != null) {
                luaVar.b(this);
                this.O = null;
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lua luaVar = this.O;
        if (luaVar != null) {
            if (luaVar.i) {
                this.O = lua.e(this);
            } else {
                luaVar.a(this);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lua luaVar = this.O;
        if (luaVar != null) {
            luaVar.b(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        rr6 rr6Var;
        vr6 vr6Var;
        if (!this.e0) {
            if (this.d.a.q || this.b.getScaleX() != 1.0f || (((rr6Var = this.I) != null && PhotoViewer.Q0(rr6Var.I)) || ((vr6Var = this.J) != null && PhotoViewer.Q0(vr6Var.g())))) {
                int v0 = etb.v0(etb.X9, this.M);
                Paint paint = this.K;
                paint.setColor(v0);
                jc8 jc8Var = this.a;
                canvas.drawRect(0.0f, 0.0f, jc8Var.getMeasuredWidth(), jc8Var.getMeasuredHeight(), paint);
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder();
        rr6 rr6Var = this.I;
        if (rr6Var != null && rr6Var.h() && this.I.d()) {
            sb.append(ue6.M0(2131753947, null));
        } else {
            rr6 rr6Var2 = this.I;
            if (rr6Var2 != null && rr6Var2.b) {
                sb.append(ue6.M0(2131753918, null) + ", " + ue6.z(this.I.E));
            } else {
                sb.append(ue6.M0(2131753933, null));
            }
        }
        if (this.I != null) {
            sb.append(". ");
            sb.append(ue6.D0().y0().format(this.I.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296266, ue6.M0(2131747534, null)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.E) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.F, 1073741824), zo8.E(2.0f, this.F, 1073741824));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nc8.onTouchEvent(android.view.MotionEvent):boolean");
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

    public void setDelegate(mc8 mc8Var) {
        this.y = mc8Var;
    }

    public void setFastScrollDelegate(lc8 lc8Var) {
        this.a0 = lc8Var;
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
            rr6 rr6Var = this.I;
            if (rr6Var != null) {
                boolean z3 = rr6Var.b;
                ImageView imageView = this.e;
                kc8 kc8Var = this.h;
                TextView textView = this.f;
                if (z3 && !rr6Var.d()) {
                    this.a.r();
                    kc8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = gl.M(13.0f);
                    textView.setText(gl.h0(this.I.E, false, false));
                } else if (this.I.c()) {
                    kc8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = gl.M(0.0f);
                    textView.setText(ue6.M0(2131745083, null));
                } else {
                    imageView.setVisibility(8);
                    kc8Var.setVisibility(4);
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
        qh2 qh2Var = this.d;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) qh2Var.getLayoutParams();
        layoutParams3.gravity = 53;
        layoutParams3.leftMargin = 0;
        int M = gl.M(5.0f);
        layoutParams3.topMargin = M;
        layoutParams3.rightMargin = M;
        qh2Var.setDrawBackgroundAsArc(6);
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
