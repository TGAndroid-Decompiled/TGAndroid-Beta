package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;
public final class ac2 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ac2(ri4 ri4Var, xa9 xa9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.a = (byte) 2;
        this.e = ri4Var;
        this.b = xa9Var;
        this.d = viewPropertyAnimator;
        this.c = view;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                View view = (View) this.c;
                view.setTranslationY(0.0f);
                if (view instanceof bd2) {
                    ((bd2) view).getTransitionParams().i = false;
                    return;
                }
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.b;
        Object obj3 = this.c;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                xa9 xa9Var = (xa9) obj2;
                fc2 fc2Var = (fc2) obj4;
                View view = (View) obj3;
                if (view instanceof bd2) {
                    ((bd2) view).getTransitionParams().i = false;
                }
                ((ViewPropertyAnimator) obj).setListener(null);
                if (fc2Var.y.remove(xa9Var)) {
                    fc2Var.u(xa9Var);
                    fc2Var.G();
                    return;
                }
                return;
            case 1:
                ((xa9) obj2).a.setAlpha(1.0f);
                ((AnimatorSet) obj).removeAllListeners();
                zi3 zi3Var = (zi3) obj4;
                fm3 fm3Var = (fm3) obj3;
                zi3Var.d(fm3Var.a);
                ArrayList arrayList = zi3Var.y;
                arrayList.remove(fm3Var.a);
                zi3Var.A();
                zi3Var.d(fm3Var.b);
                arrayList.remove(fm3Var.b);
                zi3Var.A();
                return;
            case 2:
                ((ViewPropertyAnimator) obj).setListener(null);
                View view2 = (View) obj3;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
                ri4 ri4Var = (ri4) obj4;
                xa9 xa9Var2 = (xa9) obj2;
                ri4Var.d(xa9Var2);
                ri4Var.A.remove(xa9Var2);
                ri4Var.G();
                return;
            case 3:
                Runnable runnable = (Runnable) obj;
                ProfileActivity profileActivity = (ProfileActivity) obj4;
                a aVar = (a) obj2;
                if (aVar != null) {
                    aVar.setSkipDrawChild(false);
                }
                r7 r7Var = (r7) obj3;
                if (r7Var != null) {
                    r7Var.setAlpha(1.0f);
                }
                if (profileActivity.fragmentView == null) {
                    runnable.run();
                    return;
                }
                profileActivity.f0.setProgressToExpand(0.0f);
                profileActivity.a.setLayerType(0, null);
                runnable.run();
                if (profileActivity.J1 == 2) {
                    profileActivity.J1 = (byte) 1;
                    profileActivity.f0.setForegroundAlpha(1.0f);
                    profileActivity.Y.setVisibility(8);
                    profileActivity.o0.setAlpha(1.0f);
                    profileActivity.o0.L();
                    profileActivity.o0.setVisibility(0);
                }
                profileActivity.f5 = null;
                profileActivity.g5 = 0.0f;
                profileActivity.Z.invalidate();
                profileActivity.r5 = null;
                profileActivity.q5 = null;
                profileActivity.fragmentView.invalidate();
                return;
            case 4:
                ((zla) obj4).L1 = false;
                View view3 = (View) obj3;
                if (view3.getParent() != null) {
                    ((uka) obj2).removeView(view3);
                    ((Bitmap) obj).recycle();
                    return;
                }
                return;
            default:
                hpc hpcVar = (hpc) obj4;
                TextView[] textViewArr = hpcVar.a;
                View view4 = (View) obj3;
                view4.setVisibility(8);
                view4.setAlpha(1.0f);
                view4.setTranslationY(0.0f);
                view4.setScaleY(1.0f);
                view4.setScaleX(1.0f);
                View view5 = (View) obj2;
                view5.setAlpha(1.0f);
                view5.setTranslationY(0.0f);
                view5.setVisibility(0);
                view5.setScaleY(1.0f);
                view5.setScaleX(1.0f);
                Runnable runnable2 = (Runnable) obj;
                if (runnable2 != null) {
                    runnable2.run();
                }
                hpcVar.f = false;
                CharSequence charSequence = hpcVar.e;
                if (charSequence != null) {
                    if (charSequence.equals("timer")) {
                        hpcVar.e(true);
                    } else {
                        textViewArr[1].setText(hpcVar.e);
                        hpcVar.a(textViewArr[0], textViewArr[1], new boc(this, (byte) 6));
                    }
                    hpcVar.e = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public ac2(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.e = obj;
        this.c = obj2;
        this.b = obj3;
        this.d = obj4;
    }

    public ac2(Object obj, Object obj2, View view, Object obj3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = view;
        this.d = obj3;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }
}
