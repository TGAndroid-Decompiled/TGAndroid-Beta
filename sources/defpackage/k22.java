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
public final class k22 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public k22(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                View view = (View) this.c;
                view.setTranslationY(0.0f);
                if (view instanceof vd2) {
                    ((vd2) view).getTransitionParams().i = false;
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
        Object obj2 = this.c;
        Object obj3 = this.b;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                final jz jzVar = (jz) obj3;
                f32 f32Var = (f32) obj4;
                if (f32Var.z2 == animator) {
                    l22 l22Var = f32Var.j1;
                    t22 t22Var = f32Var.H1;
                    Float valueOf = Float.valueOf(1.0f);
                    l22Var.getClass();
                    l22Var.a(t22Var, valueOf);
                    f32Var.i2.b(0.0f);
                    final float M = bm.M(78.0f);
                    fya fyaVar = new fya(new fo4(M));
                    gya gyaVar = new gya(0.0f);
                    fyaVar.m = gyaVar;
                    gyaVar.a(0.75f);
                    fyaVar.m.b(500.0f);
                    fyaVar.b(new cv3() {
                        @Override
                        public final void a(fya fyaVar2, float f, float f2) {
                            jzVar.o = f / M;
                            ((f32) k22.this.e).d.invalidate();
                        }
                    });
                    final ds0 ds0Var = (ds0) obj2;
                    final t22 t22Var2 = (t22) obj;
                    fyaVar.a(new bv3() {
                        @Override
                        public final void a(fya fyaVar2, boolean z, float f, float f2) {
                            f32 f32Var2 = (f32) k22.this.e;
                            if (f32Var2.z2 != fyaVar2) {
                                return;
                            }
                            jz jzVar2 = jzVar;
                            jzVar2.m = false;
                            jzVar2.o = 0.0f;
                            f32Var2.I1.setTranslationY(0.0f);
                            f32Var2.I1.u();
                            f32Var2.d.invalidate();
                            ds0Var.run();
                            t22Var2.setTranslationY(0.0f);
                            f32Var2.u1();
                        }
                    });
                    f32Var.z2 = fyaVar;
                    fyaVar.h();
                    return;
                }
                return;
            case 1:
                ig9 ig9Var = (ig9) obj3;
                zc2 zc2Var = (zc2) obj4;
                View view = (View) obj2;
                if (view instanceof vd2) {
                    ((vd2) view).getTransitionParams().i = false;
                }
                ((ViewPropertyAnimator) obj).setListener(null);
                if (zc2Var.y.remove(ig9Var)) {
                    zc2Var.u(ig9Var);
                    zc2Var.G();
                    return;
                }
                return;
            case 2:
                ((ig9) obj2).a.setAlpha(1.0f);
                ((AnimatorSet) obj).removeAllListeners();
                ak3 ak3Var = (ak3) obj4;
                fn3 fn3Var = (fn3) obj3;
                ak3Var.d(fn3Var.a);
                ArrayList arrayList = ak3Var.y;
                arrayList.remove(fn3Var.a);
                ak3Var.A();
                ak3Var.d(fn3Var.b);
                arrayList.remove(fn3Var.b);
                ak3Var.A();
                return;
            case 3:
                ((ViewPropertyAnimator) obj2).setListener(null);
                View view2 = (View) obj;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
                xk4 xk4Var = (xk4) obj4;
                ig9 ig9Var2 = (ig9) obj3;
                xk4Var.d(ig9Var2);
                xk4Var.A.remove(ig9Var2);
                xk4Var.G();
                return;
            case 4:
                Runnable runnable = (Runnable) obj;
                ProfileActivity profileActivity = (ProfileActivity) obj4;
                a aVar = (a) obj3;
                if (aVar != null) {
                    aVar.setSkipDrawChild(false);
                }
                t7 t7Var = (t7) obj2;
                if (t7Var != null) {
                    t7Var.setAlpha(1.0f);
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
                profileActivity.a5 = null;
                profileActivity.b5 = 0.0f;
                profileActivity.Z.invalidate();
                profileActivity.m5 = null;
                profileActivity.l5 = null;
                profileActivity.fragmentView.invalidate();
                return;
            case 5:
                ((kra) obj4).L1 = false;
                View view3 = (View) obj3;
                if (view3.getParent() != null) {
                    ((eqa) obj2).removeView(view3);
                    ((Bitmap) obj).recycle();
                    return;
                }
                return;
            default:
                vuc vucVar = (vuc) obj4;
                TextView[] textViewArr = vucVar.a;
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
                vucVar.f = false;
                CharSequence charSequence = vucVar.e;
                if (charSequence != null) {
                    if (charSequence.equals("timer")) {
                        vucVar.e(true);
                    } else {
                        textViewArr[1].setText(vucVar.e);
                        vucVar.a(textViewArr[0], textViewArr[1], new inc(this, (byte) 20));
                    }
                    vucVar.e = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
            case 2:
            case 3:
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }
}
