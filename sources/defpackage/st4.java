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
public class st4 extends FrameLayout implements sa4, evb {
    public Runnable E;
    public long F;
    public final co G;
    public final ArrayList H;
    public final zvb I;
    public rt4 J;
    public int K;
    public final dn0 a;
    public final dn0 b;
    public final ta4 c;
    public final hvb d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout h;
    public boolean n;
    public final m7 r;
    public hm0 s;
    public Drawable w;
    public boolean x;
    public boolean y;

    public st4(Context context, hvb hvbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        j63 j63Var = j63.h;
        this.a = new dn0(0, this, j63Var, 380L, false);
        this.b = new dn0(1, this, j63Var, 380L, true);
        this.c = new ta4(2, this, io.a, 280L);
        this.F = -1L;
        this.G = new co((int[]) null);
        this.H = new ArrayList();
        this.d = hvbVar;
        m7 m7Var = new m7((byte) 3, context, this);
        this.r = m7Var;
        m7Var.setTextSize(1, 15.0f);
        m7Var.setCursorWidth(1.5f);
        m7Var.setInputType(m7Var.getInputType() | 176);
        m7Var.setSingleLine(true);
        m7Var.setBackground(null);
        m7Var.setVerticalScrollBarEnabled(false);
        m7Var.setHorizontalScrollBarEnabled(false);
        m7Var.setPadding(pl.M(48.0f), 0, pl.M(48.0f), 0);
        m7Var.setClipToPadding(true);
        m7Var.setImeOptions(268435459);
        if (ag6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        m7Var.setGravity(i | 16);
        m7Var.addTextChangedListener(new c7(this, (byte) 24));
        if (Build.VERSION.SDK_INT >= 35) {
            m7Var.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        addView(m7Var, j0f.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232529);
        if (ag6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(imageView, j0f.d(24, 24.0f, i2 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        if (ag6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(linearLayout, j0f.d(-2, -1.0f, i3 | 16, 32.0f, 0.0f, 32.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231990);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new kj3(this, (byte) 20));
        if (ag6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView2, j0f.d(24, 24.0f, i4 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        zvb zvbVar = new zvb((byte) 7, getContext(), this);
        this.I = zvbVar;
        zvbVar.setOrientation(0);
        zvbVar.setVisibility(0);
        addView(zvbVar, j0f.d(-2, 32.0f, (ag6.a0 ? 5 : 3) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        setWillNotDraw(false);
        c();
        updateColors();
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        if (i == 0) {
            ImageView imageView = this.f;
            at4.d(imageView, f);
            imageView.setRotation((1.0f - f) * 90.0f);
        } else if (i == 1) {
            at4.d(this.e, f);
        } else if (i == 2) {
            c();
        }
    }

    public final void a(s7 s7Var) {
        this.h.addView(s7Var);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.d6));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.i6));
        hashSet.add(Integer.valueOf(lvb.Pi));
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
        dn0 dn0Var = this.a;
        if (i > 0 && z != dn0Var.f) {
            if (z) {
                j = 380;
            }
            dn0Var.d = j;
            ta4 ta4Var = dn0Var.h;
            if (ta4Var != null) {
                ta4Var.d = j;
            }
            if (z) {
                j63Var = j63.h;
            } else {
                j63Var = j63.g;
            }
            dn0Var.c = j63Var;
            if (ta4Var != null) {
                ta4Var.c = j63Var;
            }
        }
        dn0Var.a(z, true);
    }

    public final void c() {
        int max = Math.max(pl.M(6.0f) + ((int) this.c.f), pl.M(48.0f));
        int measuredWidth = this.h.getMeasuredWidth() + pl.M(48.0f);
        if (!ag6.a0) {
            measuredWidth = max;
            max = measuredWidth;
        }
        Rect rect = pl.Q;
        m7 m7Var = this.r;
        rect.set(measuredWidth, 0, m7Var.getMeasuredWidth() - max, m7Var.getMeasuredHeight());
        m7Var.setClipBounds(rect);
        m7Var.setPadding(measuredWidth, 0, max, 0);
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                if (((vk4) arrayList.get(i)).h) {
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
                if (((vk4) arrayList.get(i)).h) {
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
        transitionSet.addTransition(new i7((byte) 1).setDuration(150L)).addTransition(changeBounds);
        transitionSet.setOrdering(0);
        transitionSet.setInterpolator((TimeInterpolator) j63.g);
        transitionSet.addListener((Transition.TransitionListener) new j7(this, (byte) 1));
        zvb zvbVar = this.I;
        TransitionManager.beginDelayedTransition(zvbVar, transitionSet);
        int i3 = 0;
        while (i3 < zvbVar.getChildCount()) {
            if (!arrayList2.remove(((r7) zvbVar.getChildAt(i3)).getFilter())) {
                zvbVar.removeViewAt(i3);
                i3--;
            }
            i3++;
        }
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            vk4 vk4Var = (vk4) arrayList2.get(i4);
            vk4Var.getClass();
            r7 r7Var = new r7(getContext(), this.d);
            r7Var.r = true;
            r7Var.updateColors();
            r7Var.setData(vk4Var);
            r7Var.setOnClickListener(new ig3(this, r7Var, (byte) 15));
            boolean z2 = ag6.a0;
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
            zvbVar.addView(r7Var, j0f.t(-2, -1, 0, i, 0, i2, 0));
        }
        for (int i5 = 0; i5 < zvbVar.getChildCount(); i5++) {
            r7 r7Var2 = (r7) zvbVar.getChildAt(i5);
            if (i5 == this.K) {
                z = true;
            } else {
                z = false;
            }
            r7Var2.setExpanded(z);
        }
        if (!isEmpty) {
            num = 1;
        } else {
            num = null;
        }
        zvbVar.setTag(num);
    }

    public final void g(vk4 vk4Var) {
        yk3 yk3Var;
        if (vk4Var.h) {
            ArrayList arrayList = this.H;
            arrayList.remove(vk4Var);
            int i = this.K;
            if (i < 0 || i > arrayList.size() - 1) {
                this.K = arrayList.size() - 1;
            }
            f();
            rt4 rt4Var = this.J;
            if (rt4Var != null && (yk3Var = ((vk3) rt4Var).a.D0) != null) {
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

    public void setSearchFiltersListener(rt4 rt4Var) {
        this.J = rt4Var;
    }

    public void setupBlurredBackground(hm0 hm0Var) {
        xq8.r(hm0Var, pl.M(20.0f), 4.0f);
        this.s = hm0Var;
    }

    @Override
    public final void updateColors() {
        boolean o;
        float f;
        int p1;
        Drawable b0;
        hvb hvbVar = this.d;
        if (hvbVar != null) {
            o = hvbVar.b();
        } else {
            o = lvb.I.o();
        }
        if (this.x) {
            b0 = lvb.d0(pl.M(20.0f), lvb.v0(lvb.d6, hvbVar));
        } else {
            int M = pl.M(20.0f);
            if (this.y) {
                p1 = lvb.v0(lvb.d6, hvbVar);
            } else {
                int i = lvb.G6;
                if (o) {
                    f = 0.07f;
                } else {
                    f = 0.05f;
                }
                p1 = lvb.p1(f, lvb.v0(i, hvbVar));
            }
            b0 = lvb.b0(M, p1);
        }
        this.w = b0;
        int i2 = lvb.G6;
        int p12 = lvb.p1(0.6f, lvb.v0(i2, hvbVar));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.e.setColorFilter(p12, mode);
        int p13 = lvb.p1(0.6f, lvb.v0(i2, hvbVar));
        ImageView imageView = this.f;
        imageView.setColorFilter(p13, mode);
        imageView.setBackground(lvb.f0(lvb.v0(lvb.i6, hvbVar), 1, pl.M(17.0f)));
        int p14 = lvb.p1(0.5f, lvb.v0(i2, hvbVar));
        m7 m7Var = this.r;
        m7Var.setHintTextColor(p14);
        m7Var.setTextColor(lvb.v0(i2, hvbVar));
        m7Var.setCursorColor(lvb.v0(lvb.Pi, hvbVar));
        hm0 hm0Var = this.s;
        if (hm0Var != null) {
            hm0Var.updateColors();
        }
        LinearLayout linearLayout = this.h;
        int childCount = linearLayout.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = linearLayout.getChildAt(i3);
            if (childAt instanceof s7) {
                s7 s7Var = (s7) childAt;
                if (s7Var.getIconView() != null) {
                    s7Var.getIconView().setColorFilter(lvb.p1(0.6f, lvb.v0(lvb.G6, hvbVar)), PorterDuff.Mode.MULTIPLY);
                }
                childAt.setBackground(lvb.f0(lvb.v0(lvb.i6, hvbVar), 1, pl.M(17.0f)));
            }
        }
        zvb zvbVar = this.I;
        int childCount2 = zvbVar.getChildCount();
        for (int i4 = 0; i4 < childCount2; i4++) {
            if (zvbVar.getChildAt(i4) instanceof r7) {
                ((r7) zvbVar.getChildAt(i4)).updateColors();
            }
        }
        invalidate();
    }

    @Override
    public final void J(float f, int i) {
    }
}
