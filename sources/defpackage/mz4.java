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
public class mz4 extends FrameLayout implements fg4, w6c {
    public Runnable H;
    public long I;
    public final rp J;
    public final ArrayList K;
    public final r7c L;
    public lz4 M;
    public int N;
    public final ep0 a;
    public final ep0 b;
    public final gg4 c;
    public final z6c d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout h;
    public boolean n;
    public final n7 r;
    public ho0 s;
    public Drawable w;
    public boolean x;
    public boolean y;

    public mz4(Context context, z6c z6cVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        k93 k93Var = k93.h;
        this.a = new ep0(0, this, k93Var, 380L, false);
        this.b = new ep0(1, this, k93Var, 380L, true);
        this.c = new gg4(2, this, wp.a, 280L);
        this.I = -1L;
        this.J = new rp((int[]) null);
        this.K = new ArrayList();
        this.d = z6cVar;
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
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        n7Var.setGravity(i | 16);
        n7Var.addTextChangedListener(new d7(this, (byte) 24));
        if (Build.VERSION.SDK_INT >= 35) {
            n7Var.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        addView(n7Var, eff.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232536);
        if (uo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(imageView, eff.d(24, 24.0f, i2 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        if (uo6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(linearLayout, eff.d(-2, -1.0f, i3 | 16, 32.0f, 0.0f, 32.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231997);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new vk3(this, (byte) 22));
        if (uo6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView2, eff.d(24, 24.0f, i4 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        r7c r7cVar = new r7c((byte) 7, getContext(), this);
        this.L = r7cVar;
        r7cVar.setOrientation(0);
        r7cVar.setVisibility(0);
        addView(r7cVar, eff.d(-2, 32.0f, (uo6.a0 ? 5 : 3) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        setWillNotDraw(false);
        c();
        updateColors();
    }

    public final void a(t7 t7Var) {
        this.h.addView(t7Var);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.X5));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.Hi));
    }

    public final void b() {
        boolean z;
        k93 k93Var;
        if (!this.n && this.r.length() <= 0) {
            z = false;
        } else {
            z = true;
        }
        long j = this.I;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        ep0 ep0Var = this.a;
        if (i > 0 && z != ep0Var.f) {
            if (z) {
                j = 380;
            }
            ep0Var.d = j;
            gg4 gg4Var = ep0Var.h;
            if (gg4Var != null) {
                gg4Var.d = j;
            }
            if (z) {
                k93Var = k93.h;
            } else {
                k93Var = k93.g;
            }
            ep0Var.c = k93Var;
            if (gg4Var != null) {
                gg4Var.c = k93Var;
            }
        }
        ep0Var.a(z, true);
    }

    public final void c() {
        int max = Math.max(cn.M(6.0f) + ((int) this.c.f), cn.M(48.0f));
        int measuredWidth = this.h.getMeasuredWidth() + cn.M(48.0f);
        if (!uo6.a0) {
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
                if (((lq4) arrayList.get(i)).h) {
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
        ho0 ho0Var = this.s;
        if (ho0Var != null) {
            ho0Var.setBounds(getPaddingLeft() - cn.M(4.0f), getPaddingTop() - cn.M(4.0f), cn.M(4.0f) + (getWidth() - getPaddingRight()), cn.M(4.0f) + (getHeight() - getPaddingBottom()));
            this.s.draw(canvas);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final boolean e() {
        ArrayList arrayList = this.K;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((lq4) arrayList.get(i)).h) {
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
        transitionSet.setInterpolator((TimeInterpolator) k93.g);
        transitionSet.addListener((Transition.TransitionListener) new k7(this, (byte) 1));
        r7c r7cVar = this.L;
        TransitionManager.beginDelayedTransition(r7cVar, transitionSet);
        int i3 = 0;
        while (i3 < r7cVar.getChildCount()) {
            if (!arrayList2.remove(((s7) r7cVar.getChildAt(i3)).getFilter())) {
                r7cVar.removeViewAt(i3);
                i3--;
            }
            i3++;
        }
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            lq4 lq4Var = (lq4) arrayList2.get(i4);
            lq4Var.getClass();
            s7 s7Var = new s7(getContext(), this.d);
            s7Var.r = true;
            s7Var.updateColors();
            s7Var.setData(lq4Var);
            s7Var.setOnClickListener(new wk3(this, s7Var, (byte) 15));
            boolean z2 = uo6.a0;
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
            r7cVar.addView(s7Var, eff.t(-2, -1, 0, i, 0, i2, 0));
        }
        for (int i5 = 0; i5 < r7cVar.getChildCount(); i5++) {
            s7 s7Var2 = (s7) r7cVar.getChildAt(i5);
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
        r7cVar.setTag(num);
    }

    public final void g(lq4 lq4Var) {
        lp3 lp3Var;
        if (lq4Var.h) {
            ArrayList arrayList = this.K;
            arrayList.remove(lq4Var);
            int i = this.N;
            if (i < 0 || i > arrayList.size() - 1) {
                this.N = arrayList.size() - 1;
            }
            f();
            lz4 lz4Var = this.M;
            if (lz4Var != null && (lp3Var = ((ip3) lz4Var).a.G0) != null) {
                lp3Var.R(false);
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
        ho0 ho0Var = this.s;
        boolean z2 = true;
        if (ho0Var != null && ho0Var.c != i2) {
            ho0Var.setAlpha(i2);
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

    public void setSearchFiltersListener(lz4 lz4Var) {
        this.M = lz4Var;
    }

    public void setupBlurredBackground(ho0 ho0Var) {
        k09.s(ho0Var, cn.M(20.0f), 4.0f);
        this.s = ho0Var;
    }

    @Override
    public final void updateColors() {
        boolean o;
        float f;
        int q1;
        Drawable Z;
        z6c z6cVar = this.d;
        if (z6cVar != null) {
            o = z6cVar.a();
        } else {
            o = d7c.I.o();
        }
        if (this.x) {
            Z = d7c.b0(cn.M(20.0f), d7c.u0(d7c.X5, z6cVar));
        } else {
            int M = cn.M(20.0f);
            if (this.y) {
                q1 = d7c.u0(d7c.X5, z6cVar);
            } else {
                int i = d7c.A6;
                if (o) {
                    f = 0.07f;
                } else {
                    f = 0.05f;
                }
                q1 = d7c.q1(f, d7c.u0(i, z6cVar));
            }
            Z = d7c.Z(M, q1);
        }
        this.w = Z;
        int i2 = d7c.A6;
        int q12 = d7c.q1(0.6f, d7c.u0(i2, z6cVar));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.e.setColorFilter(q12, mode);
        int q13 = d7c.q1(0.6f, d7c.u0(i2, z6cVar));
        ImageView imageView = this.f;
        imageView.setColorFilter(q13, mode);
        imageView.setBackground(d7c.d0(d7c.u0(d7c.c6, z6cVar), 1, cn.M(17.0f)));
        int q14 = d7c.q1(0.5f, d7c.u0(i2, z6cVar));
        n7 n7Var = this.r;
        n7Var.setHintTextColor(q14);
        n7Var.setTextColor(d7c.u0(i2, z6cVar));
        n7Var.setCursorColor(d7c.u0(d7c.Hi, z6cVar));
        ho0 ho0Var = this.s;
        if (ho0Var != null) {
            ho0Var.updateColors();
        }
        LinearLayout linearLayout = this.h;
        int childCount = linearLayout.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = linearLayout.getChildAt(i3);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                if (t7Var.getIconView() != null) {
                    t7Var.getIconView().setColorFilter(d7c.q1(0.6f, d7c.u0(d7c.A6, z6cVar)), PorterDuff.Mode.MULTIPLY);
                }
                childAt.setBackground(d7c.d0(d7c.u0(d7c.c6, z6cVar), 1, cn.M(17.0f)));
            }
        }
        r7c r7cVar = this.L;
        int childCount2 = r7cVar.getChildCount();
        for (int i4 = 0; i4 < childCount2; i4++) {
            if (r7cVar.getChildAt(i4) instanceof s7) {
                ((s7) r7cVar.getChildAt(i4)).updateColors();
            }
        }
        invalidate();
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        if (i == 0) {
            ImageView imageView = this.f;
            uy4.d(imageView, f);
            imageView.setRotation((1.0f - f) * 90.0f);
        } else if (i == 1) {
            uy4.d(this.e, f);
        } else if (i == 2) {
            c();
        }
    }

    @Override
    public final void u0(float f, int i) {
    }
}
