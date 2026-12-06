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
public final class g22 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public g22(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                if (view instanceof qd2) {
                    ((qd2) view).getTransitionParams().i = false;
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
                final dz dzVar = (dz) obj3;
                b32 b32Var = (b32) obj4;
                if (b32Var.z2 == animator) {
                    h22 h22Var = b32Var.j1;
                    p22 p22Var = b32Var.H1;
                    h22Var.getClass();
                    h22Var.b(p22Var, 1.0f);
                    b32Var.i2.b(0.0f);
                    final float M = ul.M(78.0f);
                    jxa jxaVar = new jxa(new ao4(M));
                    kxa kxaVar = new kxa(0.0f);
                    jxaVar.m = kxaVar;
                    kxaVar.a(0.75f);
                    jxaVar.m.b(500.0f);
                    jxaVar.b(new yu3() {
                        @Override
                        public final void a(jxa jxaVar2, float f, float f2) {
                            dzVar.o = f / M;
                            ((b32) g22.this.e).d.invalidate();
                        }
                    });
                    final yr0 yr0Var = (yr0) obj2;
                    final p22 p22Var2 = (p22) obj;
                    jxaVar.a(new xu3() {
                        @Override
                        public final void a(jxa jxaVar2, boolean z, float f, float f2) {
                            b32 b32Var2 = (b32) g22.this.e;
                            if (b32Var2.z2 != jxaVar2) {
                                return;
                            }
                            dz dzVar2 = dzVar;
                            dzVar2.m = false;
                            dzVar2.o = 0.0f;
                            b32Var2.I1.setTranslationY(0.0f);
                            b32Var2.I1.u();
                            b32Var2.d.invalidate();
                            yr0Var.run();
                            p22Var2.setTranslationY(0.0f);
                            b32Var2.u1();
                        }
                    });
                    b32Var.z2 = jxaVar;
                    jxaVar.h();
                    return;
                }
                return;
            case 1:
                ef9 ef9Var = (ef9) obj3;
                uc2 uc2Var = (uc2) obj4;
                View view = (View) obj2;
                if (view instanceof qd2) {
                    ((qd2) view).getTransitionParams().i = false;
                }
                ((ViewPropertyAnimator) obj).setListener(null);
                if (uc2Var.y.remove(ef9Var)) {
                    uc2Var.u(ef9Var);
                    uc2Var.G();
                    return;
                }
                return;
            case 2:
                ((ef9) obj2).a.setAlpha(1.0f);
                ((AnimatorSet) obj).removeAllListeners();
                wj3 wj3Var = (wj3) obj4;
                bn3 bn3Var = (bn3) obj3;
                wj3Var.d(bn3Var.a);
                ArrayList arrayList = wj3Var.y;
                arrayList.remove(bn3Var.a);
                wj3Var.A();
                wj3Var.d(bn3Var.b);
                arrayList.remove(bn3Var.b);
                wj3Var.A();
                return;
            case 3:
                ((ViewPropertyAnimator) obj2).setListener(null);
                View view2 = (View) obj;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
                tk4 tk4Var = (tk4) obj4;
                ef9 ef9Var2 = (ef9) obj3;
                tk4Var.d(ef9Var2);
                tk4Var.A.remove(ef9Var2);
                tk4Var.G();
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
                ((oqa) obj4).L1 = false;
                View view3 = (View) obj3;
                if (view3.getParent() != null) {
                    ((jpa) obj2).removeView(view3);
                    ((Bitmap) obj).recycle();
                    return;
                }
                return;
            default:
                duc ducVar = (duc) obj4;
                TextView[] textViewArr = ducVar.a;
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
                ducVar.f = false;
                CharSequence charSequence = ducVar.e;
                if (charSequence != null) {
                    if (charSequence.equals("timer")) {
                        ducVar.e(true);
                    } else {
                        textViewArr[1].setText(ducVar.e);
                        ducVar.a(textViewArr[0], textViewArr[1], new unc(this, (byte) 14));
                    }
                    ducVar.e = null;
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
