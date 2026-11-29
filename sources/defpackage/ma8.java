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
public final class ma8 extends FrameLayout {
    public static final Rect d0 = new Rect();
    public boolean E;
    public int F;
    public boolean G;
    public final boolean H;
    public lq6 I;
    public pq6 J;
    public final Paint K;
    public AnimatorSet L;
    public final wqb M;
    public isa N;
    public hsa O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    private Path T;
    public Bitmap U;
    public Float V;
    public float W;
    public final ia8 a;
    public ka8 a0;
    public final a46 b;
    public SpannableString b0;
    public final FrameLayout c;
    public SpannableString c0;
    public final vh2 d;
    public final ImageView e;
    public final TextView f;
    public final ja8 h;
    public AnimatorSet n;
    public boolean r;
    public boolean s;
    public final z48 w;
    public boolean x;
    public la8 y;

    public ma8(Context context, wqb wqbVar) {
        super(context);
        this.w = new z48(this, (byte) 7);
        this.H = true;
        this.K = new Paint();
        this.T = new Path();
        this.W = 1.0f;
        this.M = wqbVar;
        setWillNotDraw(false);
        a46 a46Var = new a46((byte) 8, context, this);
        this.b = a46Var;
        addView(a46Var, dve.c(80.0f, 80));
        ia8 ia8Var = new ia8(this, context);
        this.a = ia8Var;
        ia8Var.setBlurAllowed(true);
        a46Var.addView(ia8Var, dve.c(-1.0f, -1));
        ja8 ja8Var = new ja8(context, (byte) 0);
        ja8Var.b = new RectF();
        this.h = ja8Var;
        ja8Var.setWillNotDraw(false);
        ja8Var.setPadding(hm.L(5.0f), 0, hm.L(5.0f), 0);
        a46Var.addView(ja8Var, dve.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131232566);
        ja8Var.addView(imageView, dve.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(hm.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        ja8Var.addView(textView, dve.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        vh2 vh2Var = new vh2(24, wqbVar, context);
        this.d = vh2Var;
        vh2Var.setDrawBackgroundAsArc(7);
        vh2Var.b(brb.W9, brb.X9, brb.V9);
        addView(vh2Var, dve.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        vh2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, dve.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        this.F = hm.L(80.0f);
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
            a46 a46Var = this.b;
            if (z2) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.L = animatorSet2;
                if (z) {
                    f2 = 0.787f;
                } else {
                    f2 = 1.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(a46Var, View.SCALE_X, f2);
                if (z) {
                    f3 = 0.787f;
                }
                animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(a46Var, View.SCALE_Y, f3));
                this.L.setDuration(200L);
                this.L.addListener(new kg4((byte) 20, this, z));
                this.L.start();
            } else {
                if (z) {
                    f = 0.787f;
                } else {
                    f = 1.0f;
                }
                a46Var.setScaleX(f);
                if (z) {
                    f3 = 0.787f;
                }
                a46Var.setScaleY(f3);
            }
        }
        lq6 lq6Var = this.I;
        if (lq6Var != null && lq6Var.c() && a()) {
            z3 = true;
        }
        setHighQuality(z3);
    }

    public final void c(boolean z, Float f) {
        if (this.P != z) {
            boolean isLaidOut = isLaidOut();
            Bitmap bitmap = this.U;
            ia8 ia8Var = this.a;
            if (isLaidOut) {
                this.U = hm.H3(ia8Var);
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
            ia8Var.setHasBlur(z);
            ia8Var.invalidate();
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
            vh2 vh2Var = this.d;
            float f2 = 1.0f;
            if (vh2Var.a.q) {
                f = 0.787f;
            } else {
                f = 1.0f;
            }
            a46 a46Var = this.b;
            a46Var.setScaleX(f);
            if (vh2Var.a.q) {
                f2 = 0.787f;
            }
            a46Var.setScaleY(f2);
        }
    }

    public final void d(lq6 lq6Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        float f;
        ka8 ka8Var;
        ArrayList arrayList;
        boolean z6 = false;
        this.x = false;
        lq6 lq6Var2 = this.I;
        z48 z48Var = this.w;
        if (lq6Var2 != null && lq6Var2 != lq6Var) {
            ArrayList arrayList2 = lq6Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(z48Var);
            }
            if (lq6Var2.Z != null && ((arrayList = lq6Var2.a0) == null || arrayList.isEmpty())) {
                lq6.b0.cancelRunnable(lq6Var2.Z);
                lq6Var2.Z = null;
                lq6Var2.X = false;
            }
        }
        this.I = lq6Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((ka8Var = this.a0) == null || !((x62) ((yc1) ka8Var).b).s)) {
            lq6Var.j(z48Var, false);
        }
        lq6 lq6Var3 = this.I;
        boolean z7 = lq6Var3.b;
        float f2 = 0.0f;
        ImageView imageView = this.e;
        TextView textView = this.f;
        ja8 ja8Var = this.h;
        ia8 ia8Var = this.a;
        if (z7 && !lq6Var3.d()) {
            ia8Var.r();
            ja8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = hm.L(13.0f);
            textView.setText(hm.g0(this.I.E, false, false));
        } else if (this.I.c() && a()) {
            ja8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = hm.L(0.0f);
            textView.setText(nd6.M0(2131745061, null));
        } else {
            imageView.setVisibility(8);
            ja8Var.setVisibility(4);
        }
        lq6 lq6Var4 = this.I;
        String str = lq6Var4.g;
        if (str != null) {
            ia8Var.p(str, null, brb.R4);
        } else {
            String str2 = lq6Var4.c;
            if (str2 != null) {
                ia8Var.p(str2, null, brb.R4);
            } else if (lq6Var4.I != null) {
                if (lq6Var4.b && !lq6Var4.d()) {
                    ia8Var.p("vthumb://" + this.I.C + ":" + this.I.I, null, brb.R4);
                } else {
                    lq6 lq6Var5 = this.I;
                    ia8Var.s(lq6Var5.J, lq6Var5.K, true);
                    ia8Var.p("thumb://" + this.I.C + ":" + this.I.I, null, brb.R4);
                }
            } else {
                ia8Var.setImageDrawable(brb.R4);
            }
        }
        if (z2 && PhotoViewer.Q0(this.I.I)) {
            z5 = true;
        } else {
            z5 = false;
        }
        ia8Var.getImageReceiver().v0(!z5, true);
        if (z5) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.d.setAlpha(f);
        if (!z5) {
            f2 = 1.0f;
        }
        ja8Var.setAlpha(f2);
        requestLayout();
        setHasSpoiler(lq6Var.M);
        if (lq6Var.c() && a()) {
            z6 = true;
        }
        setHighQuality(z6);
        f(lq6Var.N, z);
    }

    public final void e(defpackage.pq6 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ma8.e(pq6):void");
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
                do2 do2Var = new do2(2131232776, 0);
                do2Var.I = 0.7f;
                do2Var.J = 0.7f;
                SpannableString spannableString = this.b0;
                spannableString.setSpan(do2Var, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.b0);
            spannableStringBuilder.append((CharSequence) "\u2009");
            if (z) {
                if (this.c0 == null) {
                    this.c0 = new SpannableString("l");
                    do2 do2Var2 = new do2(2131232248, 0);
                    SpannableString spannableString2 = this.c0;
                    spannableString2.setSpan(do2Var2, 0, spannableString2.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) this.c0);
            } else {
                spannableStringBuilder.append((CharSequence) Long.toString(j));
            }
        } else {
            spannableStringBuilder = null;
        }
        ia8 ia8Var = this.a;
        ia8Var.setBlurredText(spannableStringBuilder);
        ia8Var.invalidate();
        this.b.invalidate();
    }

    public final void g(boolean z) {
        float f;
        float f2 = 0.0f;
        vh2 vh2Var = this.d;
        float alpha = vh2Var.getAlpha();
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
        ja8 ja8Var = this.h;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ja8Var, property, fArr);
        if (z) {
            f2 = 1.0f;
        }
        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(vh2Var, property, f2));
        this.n.addListener(new t88(this, (byte) 1));
        this.n.start();
    }

    public vh2 getCheckBox() {
        return this.d;
    }

    public FrameLayout getCheckFrame() {
        return this.c;
    }

    public df0 getImageView() {
        return this.a;
    }

    public lq6 getPhotoEntry() {
        return this.I;
    }

    public float getScale() {
        return this.b.getScaleX();
    }

    public View getVideoInfoContainer() {
        return this.h;
    }

    public final void h(boolean z) {
        ia8 ia8Var;
        a46 a46Var = this.b;
        if (a46Var != null && (ia8Var = this.a) != null && ia8Var.getMeasuredHeight() > 0 && ia8Var.getMeasuredWidth() > 0) {
            hsa hsaVar = this.O;
            if (z) {
                if (hsaVar == null) {
                    this.O = hsa.e(a46Var);
                }
            } else if (hsaVar != null) {
                hsaVar.b(this);
                this.O = null;
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        hsa hsaVar = this.O;
        if (hsaVar != null) {
            if (hsaVar.i) {
                this.O = hsa.e(this);
            } else {
                hsaVar.a(this);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hsa hsaVar = this.O;
        if (hsaVar != null) {
            hsaVar.b(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        lq6 lq6Var;
        pq6 pq6Var;
        boolean z = this.d.a.q;
        ia8 ia8Var = this.a;
        if (!z && this.b.getScaleX() == 1.0f && ia8Var.getImageReceiver().E() && ia8Var.getImageReceiver().i1 == 1.0f && (((lq6Var = this.I) == null || !PhotoViewer.Q0(lq6Var.I)) && ((pq6Var = this.J) == null || !PhotoViewer.Q0(pq6Var.g())))) {
            return;
        }
        int v0 = brb.v0(brb.X9, this.M);
        Paint paint = this.K;
        paint.setColor(v0);
        canvas.drawRect(0.0f, 0.0f, ia8Var.getMeasuredWidth(), ia8Var.getMeasuredHeight(), paint);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder();
        lq6 lq6Var = this.I;
        if (lq6Var != null && lq6Var.h() && this.I.d()) {
            sb.append(nd6.M0(2131753923, null));
        } else {
            lq6 lq6Var2 = this.I;
            if (lq6Var2 != null && lq6Var2.b) {
                sb.append(nd6.M0(2131753894, null) + ", " + nd6.z(this.I.E));
            } else {
                sb.append(nd6.M0(2131753909, null));
            }
        }
        if (this.I != null) {
            sb.append(". ");
            sb.append(nd6.D0().y0().format(this.I.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296266, nd6.M0(2131747512, null)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.E) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.F, 1073741824), um8.E(2.0f, this.F, 1073741824));
            return;
        }
        int i3 = 6;
        if (this.G) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(hm.L(80.0f), 1073741824);
            if (this.r) {
                i3 = 0;
            }
            super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(hm.L(i3 + 80), 1073741824));
            return;
        }
        if (this.r) {
            i3 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(hm.L(i3 + 80), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(80.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ma8.onTouchEvent(android.view.MotionEvent):boolean");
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

    public void setDelegate(la8 la8Var) {
        this.y = la8Var;
    }

    public void setFastScrollDelegate(ka8 ka8Var) {
        this.a0 = ka8Var;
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
            lq6 lq6Var = this.I;
            if (lq6Var != null) {
                boolean z3 = lq6Var.b;
                ImageView imageView = this.e;
                ja8 ja8Var = this.h;
                TextView textView = this.f;
                if (z3 && !lq6Var.d()) {
                    this.a.r();
                    ja8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = hm.L(13.0f);
                    textView.setText(hm.g0(this.I.E, false, false));
                } else if (this.I.c()) {
                    ja8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = hm.L(0.0f);
                    textView.setText(nd6.M0(2131745061, null));
                } else {
                    imageView.setVisibility(8);
                    ja8Var.setVisibility(4);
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
        vh2 vh2Var = this.d;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) vh2Var.getLayoutParams();
        layoutParams3.gravity = 53;
        layoutParams3.leftMargin = 0;
        int L = hm.L(5.0f);
        layoutParams3.topMargin = L;
        layoutParams3.rightMargin = L;
        vh2Var.setDrawBackgroundAsArc(6);
        this.E = true;
    }

    public void setNum(int i) {
        this.d.setNum(i);
    }

    public void setOnCheckClickListener(View.OnClickListener onClickListener) {
        this.c.setOnClickListener(onClickListener);
    }
}
