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
public final class f42 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public f42(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                if (view instanceof eg2) {
                    ((eg2) view).getTransitionParams().i = false;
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
                final p00 p00Var = (p00) obj3;
                a52 a52Var = (a52) obj4;
                if (a52Var.C2 == animator) {
                    g42 g42Var = a52Var.m1;
                    o42 o42Var = a52Var.K1;
                    Float valueOf = Float.valueOf(1.0f);
                    g42Var.getClass();
                    g42Var.a(o42Var, valueOf);
                    a52Var.l2.b(0.0f);
                    final float M = cn.M(78.0f);
                    g9b g9bVar = new g9b(new tt4(M));
                    h9b h9bVar = new h9b(0.0f);
                    g9bVar.m = h9bVar;
                    h9bVar.a(0.75f);
                    g9bVar.m.b(500.0f);
                    g9bVar.b(new mz3() {
                        @Override
                        public final void a(g9b g9bVar2, float f, float f2) {
                            p00Var.o = f / M;
                            ((a52) f42.this.e).d.invalidate();
                        }
                    });
                    final ut0 ut0Var = (ut0) obj2;
                    final o42 o42Var2 = (o42) obj;
                    g9bVar.a(new lz3() {
                        @Override
                        public final void a(g9b g9bVar2, boolean z, float f, float f2) {
                            a52 a52Var2 = (a52) f42.this.e;
                            if (a52Var2.C2 != g9bVar2) {
                                return;
                            }
                            p00 p00Var2 = p00Var;
                            p00Var2.m = false;
                            p00Var2.o = 0.0f;
                            a52Var2.L1.setTranslationY(0.0f);
                            a52Var2.L1.u();
                            a52Var2.d.invalidate();
                            ut0Var.run();
                            o42Var2.setTranslationY(0.0f);
                            a52Var2.u1();
                        }
                    });
                    a52Var.C2 = g9bVar;
                    g9bVar.h();
                    return;
                }
                return;
            case 1:
                vp9 vp9Var = (vp9) obj3;
                gf2 gf2Var = (gf2) obj4;
                View view = (View) obj2;
                if (view instanceof eg2) {
                    ((eg2) view).getTransitionParams().i = false;
                }
                ((ViewPropertyAnimator) obj).setListener(null);
                if (gf2Var.y.remove(vp9Var)) {
                    gf2Var.u(vp9Var);
                    gf2Var.G();
                    return;
                }
                return;
            case 2:
                ((vp9) obj2).a.setAlpha(1.0f);
                ((AnimatorSet) obj).removeAllListeners();
                fo3 fo3Var = (fo3) obj4;
                kr3 kr3Var = (kr3) obj3;
                fo3Var.d(kr3Var.a);
                ArrayList arrayList = fo3Var.y;
                arrayList.remove(kr3Var.a);
                fo3Var.A();
                fo3Var.d(kr3Var.b);
                arrayList.remove(kr3Var.b);
                fo3Var.A();
                return;
            case 3:
                ((ViewPropertyAnimator) obj2).setListener(null);
                View view2 = (View) obj;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
                jq4 jq4Var = (jq4) obj4;
                vp9 vp9Var2 = (vp9) obj3;
                jq4Var.d(vp9Var2);
                jq4Var.A.remove(vp9Var2);
                jq4Var.G();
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
                profileActivity.i0.setProgressToExpand(0.0f);
                profileActivity.a.setLayerType(0, null);
                runnable.run();
                if (profileActivity.M1 == 2) {
                    profileActivity.M1 = (byte) 1;
                    profileActivity.i0.setForegroundAlpha(1.0f);
                    profileActivity.b0.setVisibility(8);
                    profileActivity.r0.setAlpha(1.0f);
                    profileActivity.r0.L();
                    profileActivity.r0.setVisibility(0);
                }
                profileActivity.i5 = null;
                profileActivity.j5 = 0.0f;
                profileActivity.k5 = null;
                profileActivity.c0.invalidate();
                profileActivity.v5 = null;
                profileActivity.u5 = null;
                profileActivity.fragmentView.invalidate();
                return;
            case 5:
                ((a2b) obj4).x1 = false;
                View view3 = (View) obj3;
                if (view3.getParent() != null) {
                    ((w0b) obj2).removeView(view3);
                    ((Bitmap) obj).recycle();
                    return;
                }
                return;
            default:
                n9d n9dVar = (n9d) obj4;
                TextView[] textViewArr = n9dVar.a;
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
                n9dVar.f = false;
                CharSequence charSequence = n9dVar.e;
                if (charSequence != null) {
                    if (charSequence.equals("timer")) {
                        n9dVar.e(true);
                    } else {
                        textViewArr[1].setText(n9dVar.e);
                        n9dVar.a(textViewArr[0], textViewArr[1], new g8d(this, (byte) 5));
                    }
                    n9dVar.e = null;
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
