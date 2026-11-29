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
public class tr4 extends FrameLayout implements v94, tqb {
    public Runnable E;
    public long F;
    public final qo G;
    public final ArrayList H;
    public final qrb I;
    public sr4 J;
    public int K;
    public final fn0 a;
    public final fn0 b;
    public final w94 c;
    public final wqb d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout h;
    public boolean n;
    public final l7 r;
    public jm0 s;
    public Drawable w;
    public boolean x;
    public boolean y;

    public tr4(Context context, wqb wqbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        r53 r53Var = r53.h;
        this.a = new fn0(0, this, r53Var, 380L, false);
        this.b = new fn0(1, this, r53Var, 380L, true);
        this.c = new w94(2, this, vo.a, 280L);
        this.F = -1L;
        this.G = new qo((int[]) null);
        this.H = new ArrayList();
        this.d = wqbVar;
        l7 l7Var = new l7((byte) 3, context, this);
        this.r = l7Var;
        l7Var.setTextSize(1, 15.0f);
        l7Var.setCursorWidth(1.5f);
        l7Var.setInputType(l7Var.getInputType() | 176);
        l7Var.setSingleLine(true);
        l7Var.setBackground(null);
        l7Var.setVerticalScrollBarEnabled(false);
        l7Var.setHorizontalScrollBarEnabled(false);
        l7Var.setPadding(hm.L(48.0f), 0, hm.L(48.0f), 0);
        l7Var.setClipToPadding(true);
        l7Var.setImeOptions(268435459);
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        l7Var.setGravity(i | 16);
        l7Var.addTextChangedListener(new b7(this, (byte) 25));
        if (Build.VERSION.SDK_INT >= 35) {
            l7Var.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        addView(l7Var, dve.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232522);
        if (nd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(imageView, dve.d(24, 24.0f, i2 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        if (nd6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(linearLayout, dve.d(-2, -1.0f, i3 | 16, 32.0f, 0.0f, 32.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231988);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new jg3(this, (byte) 21));
        if (nd6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView2, dve.d(24, 24.0f, i4 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        qrb qrbVar = new qrb((byte) 7, getContext(), this);
        this.I = qrbVar;
        qrbVar.setOrientation(0);
        qrbVar.setVisibility(0);
        addView(qrbVar, dve.d(-2, 32.0f, (nd6.a0 ? 5 : 3) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        setWillNotDraw(false);
        c();
        updateColors();
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        if (i == 0) {
            ImageView imageView = this.f;
            br4.d(imageView, f);
            imageView.setRotation((1.0f - f) * 90.0f);
        } else if (i == 1) {
            br4.d(this.e, f);
        } else if (i == 2) {
            c();
        }
    }

    public final void a(r7 r7Var) {
        this.h.addView(r7Var);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.d6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.Pi));
    }

    public final void b() {
        boolean z;
        r53 r53Var;
        if (!this.n && this.r.length() <= 0) {
            z = false;
        } else {
            z = true;
        }
        long j = this.F;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        fn0 fn0Var = this.a;
        if (i > 0 && z != fn0Var.f) {
            if (z) {
                j = 380;
            }
            fn0Var.d = j;
            w94 w94Var = fn0Var.h;
            if (w94Var != null) {
                w94Var.d = j;
            }
            if (z) {
                r53Var = r53.h;
            } else {
                r53Var = r53.g;
            }
            fn0Var.c = r53Var;
            if (w94Var != null) {
                w94Var.c = r53Var;
            }
        }
        fn0Var.a(z, true);
    }

    public final void c() {
        int max = Math.max(hm.L(6.0f) + ((int) this.c.f), hm.L(48.0f));
        int measuredWidth = this.h.getMeasuredWidth() + hm.L(48.0f);
        if (!nd6.a0) {
            measuredWidth = max;
            max = measuredWidth;
        }
        Rect rect = hm.Q;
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
                if (((vi4) arrayList.get(i)).h) {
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
        jm0 jm0Var = this.s;
        if (jm0Var != null) {
            jm0Var.setBounds(getPaddingLeft() - hm.L(4.0f), getPaddingTop() - hm.L(4.0f), hm.L(4.0f) + (getWidth() - getPaddingRight()), hm.L(4.0f) + (getHeight() - getPaddingBottom()));
            this.s.draw(canvas);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final boolean e() {
        ArrayList arrayList = this.H;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((vi4) arrayList.get(i)).h) {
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
        transitionSet.setInterpolator((TimeInterpolator) r53.g);
        transitionSet.addListener((Transition.TransitionListener) new i7(this, (byte) 1));
        qrb qrbVar = this.I;
        TransitionManager.beginDelayedTransition(qrbVar, transitionSet);
        int i3 = 0;
        while (i3 < qrbVar.getChildCount()) {
            if (!arrayList2.remove(((q7) qrbVar.getChildAt(i3)).getFilter())) {
                qrbVar.removeViewAt(i3);
                i3--;
            }
            i3++;
        }
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            vi4 vi4Var = (vi4) arrayList2.get(i4);
            vi4Var.getClass();
            q7 q7Var = new q7(getContext(), this.d);
            q7Var.r = true;
            q7Var.updateColors();
            q7Var.setData(vi4Var);
            q7Var.setOnClickListener(new sf3(this, q7Var, (byte) 14));
            boolean z2 = nd6.a0;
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
            qrbVar.addView(q7Var, dve.t(-2, -1, 0, i, 0, i2, 0));
        }
        for (int i5 = 0; i5 < qrbVar.getChildCount(); i5++) {
            q7 q7Var2 = (q7) qrbVar.getChildAt(i5);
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
        qrbVar.setTag(num);
    }

    public final void g(vi4 vi4Var) {
        hk3 hk3Var;
        if (vi4Var.h) {
            ArrayList arrayList = this.H;
            arrayList.remove(vi4Var);
            int i = this.K;
            if (i < 0 || i > arrayList.size() - 1) {
                this.K = arrayList.size() - 1;
            }
            f();
            sr4 sr4Var = this.J;
            if (sr4Var != null && (hk3Var = ((ek3) sr4Var).a.D0) != null) {
                hk3Var.S(false);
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
        jm0 jm0Var = this.s;
        boolean z2 = true;
        if (jm0Var != null && jm0Var.c != i2) {
            jm0Var.setAlpha(i2);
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

    public void setSearchFiltersListener(sr4 sr4Var) {
        this.J = sr4Var;
    }

    public void setupBlurredBackground(jm0 jm0Var) {
        um8.r(jm0Var, hm.L(20.0f), 4.0f);
        this.s = jm0Var;
    }

    @Override
    public final void updateColors() {
        boolean o;
        float f;
        int p1;
        Drawable b0;
        wqb wqbVar = this.d;
        if (wqbVar != null) {
            o = wqbVar.a();
        } else {
            o = brb.I.o();
        }
        if (this.x) {
            b0 = brb.d0(hm.L(20.0f), brb.v0(brb.d6, wqbVar));
        } else {
            int L = hm.L(20.0f);
            if (this.y) {
                p1 = brb.v0(brb.d6, wqbVar);
            } else {
                int i = brb.G6;
                if (o) {
                    f = 0.07f;
                } else {
                    f = 0.05f;
                }
                p1 = brb.p1(f, brb.v0(i, wqbVar));
            }
            b0 = brb.b0(L, p1);
        }
        this.w = b0;
        int i2 = brb.G6;
        int p12 = brb.p1(0.6f, brb.v0(i2, wqbVar));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.e.setColorFilter(p12, mode);
        int p13 = brb.p1(0.6f, brb.v0(i2, wqbVar));
        ImageView imageView = this.f;
        imageView.setColorFilter(p13, mode);
        imageView.setBackground(brb.f0(brb.v0(brb.i6, wqbVar), 1, hm.L(17.0f)));
        int p14 = brb.p1(0.5f, brb.v0(i2, wqbVar));
        l7 l7Var = this.r;
        l7Var.setHintTextColor(p14);
        l7Var.setTextColor(brb.v0(i2, wqbVar));
        l7Var.setCursorColor(brb.v0(brb.Pi, wqbVar));
        jm0 jm0Var = this.s;
        if (jm0Var != null) {
            jm0Var.updateColors();
        }
        LinearLayout linearLayout = this.h;
        int childCount = linearLayout.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = linearLayout.getChildAt(i3);
            if (childAt instanceof r7) {
                r7 r7Var = (r7) childAt;
                if (r7Var.getIconView() != null) {
                    r7Var.getIconView().setColorFilter(brb.p1(0.6f, brb.v0(brb.G6, wqbVar)), PorterDuff.Mode.MULTIPLY);
                }
                childAt.setBackground(brb.f0(brb.v0(brb.i6, wqbVar), 1, hm.L(17.0f)));
            }
        }
        qrb qrbVar = this.I;
        int childCount2 = qrbVar.getChildCount();
        for (int i4 = 0; i4 < childCount2; i4++) {
            if (qrbVar.getChildAt(i4) instanceof q7) {
                ((q7) qrbVar.getChildAt(i4)).updateColors();
            }
        }
        invalidate();
    }

    @Override
    public final void X(float f, int i) {
    }
}
