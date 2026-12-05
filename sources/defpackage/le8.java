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
public final class le8 extends FrameLayout {
    public static final Rect f0 = new Rect();
    public boolean E;
    public int F;
    public boolean G;
    public final boolean H;
    public ws6 I;
    public at6 J;
    public final Paint K;
    public AnimatorSet L;
    public final hvb M;
    public swa N;
    public rwa O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    private Path T;
    public Bitmap U;
    public Float V;
    public float W;
    public final he8 a;
    public je8 a0;
    public final k66 b;
    public SpannableString b0;
    public final FrameLayout c;
    public SpannableString c0;
    public final di2 d;
    public int d0;
    public final ImageView e;
    public boolean e0;
    public final TextView f;
    public final ie8 h;
    public AnimatorSet n;
    public boolean r;
    public boolean s;
    public final s58 w;
    public boolean x;
    public ke8 y;

    public le8(Context context, hvb hvbVar) {
        super(context);
        this.w = new s58(this, (byte) 13);
        this.H = true;
        this.K = new Paint();
        this.T = new Path();
        this.W = 1.0f;
        this.d0 = -1;
        this.M = hvbVar;
        setWillNotDraw(false);
        k66 k66Var = new k66((byte) 8, context, this);
        this.b = k66Var;
        addView(k66Var, j0f.c(80.0f, 80));
        he8 he8Var = new he8(this, context);
        this.a = he8Var;
        he8Var.setBlurAllowed(true);
        k66Var.addView(he8Var, j0f.c(-1.0f, -1));
        ie8 ie8Var = new ie8(context, (byte) 0);
        ie8Var.b = new RectF();
        this.h = ie8Var;
        ie8Var.setWillNotDraw(false);
        ie8Var.setPadding(pl.M(5.0f), 0, pl.M(5.0f), 0);
        k66Var.addView(ie8Var, j0f.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131232573);
        ie8Var.addView(imageView, j0f.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(pl.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        ie8Var.addView(textView, j0f.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        di2 di2Var = new di2(24, hvbVar, context);
        this.d = di2Var;
        di2Var.setDrawBackgroundAsArc(7);
        di2Var.b(lvb.W9, lvb.X9, lvb.V9);
        addView(di2Var, j0f.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        di2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, j0f.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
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
            k66 k66Var = this.b;
            if (z2) {
                this.L = new AnimatorSet();
                if (z) {
                    f2 = 0.787f;
                } else {
                    f2 = 1.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(k66Var, View.SCALE_X, f2);
                ofFloat.addUpdateListener(new pd6(this, (byte) 10));
                AnimatorSet animatorSet2 = this.L;
                if (z) {
                    f3 = 0.787f;
                }
                animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(k66Var, View.SCALE_Y, f3));
                this.L.setDuration(200L);
                this.L.addListener(new ki4((byte) 20, this, z));
                this.L.start();
            } else {
                if (z) {
                    f = 0.787f;
                } else {
                    f = 1.0f;
                }
                k66Var.setScaleX(f);
                if (z) {
                    f3 = 0.787f;
                }
                k66Var.setScaleY(f3);
                a();
            }
        }
        ws6 ws6Var = this.I;
        if (ws6Var != null && ws6Var.c() && b()) {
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
            k66 k66Var = this.b;
            k66Var.setScaleX(f);
            if (di2Var.a.q) {
                f2 = 0.787f;
            }
            k66Var.setScaleY(f2);
            a();
        }
    }

    public final void d(boolean z, Float f) {
        if (this.P != z) {
            boolean isLaidOut = isLaidOut();
            Bitmap bitmap = this.U;
            he8 he8Var = this.a;
            if (isLaidOut) {
                this.U = pl.J3(he8Var);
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
            he8Var.setHasBlur(z);
            he8Var.invalidate();
            if (z) {
                i(z);
            }
        }
    }

    public final void e(ws6 ws6Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        float f;
        je8 je8Var;
        ArrayList arrayList;
        boolean z6 = false;
        this.x = false;
        ws6 ws6Var2 = this.I;
        s58 s58Var = this.w;
        if (ws6Var2 != null && ws6Var2 != ws6Var) {
            ArrayList arrayList2 = ws6Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(s58Var);
            }
            if (ws6Var2.Z != null && ((arrayList = ws6Var2.a0) == null || arrayList.isEmpty())) {
                ws6.b0.cancelRunnable(ws6Var2.Z);
                ws6Var2.Z = null;
                ws6Var2.X = false;
            }
        }
        this.I = ws6Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((je8Var = this.a0) == null || !((h72) ((se1) je8Var).b).s)) {
            ws6Var.j(s58Var, false);
        }
        ws6 ws6Var3 = this.I;
        boolean z7 = ws6Var3.b;
        float f2 = 0.0f;
        ImageView imageView = this.e;
        TextView textView = this.f;
        ie8 ie8Var = this.h;
        he8 he8Var = this.a;
        if (z7 && !ws6Var3.d()) {
            he8Var.r();
            ie8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = pl.M(13.0f);
            textView.setText(pl.h0(this.I.E, false, false));
        } else if (this.I.c() && b()) {
            ie8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = pl.M(0.0f);
            textView.setText(ag6.M0(2131745037, null));
        } else {
            imageView.setVisibility(8);
            ie8Var.setVisibility(4);
        }
        ws6 ws6Var4 = this.I;
        String str = ws6Var4.g;
        if (str != null) {
            he8Var.p(str, null, lvb.R4);
        } else {
            String str2 = ws6Var4.c;
            if (str2 != null) {
                he8Var.p(str2, null, lvb.R4);
            } else if (ws6Var4.I != null) {
                if (ws6Var4.b && !ws6Var4.d()) {
                    he8Var.p("vthumb://" + this.I.C + ":" + this.I.I, null, lvb.R4);
                } else {
                    ws6 ws6Var5 = this.I;
                    he8Var.s(ws6Var5.J, ws6Var5.K, true);
                    he8Var.p("thumb://" + this.I.C + ":" + this.I.I, null, lvb.R4);
                }
            } else {
                he8Var.setImageDrawable(lvb.R4);
            }
        }
        if (z2 && PhotoViewer.Q0(this.I.I)) {
            z5 = true;
        } else {
            z5 = false;
        }
        he8Var.getImageReceiver().v0(!z5, true);
        if (z5) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.d.setAlpha(f);
        if (!z5) {
            f2 = 1.0f;
        }
        ie8Var.setAlpha(f2);
        requestLayout();
        setHasSpoiler(ws6Var.M);
        if (ws6Var.c() && b()) {
            z6 = true;
        }
        setHighQuality(z6);
        g(ws6Var.N, z);
    }

    public final void f(defpackage.at6 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.le8.f(at6):void");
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
                no2 no2Var = new no2(2131232783, 0);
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
        he8 he8Var = this.a;
        he8Var.setBlurredText(spannableStringBuilder);
        he8Var.invalidate();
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
            k66 k66Var = this.b;
            if (k66Var.getScaleX() != 1.0f || k66Var.getScaleY() != 1.0f) {
                return mo2.k(lvb.v0(lvb.X9, this.M), this.d0);
            }
            return 0;
        }
        return 0;
    }

    public bf0 getImageView() {
        return this.a;
    }

    public ws6 getPhotoEntry() {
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
        ie8 ie8Var = this.h;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ie8Var, property, fArr);
        if (z) {
            f2 = 1.0f;
        }
        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(di2Var, property, f2));
        this.n.addListener(new e58(this, (byte) 5));
        this.n.start();
    }

    public final void i(boolean z) {
        he8 he8Var;
        k66 k66Var = this.b;
        if (k66Var != null && (he8Var = this.a) != null && he8Var.getMeasuredHeight() > 0 && he8Var.getMeasuredWidth() > 0) {
            rwa rwaVar = this.O;
            if (z) {
                if (rwaVar == null) {
                    this.O = rwa.e(k66Var);
                }
            } else if (rwaVar != null) {
                rwaVar.b(this);
                this.O = null;
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rwa rwaVar = this.O;
        if (rwaVar != null) {
            if (rwaVar.i) {
                this.O = rwa.e(this);
            } else {
                rwaVar.a(this);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rwa rwaVar = this.O;
        if (rwaVar != null) {
            rwaVar.b(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ws6 ws6Var;
        at6 at6Var;
        if (!this.e0) {
            if (this.d.a.q || this.b.getScaleX() != 1.0f || (((ws6Var = this.I) != null && PhotoViewer.Q0(ws6Var.I)) || ((at6Var = this.J) != null && PhotoViewer.Q0(at6Var.g())))) {
                int v0 = lvb.v0(lvb.X9, this.M);
                Paint paint = this.K;
                paint.setColor(v0);
                he8 he8Var = this.a;
                canvas.drawRect(0.0f, 0.0f, he8Var.getMeasuredWidth(), he8Var.getMeasuredHeight(), paint);
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder();
        ws6 ws6Var = this.I;
        if (ws6Var != null && ws6Var.h() && this.I.d()) {
            sb.append(ag6.M0(2131753947, null));
        } else {
            ws6 ws6Var2 = this.I;
            if (ws6Var2 != null && ws6Var2.b) {
                sb.append(ag6.M0(2131753918, null) + ", " + ag6.z(this.I.E));
            } else {
                sb.append(ag6.M0(2131753933, null));
            }
        }
        if (this.I != null) {
            sb.append(". ");
            sb.append(ag6.D0().y0().format(this.I.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296266, ag6.M0(2131747491, null)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.E) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.F, 1073741824), xq8.E(2.0f, this.F, 1073741824));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.le8.onTouchEvent(android.view.MotionEvent):boolean");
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

    public void setDelegate(ke8 ke8Var) {
        this.y = ke8Var;
    }

    public void setFastScrollDelegate(je8 je8Var) {
        this.a0 = je8Var;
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
            ws6 ws6Var = this.I;
            if (ws6Var != null) {
                boolean z3 = ws6Var.b;
                ImageView imageView = this.e;
                ie8 ie8Var = this.h;
                TextView textView = this.f;
                if (z3 && !ws6Var.d()) {
                    this.a.r();
                    ie8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = pl.M(13.0f);
                    textView.setText(pl.h0(this.I.E, false, false));
                } else if (this.I.c()) {
                    ie8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = pl.M(0.0f);
                    textView.setText(ag6.M0(2131745037, null));
                } else {
                    imageView.setVisibility(8);
                    ie8Var.setVisibility(4);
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
        int M = pl.M(5.0f);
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
