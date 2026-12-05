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
public final class b22 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public b22(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                if (view instanceof ld2) {
                    ((ld2) view).getTransitionParams().i = false;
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
                w22 w22Var = (w22) obj4;
                if (w22Var.z2 == animator) {
                    c22 c22Var = w22Var.j1;
                    k22 k22Var = w22Var.H1;
                    Float valueOf = Float.valueOf(1.0f);
                    c22Var.getClass();
                    c22Var.a(k22Var, valueOf);
                    w22Var.i2.b(0.0f);
                    final float M = pl.M(78.0f);
                    axa axaVar = new axa(new zn4(M));
                    bxa bxaVar = new bxa(0.0f);
                    axaVar.m = bxaVar;
                    bxaVar.a(0.75f);
                    axaVar.m.b(500.0f);
                    axaVar.b(new uu3() {
                        @Override
                        public final void a(axa axaVar2, float f, float f2) {
                            yyVar.o = f / M;
                            ((w22) b22.this.e).d.invalidate();
                        }
                    });
                    final tr0 tr0Var = (tr0) obj2;
                    final k22 k22Var2 = (k22) obj;
                    axaVar.a(new tu3() {
                        @Override
                        public final void a(axa axaVar2, boolean z, float f, float f2) {
                            w22 w22Var2 = (w22) b22.this.e;
                            if (w22Var2.z2 != axaVar2) {
                                return;
                            }
                            yy yyVar2 = yyVar;
                            yyVar2.m = false;
                            yyVar2.o = 0.0f;
                            w22Var2.I1.setTranslationY(0.0f);
                            w22Var2.I1.t();
                            w22Var2.d.invalidate();
                            tr0Var.run();
                            k22Var2.setTranslationY(0.0f);
                            w22Var2.u1();
                        }
                    });
                    w22Var.z2 = axaVar;
                    axaVar.h();
                    return;
                }
                return;
            case 1:
                ue9 ue9Var = (ue9) obj3;
                pc2 pc2Var = (pc2) obj4;
                View view = (View) obj2;
                if (view instanceof ld2) {
                    ((ld2) view).getTransitionParams().i = false;
                }
                ((ViewPropertyAnimator) obj).setListener(null);
                if (pc2Var.y.remove(ue9Var)) {
                    pc2Var.u(ue9Var);
                    pc2Var.G();
                    return;
                }
                return;
            case 2:
                ((ue9) obj2).a.setAlpha(1.0f);
                ((AnimatorSet) obj).removeAllListeners();
                qj3 qj3Var = (qj3) obj4;
                vm3 vm3Var = (vm3) obj3;
                qj3Var.d(vm3Var.a);
                ArrayList arrayList = qj3Var.y;
                arrayList.remove(vm3Var.a);
                qj3Var.A();
                qj3Var.d(vm3Var.b);
                arrayList.remove(vm3Var.b);
                qj3Var.A();
                return;
            case 3:
                ((ViewPropertyAnimator) obj2).setListener(null);
                View view2 = (View) obj;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
                rk4 rk4Var = (rk4) obj4;
                ue9 ue9Var2 = (ue9) obj3;
                rk4Var.d(ue9Var2);
                rk4Var.A.remove(ue9Var2);
                rk4Var.G();
                return;
            case 4:
                Runnable runnable = (Runnable) obj;
                ProfileActivity profileActivity = (ProfileActivity) obj4;
                a aVar = (a) obj3;
                if (aVar != null) {
                    aVar.setSkipDrawChild(false);
                }
                s7 s7Var = (s7) obj2;
                if (s7Var != null) {
                    s7Var.setAlpha(1.0f);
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
                ((bqa) obj4).L1 = false;
                View view3 = (View) obj3;
                if (view3.getParent() != null) {
                    ((xoa) obj2).removeView(view3);
                    ((Bitmap) obj).recycle();
                    return;
                }
                return;
            default:
                wtc wtcVar = (wtc) obj4;
                TextView[] textViewArr = wtcVar.a;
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
                wtcVar.f = false;
                CharSequence charSequence = wtcVar.e;
                if (charSequence != null) {
                    if (charSequence.equals("timer")) {
                        wtcVar.e(true);
                    } else {
                        textViewArr[1].setText(wtcVar.e);
                        wtcVar.a(textViewArr[0], textViewArr[1], new nnc(this, (byte) 14));
                    }
                    wtcVar.e = null;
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
