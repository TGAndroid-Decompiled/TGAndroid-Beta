package defpackage;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.messenger.Utilities;
public class urf extends FrameLayout {
    public static final rh3 b0 = new rh3((byte) 4);
    public boolean H;
    public float I;
    public boolean J;
    public final int K;
    public boolean L;
    public boolean M;
    public final ep N;
    public final float O;
    public mrf P;
    public krf Q;
    public final vf0 R;
    public final Rect S;
    public boolean T;
    public final ArrayList U;
    public final ArrayList V;
    public ValueAnimator W;
    public final wue a;
    public float a0;
    public int b;
    public float c;
    public int d;
    public final View[] e;
    public final int[] f;
    public final SparseArray h;
    public int n;
    public int r;
    public int s;
    public VelocityTracker w;
    public AnimatorSet x;
    public boolean y;

    public urf(Context context, wue wueVar) {
        super(context);
        this.c = 1.0f;
        this.h = new SparseArray();
        this.N = new ep((int[]) null);
        this.R = new vf0(this, (byte) 15);
        this.S = new Rect();
        this.T = true;
        this.U = new ArrayList();
        this.V = new ArrayList();
        this.a = wueVar;
        this.O = pm.d1(true, 0.3f);
        this.K = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        this.f = new int[2];
        this.e = new View[2];
        setClipChildren(true);
    }

    public final boolean A(android.view.MotionEvent r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.urf.A(android.view.MotionEvent, boolean):boolean");
    }

    public final void B(boolean z) {
        int i;
        int intValue;
        onTouchEvent(null);
        mrf mrfVar = this.P;
        mrfVar.getClass();
        if (!(mrfVar instanceof p81)) {
            z = false;
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.x = null;
        }
        View[] viewArr = this.e;
        View view = viewArr[1];
        if (view != null) {
            removeView(view);
            viewArr[1] = null;
        }
        View view2 = viewArr[0];
        viewArr[1] = view2;
        if (view2 != null && view2.getTag() != null) {
            i = ((Integer) viewArr[1].getTag()).intValue();
        } else {
            i = 0;
        }
        if (this.P.e() == 0) {
            View view3 = viewArr[1];
            if (view3 != null) {
                removeView(view3);
                viewArr[1] = null;
            }
            View view4 = viewArr[0];
            if (view4 != null) {
                removeView(view4);
                viewArr[0] = null;
                return;
            }
            return;
        }
        if (this.b > this.P.e() - 1) {
            this.b = this.P.e() - 1;
        }
        int i2 = this.b;
        if (i2 < 0) {
            this.b = 0;
            i2 = 0;
        }
        int h = this.P.h(i2);
        int[] iArr = this.f;
        iArr[0] = h;
        View d = this.P.d(h);
        viewArr[0] = d;
        this.P.b(d, this.b, iArr[0]);
        addView(viewArr[0]);
        viewArr[0].setVisibility(0);
        if (viewArr[0].getTag() == null) {
            intValue = 0;
        } else {
            intValue = ((Integer) viewArr[0].getTag()).intValue();
        }
        if (intValue == i) {
            z = false;
        }
        if (z) {
            this.Q.getClass();
        }
        l(z);
        if (z) {
            this.x = new AnimatorSet();
            View view5 = viewArr[1];
            if (view5 != null) {
                D(view5, 0.0f);
            }
            View view6 = viewArr[0];
            if (view6 != null) {
                D(view6, -getMeasuredWidth());
            }
            View view7 = viewArr[1];
            if (view7 != null) {
                this.x.playTogether(G(view7, getMeasuredWidth()));
            }
            View view8 = viewArr[0];
            if (view8 != null) {
                this.x.playTogether(G(view8, 0.0f));
            }
            v(true);
            krf krfVar = this.Q;
            krfVar.a = 0.0f;
            krfVar.w.n1();
            this.Q.invalidate();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new irf(this, (byte) 2));
            this.x.playTogether(ofFloat);
            this.x.setInterpolator(b0);
            this.x.setDuration(220L);
            this.x.addListener(new jrf(this, (byte) 2));
            this.Q.setEnabled(false);
            this.y = true;
            this.x.start();
            return;
        }
        View view9 = viewArr[1];
        if (view9 != null) {
            removeView(view9);
            viewArr[1] = null;
        }
    }

    public final boolean C(int i) {
        boolean z;
        int i2;
        if (i != this.b) {
            ValueAnimator valueAnimator = this.W;
            if (valueAnimator != null) {
                if (this.d != i) {
                    valueAnimator.cancel();
                    this.W = null;
                }
            }
            if (this.b < i) {
                z = true;
            } else {
                z = false;
            }
            this.H = z;
            this.d = i;
            J(1);
            x(i, z);
            View[] viewArr = this.e;
            View view = viewArr[0];
            if (view != null) {
                i2 = view.getMeasuredWidth();
            } else {
                i2 = 0;
            }
            if (z) {
                D(viewArr[1], i2);
            } else {
                D(viewArr[1], -i2);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.W = ofFloat;
            ofFloat.addUpdateListener(new irf(this, (byte) 0));
            this.W.addListener(new jrf(this, (byte) 0));
            this.W.setDuration(getManualScrollDuration());
            this.W.setInterpolator(t43.h);
            this.W.start();
            return true;
        }
        return false;
    }

    public void D(View view, float f) {
        int i;
        int round = Math.round(f);
        int round2 = Math.round(view.getTranslationX());
        view.setTranslationX(round);
        if (view == this.e[0] && (i = round2 - round) != 0) {
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.V;
                if (i2 < arrayList.size()) {
                    ((a35) arrayList.get(i2)).a.h(i, 0);
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    public void E() {
        View[] viewArr = this.e;
        View view = viewArr[0];
        View view2 = viewArr[1];
        viewArr[0] = view2;
        viewArr[1] = view;
        int i = this.b;
        int i2 = this.d;
        this.b = i2;
        this.d = i;
        this.c = 1.0f - this.c;
        int[] iArr = this.f;
        int i3 = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i3;
        r(view2, view, i2, i);
    }

    public int F() {
        return 16;
    }

    public final ValueAnimator G(View view, float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(view.getTranslationX(), f);
        ofFloat.addUpdateListener(new ji2(this, view, (byte) 2));
        ofFloat.addListener(new lrf(this, view, f));
        return ofFloat;
    }

    public final void I() {
        int[] iArr = this.f;
        if (iArr[0] != this.P.h(this.b)) {
            J(0);
            View[] viewArr = this.e;
            View view = viewArr[1];
            if (view != null) {
                this.h.put(iArr[1], view);
                removeView(viewArr[1]);
                viewArr[1] = null;
            }
            D(viewArr[0], 0.0f);
            v(true);
        }
    }

    public final void J(int i) {
        int i2;
        if (i == 0) {
            i2 = this.b;
        } else {
            i2 = this.d;
        }
        if (i2 >= 0 && i2 < this.P.e()) {
            View[] viewArr = this.e;
            View view = viewArr[i];
            float f = 0.0f;
            SparseArray sparseArray = this.h;
            int[] iArr = this.f;
            if (view == null) {
                int h = this.P.h(i2);
                iArr[i] = h;
                View view2 = (View) sparseArray.get(h);
                if (view2 == null) {
                    view2 = this.P.d(iArr[i]);
                } else {
                    sparseArray.remove(iArr[i]);
                }
                if (view2.getParent() != null) {
                    ((ViewGroup) view2.getParent()).removeView(view2);
                }
                addView(view2);
                if (i != 0) {
                    f = getMeasuredWidth();
                }
                view2.setTranslationX(f);
                viewArr[i] = view2;
                this.P.b(view2, i2, iArr[i]);
                viewArr[i].setVisibility(0);
            } else if (iArr[i] == this.P.h(i2)) {
                this.P.b(viewArr[i], i2, iArr[i]);
                viewArr[i].setVisibility(0);
            } else {
                sparseArray.put(iArr[i], viewArr[i]);
                viewArr[i].setVisibility(8);
                removeView(viewArr[i]);
                int h2 = this.P.h(i2);
                iArr[i] = h2;
                View view3 = (View) sparseArray.get(h2);
                if (view3 == null) {
                    view3 = this.P.d(iArr[i]);
                } else {
                    sparseArray.remove(iArr[i]);
                }
                if (i != 0) {
                    f = getMeasuredWidth();
                }
                view3.setTranslationX(f);
                addView(view3);
                viewArr[i] = view3;
                view3.setVisibility(0);
                mrf mrfVar = this.P;
                mrfVar.b(viewArr[i], i2, mrfVar.h(i2));
            }
        }
    }

    public boolean c(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public boolean canScrollHorizontally(int i) {
        boolean z;
        if (i != 0) {
            if (!this.y && !this.L) {
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                int i2 = this.b;
                if (z ? i2 != this.P.e() - 1 : i2 != 0) {
                }
            }
            return true;
        }
        return false;
    }

    public boolean d(MotionEvent motionEvent) {
        return true;
    }

    public boolean f(MotionEvent motionEvent) {
        return c(motionEvent);
    }

    public float getAvailableTranslationX() {
        return pm.q.x;
    }

    public int getCurrentPosition() {
        return this.b;
    }

    public float getCurrentPositionAlpha() {
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view == null || view.getVisibility() != 0) {
            return 0.0f;
        }
        return Utilities.i(1.0f - Math.abs(viewArr[0].getTranslationX() / getAvailableTranslationX()), 1.0f, 0.0f);
    }

    public View getCurrentView() {
        return this.e[0];
    }

    public long getManualScrollDuration() {
        return 540L;
    }

    public int getNextPosition() {
        return this.d;
    }

    public float getNextPositionAlpha() {
        View[] viewArr = this.e;
        View view = viewArr[1];
        if (view == null || view.getVisibility() != 0) {
            return 0.0f;
        }
        return Utilities.i(1.0f - Math.abs(viewArr[1].getTranslationX() / getAvailableTranslationX()), 1.0f, 0.0f);
    }

    public float getPositionAnimated() {
        float f;
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view != null && view.getVisibility() == 0) {
            f = (this.b * Utilities.i(1.0f - Math.abs(viewArr[0].getTranslationX() / getAvailableTranslationX()), 1.0f, 0.0f)) + 0.0f;
        } else {
            f = 0.0f;
        }
        View view2 = viewArr[1];
        if (view2 != null && view2.getVisibility() == 0) {
            return (this.d * Utilities.i(1.0f - Math.abs(viewArr[1].getTranslationX() / getAvailableTranslationX()), 1.0f, 0.0f)) + f;
        }
        return f;
    }

    public View[] getViewPages() {
        return this.e;
    }

    public final void h() {
        boolean z;
        float f;
        View view;
        View view2;
        VelocityTracker velocityTracker = this.w;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000, this.K);
        }
        if (this.L) {
            View[] viewArr = this.e;
            float x = viewArr[0].getX();
            this.x = new AnimatorSet();
            float f2 = 0.0f;
            if (this.I != 0.0f) {
                if (this.H) {
                    View view3 = viewArr[1];
                    if (view3 != null) {
                        if (view3.getX() > (viewArr[0].getMeasuredWidth() >> 1)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        this.J = z;
                    } else {
                        this.J = false;
                        z = false;
                    }
                } else {
                    if (viewArr[0].getX() < (viewArr[0].getMeasuredWidth() >> 1)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.J = z;
                }
            } else {
                if (Math.abs(x) < viewArr[0].getMeasuredWidth() / 3.0f) {
                    z = true;
                } else {
                    z = false;
                }
                this.J = z;
            }
            if (z) {
                f = Math.abs(x);
                boolean z2 = this.H;
                AnimatorSet animatorSet = this.x;
                if (z2) {
                    animatorSet.playTogether(G(viewArr[0], 0.0f));
                    View view4 = viewArr[1];
                    if (view4 != null) {
                        this.x.playTogether(G(view4, view4.getMeasuredWidth()));
                    }
                } else {
                    animatorSet.playTogether(G(viewArr[0], 0.0f));
                    View view5 = viewArr[1];
                    if (view5 != null) {
                        this.x.playTogether(G(view5, -view5.getMeasuredWidth()));
                    }
                }
            } else if (this.d >= 0) {
                f = viewArr[0].getMeasuredWidth() - Math.abs(x);
                boolean z3 = this.H;
                AnimatorSet animatorSet2 = this.x;
                if (z3) {
                    animatorSet2.playTogether(G(viewArr[0], -view2.getMeasuredWidth()));
                    View view6 = viewArr[1];
                    if (view6 != null) {
                        this.x.playTogether(G(view6, 0.0f));
                    }
                } else {
                    animatorSet2.playTogether(G(viewArr[0], view.getMeasuredWidth()));
                    View view7 = viewArr[1];
                    if (view7 != null) {
                        this.x.playTogether(G(view7, 0.0f));
                    }
                }
            } else {
                f = 0.0f;
            }
            if (this.d < 0) {
                float f3 = this.a0;
                if (!this.J) {
                    f2 = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f2);
                ofFloat.addUpdateListener(new irf(this, (byte) 3));
                this.x.playTogether(ofFloat);
            }
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat2.addUpdateListener(this.R);
            this.x.playTogether(ofFloat2);
            this.x.setInterpolator(b0);
            getMeasuredWidth();
            this.x.setDuration(Math.max(150, Math.min((int) (((f / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
            this.x.addListener(new jrf(this, (byte) 3));
            this.x.start();
            this.y = true;
            this.L = false;
            v(false);
        } else {
            this.M = false;
            krf krfVar = this.Q;
            if (krfVar != null) {
                krfVar.setEnabled(true);
            }
        }
        VelocityTracker velocityTracker2 = this.w;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            this.w = null;
        }
    }

    public final boolean i() {
        boolean z;
        if (!this.y) {
            return false;
        }
        boolean z2 = this.J;
        int i = -1;
        View[] viewArr = this.e;
        if (z2) {
            if (Math.abs(viewArr[0].getTranslationX()) < 1.0f) {
                D(viewArr[0], 0.0f);
                View view = viewArr[1];
                if (view != null) {
                    int measuredWidth = viewArr[0].getMeasuredWidth();
                    if (this.H) {
                        i = 1;
                    }
                    D(view, measuredWidth * i);
                }
                z = true;
            }
            z = false;
        } else {
            if (Math.abs(viewArr[1].getTranslationX()) < 1.0f) {
                View view2 = viewArr[0];
                int measuredWidth2 = view2.getMeasuredWidth();
                if (!this.H) {
                    i = 1;
                }
                D(view2, measuredWidth2 * i);
                View view3 = viewArr[1];
                if (view3 != null) {
                    D(view3, 0.0f);
                }
                z = true;
            }
            z = false;
        }
        v(true);
        if (z) {
            AnimatorSet animatorSet = this.x;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.x = null;
            }
            this.y = false;
        }
        return this.y;
    }

    public final trf k(int i, boolean z) {
        krf krfVar = new krf(this, getContext(), z, i, this.a);
        this.Q = krfVar;
        krfVar.r = F();
        this.Q.setDelegate(new ina(this, (byte) 10));
        l(false);
        return this.Q;
    }

    public final void l(boolean z) {
        krf krfVar;
        if (this.P != null && (krfVar = this.Q) != null) {
            krfVar.d();
            for (int i = 0; i < this.P.e(); i++) {
                this.P.getClass();
                this.Q.a(this.P.f(i), this.P.g(i));
            }
            b();
            if (z) {
                u98 u98Var = this.Q.w;
                TransitionSet transitionSet = new TransitionSet();
                ChangeBounds changeBounds = new ChangeBounds();
                changeBounds.setDuration(150L);
                transitionSet.addTransition(new Fade().setDuration(150L)).addTransition(changeBounds);
                transitionSet.setOrdering(0);
                transitionSet.setInterpolator((TimeInterpolator) t43.f);
                TransitionManager.beginDelayedTransition(u98Var, transitionSet);
            }
            this.Q.b();
        }
    }

    public final View n(ViewGroup viewGroup, float f, float f2) {
        View n;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getVisibility() == 0) {
                Rect rect = this.S;
                childAt.getHitRect(rect);
                if (!rect.contains((int) f, (int) f2)) {
                    continue;
                } else if (childAt.canScrollHorizontally(-1)) {
                    return childAt;
                } else {
                    if ((childAt instanceof ViewGroup) && (n = n((ViewGroup) childAt, f - rect.left, f2 - rect.top)) != null) {
                        return n;
                    }
                }
            }
        }
        return null;
    }

    public final float o(int i) {
        if (getMeasuredWidth() == 0) {
            return o3i.b(1 - Math.abs(getCurrentPosition() - i), 0, 1);
        }
        return o3i.a(1.0f - Math.abs(getPositionAnimated() - i), 0.0f, 1.0f);
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        krf krfVar = this.Q;
        if (krfVar != null && krfVar.N) {
            return false;
        }
        if (i()) {
            return true;
        }
        onTouchEvent(motionEvent);
        return this.L;
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return z(motionEvent);
    }

    public final boolean q() {
        ValueAnimator valueAnimator = this.W;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        if (this.T && this.M && !this.L) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public void setAdapter(mrf mrfVar) {
        this.P = mrfVar;
        int h = mrfVar.h(this.b);
        int[] iArr = this.f;
        iArr[0] = h;
        View d = mrfVar.d(h);
        View[] viewArr = this.e;
        viewArr[0] = d;
        if (d == null && this.b != 0) {
            this.b = 0;
            int h2 = mrfVar.h(0);
            iArr[0] = h2;
            viewArr[0] = mrfVar.d(h2);
        }
        mrfVar.b(viewArr[0], this.b, iArr[0]);
        addView(viewArr[0]);
        viewArr[0].setVisibility(0);
        l(false);
    }

    public void setAllowDisallowInterceptTouch(boolean z) {
        this.T = z;
    }

    public void setPosition(int i) {
        if (this.P == null) {
            this.b = i;
            v(false);
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        View[] viewArr = this.e;
        View view = viewArr[1];
        if (view != null) {
            this.h.put(this.f[1], view);
            removeView(viewArr[1]);
            viewArr[1] = null;
        }
        int i2 = this.b;
        if (i2 != i) {
            this.b = i;
            this.d = 0;
            this.c = 1.0f;
            View view2 = viewArr[0];
            J(0);
            r(viewArr[0], view2, this.b, i2);
            D(viewArr[0], 0.0f);
            krf krfVar = this.Q;
            if (krfVar != null) {
                krfVar.g(this.c, this.d, this.b);
            }
            v(true);
        }
    }

    public final void v(boolean z) {
        Iterator it = this.U.iterator();
        if (!it.hasNext()) {
            u(z);
            return;
        }
        throw zo6.l(it);
    }

    public void x(int i, boolean z) {
        w(i);
    }

    public boolean z(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.urf.z(android.view.MotionEvent):boolean");
    }

    public void b() {
    }

    public void p() {
    }

    public void s() {
    }

    public void t() {
    }

    public void u(boolean z) {
    }

    public void w(int i) {
    }

    public void y(int i) {
    }

    public void r(View view, View view2, int i, int i2) {
    }
}
