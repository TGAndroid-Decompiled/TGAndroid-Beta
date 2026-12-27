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
public class iz4 extends FrameLayout implements ag4, hrd {
    public Runnable H;
    public long I;
    public final pp J;
    public final ArrayList K;
    public final csd L;
    public hz4 M;
    public int N;
    public final bp0 a;
    public final bp0 b;
    public final bg4 c;
    public final krd d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout h;
    public boolean n;
    public final n7 r;
    public eo0 s;
    public Drawable w;
    public boolean x;
    public boolean y;

    public iz4(Context context, krd krdVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        d93 d93Var = d93.h;
        this.a = new bp0(0, this, d93Var, 380L, false);
        this.b = new bp0(1, this, d93Var, 380L, true);
        this.c = new bg4(2, this, up.a, 280L);
        this.I = -1L;
        this.J = new pp((int[]) null);
        this.K = new ArrayList();
        this.d = krdVar;
        n7 n7Var = new n7((byte) 3, context, this);
        this.r = n7Var;
        n7Var.setTextSize(1, 15.0f);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | 176);
        n7Var.setSingleLine(true);
        n7Var.setBackground(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setPadding(an.M(48.0f), 0, an.M(48.0f), 0);
        n7Var.setClipToPadding(true);
        n7Var.setImeOptions(268435459);
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        n7Var.setGravity(i | 16);
        n7Var.addTextChangedListener(new d7(this, (byte) 24));
        if (Build.VERSION.SDK_INT >= 35) {
            n7Var.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        addView(n7Var, tzg.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232536);
        if (qo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(imageView, tzg.d(24, 24.0f, i2 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        if (qo6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(linearLayout, tzg.d(-2, -1.0f, i3 | 16, 32.0f, 0.0f, 32.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231997);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new pk3(this, (byte) 22));
        if (qo6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView2, tzg.d(24, 24.0f, i4 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        csd csdVar = new csd((byte) 7, getContext(), this);
        this.L = csdVar;
        csdVar.setOrientation(0);
        csdVar.setVisibility(0);
        addView(csdVar, tzg.d(-2, 32.0f, (qo6.a0 ? 5 : 3) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        setWillNotDraw(false);
        c();
        updateColors();
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        if (i == 0) {
            ImageView imageView = this.f;
            qy4.d(imageView, f);
            imageView.setRotation((1.0f - f) * 90.0f);
        } else if (i == 1) {
            qy4.d(this.e, f);
        } else if (i == 2) {
            c();
        }
    }

    public final void a(t7 t7Var) {
        this.h.addView(t7Var);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.X5));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.Hi));
    }

    public final void b() {
        boolean z;
        d93 d93Var;
        if (!this.n && this.r.length() <= 0) {
            z = false;
        } else {
            z = true;
        }
        long j = this.I;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        bp0 bp0Var = this.a;
        if (i > 0 && z != bp0Var.f) {
            if (z) {
                j = 380;
            }
            bp0Var.d = j;
            bg4 bg4Var = bp0Var.h;
            if (bg4Var != null) {
                bg4Var.d = j;
            }
            if (z) {
                d93Var = d93.h;
            } else {
                d93Var = d93.g;
            }
            bp0Var.c = d93Var;
            if (bg4Var != null) {
                bg4Var.c = d93Var;
            }
        }
        bp0Var.a(z, true);
    }

    public final void c() {
        int max = Math.max(an.M(6.0f) + ((int) this.c.f), an.M(48.0f));
        int measuredWidth = this.h.getMeasuredWidth() + an.M(48.0f);
        if (!qo6.a0) {
            measuredWidth = max;
            max = measuredWidth;
        }
        Rect rect = an.Q;
        n7 n7Var = this.r;
        rect.set(measuredWidth, 0, n7Var.getMeasuredWidth() - max, n7Var.getMeasuredHeight());
        n7Var.setClipBounds(rect);
        n7Var.setPadding(measuredWidth, 0, max, 0);
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i < arrayList.size()) {
                if (((eq4) arrayList.get(i)).h) {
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
        eo0 eo0Var = this.s;
        if (eo0Var != null) {
            eo0Var.setBounds(getPaddingLeft() - an.M(4.0f), getPaddingTop() - an.M(4.0f), an.M(4.0f) + (getWidth() - getPaddingRight()), an.M(4.0f) + (getHeight() - getPaddingBottom()));
            this.s.draw(canvas);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final boolean e() {
        ArrayList arrayList = this.K;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((eq4) arrayList.get(i)).h) {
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
        transitionSet.addTransition(new j7((byte) 1).setDuration(150L)).addTransition(changeBounds);
        transitionSet.setOrdering(0);
        transitionSet.setInterpolator((TimeInterpolator) d93.g);
        transitionSet.addListener((Transition.TransitionListener) new k7(this, (byte) 1));
        csd csdVar = this.L;
        TransitionManager.beginDelayedTransition(csdVar, transitionSet);
        int i3 = 0;
        while (i3 < csdVar.getChildCount()) {
            if (!arrayList2.remove(((s7) csdVar.getChildAt(i3)).getFilter())) {
                csdVar.removeViewAt(i3);
                i3--;
            }
            i3++;
        }
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            eq4 eq4Var = (eq4) arrayList2.get(i4);
            eq4Var.getClass();
            s7 s7Var = new s7(getContext(), this.d);
            s7Var.r = true;
            s7Var.updateColors();
            s7Var.setData(eq4Var);
            s7Var.setOnClickListener(new qk3(this, s7Var, (byte) 15));
            boolean z2 = qo6.a0;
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
            csdVar.addView(s7Var, tzg.t(-2, -1, 0, i, 0, i2, 0));
        }
        for (int i5 = 0; i5 < csdVar.getChildCount(); i5++) {
            s7 s7Var2 = (s7) csdVar.getChildAt(i5);
            if (i5 == this.N) {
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
        csdVar.setTag(num);
    }

    public final void g(eq4 eq4Var) {
        gp3 gp3Var;
        if (eq4Var.h) {
            ArrayList arrayList = this.K;
            arrayList.remove(eq4Var);
            int i = this.N;
            if (i < 0 || i > arrayList.size() - 1) {
                this.N = arrayList.size() - 1;
            }
            f();
            hz4 hz4Var = this.M;
            if (hz4Var != null && (gp3Var = ((dp3) hz4Var).a.G0) != null) {
                gp3Var.R(false);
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
        eo0 eo0Var = this.s;
        boolean z2 = true;
        if (eo0Var != null && eo0Var.c != i2) {
            eo0Var.setAlpha(i2);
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

    public void setSearchFiltersListener(hz4 hz4Var) {
        this.M = hz4Var;
    }

    public void setupBlurredBackground(eo0 eo0Var) {
        g19.s(eo0Var, an.M(20.0f), 4.0f);
        this.s = eo0Var;
    }

    @Override
    public final void updateColors() {
        boolean o;
        float f;
        int q1;
        Drawable Z;
        krd krdVar = this.d;
        if (krdVar != null) {
            o = krdVar.a();
        } else {
            o = ord.I.o();
        }
        if (this.x) {
            Z = ord.b0(an.M(20.0f), ord.u0(ord.X5, krdVar));
        } else {
            int M = an.M(20.0f);
            if (this.y) {
                q1 = ord.u0(ord.X5, krdVar);
            } else {
                int i = ord.A6;
                if (o) {
                    f = 0.07f;
                } else {
                    f = 0.05f;
                }
                q1 = ord.q1(f, ord.u0(i, krdVar));
            }
            Z = ord.Z(M, q1);
        }
        this.w = Z;
        int i2 = ord.A6;
        int q12 = ord.q1(0.6f, ord.u0(i2, krdVar));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.e.setColorFilter(q12, mode);
        int q13 = ord.q1(0.6f, ord.u0(i2, krdVar));
        ImageView imageView = this.f;
        imageView.setColorFilter(q13, mode);
        imageView.setBackground(ord.d0(ord.u0(ord.c6, krdVar), 1, an.M(17.0f)));
        int q14 = ord.q1(0.5f, ord.u0(i2, krdVar));
        n7 n7Var = this.r;
        n7Var.setHintTextColor(q14);
        n7Var.setTextColor(ord.u0(i2, krdVar));
        n7Var.setCursorColor(ord.u0(ord.Hi, krdVar));
        eo0 eo0Var = this.s;
        if (eo0Var != null) {
            eo0Var.updateColors();
        }
        LinearLayout linearLayout = this.h;
        int childCount = linearLayout.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = linearLayout.getChildAt(i3);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                if (t7Var.getIconView() != null) {
                    t7Var.getIconView().setColorFilter(ord.q1(0.6f, ord.u0(ord.A6, krdVar)), PorterDuff.Mode.MULTIPLY);
                }
                childAt.setBackground(ord.d0(ord.u0(ord.c6, krdVar), 1, an.M(17.0f)));
            }
        }
        csd csdVar = this.L;
        int childCount2 = csdVar.getChildCount();
        for (int i4 = 0; i4 < childCount2; i4++) {
            if (csdVar.getChildAt(i4) instanceof s7) {
                ((s7) csdVar.getChildAt(i4)).updateColors();
            }
        }
        invalidate();
    }

    @Override
    public final void e0(float f, int i) {
    }
}
