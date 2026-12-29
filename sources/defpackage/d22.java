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
public final class d22 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public d22(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                if (view instanceof pd2) {
                    ((pd2) view).getTransitionParams().i = false;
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
                final yz yzVar = (yz) obj3;
                w22 w22Var = (w22) obj4;
                if (w22Var.C2 == animator) {
                    e22 e22Var = w22Var.m1;
                    k22 k22Var = w22Var.K1;
                    Float valueOf = Float.valueOf(1.0f);
                    e22Var.getClass();
                    e22Var.a(k22Var, valueOf);
                    w22Var.l2.b(0.0f);
                    final float M = nm.M(78.0f);
                    sza szaVar = new sza(new pp4(M));
                    tza tzaVar = new tza(0.0f);
                    szaVar.m = tzaVar;
                    tzaVar.a(0.75f);
                    szaVar.m.b(500.0f);
                    szaVar.b(new gw3() {
                        @Override
                        public final void a(sza szaVar2, float f, float f2) {
                            yzVar.o = f / M;
                            ((w22) d22.this.e).d.invalidate();
                        }
                    });
                    final rs0 rs0Var = (rs0) obj2;
                    final k22 k22Var2 = (k22) obj;
                    szaVar.a(new fw3() {
                        @Override
                        public final void a(sza szaVar2, boolean z, float f, float f2) {
                            w22 w22Var2 = (w22) d22.this.e;
                            if (w22Var2.C2 != szaVar2) {
                                return;
                            }
                            yz yzVar2 = yzVar;
                            yzVar2.m = false;
                            yzVar2.o = 0.0f;
                            w22Var2.L1.setTranslationY(0.0f);
                            w22Var2.L1.u();
                            w22Var2.d.invalidate();
                            rs0Var.run();
                            k22Var2.setTranslationY(0.0f);
                            w22Var2.u1();
                        }
                    });
                    w22Var.C2 = szaVar;
                    szaVar.h();
                    return;
                }
                return;
            case 1:
                ci9 ci9Var = (ci9) obj3;
                rc2 rc2Var = (rc2) obj4;
                View view = (View) obj2;
                if (view instanceof pd2) {
                    ((pd2) view).getTransitionParams().i = false;
                }
                ((ViewPropertyAnimator) obj).setListener(null);
                if (rc2Var.y.remove(ci9Var)) {
                    rc2Var.u(ci9Var);
                    rc2Var.G();
                    return;
                }
                return;
            case 2:
                ((ci9) obj2).a.setAlpha(1.0f);
                ((AnimatorSet) obj).removeAllListeners();
                bl3 bl3Var = (bl3) obj4;
                eo3 eo3Var = (eo3) obj3;
                bl3Var.d(eo3Var.a);
                ArrayList arrayList = bl3Var.y;
                arrayList.remove(eo3Var.a);
                bl3Var.A();
                bl3Var.d(eo3Var.b);
                arrayList.remove(eo3Var.b);
                bl3Var.A();
                return;
            case 3:
                ((ViewPropertyAnimator) obj2).setListener(null);
                View view2 = (View) obj;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
                hm4 hm4Var = (hm4) obj4;
                ci9 ci9Var2 = (ci9) obj3;
                hm4Var.d(ci9Var2);
                hm4Var.A.remove(ci9Var2);
                hm4Var.G();
                return;
            case 4:
                Runnable runnable = (Runnable) obj;
                ProfileActivity profileActivity = (ProfileActivity) obj4;
                a aVar = (a) obj3;
                if (aVar != null) {
                    aVar.setSkipDrawChild(false);
                }
                r7 r7Var = (r7) obj2;
                if (r7Var != null) {
                    r7Var.setAlpha(1.0f);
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
                ((nsa) obj4).x1 = false;
                View view3 = (View) obj3;
                if (view3.getParent() != null) {
                    ((lra) obj2).removeView(view3);
                    ((Bitmap) obj).recycle();
                    return;
                }
                return;
            default:
                bnf bnfVar = (bnf) obj4;
                TextView[] textViewArr = bnfVar.a;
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
                bnfVar.f = false;
                CharSequence charSequence = bnfVar.e;
                if (charSequence != null) {
                    if (charSequence.equals("timer")) {
                        bnfVar.e(true);
                    } else {
                        textViewArr[1].setText(bnfVar.e);
                        bnfVar.a(textViewArr[0], textViewArr[1], new zff(this, (byte) 17));
                    }
                    bnfVar.e = null;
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
