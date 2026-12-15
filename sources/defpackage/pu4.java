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
public class pu4 extends FrameLayout implements qb4, zxb {
    public Runnable E;
    public long F;
    public final qo G;
    public final ArrayList H;
    public final uyb I;
    public ou4 J;
    public int K;
    public final on0 a;
    public final on0 b;
    public final rb4 c;
    public final cyb d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout h;
    public boolean n;
    public final n7 r;
    public rm0 s;
    public Drawable w;
    public boolean x;
    public boolean y;

    public pu4(Context context, cyb cybVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        f73 f73Var = f73.h;
        this.a = new on0(0, this, f73Var, 380L, false);
        this.b = new on0(1, this, f73Var, 380L, true);
        this.c = new rb4(2, this, vo.a, 280L);
        this.F = -1L;
        this.G = new qo((int[]) null);
        this.H = new ArrayList();
        this.d = cybVar;
        n7 n7Var = new n7((byte) 3, context, this);
        this.r = n7Var;
        n7Var.setTextSize(1, 15.0f);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | 176);
        n7Var.setSingleLine(true);
        n7Var.setBackground(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setPadding(bm.M(48.0f), 0, bm.M(48.0f), 0);
        n7Var.setClipToPadding(true);
        n7Var.setImeOptions(268435459);
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        n7Var.setGravity(i | 16);
        n7Var.addTextChangedListener(new d7(this, (byte) 23));
        if (Build.VERSION.SDK_INT >= 35) {
            n7Var.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        addView(n7Var, l3f.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232531);
        if (ki6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(imageView, l3f.d(24, 24.0f, i2 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        if (ki6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(linearLayout, l3f.d(-2, -1.0f, i3 | 16, 32.0f, 0.0f, 32.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231992);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new vh3(this, (byte) 21));
        if (ki6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView2, l3f.d(24, 24.0f, i4 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        uyb uybVar = new uyb((byte) 7, getContext(), this);
        this.I = uybVar;
        uybVar.setOrientation(0);
        uybVar.setVisibility(0);
        addView(uybVar, l3f.d(-2, 32.0f, (ki6.a0 ? 5 : 3) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        setWillNotDraw(false);
        c();
        updateColors();
    }

    public final void a(t7 t7Var) {
        this.h.addView(t7Var);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.X5));
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.c6));
        hashSet.add(Integer.valueOf(gyb.Hi));
    }

    public final void b() {
        boolean z;
        f73 f73Var;
        if (!this.n && this.r.length() <= 0) {
            z = false;
        } else {
            z = true;
        }
        long j = this.F;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        on0 on0Var = this.a;
        if (i > 0 && z != on0Var.f) {
            if (z) {
                j = 380;
            }
            on0Var.d = j;
            rb4 rb4Var = on0Var.h;
            if (rb4Var != null) {
                rb4Var.d = j;
            }
            if (z) {
                f73Var = f73.h;
            } else {
                f73Var = f73.g;
            }
            on0Var.c = f73Var;
            if (rb4Var != null) {
                rb4Var.c = f73Var;
            }
        }
        on0Var.a(z, true);
    }

    public final void c() {
        int max = Math.max(bm.M(6.0f) + ((int) this.c.f), bm.M(48.0f));
        int measuredWidth = this.h.getMeasuredWidth() + bm.M(48.0f);
        if (!ki6.a0) {
            measuredWidth = max;
            max = measuredWidth;
        }
        Rect rect = bm.Q;
        n7 n7Var = this.r;
        rect.set(measuredWidth, 0, n7Var.getMeasuredWidth() - max, n7Var.getMeasuredHeight());
        n7Var.setClipBounds(rect);
        n7Var.setPadding(measuredWidth, 0, max, 0);
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                if (((ql4) arrayList.get(i)).h) {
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
        rm0 rm0Var = this.s;
        if (rm0Var != null) {
            rm0Var.setBounds(getPaddingLeft() - bm.M(4.0f), getPaddingTop() - bm.M(4.0f), bm.M(4.0f) + (getWidth() - getPaddingRight()), bm.M(4.0f) + (getHeight() - getPaddingBottom()));
            this.s.draw(canvas);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final boolean e() {
        ArrayList arrayList = this.H;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((ql4) arrayList.get(i)).h) {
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
        transitionSet.addTransition(new j7((byte) 1).setDuration(150L)).addTransition(changeBounds);
        transitionSet.setOrdering(0);
        transitionSet.setInterpolator((TimeInterpolator) f73.g);
        transitionSet.addListener((Transition.TransitionListener) new k7(this, (byte) 1));
        uyb uybVar = this.I;
        TransitionManager.beginDelayedTransition(uybVar, transitionSet);
        int i3 = 0;
        while (i3 < uybVar.getChildCount()) {
            if (!arrayList2.remove(((s7) uybVar.getChildAt(i3)).getFilter())) {
                uybVar.removeViewAt(i3);
                i3--;
            }
            i3++;
        }
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ql4 ql4Var = (ql4) arrayList2.get(i4);
            ql4Var.getClass();
            s7 s7Var = new s7(getContext(), this.d);
            s7Var.r = true;
            s7Var.updateColors();
            s7Var.setData(ql4Var);
            s7Var.setOnClickListener(new eh3(this, s7Var, (byte) 15));
            boolean z2 = ki6.a0;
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
            uybVar.addView(s7Var, l3f.t(-2, -1, 0, i, 0, i2, 0));
        }
        for (int i5 = 0; i5 < uybVar.getChildCount(); i5++) {
            s7 s7Var2 = (s7) uybVar.getChildAt(i5);
            if (i5 == this.K) {
                z = true;
            } else {
                z = false;
            }
            s7Var2.setExpanded(z);
        }
        if (!isEmpty) {
            num = 1;
        } else {
            num = null;
        }
        uybVar.setTag(num);
    }

    public final void g(ql4 ql4Var) {
        vl3 vl3Var;
        if (ql4Var.h) {
            ArrayList arrayList = this.H;
            arrayList.remove(ql4Var);
            int i = this.K;
            if (i < 0 || i > arrayList.size() - 1) {
                this.K = arrayList.size() - 1;
            }
            f();
            ou4 ou4Var = this.J;
            if (ou4Var != null && (vl3Var = ((sl3) ou4Var).a.D0) != null) {
                vl3Var.R(false);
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
        rm0 rm0Var = this.s;
        boolean z2 = true;
        if (rm0Var != null && rm0Var.c != i2) {
            rm0Var.setAlpha(i2);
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

    public void setSearchFiltersListener(ou4 ou4Var) {
        this.J = ou4Var;
    }

    public void setupBlurredBackground(rm0 rm0Var) {
        ft8.s(rm0Var, bm.M(20.0f), 4.0f);
        this.s = rm0Var;
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        if (i == 0) {
            ImageView imageView = this.f;
            wt4.d(imageView, f);
            imageView.setRotation((1.0f - f) * 90.0f);
        } else if (i == 1) {
            wt4.d(this.e, f);
        } else if (i == 2) {
            c();
        }
    }

    @Override
    public final void updateColors() {
        boolean o;
        float f;
        int p1;
        Drawable Y;
        cyb cybVar = this.d;
        if (cybVar != null) {
            o = cybVar.a();
        } else {
            o = gyb.I.o();
        }
        if (this.x) {
            Y = gyb.a0(bm.M(20.0f), gyb.u0(gyb.X5, cybVar));
        } else {
            int M = bm.M(20.0f);
            if (this.y) {
                p1 = gyb.u0(gyb.X5, cybVar);
            } else {
                int i = gyb.A6;
                if (o) {
                    f = 0.07f;
                } else {
                    f = 0.05f;
                }
                p1 = gyb.p1(f, gyb.u0(i, cybVar));
            }
            Y = gyb.Y(M, p1);
        }
        this.w = Y;
        int i2 = gyb.A6;
        int p12 = gyb.p1(0.6f, gyb.u0(i2, cybVar));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.e.setColorFilter(p12, mode);
        int p13 = gyb.p1(0.6f, gyb.u0(i2, cybVar));
        ImageView imageView = this.f;
        imageView.setColorFilter(p13, mode);
        imageView.setBackground(gyb.c0(gyb.u0(gyb.c6, cybVar), 1, bm.M(17.0f)));
        int p14 = gyb.p1(0.5f, gyb.u0(i2, cybVar));
        n7 n7Var = this.r;
        n7Var.setHintTextColor(p14);
        n7Var.setTextColor(gyb.u0(i2, cybVar));
        n7Var.setCursorColor(gyb.u0(gyb.Hi, cybVar));
        rm0 rm0Var = this.s;
        if (rm0Var != null) {
            rm0Var.updateColors();
        }
        LinearLayout linearLayout = this.h;
        int childCount = linearLayout.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = linearLayout.getChildAt(i3);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                if (t7Var.getIconView() != null) {
                    t7Var.getIconView().setColorFilter(gyb.p1(0.6f, gyb.u0(gyb.A6, cybVar)), PorterDuff.Mode.MULTIPLY);
                }
                childAt.setBackground(gyb.c0(gyb.u0(gyb.c6, cybVar), 1, bm.M(17.0f)));
            }
        }
        uyb uybVar = this.I;
        int childCount2 = uybVar.getChildCount();
        for (int i4 = 0; i4 < childCount2; i4++) {
            if (uybVar.getChildAt(i4) instanceof s7) {
                ((s7) uybVar.getChildAt(i4)).updateColors();
            }
        }
        invalidate();
    }

    @Override
    public final void E(float f, int i) {
    }
}
