package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.transition.ChangeBounds;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
public class jv4 extends FrameLayout implements lc4, rle {
    public Runnable H;
    public long I;
    public final cp J;
    public final ArrayList K;
    public final mme L;
    public iv4 M;
    public int N;
    public final fo0 a;
    public final fo0 b;
    public final mc4 c;
    public final ule d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout h;
    public boolean n;
    public final l7 r;
    public in0 s;
    public Drawable w;
    public boolean x;
    public boolean y;

    public jv4(Context context, ule uleVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        i63 i63Var = i63.h;
        this.a = new fo0(0, this, i63Var, 380L, false);
        this.b = new fo0(1, this, i63Var, 380L, true);
        this.c = new mc4(2, this, hp.a, 280L);
        this.I = -1L;
        this.J = new cp((int[]) null);
        this.K = new ArrayList();
        this.d = uleVar;
        l7 l7Var = new l7((byte) 3, context, this);
        this.r = l7Var;
        l7Var.setTextSize(1, 15.0f);
        l7Var.setCursorWidth(1.5f);
        l7Var.setInputType(l7Var.getInputType() | 176);
        l7Var.setSingleLine(true);
        l7Var.setBackground(null);
        l7Var.setVerticalScrollBarEnabled(false);
        l7Var.setHorizontalScrollBarEnabled(false);
        l7Var.setPadding(nm.M(48.0f), 0, nm.M(48.0f), 0);
        l7Var.setClipToPadding(true);
        l7Var.setImeOptions(268435459);
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        l7Var.setGravity(i | 16);
        l7Var.addTextChangedListener(new u(this, (byte) 28));
        if (Build.VERSION.SDK_INT >= 35) {
            l7Var.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        addView(l7Var, euh.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232536);
        if (fj6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(imageView, euh.d(24, 24.0f, i2 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        if (fj6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(linearLayout, euh.d(-2, -1.0f, i3 | 16, 32.0f, 0.0f, 32.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231997);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new uh3(this, (byte) 22));
        if (fj6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView2, euh.d(24, 24.0f, i4 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        mme mmeVar = new mme((byte) 8, getContext(), this);
        this.L = mmeVar;
        mmeVar.setOrientation(0);
        mmeVar.setVisibility(0);
        addView(mmeVar, euh.d(-2, 32.0f, (fj6.a0 ? 5 : 3) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        setWillNotDraw(false);
        c();
        updateColors();
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        if (i == 0) {
            ImageView imageView = this.f;
            ru4.d(imageView, f);
            imageView.setRotation((1.0f - f) * 90.0f);
        } else if (i == 1) {
            ru4.d(this.e, f);
        } else if (i == 2) {
            c();
        }
    }

    public final void a(r7 r7Var) {
        this.h.addView(r7Var);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.X5));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.Hi));
    }

    public final void b() {
        boolean z;
        i63 i63Var;
        if (!this.n && this.r.length() <= 0) {
            z = false;
        } else {
            z = true;
        }
        long j = this.I;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        fo0 fo0Var = this.a;
        if (i > 0 && z != fo0Var.f) {
            if (z) {
                j = 380;
            }
            fo0Var.d = j;
            mc4 mc4Var = fo0Var.h;
            if (mc4Var != null) {
                mc4Var.d = j;
            }
            if (z) {
                i63Var = i63.h;
            } else {
                i63Var = i63.g;
            }
            fo0Var.c = i63Var;
            if (mc4Var != null) {
                mc4Var.c = i63Var;
            }
        }
        fo0Var.a(z, true);
    }

    public final void c() {
        int max = Math.max(nm.M(6.0f) + ((int) this.c.f), nm.M(48.0f));
        int measuredWidth = this.h.getMeasuredWidth() + nm.M(48.0f);
        if (!fj6.a0) {
            measuredWidth = max;
            max = measuredWidth;
        }
        Rect rect = nm.Q;
        l7 l7Var = this.r;
        rect.set(measuredWidth, 0, l7Var.getMeasuredWidth() - max, l7Var.getMeasuredHeight());
        l7Var.setClipBounds(rect);
        l7Var.setPadding(measuredWidth, 0, max, 0);
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i < arrayList.size()) {
                if (((lm4) arrayList.get(i)).h) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            } else {
                f();
                return;
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        Drawable drawable = this.w;
        if (drawable != null) {
            drawable.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
            this.w.draw(canvas);
        }
        in0 in0Var = this.s;
        if (in0Var != null) {
            in0Var.setBounds(getPaddingLeft() - nm.M(4.0f), getPaddingTop() - nm.M(4.0f), nm.M(4.0f) + (getWidth() - getPaddingRight()), nm.M(4.0f) + (getHeight() - getPaddingBottom()));
            this.s.draw(canvas);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final boolean e() {
        ArrayList arrayList = this.K;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((lm4) arrayList.get(i)).h) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void f() {
        Integer num;
        boolean z;
        int i;
        int i2;
        ArrayList arrayList = this.K;
        boolean isEmpty = arrayList.isEmpty();
        this.b.a(isEmpty, true);
        ArrayList arrayList2 = new ArrayList(arrayList);
        TransitionSet transitionSet = new TransitionSet();
        ChangeBounds changeBounds = new ChangeBounds();
        changeBounds.setDuration(150L);
        transitionSet.addTransition(new h7((byte) 1).setDuration(150L)).addTransition(changeBounds);
        transitionSet.setOrdering(0);
        transitionSet.setInterpolator((TimeInterpolator) i63.g);
        transitionSet.addListener((Transition.TransitionListener) new i7(this, (byte) 1));
        mme mmeVar = this.L;
        TransitionManager.beginDelayedTransition(mmeVar, transitionSet);
        int i3 = 0;
        while (i3 < mmeVar.getChildCount()) {
            if (!arrayList2.remove(((q7) mmeVar.getChildAt(i3)).getFilter())) {
                mmeVar.removeViewAt(i3);
                i3--;
            }
            i3++;
        }
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            lm4 lm4Var = (lm4) arrayList2.get(i4);
            lm4Var.getClass();
            q7 q7Var = new q7(getContext(), this.d);
            q7Var.r = true;
            q7Var.updateColors();
            q7Var.setData(lm4Var);
            q7Var.setOnClickListener(new vh3(this, q7Var, (byte) 15));
            boolean z2 = fj6.a0;
            if (z2) {
                i = 6;
            } else {
                i = 0;
            }
            if (z2) {
                i2 = 0;
            } else {
                i2 = 6;
            }
            mmeVar.addView(q7Var, euh.t(-2, -1, 0, i, 0, i2, 0));
        }
        for (int i5 = 0; i5 < mmeVar.getChildCount(); i5++) {
            q7 q7Var2 = (q7) mmeVar.getChildAt(i5);
            if (i5 == this.N) {
                z = true;
            } else {
                z = false;
            }
            q7Var2.setExpanded(z);
        }
        if (!isEmpty) {
            num = 1;
        } else {
            num = null;
        }
        mmeVar.setTag(num);
    }

    public final void g(lm4 lm4Var) {
        im3 im3Var;
        if (lm4Var.h) {
            ArrayList arrayList = this.K;
            arrayList.remove(lm4Var);
            int i = this.N;
            if (i < 0 || i > arrayList.size() - 1) {
                this.N = arrayList.size() - 1;
            }
            f();
            iv4 iv4Var = this.M;
            if (iv4Var != null && (im3Var = ((hm3) iv4Var).a.G0) != null) {
                im3Var.R(false);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        c();
    }

    public void setBlurredBackgroundVisibility(float f) {
        boolean z;
        int i;
        int i2 = (int) (f * 255.0f);
        in0 in0Var = this.s;
        boolean z2 = true;
        if (in0Var != null && in0Var.c != i2) {
            in0Var.setAlpha(i2);
            z = true;
        } else {
            z = false;
        }
        Drawable drawable = this.w;
        if (drawable != null && drawable.getAlpha() != (i = 255 - i2)) {
            this.w.setAlpha(i);
        } else {
            z2 = z;
        }
        if (z2) {
            invalidate();
        }
    }

    public void setCloseButtonHideDuration(long j) {
        this.I = j;
    }

    public void setCloseButtonOnClickListener(Runnable runnable) {
        this.H = runnable;
    }

    public void setCloseButtonVisible(boolean z) {
        this.n = z;
        b();
    }

    public void setSearchFiltersListener(iv4 iv4Var) {
        this.M = iv4Var;
    }

    public void setupBlurredBackground(in0 in0Var) {
        nu8.s(in0Var, nm.M(20.0f), 4.0f);
        this.s = in0Var;
    }

    @Override
    public final void updateColors() {
        boolean o;
        float f;
        int q1;
        Drawable Z;
        ule uleVar = this.d;
        if (uleVar != null) {
            o = uleVar.a();
        } else {
            o = yle.I.o();
        }
        if (this.x) {
            Z = yle.b0(nm.M(20.0f), yle.u0(yle.X5, uleVar));
        } else {
            int M = nm.M(20.0f);
            if (this.y) {
                q1 = yle.u0(yle.X5, uleVar);
            } else {
                int i = yle.A6;
                if (o) {
                    f = 0.07f;
                } else {
                    f = 0.05f;
                }
                q1 = yle.q1(f, yle.u0(i, uleVar));
            }
            Z = yle.Z(M, q1);
        }
        this.w = Z;
        int i2 = yle.A6;
        int q12 = yle.q1(0.6f, yle.u0(i2, uleVar));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.e.setColorFilter(q12, mode);
        int q13 = yle.q1(0.6f, yle.u0(i2, uleVar));
        ImageView imageView = this.f;
        imageView.setColorFilter(q13, mode);
        imageView.setBackground(yle.d0(yle.u0(yle.c6, uleVar), 1, nm.M(17.0f)));
        int q14 = yle.q1(0.5f, yle.u0(i2, uleVar));
        l7 l7Var = this.r;
        l7Var.setHintTextColor(q14);
        l7Var.setTextColor(yle.u0(i2, uleVar));
        l7Var.setCursorColor(yle.u0(yle.Hi, uleVar));
        in0 in0Var = this.s;
        if (in0Var != null) {
            in0Var.updateColors();
        }
        LinearLayout linearLayout = this.h;
        int childCount = linearLayout.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = linearLayout.getChildAt(i3);
            if (childAt instanceof r7) {
                r7 r7Var = (r7) childAt;
                if (r7Var.getIconView() != null) {
                    r7Var.getIconView().setColorFilter(yle.q1(0.6f, yle.u0(yle.A6, uleVar)), PorterDuff.Mode.MULTIPLY);
                }
                childAt.setBackground(yle.d0(yle.u0(yle.c6, uleVar), 1, nm.M(17.0f)));
            }
        }
        mme mmeVar = this.L;
        int childCount2 = mmeVar.getChildCount();
        for (int i4 = 0; i4 < childCount2; i4++) {
            if (mmeVar.getChildAt(i4) instanceof q7) {
                ((q7) mmeVar.getChildAt(i4)).updateColors();
            }
        }
        invalidate();
    }

    @Override
    public final void V(float f, int i) {
    }
}
