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
public class oz4 extends FrameLayout implements hg4, e8c {
    public Runnable H;
    public long I;
    public final rp J;
    public final ArrayList K;
    public final z8c L;
    public nz4 M;
    public int N;
    public final fp0 a;
    public final fp0 b;
    public final ig4 c;
    public final h8c d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout h;
    public boolean n;
    public final n7 r;
    public io0 s;
    public Drawable w;
    public boolean x;
    public boolean y;

    public oz4(Context context, h8c h8cVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        m93 m93Var = m93.h;
        this.a = new fp0(0, this, m93Var, 380L, false);
        this.b = new fp0(1, this, m93Var, 380L, true);
        this.c = new ig4(2, this, wp.a, 280L);
        this.I = -1L;
        this.J = new rp((int[]) null);
        this.K = new ArrayList();
        this.d = h8cVar;
        n7 n7Var = new n7((byte) 3, context, this);
        this.r = n7Var;
        n7Var.setTextSize(1, 15.0f);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | 176);
        n7Var.setSingleLine(true);
        n7Var.setBackground(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setPadding(cn.M(48.0f), 0, cn.M(48.0f), 0);
        n7Var.setClipToPadding(true);
        n7Var.setImeOptions(268435459);
        if (xo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        n7Var.setGravity(i | 16);
        n7Var.addTextChangedListener(new d7(this, (byte) 24));
        if (Build.VERSION.SDK_INT >= 35) {
            n7Var.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        addView(n7Var, mgf.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232536);
        if (xo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(imageView, mgf.d(24, 24.0f, i2 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        if (xo6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(linearLayout, mgf.d(-2, -1.0f, i3 | 16, 32.0f, 0.0f, 32.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231997);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new xk3(this, (byte) 22));
        if (xo6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView2, mgf.d(24, 24.0f, i4 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        z8c z8cVar = new z8c((byte) 7, getContext(), this);
        this.L = z8cVar;
        z8cVar.setOrientation(0);
        z8cVar.setVisibility(0);
        addView(z8cVar, mgf.d(-2, 32.0f, (xo6.a0 ? 5 : 3) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        setWillNotDraw(false);
        c();
        updateColors();
    }

    public final void a(t7 t7Var) {
        this.h.addView(t7Var);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.X5));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.Hi));
    }

    public final void b() {
        boolean z;
        m93 m93Var;
        if (!this.n && this.r.length() <= 0) {
            z = false;
        } else {
            z = true;
        }
        long j = this.I;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        fp0 fp0Var = this.a;
        if (i > 0 && z != fp0Var.f) {
            if (z) {
                j = 380;
            }
            fp0Var.d = j;
            ig4 ig4Var = fp0Var.h;
            if (ig4Var != null) {
                ig4Var.d = j;
            }
            if (z) {
                m93Var = m93.h;
            } else {
                m93Var = m93.g;
            }
            fp0Var.c = m93Var;
            if (ig4Var != null) {
                ig4Var.c = m93Var;
            }
        }
        fp0Var.a(z, true);
    }

    public final void c() {
        int max = Math.max(cn.M(6.0f) + ((int) this.c.f), cn.M(48.0f));
        int measuredWidth = this.h.getMeasuredWidth() + cn.M(48.0f);
        if (!xo6.a0) {
            measuredWidth = max;
            max = measuredWidth;
        }
        Rect rect = cn.Q;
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
                if (((nq4) arrayList.get(i)).h) {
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
        io0 io0Var = this.s;
        if (io0Var != null) {
            io0Var.setBounds(getPaddingLeft() - cn.M(4.0f), getPaddingTop() - cn.M(4.0f), cn.M(4.0f) + (getWidth() - getPaddingRight()), cn.M(4.0f) + (getHeight() - getPaddingBottom()));
            this.s.draw(canvas);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final boolean e() {
        ArrayList arrayList = this.K;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((nq4) arrayList.get(i)).h) {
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
        transitionSet.setInterpolator((TimeInterpolator) m93.g);
        transitionSet.addListener((Transition.TransitionListener) new k7(this, (byte) 1));
        z8c z8cVar = this.L;
        TransitionManager.beginDelayedTransition(z8cVar, transitionSet);
        int i3 = 0;
        while (i3 < z8cVar.getChildCount()) {
            if (!arrayList2.remove(((s7) z8cVar.getChildAt(i3)).getFilter())) {
                z8cVar.removeViewAt(i3);
                i3--;
            }
            i3++;
        }
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            nq4 nq4Var = (nq4) arrayList2.get(i4);
            nq4Var.getClass();
            s7 s7Var = new s7(getContext(), this.d);
            s7Var.r = true;
            s7Var.updateColors();
            s7Var.setData(nq4Var);
            s7Var.setOnClickListener(new yk3(this, s7Var, (byte) 15));
            boolean z2 = xo6.a0;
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
            z8cVar.addView(s7Var, mgf.t(-2, -1, 0, i, 0, i2, 0));
        }
        for (int i5 = 0; i5 < z8cVar.getChildCount(); i5++) {
            s7 s7Var2 = (s7) z8cVar.getChildAt(i5);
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
        z8cVar.setTag(num);
    }

    public final void g(nq4 nq4Var) {
        np3 np3Var;
        if (nq4Var.h) {
            ArrayList arrayList = this.K;
            arrayList.remove(nq4Var);
            int i = this.N;
            if (i < 0 || i > arrayList.size() - 1) {
                this.N = arrayList.size() - 1;
            }
            f();
            nz4 nz4Var = this.M;
            if (nz4Var != null && (np3Var = ((kp3) nz4Var).a.G0) != null) {
                np3Var.R(false);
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
        io0 io0Var = this.s;
        boolean z2 = true;
        if (io0Var != null && io0Var.c != i2) {
            io0Var.setAlpha(i2);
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

    public void setSearchFiltersListener(nz4 nz4Var) {
        this.M = nz4Var;
    }

    public void setupBlurredBackground(io0 io0Var) {
        j19.s(io0Var, cn.M(20.0f), 4.0f);
        this.s = io0Var;
    }

    @Override
    public final void updateColors() {
        boolean o;
        float f;
        int q1;
        Drawable Z;
        h8c h8cVar = this.d;
        if (h8cVar != null) {
            o = h8cVar.a();
        } else {
            o = l8c.I.o();
        }
        if (this.x) {
            Z = l8c.b0(cn.M(20.0f), l8c.u0(l8c.X5, h8cVar));
        } else {
            int M = cn.M(20.0f);
            if (this.y) {
                q1 = l8c.u0(l8c.X5, h8cVar);
            } else {
                int i = l8c.A6;
                if (o) {
                    f = 0.07f;
                } else {
                    f = 0.05f;
                }
                q1 = l8c.q1(f, l8c.u0(i, h8cVar));
            }
            Z = l8c.Z(M, q1);
        }
        this.w = Z;
        int i2 = l8c.A6;
        int q12 = l8c.q1(0.6f, l8c.u0(i2, h8cVar));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.e.setColorFilter(q12, mode);
        int q13 = l8c.q1(0.6f, l8c.u0(i2, h8cVar));
        ImageView imageView = this.f;
        imageView.setColorFilter(q13, mode);
        imageView.setBackground(l8c.d0(l8c.u0(l8c.c6, h8cVar), 1, cn.M(17.0f)));
        int q14 = l8c.q1(0.5f, l8c.u0(i2, h8cVar));
        n7 n7Var = this.r;
        n7Var.setHintTextColor(q14);
        n7Var.setTextColor(l8c.u0(i2, h8cVar));
        n7Var.setCursorColor(l8c.u0(l8c.Hi, h8cVar));
        io0 io0Var = this.s;
        if (io0Var != null) {
            io0Var.updateColors();
        }
        LinearLayout linearLayout = this.h;
        int childCount = linearLayout.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = linearLayout.getChildAt(i3);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                if (t7Var.getIconView() != null) {
                    t7Var.getIconView().setColorFilter(l8c.q1(0.6f, l8c.u0(l8c.A6, h8cVar)), PorterDuff.Mode.MULTIPLY);
                }
                childAt.setBackground(l8c.d0(l8c.u0(l8c.c6, h8cVar), 1, cn.M(17.0f)));
            }
        }
        z8c z8cVar = this.L;
        int childCount2 = z8cVar.getChildCount();
        for (int i4 = 0; i4 < childCount2; i4++) {
            if (z8cVar.getChildAt(i4) instanceof s7) {
                ((s7) z8cVar.getChildAt(i4)).updateColors();
            }
        }
        invalidate();
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        if (i == 0) {
            ImageView imageView = this.f;
            wy4.d(imageView, f);
            imageView.setRotation((1.0f - f) * 90.0f);
        } else if (i == 1) {
            wy4.d(this.e, f);
        } else if (i == 2) {
            c();
        }
    }

    @Override
    public final void v0(float f, int i) {
    }
}
