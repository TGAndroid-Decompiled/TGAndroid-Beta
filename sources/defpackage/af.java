package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
public abstract class af {
    public AnimatorSet a;
    public boolean b;
    public boolean c;
    public boolean d;
    public int e;
    public final ee f;
    public View g;
    public gc h;
    public boolean i;
    public final bf j;

    public af(bf bfVar) {
        this.j = bfVar;
        this.f = new ee(bfVar, (byte) 2);
    }

    public static void a(ArrayList arrayList, View view, float f) {
        DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator(2.5f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, View.SCALE_X, view.getScaleX(), f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, View.SCALE_Y, view.getScaleY(), f);
        ofFloat.setDuration(220L).setInterpolator(decelerateInterpolator);
        ofFloat2.setDuration(220L).setInterpolator(decelerateInterpolator);
        arrayList.add(ofFloat);
        arrayList.add(ofFloat2);
    }

    public final void b() {
        if (this.h != null) {
            ViewTreeObserver viewTreeObserver = this.g.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.h);
            }
            this.h = null;
            this.g = null;
        }
        AnimatorSet animatorSet = this.a;
        if (animatorSet != null) {
            this.a = null;
            animatorSet.cancel();
        }
        c();
    }

    public abstract void c();

    public final AnimatorSet d(float f, float f2, Animator animator) {
        ArrayList arrayList = new ArrayList();
        if (m()) {
            a(arrayList, this.j.b1, f);
        }
        View j = j();
        if (j != null) {
            float f3 = 1.0f;
            if (f != 1.0f) {
                f3 = 0.8f;
            }
            a(arrayList, j, f3);
        }
        View i = i();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(i, View.ALPHA, i.getAlpha(), f2);
        ofFloat.setDuration(150L).setInterpolator(new DecelerateInterpolator(1.5f));
        arrayList.add(ofFloat);
        if (animator != null) {
            arrayList.add(animator);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        return animatorSet;
    }

    public abstract ValueAnimator e();

    public abstract View f();

    public final void g() {
        View view;
        if (this.b && this.c && this.d) {
            bf bfVar = this.j;
            Window window = bfVar.getWindow();
            if (window != null) {
                view = window.peekDecorView();
            } else {
                view = null;
            }
            if (view != null && view.isAttachedToWindow()) {
                cf2 cf2Var = new cf2(view, new ze(this, this.e, (byte) 0), (byte) 24);
                view.invalidate();
                if (Build.VERSION.SDK_INT >= 29) {
                    re.v(view, cf2Var);
                    return;
                } else {
                    view.postOnAnimation(cf2Var);
                    return;
                }
            }
            int i = bf.n1;
            bfVar.c();
        }
    }

    public abstract float h();

    public abstract View i();

    public View j() {
        return null;
    }

    public boolean m() {
        return true;
    }

    public abstract void n(int i);

    public abstract void o(View view);

    public abstract void p(WindowManager.LayoutParams layoutParams, boolean z);

    public abstract void q();

    public void k(boolean z) {
    }

    public void l(Window window, boolean z) {
    }
}
