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
public class jt4 extends FrameLayout implements ta4, ptb {
    public Runnable E;
    public long F;
    public final bo G;
    public final ArrayList H;
    public final lub I;
    public it4 J;
    public int K;
    public final cn0 a;
    public final cn0 b;
    public final ua4 c;
    public final stb d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout h;
    public boolean n;
    public final l7 r;
    public gm0 s;
    public Drawable w;
    public boolean x;
    public boolean y;

    public jt4(Context context, stb stbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        j63 j63Var = j63.h;
        this.a = new cn0(0, this, j63Var, 380L, false);
        this.b = new cn0(1, this, j63Var, 380L, true);
        this.c = new ua4(2, this, ho.a, 280L);
        this.F = -1L;
        this.G = new bo((int[]) null);
        this.H = new ArrayList();
        this.d = stbVar;
        l7 l7Var = new l7((byte) 3, context, this);
        this.r = l7Var;
        l7Var.setTextSize(1, 15.0f);
        l7Var.setCursorWidth(1.5f);
        l7Var.setInputType(l7Var.getInputType() | 176);
        l7Var.setSingleLine(true);
        l7Var.setBackground(null);
        l7Var.setVerticalScrollBarEnabled(false);
        l7Var.setHorizontalScrollBarEnabled(false);
        l7Var.setPadding(ol.M(48.0f), 0, ol.M(48.0f), 0);
        l7Var.setClipToPadding(true);
        l7Var.setImeOptions(268435459);
        if (pf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        l7Var.setGravity(i | 16);
        l7Var.addTextChangedListener(new b7(this, (byte) 24));
        if (Build.VERSION.SDK_INT >= 35) {
            l7Var.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        addView(l7Var, tye.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232525);
        if (pf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(imageView, tye.d(24, 24.0f, i2 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        if (pf6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(linearLayout, tye.d(-2, -1.0f, i3 | 16, 32.0f, 0.0f, 32.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231990);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new kj3(this, (byte) 20));
        if (pf6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView2, tye.d(24, 24.0f, i4 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        lub lubVar = new lub((byte) 7, getContext(), this);
        this.I = lubVar;
        lubVar.setOrientation(0);
        lubVar.setVisibility(0);
        addView(lubVar, tye.d(-2, 32.0f, (pf6.a0 ? 5 : 3) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        setWillNotDraw(false);
        c();
        updateColors();
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 0) {
            ImageView imageView = this.f;
            rs4.d(imageView, f);
            imageView.setRotation((1.0f - f) * 90.0f);
        } else if (i == 1) {
            rs4.d(this.e, f);
        } else if (i == 2) {
            c();
        }
    }

    public final void a(r7 r7Var) {
        this.h.addView(r7Var);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.d6));
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.i6));
        hashSet.add(Integer.valueOf(xtb.Pi));
    }

    public final void b() {
        boolean z;
        j63 j63Var;
        if (!this.n && this.r.length() <= 0) {
            z = false;
        } else {
            z = true;
        }
        long j = this.F;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        cn0 cn0Var = this.a;
        if (i > 0 && z != cn0Var.f) {
            if (z) {
                j = 380;
            }
            cn0Var.d = j;
            ua4 ua4Var = cn0Var.h;
            if (ua4Var != null) {
                ua4Var.d = j;
            }
            if (z) {
                j63Var = j63.h;
            } else {
                j63Var = j63.g;
            }
            cn0Var.c = j63Var;
            if (ua4Var != null) {
                ua4Var.c = j63Var;
            }
        }
        cn0Var.a(z, true);
    }

    public final void c() {
        int max = Math.max(ol.M(6.0f) + ((int) this.c.f), ol.M(48.0f));
        int measuredWidth = this.h.getMeasuredWidth() + ol.M(48.0f);
        if (!pf6.a0) {
            measuredWidth = max;
            max = measuredWidth;
        }
        Rect rect = ol.Q;
        l7 l7Var = this.r;
        rect.set(measuredWidth, 0, l7Var.getMeasuredWidth() - max, l7Var.getMeasuredHeight());
        l7Var.setClipBounds(rect);
        l7Var.setPadding(measuredWidth, 0, max, 0);
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                if (((kk4) arrayList.get(i)).h) {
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
        gm0 gm0Var = this.s;
        if (gm0Var != null) {
            gm0Var.setBounds(getPaddingLeft() - ol.M(4.0f), getPaddingTop() - ol.M(4.0f), ol.M(4.0f) + (getWidth() - getPaddingRight()), ol.M(4.0f) + (getHeight() - getPaddingBottom()));
            this.s.draw(canvas);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final boolean e() {
        ArrayList arrayList = this.H;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((kk4) arrayList.get(i)).h) {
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
        ArrayList arrayList = this.H;
        boolean isEmpty = arrayList.isEmpty();
        this.b.a(isEmpty, true);
        ArrayList arrayList2 = new ArrayList(arrayList);
        TransitionSet transitionSet = new TransitionSet();
        ChangeBounds changeBounds = new ChangeBounds();
        changeBounds.setDuration(150L);
        transitionSet.addTransition(new h7((byte) 1).setDuration(150L)).addTransition(changeBounds);
        transitionSet.setOrdering(0);
        transitionSet.setInterpolator((TimeInterpolator) j63.g);
        transitionSet.addListener((Transition.TransitionListener) new i7(this, (byte) 1));
        lub lubVar = this.I;
        TransitionManager.beginDelayedTransition(lubVar, transitionSet);
        int i3 = 0;
        while (i3 < lubVar.getChildCount()) {
            if (!arrayList2.remove(((q7) lubVar.getChildAt(i3)).getFilter())) {
                lubVar.removeViewAt(i3);
                i3--;
            }
            i3++;
        }
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            kk4 kk4Var = (kk4) arrayList2.get(i4);
            kk4Var.getClass();
            q7 q7Var = new q7(getContext(), this.d);
            q7Var.r = true;
            q7Var.updateColors();
            q7Var.setData(kk4Var);
            q7Var.setOnClickListener(new ig3(this, q7Var, (byte) 14));
            boolean z2 = pf6.a0;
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
            lubVar.addView(q7Var, tye.t(-2, -1, 0, i, 0, i2, 0));
        }
        for (int i5 = 0; i5 < lubVar.getChildCount(); i5++) {
            q7 q7Var2 = (q7) lubVar.getChildAt(i5);
            if (i5 == this.K) {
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
        lubVar.setTag(num);
    }

    public final void g(kk4 kk4Var) {
        yk3 yk3Var;
        if (kk4Var.h) {
            ArrayList arrayList = this.H;
            arrayList.remove(kk4Var);
            int i = this.K;
            if (i < 0 || i > arrayList.size() - 1) {
                this.K = arrayList.size() - 1;
            }
            f();
            it4 it4Var = this.J;
            if (it4Var != null && (yk3Var = ((vk3) it4Var).a.D0) != null) {
                yk3Var.Q(false);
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
        gm0 gm0Var = this.s;
        boolean z2 = true;
        if (gm0Var != null && gm0Var.c != i2) {
            gm0Var.setAlpha(i2);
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
        this.F = j;
    }

    public void setCloseButtonOnClickListener(Runnable runnable) {
        this.E = runnable;
    }

    public void setCloseButtonVisible(boolean z) {
        this.n = z;
        b();
    }

    public void setSearchFiltersListener(it4 it4Var) {
        this.J = it4Var;
    }

    public void setupBlurredBackground(gm0 gm0Var) {
        op8.r(gm0Var, ol.M(20.0f), 4.0f);
        this.s = gm0Var;
    }

    @Override
    public final void updateColors() {
        boolean o;
        float f;
        int p1;
        Drawable b0;
        stb stbVar = this.d;
        if (stbVar != null) {
            o = stbVar.b();
        } else {
            o = xtb.I.o();
        }
        if (this.x) {
            b0 = xtb.d0(ol.M(20.0f), xtb.v0(xtb.d6, stbVar));
        } else {
            int M = ol.M(20.0f);
            if (this.y) {
                p1 = xtb.v0(xtb.d6, stbVar);
            } else {
                int i = xtb.G6;
                if (o) {
                    f = 0.07f;
                } else {
                    f = 0.05f;
                }
                p1 = xtb.p1(f, xtb.v0(i, stbVar));
            }
            b0 = xtb.b0(M, p1);
        }
        this.w = b0;
        int i2 = xtb.G6;
        int p12 = xtb.p1(0.6f, xtb.v0(i2, stbVar));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.e.setColorFilter(p12, mode);
        int p13 = xtb.p1(0.6f, xtb.v0(i2, stbVar));
        ImageView imageView = this.f;
        imageView.setColorFilter(p13, mode);
        imageView.setBackground(xtb.f0(xtb.v0(xtb.i6, stbVar), 1, ol.M(17.0f)));
        int p14 = xtb.p1(0.5f, xtb.v0(i2, stbVar));
        l7 l7Var = this.r;
        l7Var.setHintTextColor(p14);
        l7Var.setTextColor(xtb.v0(i2, stbVar));
        l7Var.setCursorColor(xtb.v0(xtb.Pi, stbVar));
        gm0 gm0Var = this.s;
        if (gm0Var != null) {
            gm0Var.updateColors();
        }
        LinearLayout linearLayout = this.h;
        int childCount = linearLayout.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = linearLayout.getChildAt(i3);
            if (childAt instanceof r7) {
                r7 r7Var = (r7) childAt;
                if (r7Var.getIconView() != null) {
                    r7Var.getIconView().setColorFilter(xtb.p1(0.6f, xtb.v0(xtb.G6, stbVar)), PorterDuff.Mode.MULTIPLY);
                }
                childAt.setBackground(xtb.f0(xtb.v0(xtb.i6, stbVar), 1, ol.M(17.0f)));
            }
        }
        lub lubVar = this.I;
        int childCount2 = lubVar.getChildCount();
        for (int i4 = 0; i4 < childCount2; i4++) {
            if (lubVar.getChildAt(i4) instanceof q7) {
                ((q7) lubVar.getChildAt(i4)).updateColors();
            }
        }
        invalidate();
    }

    @Override
    public final void G(float f, int i) {
    }
}
