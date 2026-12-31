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
public class vs4 extends FrameLayout implements ka4, tue {
    public Runnable H;
    public long I;
    public final ep J;
    public final ArrayList K;
    public final nve L;
    public us4 M;
    public int N;
    public final zn0 a;
    public final zn0 b;
    public final la4 c;
    public final wue d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout h;
    public boolean n;
    public final n7 r;
    public cn0 s;
    public Drawable w;
    public boolean x;
    public boolean y;

    public vs4(Context context, wue wueVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        t43 t43Var = t43.h;
        this.a = new zn0(0, this, t43Var, 380L, false);
        this.b = new zn0(1, this, t43Var, 380L, true);
        this.c = new la4(2, this, jp.a, 280L);
        this.I = -1L;
        this.J = new ep((int[]) null);
        this.K = new ArrayList();
        this.d = wueVar;
        n7 n7Var = new n7((byte) 3, context, this);
        this.r = n7Var;
        n7Var.setTextSize(1, 15.0f);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | 176);
        n7Var.setSingleLine(true);
        n7Var.setBackground(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setPadding(pm.M(48.0f), 0, pm.M(48.0f), 0);
        n7Var.setClipToPadding(true);
        n7Var.setImeOptions(268435459);
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        n7Var.setGravity(i | 16);
        n7Var.addTextChangedListener(new u(this, (byte) 29));
        if (Build.VERSION.SDK_INT >= 35) {
            n7Var.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        addView(n7Var, g2i.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232536);
        if (rf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(imageView, g2i.d(24, 24.0f, i2 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        if (rf6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(linearLayout, g2i.d(-2, -1.0f, i3 | 16, 32.0f, 0.0f, 32.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231997);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new dg3(this, (byte) 22));
        if (rf6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView2, g2i.d(24, 24.0f, i4 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        nve nveVar = new nve((byte) 8, getContext(), this);
        this.L = nveVar;
        nveVar.setOrientation(0);
        nveVar.setVisibility(0);
        addView(nveVar, g2i.d(-2, 32.0f, (rf6.a0 ? 5 : 3) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        setWillNotDraw(false);
        c();
        updateColors();
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        if (i == 0) {
            ImageView imageView = this.f;
            ds4.d(imageView, f);
            imageView.setRotation((1.0f - f) * 90.0f);
        } else if (i == 1) {
            ds4.d(this.e, f);
        } else if (i == 2) {
            c();
        }
    }

    public final void a(t7 t7Var) {
        this.h.addView(t7Var);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.X5));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.Hi));
    }

    public final void b() {
        boolean z;
        t43 t43Var;
        if (!this.n && this.r.length() <= 0) {
            z = false;
        } else {
            z = true;
        }
        long j = this.I;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        zn0 zn0Var = this.a;
        if (i > 0 && z != zn0Var.f) {
            if (z) {
                j = 380;
            }
            zn0Var.d = j;
            la4 la4Var = zn0Var.h;
            if (la4Var != null) {
                la4Var.d = j;
            }
            if (z) {
                t43Var = t43.h;
            } else {
                t43Var = t43.g;
            }
            zn0Var.c = t43Var;
            if (la4Var != null) {
                la4Var.c = t43Var;
            }
        }
        zn0Var.a(z, true);
    }

    public final void c() {
        int max = Math.max(pm.M(6.0f) + ((int) this.c.f), pm.M(48.0f));
        int measuredWidth = this.h.getMeasuredWidth() + pm.M(48.0f);
        if (!rf6.a0) {
            measuredWidth = max;
            max = measuredWidth;
        }
        Rect rect = pm.Q;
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
                if (((yj4) arrayList.get(i)).h) {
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
        cn0 cn0Var = this.s;
        if (cn0Var != null) {
            cn0Var.setBounds(getPaddingLeft() - pm.M(4.0f), getPaddingTop() - pm.M(4.0f), pm.M(4.0f) + (getWidth() - getPaddingRight()), pm.M(4.0f) + (getHeight() - getPaddingBottom()));
            this.s.draw(canvas);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final boolean e() {
        ArrayList arrayList = this.K;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((yj4) arrayList.get(i)).h) {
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
        transitionSet.setInterpolator((TimeInterpolator) t43.g);
        transitionSet.addListener((Transition.TransitionListener) new k7(this, (byte) 1));
        nve nveVar = this.L;
        TransitionManager.beginDelayedTransition(nveVar, transitionSet);
        int i3 = 0;
        while (i3 < nveVar.getChildCount()) {
            if (!arrayList2.remove(((s7) nveVar.getChildAt(i3)).getFilter())) {
                nveVar.removeViewAt(i3);
                i3--;
            }
            i3++;
        }
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            yj4 yj4Var = (yj4) arrayList2.get(i4);
            yj4Var.getClass();
            s7 s7Var = new s7(getContext(), this.d);
            s7Var.r = true;
            s7Var.updateColors();
            s7Var.setData(yj4Var);
            s7Var.setOnClickListener(new ug3(this, s7Var, (byte) 14));
            boolean z2 = rf6.a0;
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
            nveVar.addView(s7Var, g2i.t(-2, -1, 0, i, 0, i2, 0));
        }
        for (int i5 = 0; i5 < nveVar.getChildCount(); i5++) {
            s7 s7Var2 = (s7) nveVar.getChildAt(i5);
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
        nveVar.setTag(num);
    }

    public final void g(yj4 yj4Var) {
        sk3 sk3Var;
        if (yj4Var.h) {
            ArrayList arrayList = this.K;
            arrayList.remove(yj4Var);
            int i = this.N;
            if (i < 0 || i > arrayList.size() - 1) {
                this.N = arrayList.size() - 1;
            }
            f();
            us4 us4Var = this.M;
            if (us4Var != null && (sk3Var = ((rk3) us4Var).a.G0) != null) {
                sk3Var.Q(false);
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
        cn0 cn0Var = this.s;
        boolean z2 = true;
        if (cn0Var != null && cn0Var.c != i2) {
            cn0Var.setAlpha(i2);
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

    public void setSearchFiltersListener(us4 us4Var) {
        this.M = us4Var;
    }

    public void setupBlurredBackground(cn0 cn0Var) {
        qp8.s(cn0Var, pm.M(20.0f), 4.0f);
        this.s = cn0Var;
    }

    @Override
    public final void updateColors() {
        boolean o;
        float f;
        int q1;
        Drawable Z;
        wue wueVar = this.d;
        if (wueVar != null) {
            o = wueVar.a();
        } else {
            o = ave.I.o();
        }
        if (this.x) {
            Z = ave.b0(pm.M(20.0f), ave.u0(ave.X5, wueVar));
        } else {
            int M = pm.M(20.0f);
            if (this.y) {
                q1 = ave.u0(ave.X5, wueVar);
            } else {
                int i = ave.A6;
                if (o) {
                    f = 0.07f;
                } else {
                    f = 0.05f;
                }
                q1 = ave.q1(f, ave.u0(i, wueVar));
            }
            Z = ave.Z(M, q1);
        }
        this.w = Z;
        int i2 = ave.A6;
        int q12 = ave.q1(0.6f, ave.u0(i2, wueVar));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.e.setColorFilter(q12, mode);
        int q13 = ave.q1(0.6f, ave.u0(i2, wueVar));
        ImageView imageView = this.f;
        imageView.setColorFilter(q13, mode);
        imageView.setBackground(ave.d0(ave.u0(ave.c6, wueVar), 1, pm.M(17.0f)));
        int q14 = ave.q1(0.5f, ave.u0(i2, wueVar));
        n7 n7Var = this.r;
        n7Var.setHintTextColor(q14);
        n7Var.setTextColor(ave.u0(i2, wueVar));
        n7Var.setCursorColor(ave.u0(ave.Hi, wueVar));
        cn0 cn0Var = this.s;
        if (cn0Var != null) {
            cn0Var.updateColors();
        }
        LinearLayout linearLayout = this.h;
        int childCount = linearLayout.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = linearLayout.getChildAt(i3);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                if (t7Var.getIconView() != null) {
                    t7Var.getIconView().setColorFilter(ave.q1(0.6f, ave.u0(ave.A6, wueVar)), PorterDuff.Mode.MULTIPLY);
                }
                childAt.setBackground(ave.d0(ave.u0(ave.c6, wueVar), 1, pm.M(17.0f)));
            }
        }
        nve nveVar = this.L;
        int childCount2 = nveVar.getChildCount();
        for (int i4 = 0; i4 < childCount2; i4++) {
            if (nveVar.getChildAt(i4) instanceof s7) {
                ((s7) nveVar.getChildAt(i4)).updateColors();
            }
        }
        invalidate();
    }

    @Override
    public final void G0(float f, int i) {
    }
}
