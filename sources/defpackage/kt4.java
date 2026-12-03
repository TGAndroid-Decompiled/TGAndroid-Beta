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
public class kt4 extends FrameLayout implements ta4, ptb {
    public Runnable E;
    public long F;
    public final co G;
    public final ArrayList H;
    public final kub I;
    public jt4 J;
    public int K;
    public final dn0 a;
    public final dn0 b;
    public final ua4 c;
    public final stb d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout h;
    public boolean n;
    public final l7 r;
    public hm0 s;
    public Drawable w;
    public boolean x;
    public boolean y;

    public kt4(Context context, stb stbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        k63 k63Var = k63.h;
        this.a = new dn0(0, this, k63Var, 380L, false);
        this.b = new dn0(1, this, k63Var, 380L, true);
        this.c = new ua4(2, this, io.a, 280L);
        this.F = -1L;
        this.G = new co((int[]) null);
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
        l7Var.setPadding(pl.M(48.0f), 0, pl.M(48.0f), 0);
        l7Var.setClipToPadding(true);
        l7Var.setImeOptions(268435459);
        if (qf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        l7Var.setGravity(i | 16);
        l7Var.addTextChangedListener(new b7(this, (byte) 24));
        if (Build.VERSION.SDK_INT >= 35) {
            l7Var.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        addView(l7Var, sye.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232525);
        if (qf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(imageView, sye.d(24, 24.0f, i2 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        if (qf6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(linearLayout, sye.d(-2, -1.0f, i3 | 16, 32.0f, 0.0f, 32.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231990);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new lj3(this, (byte) 20));
        if (qf6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView2, sye.d(24, 24.0f, i4 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        kub kubVar = new kub((byte) 7, getContext(), this);
        this.I = kubVar;
        kubVar.setOrientation(0);
        kubVar.setVisibility(0);
        addView(kubVar, sye.d(-2, 32.0f, (qf6.a0 ? 5 : 3) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        setWillNotDraw(false);
        c();
        updateColors();
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 0) {
            ImageView imageView = this.f;
            ss4.d(imageView, f);
            imageView.setRotation((1.0f - f) * 90.0f);
        } else if (i == 1) {
            ss4.d(this.e, f);
        } else if (i == 2) {
            c();
        }
    }

    public final void a(r7 r7Var) {
        this.h.addView(r7Var);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.d6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.Pi));
    }

    public final void b() {
        boolean z;
        k63 k63Var;
        if (!this.n && this.r.length() <= 0) {
            z = false;
        } else {
            z = true;
        }
        long j = this.F;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        dn0 dn0Var = this.a;
        if (i > 0 && z != dn0Var.f) {
            if (z) {
                j = 380;
            }
            dn0Var.d = j;
            ua4 ua4Var = dn0Var.h;
            if (ua4Var != null) {
                ua4Var.d = j;
            }
            if (z) {
                k63Var = k63.h;
            } else {
                k63Var = k63.g;
            }
            dn0Var.c = k63Var;
            if (ua4Var != null) {
                ua4Var.c = k63Var;
            }
        }
        dn0Var.a(z, true);
    }

    public final void c() {
        int max = Math.max(pl.M(6.0f) + ((int) this.c.f), pl.M(48.0f));
        int measuredWidth = this.h.getMeasuredWidth() + pl.M(48.0f);
        if (!qf6.a0) {
            measuredWidth = max;
            max = measuredWidth;
        }
        Rect rect = pl.Q;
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
        hm0 hm0Var = this.s;
        if (hm0Var != null) {
            hm0Var.setBounds(getPaddingLeft() - pl.M(4.0f), getPaddingTop() - pl.M(4.0f), pl.M(4.0f) + (getWidth() - getPaddingRight()), pl.M(4.0f) + (getHeight() - getPaddingBottom()));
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
        transitionSet.setInterpolator((TimeInterpolator) k63.g);
        transitionSet.addListener((Transition.TransitionListener) new i7(this, (byte) 1));
        kub kubVar = this.I;
        TransitionManager.beginDelayedTransition(kubVar, transitionSet);
        int i3 = 0;
        while (i3 < kubVar.getChildCount()) {
            if (!arrayList2.remove(((q7) kubVar.getChildAt(i3)).getFilter())) {
                kubVar.removeViewAt(i3);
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
            q7Var.setOnClickListener(new jg3(this, q7Var, (byte) 14));
            boolean z2 = qf6.a0;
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
            kubVar.addView(q7Var, sye.t(-2, -1, 0, i, 0, i2, 0));
        }
        for (int i5 = 0; i5 < kubVar.getChildCount(); i5++) {
            q7 q7Var2 = (q7) kubVar.getChildAt(i5);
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
        kubVar.setTag(num);
    }

    public final void g(kk4 kk4Var) {
        zk3 zk3Var;
        if (kk4Var.h) {
            ArrayList arrayList = this.H;
            arrayList.remove(kk4Var);
            int i = this.K;
            if (i < 0 || i > arrayList.size() - 1) {
                this.K = arrayList.size() - 1;
            }
            f();
            jt4 jt4Var = this.J;
            if (jt4Var != null && (zk3Var = ((wk3) jt4Var).a.D0) != null) {
                zk3Var.Q(false);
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
        hm0 hm0Var = this.s;
        boolean z2 = true;
        if (hm0Var != null && hm0Var.c != i2) {
            hm0Var.setAlpha(i2);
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

    public void setSearchFiltersListener(jt4 jt4Var) {
        this.J = jt4Var;
    }

    public void setupBlurredBackground(hm0 hm0Var) {
        op8.r(hm0Var, pl.M(20.0f), 4.0f);
        this.s = hm0Var;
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
            o = wtb.I.o();
        }
        if (this.x) {
            b0 = wtb.d0(pl.M(20.0f), wtb.v0(wtb.d6, stbVar));
        } else {
            int M = pl.M(20.0f);
            if (this.y) {
                p1 = wtb.v0(wtb.d6, stbVar);
            } else {
                int i = wtb.G6;
                if (o) {
                    f = 0.07f;
                } else {
                    f = 0.05f;
                }
                p1 = wtb.p1(f, wtb.v0(i, stbVar));
            }
            b0 = wtb.b0(M, p1);
        }
        this.w = b0;
        int i2 = wtb.G6;
        int p12 = wtb.p1(0.6f, wtb.v0(i2, stbVar));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.e.setColorFilter(p12, mode);
        int p13 = wtb.p1(0.6f, wtb.v0(i2, stbVar));
        ImageView imageView = this.f;
        imageView.setColorFilter(p13, mode);
        imageView.setBackground(wtb.f0(wtb.v0(wtb.i6, stbVar), 1, pl.M(17.0f)));
        int p14 = wtb.p1(0.5f, wtb.v0(i2, stbVar));
        l7 l7Var = this.r;
        l7Var.setHintTextColor(p14);
        l7Var.setTextColor(wtb.v0(i2, stbVar));
        l7Var.setCursorColor(wtb.v0(wtb.Pi, stbVar));
        hm0 hm0Var = this.s;
        if (hm0Var != null) {
            hm0Var.updateColors();
        }
        LinearLayout linearLayout = this.h;
        int childCount = linearLayout.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = linearLayout.getChildAt(i3);
            if (childAt instanceof r7) {
                r7 r7Var = (r7) childAt;
                if (r7Var.getIconView() != null) {
                    r7Var.getIconView().setColorFilter(wtb.p1(0.6f, wtb.v0(wtb.G6, stbVar)), PorterDuff.Mode.MULTIPLY);
                }
                childAt.setBackground(wtb.f0(wtb.v0(wtb.i6, stbVar), 1, pl.M(17.0f)));
            }
        }
        kub kubVar = this.I;
        int childCount2 = kubVar.getChildCount();
        for (int i4 = 0; i4 < childCount2; i4++) {
            if (kubVar.getChildAt(i4) instanceof q7) {
                ((q7) kubVar.getChildAt(i4)).updateColors();
            }
        }
        invalidate();
    }

    @Override
    public final void G(float f, int i) {
    }
}
