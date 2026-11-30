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
public final class ib8 extends FrameLayout {
    public static final Rect d0 = new Rect();
    public boolean E;
    public int F;
    public boolean G;
    public final boolean H;
    public uq6 I;
    public yq6 J;
    public final Paint K;
    public AnimatorSet L;
    public final trb M;
    public hta N;
    public gta O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    private Path T;
    public Bitmap U;
    public Float V;
    public float W;
    public final eb8 a;
    public gb8 a0;
    public final i46 b;
    public SpannableString b0;
    public final FrameLayout c;
    public SpannableString c0;
    public final yg2 d;
    public final ImageView e;
    public final TextView f;
    public final fb8 h;
    public AnimatorSet n;
    public boolean r;
    public boolean s;
    public final a68 w;
    public boolean x;
    public hb8 y;

    public ib8(Context context, trb trbVar) {
        super(context);
        this.w = new a68(this, (byte) 6);
        this.H = true;
        this.K = new Paint();
        this.T = new Path();
        this.W = 1.0f;
        this.M = trbVar;
        setWillNotDraw(false);
        i46 i46Var = new i46((byte) 8, context, this);
        this.b = i46Var;
        addView(i46Var, rwe.c(80.0f, 80));
        eb8 eb8Var = new eb8(this, context);
        this.a = eb8Var;
        eb8Var.setBlurAllowed(true);
        i46Var.addView(eb8Var, rwe.c(-1.0f, -1));
        fb8 fb8Var = new fb8(context, (byte) 0);
        fb8Var.b = new RectF();
        this.h = fb8Var;
        fb8Var.setWillNotDraw(false);
        fb8Var.setPadding(hl.M(5.0f), 0, hl.M(5.0f), 0);
        i46Var.addView(fb8Var, rwe.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131232568);
        fb8Var.addView(imageView, rwe.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(hl.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        fb8Var.addView(textView, rwe.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        yg2 yg2Var = new yg2(24, trbVar, context);
        this.d = yg2Var;
        yg2Var.setDrawBackgroundAsArc(7);
        yg2Var.b(xrb.W9, xrb.X9, xrb.V9);
        addView(yg2Var, rwe.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        yg2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, rwe.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        this.F = hl.M(80.0f);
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
            i46 i46Var = this.b;
            if (z2) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.L = animatorSet2;
                if (z) {
                    f2 = 0.787f;
                } else {
                    f2 = 1.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(i46Var, View.SCALE_X, f2);
                if (z) {
                    f3 = 0.787f;
                }
                animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(i46Var, View.SCALE_Y, f3));
                this.L.setDuration(200L);
                this.L.addListener(new jg4((byte) 20, this, z));
                this.L.start();
            } else {
                if (z) {
                    f = 0.787f;
                } else {
                    f = 1.0f;
                }
                i46Var.setScaleX(f);
                if (z) {
                    f3 = 0.787f;
                }
                i46Var.setScaleY(f3);
            }
        }
        uq6 uq6Var = this.I;
        if (uq6Var != null && uq6Var.c() && a()) {
            z3 = true;
        }
        setHighQuality(z3);
    }

    public final void c(boolean z, Float f) {
        if (this.P != z) {
            boolean isLaidOut = isLaidOut();
            Bitmap bitmap = this.U;
            eb8 eb8Var = this.a;
            if (isLaidOut) {
                this.U = hl.I3(eb8Var);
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
            eb8Var.setHasBlur(z);
            eb8Var.invalidate();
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
            yg2 yg2Var = this.d;
            float f2 = 1.0f;
            if (yg2Var.a.q) {
                f = 0.787f;
            } else {
                f = 1.0f;
            }
            i46 i46Var = this.b;
            i46Var.setScaleX(f);
            if (yg2Var.a.q) {
                f2 = 0.787f;
            }
            i46Var.setScaleY(f2);
        }
    }

    public final void d(uq6 uq6Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        float f;
        gb8 gb8Var;
        ArrayList arrayList;
        boolean z6 = false;
        this.x = false;
        uq6 uq6Var2 = this.I;
        a68 a68Var = this.w;
        if (uq6Var2 != null && uq6Var2 != uq6Var) {
            ArrayList arrayList2 = uq6Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(a68Var);
            }
            if (uq6Var2.Z != null && ((arrayList = uq6Var2.a0) == null || arrayList.isEmpty())) {
                uq6.b0.cancelRunnable(uq6Var2.Z);
                uq6Var2.Z = null;
                uq6Var2.X = false;
            }
        }
        this.I = uq6Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((gb8Var = this.a0) == null || !((b62) ((ce1) gb8Var).b).s)) {
            uq6Var.j(a68Var, false);
        }
        uq6 uq6Var3 = this.I;
        boolean z7 = uq6Var3.b;
        float f2 = 0.0f;
        ImageView imageView = this.e;
        TextView textView = this.f;
        fb8 fb8Var = this.h;
        eb8 eb8Var = this.a;
        if (z7 && !uq6Var3.d()) {
            eb8Var.r();
            fb8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = hl.M(13.0f);
            textView.setText(hl.h0(this.I.E, false, false));
        } else if (this.I.c() && a()) {
            fb8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = hl.M(0.0f);
            textView.setText(xd6.M0(2131745085, null));
        } else {
            imageView.setVisibility(8);
            fb8Var.setVisibility(4);
        }
        uq6 uq6Var4 = this.I;
        String str = uq6Var4.g;
        if (str != null) {
            eb8Var.p(str, null, xrb.R4);
        } else {
            String str2 = uq6Var4.c;
            if (str2 != null) {
                eb8Var.p(str2, null, xrb.R4);
            } else if (uq6Var4.I != null) {
                if (uq6Var4.b && !uq6Var4.d()) {
                    eb8Var.p("vthumb://" + this.I.C + ":" + this.I.I, null, xrb.R4);
                } else {
                    uq6 uq6Var5 = this.I;
                    eb8Var.s(uq6Var5.J, uq6Var5.K, true);
                    eb8Var.p("thumb://" + this.I.C + ":" + this.I.I, null, xrb.R4);
                }
            } else {
                eb8Var.setImageDrawable(xrb.R4);
            }
        }
        if (z2 && PhotoViewer.Q0(this.I.I)) {
            z5 = true;
        } else {
            z5 = false;
        }
        eb8Var.getImageReceiver().v0(!z5, true);
        if (z5) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.d.setAlpha(f);
        if (!z5) {
            f2 = 1.0f;
        }
        fb8Var.setAlpha(f2);
        requestLayout();
        setHasSpoiler(uq6Var.M);
        if (uq6Var.c() && a()) {
            z6 = true;
        }
        setHighQuality(z6);
        f(uq6Var.N, z);
    }

    public final void e(defpackage.yq6 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ib8.e(yq6):void");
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
                gn2 gn2Var = new gn2(2131232778, 0);
                gn2Var.I = 0.7f;
                gn2Var.J = 0.7f;
                SpannableString spannableString = this.b0;
                spannableString.setSpan(gn2Var, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.b0);
            spannableStringBuilder.append((CharSequence) "\u2009");
            if (z) {
                if (this.c0 == null) {
                    this.c0 = new SpannableString("l");
                    gn2 gn2Var2 = new gn2(2131232250, 0);
                    SpannableString spannableString2 = this.c0;
                    spannableString2.setSpan(gn2Var2, 0, spannableString2.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) this.c0);
            } else {
                spannableStringBuilder.append((CharSequence) Long.toString(j));
            }
        } else {
            spannableStringBuilder = null;
        }
        eb8 eb8Var = this.a;
        eb8Var.setBlurredText(spannableStringBuilder);
        eb8Var.invalidate();
        this.b.invalidate();
    }

    public final void g(boolean z) {
        float f;
        float f2 = 0.0f;
        yg2 yg2Var = this.d;
        float alpha = yg2Var.getAlpha();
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
        fb8 fb8Var = this.h;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fb8Var, property, fArr);
        if (z) {
            f2 = 1.0f;
        }
        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(yg2Var, property, f2));
        this.n.addListener(new cf5(this, (byte) 29));
        this.n.start();
    }

    public yg2 getCheckBox() {
        return this.d;
    }

    public FrameLayout getCheckFrame() {
        return this.c;
    }

    public de0 getImageView() {
        return this.a;
    }

    public uq6 getPhotoEntry() {
        return this.I;
    }

    public float getScale() {
        return this.b.getScaleX();
    }

    public View getVideoInfoContainer() {
        return this.h;
    }

    public final void h(boolean z) {
        eb8 eb8Var;
        i46 i46Var = this.b;
        if (i46Var != null && (eb8Var = this.a) != null && eb8Var.getMeasuredHeight() > 0 && eb8Var.getMeasuredWidth() > 0) {
            gta gtaVar = this.O;
            if (z) {
                if (gtaVar == null) {
                    this.O = gta.e(i46Var);
                }
            } else if (gtaVar != null) {
                gtaVar.b(this);
                this.O = null;
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gta gtaVar = this.O;
        if (gtaVar != null) {
            if (gtaVar.i) {
                this.O = gta.e(this);
            } else {
                gtaVar.a(this);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gta gtaVar = this.O;
        if (gtaVar != null) {
            gtaVar.b(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        uq6 uq6Var;
        yq6 yq6Var;
        boolean z = this.d.a.q;
        eb8 eb8Var = this.a;
        if (!z && this.b.getScaleX() == 1.0f && eb8Var.getImageReceiver().E() && eb8Var.getImageReceiver().i1 == 1.0f && (((uq6Var = this.I) == null || !PhotoViewer.Q0(uq6Var.I)) && ((yq6Var = this.J) == null || !PhotoViewer.Q0(yq6Var.g())))) {
            return;
        }
        int v0 = xrb.v0(xrb.X9, this.M);
        Paint paint = this.K;
        paint.setColor(v0);
        canvas.drawRect(0.0f, 0.0f, eb8Var.getMeasuredWidth(), eb8Var.getMeasuredHeight(), paint);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder();
        uq6 uq6Var = this.I;
        if (uq6Var != null && uq6Var.h() && this.I.d()) {
            sb.append(xd6.M0(2131753947, null));
        } else {
            uq6 uq6Var2 = this.I;
            if (uq6Var2 != null && uq6Var2.b) {
                sb.append(xd6.M0(2131753918, null) + ", " + xd6.z(this.I.E));
            } else {
                sb.append(xd6.M0(2131753933, null));
            }
        }
        if (this.I != null) {
            sb.append(". ");
            sb.append(xd6.D0().y0().format(this.I.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296266, xd6.M0(2131747536, null)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.E) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.F, 1073741824), tn8.E(2.0f, this.F, 1073741824));
            return;
        }
        int i3 = 6;
        if (this.G) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(hl.M(80.0f), 1073741824);
            if (this.r) {
                i3 = 0;
            }
            super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(hl.M(i3 + 80), 1073741824));
            return;
        }
        if (this.r) {
            i3 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(hl.M(i3 + 80), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(80.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ib8.onTouchEvent(android.view.MotionEvent):boolean");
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

    public void setDelegate(hb8 hb8Var) {
        this.y = hb8Var;
    }

    public void setFastScrollDelegate(gb8 gb8Var) {
        this.a0 = gb8Var;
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
            uq6 uq6Var = this.I;
            if (uq6Var != null) {
                boolean z3 = uq6Var.b;
                ImageView imageView = this.e;
                fb8 fb8Var = this.h;
                TextView textView = this.f;
                if (z3 && !uq6Var.d()) {
                    this.a.r();
                    fb8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = hl.M(13.0f);
                    textView.setText(hl.h0(this.I.E, false, false));
                } else if (this.I.c()) {
                    fb8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = hl.M(0.0f);
                    textView.setText(xd6.M0(2131745085, null));
                } else {
                    imageView.setVisibility(8);
                    fb8Var.setVisibility(4);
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
        yg2 yg2Var = this.d;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) yg2Var.getLayoutParams();
        layoutParams3.gravity = 53;
        layoutParams3.leftMargin = 0;
        int M = hl.M(5.0f);
        layoutParams3.topMargin = M;
        layoutParams3.rightMargin = M;
        yg2Var.setDrawBackgroundAsArc(6);
        this.E = true;
    }

    public void setNum(int i) {
        this.d.setNum(i);
    }

    public void setOnCheckClickListener(View.OnClickListener onClickListener) {
        this.c.setOnClickListener(onClickListener);
    }
}
