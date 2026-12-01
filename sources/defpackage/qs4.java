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
public class qs4 extends FrameLayout implements z94, vsb {
    public Runnable E;
    public long F;
    public final on G;
    public final ArrayList H;
    public final qtb I;
    public ps4 J;
    public int K;
    public final qm0 a;
    public final qm0 b;
    public final aa4 c;
    public final ysb d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout h;
    public boolean n;
    public final l7 r;
    public ul0 s;
    public Drawable w;
    public boolean x;
    public boolean y;

    public qs4(Context context, ysb ysbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        q53 q53Var = q53.h;
        this.a = new qm0(0, this, q53Var, 380L, false);
        this.b = new qm0(1, this, q53Var, 380L, true);
        this.c = new aa4(2, this, tn.a, 280L);
        this.F = -1L;
        this.G = new on((int[]) null);
        this.H = new ArrayList();
        this.d = ysbVar;
        l7 l7Var = new l7((byte) 3, context, this);
        this.r = l7Var;
        l7Var.setTextSize(1, 15.0f);
        l7Var.setCursorWidth(1.5f);
        l7Var.setInputType(l7Var.getInputType() | 176);
        l7Var.setSingleLine(true);
        l7Var.setBackground(null);
        l7Var.setVerticalScrollBarEnabled(false);
        l7Var.setHorizontalScrollBarEnabled(false);
        l7Var.setPadding(gl.M(48.0f), 0, gl.M(48.0f), 0);
        l7Var.setClipToPadding(true);
        l7Var.setImeOptions(268435459);
        if (ve6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        l7Var.setGravity(i | 16);
        l7Var.addTextChangedListener(new b7(this, (byte) 24));
        if (Build.VERSION.SDK_INT >= 35) {
            l7Var.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        addView(l7Var, uxe.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232524);
        if (ve6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(imageView, uxe.d(24, 24.0f, i2 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        if (ve6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(linearLayout, uxe.d(-2, -1.0f, i3 | 16, 32.0f, 0.0f, 32.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231990);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new ri3(this, (byte) 20));
        if (ve6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView2, uxe.d(24, 24.0f, i4 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        qtb qtbVar = new qtb((byte) 7, getContext(), this);
        this.I = qtbVar;
        qtbVar.setOrientation(0);
        qtbVar.setVisibility(0);
        addView(qtbVar, uxe.d(-2, 32.0f, (ve6.a0 ? 5 : 3) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        setWillNotDraw(false);
        c();
        updateColors();
    }

    public final void a(r7 r7Var) {
        this.h.addView(r7Var);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.d6));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.i6));
        hashSet.add(Integer.valueOf(ctb.Pi));
    }

    public final void b() {
        boolean z;
        q53 q53Var;
        if (!this.n && this.r.length() <= 0) {
            z = false;
        } else {
            z = true;
        }
        long j = this.F;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        qm0 qm0Var = this.a;
        if (i > 0 && z != qm0Var.f) {
            if (z) {
                j = 380;
            }
            qm0Var.d = j;
            aa4 aa4Var = qm0Var.h;
            if (aa4Var != null) {
                aa4Var.d = j;
            }
            if (z) {
                q53Var = q53.h;
            } else {
                q53Var = q53.g;
            }
            qm0Var.c = q53Var;
            if (aa4Var != null) {
                aa4Var.c = q53Var;
            }
        }
        qm0Var.a(z, true);
    }

    public final void c() {
        int max = Math.max(gl.M(6.0f) + ((int) this.c.f), gl.M(48.0f));
        int measuredWidth = this.h.getMeasuredWidth() + gl.M(48.0f);
        if (!ve6.a0) {
            measuredWidth = max;
            max = measuredWidth;
        }
        Rect rect = gl.Q;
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
                if (((qj4) arrayList.get(i)).h) {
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
        ul0 ul0Var = this.s;
        if (ul0Var != null) {
            ul0Var.setBounds(getPaddingLeft() - gl.M(4.0f), getPaddingTop() - gl.M(4.0f), gl.M(4.0f) + (getWidth() - getPaddingRight()), gl.M(4.0f) + (getHeight() - getPaddingBottom()));
            this.s.draw(canvas);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final boolean e() {
        ArrayList arrayList = this.H;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((qj4) arrayList.get(i)).h) {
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
        transitionSet.setInterpolator((TimeInterpolator) q53.g);
        transitionSet.addListener((Transition.TransitionListener) new i7(this, (byte) 1));
        qtb qtbVar = this.I;
        TransitionManager.beginDelayedTransition(qtbVar, transitionSet);
        int i3 = 0;
        while (i3 < qtbVar.getChildCount()) {
            if (!arrayList2.remove(((q7) qtbVar.getChildAt(i3)).getFilter())) {
                qtbVar.removeViewAt(i3);
                i3--;
            }
            i3++;
        }
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            qj4 qj4Var = (qj4) arrayList2.get(i4);
            qj4Var.getClass();
            q7 q7Var = new q7(getContext(), this.d);
            q7Var.r = true;
            q7Var.updateColors();
            q7Var.setData(qj4Var);
            q7Var.setOnClickListener(new pf3(this, q7Var, (byte) 14));
            boolean z2 = ve6.a0;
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
            qtbVar.addView(q7Var, uxe.t(-2, -1, 0, i, 0, i2, 0));
        }
        for (int i5 = 0; i5 < qtbVar.getChildCount(); i5++) {
            q7 q7Var2 = (q7) qtbVar.getChildAt(i5);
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
        qtbVar.setTag(num);
    }

    public final void g(qj4 qj4Var) {
        fk3 fk3Var;
        if (qj4Var.h) {
            ArrayList arrayList = this.H;
            arrayList.remove(qj4Var);
            int i = this.K;
            if (i < 0 || i > arrayList.size() - 1) {
                this.K = arrayList.size() - 1;
            }
            f();
            ps4 ps4Var = this.J;
            if (ps4Var != null && (fk3Var = ((ck3) ps4Var).a.D0) != null) {
                fk3Var.R(false);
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
        ul0 ul0Var = this.s;
        boolean z2 = true;
        if (ul0Var != null && ul0Var.c != i2) {
            ul0Var.setAlpha(i2);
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

    public void setSearchFiltersListener(ps4 ps4Var) {
        this.J = ps4Var;
    }

    public void setupBlurredBackground(ul0 ul0Var) {
        yo8.r(ul0Var, gl.M(20.0f), 4.0f);
        this.s = ul0Var;
    }

    @Override
    public final void updateColors() {
        boolean o;
        float f;
        int p1;
        Drawable b0;
        ysb ysbVar = this.d;
        if (ysbVar != null) {
            o = ysbVar.b();
        } else {
            o = ctb.I.o();
        }
        if (this.x) {
            b0 = ctb.d0(gl.M(20.0f), ctb.v0(ctb.d6, ysbVar));
        } else {
            int M = gl.M(20.0f);
            if (this.y) {
                p1 = ctb.v0(ctb.d6, ysbVar);
            } else {
                int i = ctb.G6;
                if (o) {
                    f = 0.07f;
                } else {
                    f = 0.05f;
                }
                p1 = ctb.p1(f, ctb.v0(i, ysbVar));
            }
            b0 = ctb.b0(M, p1);
        }
        this.w = b0;
        int i2 = ctb.G6;
        int p12 = ctb.p1(0.6f, ctb.v0(i2, ysbVar));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.e.setColorFilter(p12, mode);
        int p13 = ctb.p1(0.6f, ctb.v0(i2, ysbVar));
        ImageView imageView = this.f;
        imageView.setColorFilter(p13, mode);
        imageView.setBackground(ctb.f0(ctb.v0(ctb.i6, ysbVar), 1, gl.M(17.0f)));
        int p14 = ctb.p1(0.5f, ctb.v0(i2, ysbVar));
        l7 l7Var = this.r;
        l7Var.setHintTextColor(p14);
        l7Var.setTextColor(ctb.v0(i2, ysbVar));
        l7Var.setCursorColor(ctb.v0(ctb.Pi, ysbVar));
        ul0 ul0Var = this.s;
        if (ul0Var != null) {
            ul0Var.updateColors();
        }
        LinearLayout linearLayout = this.h;
        int childCount = linearLayout.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = linearLayout.getChildAt(i3);
            if (childAt instanceof r7) {
                r7 r7Var = (r7) childAt;
                if (r7Var.getIconView() != null) {
                    r7Var.getIconView().setColorFilter(ctb.p1(0.6f, ctb.v0(ctb.G6, ysbVar)), PorterDuff.Mode.MULTIPLY);
                }
                childAt.setBackground(ctb.f0(ctb.v0(ctb.i6, ysbVar), 1, gl.M(17.0f)));
            }
        }
        qtb qtbVar = this.I;
        int childCount2 = qtbVar.getChildCount();
        for (int i4 = 0; i4 < childCount2; i4++) {
            if (qtbVar.getChildAt(i4) instanceof q7) {
                ((q7) qtbVar.getChildAt(i4)).updateColors();
            }
        }
        invalidate();
    }

    @Override
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        if (i == 0) {
            ImageView imageView = this.f;
            yr4.d(imageView, f);
            imageView.setRotation((1.0f - f) * 90.0f);
        } else if (i == 1) {
            yr4.d(this.e, f);
        } else if (i == 2) {
            c();
        }
    }

    @Override
    public final void D(float f, int i) {
    }
}
