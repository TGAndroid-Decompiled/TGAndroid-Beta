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
public final class c22 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public c22(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                if (view instanceof md2) {
                    ((md2) view).getTransitionParams().i = false;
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
                final yy yyVar = (yy) obj3;
                x22 x22Var = (x22) obj4;
                if (x22Var.z2 == animator) {
                    d22 d22Var = x22Var.j1;
                    l22 l22Var = x22Var.H1;
                    Float valueOf = Float.valueOf(1.0f);
                    d22Var.getClass();
                    d22Var.a(l22Var, valueOf);
                    x22Var.i2.b(0.0f);
                    final float M = pl.M(78.0f);
                    nva nvaVar = new nva(new qn4(M));
                    ova ovaVar = new ova(0.0f);
                    nvaVar.m = ovaVar;
                    ovaVar.a(0.75f);
                    nvaVar.m.b(500.0f);
                    nvaVar.b(new tu3() {
                        @Override
                        public final void a(nva nvaVar2, float f, float f2) {
                            yyVar.o = f / M;
                            ((x22) c22.this.e).d.invalidate();
                        }
                    });
                    final tr0 tr0Var = (tr0) obj2;
                    final l22 l22Var2 = (l22) obj;
                    nvaVar.a(new su3() {
                        @Override
                        public final void a(nva nvaVar2, boolean z, float f, float f2) {
                            x22 x22Var2 = (x22) c22.this.e;
                            if (x22Var2.z2 != nvaVar2) {
                                return;
                            }
                            yy yyVar2 = yyVar;
                            yyVar2.m = false;
                            yyVar2.o = 0.0f;
                            x22Var2.I1.setTranslationY(0.0f);
                            x22Var2.I1.t();
                            x22Var2.d.invalidate();
                            tr0Var.run();
                            l22Var2.setTranslationY(0.0f);
                            x22Var2.u1();
                        }
                    });
                    x22Var.z2 = nvaVar;
                    nvaVar.h();
                    return;
                }
                return;
            case 1:
                pd9 pd9Var = (pd9) obj3;
                qc2 qc2Var = (qc2) obj4;
                View view = (View) obj2;
                if (view instanceof md2) {
                    ((md2) view).getTransitionParams().i = false;
                }
                ((ViewPropertyAnimator) obj).setListener(null);
                if (qc2Var.y.remove(pd9Var)) {
                    qc2Var.u(pd9Var);
                    qc2Var.G();
                    return;
                }
                return;
            case 2:
                ((pd9) obj2).a.setAlpha(1.0f);
                ((AnimatorSet) obj).removeAllListeners();
                rj3 rj3Var = (rj3) obj4;
                wm3 wm3Var = (wm3) obj3;
                rj3Var.d(wm3Var.a);
                ArrayList arrayList = rj3Var.y;
                arrayList.remove(wm3Var.a);
                rj3Var.A();
                rj3Var.d(wm3Var.b);
                arrayList.remove(wm3Var.b);
                rj3Var.A();
                return;
            case 3:
                ((ViewPropertyAnimator) obj2).setListener(null);
                View view2 = (View) obj;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
                gk4 gk4Var = (gk4) obj4;
                pd9 pd9Var2 = (pd9) obj3;
                gk4Var.d(pd9Var2);
                gk4Var.A.remove(pd9Var2);
                gk4Var.G();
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
                ((uoa) obj4).L1 = false;
                View view3 = (View) obj3;
                if (view3.getParent() != null) {
                    ((pna) obj2).removeView(view3);
                    ((Bitmap) obj).recycle();
                    return;
                }
                return;
            default:
                hsc hscVar = (hsc) obj4;
                TextView[] textViewArr = hscVar.a;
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
                hscVar.f = false;
                CharSequence charSequence = hscVar.e;
                if (charSequence != null) {
                    if (charSequence.equals("timer")) {
                        hscVar.e(true);
                    } else {
                        textViewArr[1].setText(hscVar.e);
                        hscVar.a(textViewArr[0], textViewArr[1], new hqc(this, (byte) 9));
                    }
                    hscVar.e = null;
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
