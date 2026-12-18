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
public final class i32 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public i32(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                if (view instanceof bf2) {
                    ((bf2) view).getTransitionParams().i = false;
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
                final nz nzVar = (nz) obj3;
                d42 d42Var = (d42) obj4;
                if (d42Var.C2 == animator) {
                    j32 j32Var = d42Var.m1;
                    r32 r32Var = d42Var.K1;
                    j32Var.getClass();
                    j32Var.b(r32Var, 1.0f);
                    d42Var.l2.b(0.0f);
                    final float M = cm.M(78.0f);
                    j7b j7bVar = new j7b(new ns4(M));
                    k7b k7bVar = new k7b(0.0f);
                    j7bVar.m = k7bVar;
                    k7bVar.a(0.75f);
                    j7bVar.m.b(500.0f);
                    j7bVar.b(new ey3() {
                        @Override
                        public final void a(j7b j7bVar2, float f, float f2) {
                            nzVar.o = f / M;
                            ((d42) i32.this.e).d.invalidate();
                        }
                    });
                    final us0 us0Var = (us0) obj2;
                    final r32 r32Var2 = (r32) obj;
                    j7bVar.a(new dy3() {
                        @Override
                        public final void a(j7b j7bVar2, boolean z, float f, float f2) {
                            d42 d42Var2 = (d42) i32.this.e;
                            if (d42Var2.C2 != j7bVar2) {
                                return;
                            }
                            nz nzVar2 = nzVar;
                            nzVar2.m = false;
                            nzVar2.o = 0.0f;
                            d42Var2.L1.setTranslationY(0.0f);
                            d42Var2.L1.u();
                            d42Var2.d.invalidate();
                            us0Var.run();
                            r32Var2.setTranslationY(0.0f);
                            d42Var2.u1();
                        }
                    });
                    d42Var.C2 = j7bVar;
                    j7bVar.h();
                    return;
                }
                return;
            case 1:
                co9 co9Var = (co9) obj3;
                fe2 fe2Var = (fe2) obj4;
                View view = (View) obj2;
                if (view instanceof bf2) {
                    ((bf2) view).getTransitionParams().i = false;
                }
                ((ViewPropertyAnimator) obj).setListener(null);
                if (fe2Var.y.remove(co9Var)) {
                    fe2Var.u(co9Var);
                    fe2Var.G();
                    return;
                }
                return;
            case 2:
                ((co9) obj2).a.setAlpha(1.0f);
                ((AnimatorSet) obj).removeAllListeners();
                an3 an3Var = (an3) obj4;
                fq3 fq3Var = (fq3) obj3;
                an3Var.d(fq3Var.a);
                ArrayList arrayList = an3Var.y;
                arrayList.remove(fq3Var.a);
                an3Var.A();
                an3Var.d(fq3Var.b);
                arrayList.remove(fq3Var.b);
                an3Var.A();
                return;
            case 3:
                ((ViewPropertyAnimator) obj2).setListener(null);
                View view2 = (View) obj;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
                dp4 dp4Var = (dp4) obj4;
                co9 co9Var2 = (co9) obj3;
                dp4Var.d(co9Var2);
                dp4Var.A.remove(co9Var2);
                dp4Var.G();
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
                profileActivity.d5 = null;
                profileActivity.e5 = 0.0f;
                profileActivity.c0.invalidate();
                profileActivity.p5 = null;
                profileActivity.o5 = null;
                profileActivity.fragmentView.invalidate();
                return;
            case 5:
                ((m0b) obj4).v1 = false;
                View view3 = (View) obj3;
                if (view3.getParent() != null) {
                    ((hza) obj2).removeView(view3);
                    ((Bitmap) obj).recycle();
                    return;
                }
                return;
            default:
                b7d b7dVar = (b7d) obj4;
                TextView[] textViewArr = b7dVar.a;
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
                b7dVar.f = false;
                CharSequence charSequence = b7dVar.e;
                if (charSequence != null) {
                    if (charSequence.equals("timer")) {
                        b7dVar.e(true);
                    } else {
                        textViewArr[1].setText(b7dVar.e);
                        b7dVar.a(textViewArr[0], textViewArr[1], new m6d(this, (byte) 3));
                    }
                    b7dVar.e = null;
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
