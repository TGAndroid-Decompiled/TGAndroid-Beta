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
                if (view instanceof yd2) {
                    ((yd2) view).getTransitionParams().i = false;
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
                final iz izVar = (iz) obj3;
                b32 b32Var = (b32) obj4;
                if (b32Var.z2 == animator) {
                    h22 h22Var = b32Var.j1;
                    p22 p22Var = b32Var.H1;
                    Float valueOf = Float.valueOf(1.0f);
                    h22Var.getClass();
                    h22Var.a(p22Var, valueOf);
                    b32Var.i2.b(0.0f);
                    final float M = bm.M(78.0f);
                    nza nzaVar = new nza(new vo4(M));
                    oza ozaVar = new oza(0.0f);
                    nzaVar.m = ozaVar;
                    ozaVar.a(0.75f);
                    nzaVar.m.b(500.0f);
                    nzaVar.b(new rv3() {
                        @Override
                        public final void a(nza nzaVar2, float f, float f2) {
                            izVar.o = f / M;
                            ((b32) g22.this.e).d.invalidate();
                        }
                    });
                    final es0 es0Var = (es0) obj2;
                    final p22 p22Var2 = (p22) obj;
                    nzaVar.a(new qv3() {
                        @Override
                        public final void a(nza nzaVar2, boolean z, float f, float f2) {
                            b32 b32Var2 = (b32) g22.this.e;
                            if (b32Var2.z2 != nzaVar2) {
                                return;
                            }
                            iz izVar2 = izVar;
                            izVar2.m = false;
                            izVar2.o = 0.0f;
                            b32Var2.I1.setTranslationY(0.0f);
                            b32Var2.I1.v();
                            b32Var2.d.invalidate();
                            es0Var.run();
                            p22Var2.setTranslationY(0.0f);
                            b32Var2.u1();
                        }
                    });
                    b32Var.z2 = nzaVar;
                    nzaVar.h();
                    return;
                }
                return;
            case 1:
                fh9 fh9Var = (fh9) obj3;
                cd2 cd2Var = (cd2) obj4;
                View view = (View) obj2;
                if (view instanceof yd2) {
                    ((yd2) view).getTransitionParams().i = false;
                }
                ((ViewPropertyAnimator) obj).setListener(null);
                if (cd2Var.y.remove(fh9Var)) {
                    cd2Var.u(fh9Var);
                    cd2Var.G();
                    return;
                }
                return;
            case 2:
                ((fh9) obj2).a.setAlpha(1.0f);
                ((AnimatorSet) obj).removeAllListeners();
                nk3 nk3Var = (nk3) obj4;
                rn3 rn3Var = (rn3) obj3;
                nk3Var.d(rn3Var.a);
                ArrayList arrayList = nk3Var.y;
                arrayList.remove(rn3Var.a);
                nk3Var.A();
                nk3Var.d(rn3Var.b);
                arrayList.remove(rn3Var.b);
                nk3Var.A();
                return;
            case 3:
                ((ViewPropertyAnimator) obj2).setListener(null);
                View view2 = (View) obj;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
                ml4 ml4Var = (ml4) obj4;
                fh9 fh9Var2 = (fh9) obj3;
                ml4Var.d(fh9Var2);
                ml4Var.A.remove(fh9Var2);
                ml4Var.G();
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
                ((rsa) obj4).L1 = false;
                View view3 = (View) obj3;
                if (view3.getParent() != null) {
                    ((lra) obj2).removeView(view3);
                    ((Bitmap) obj).recycle();
                    return;
                }
                return;
            default:
                qwc qwcVar = (qwc) obj4;
                TextView[] textViewArr = qwcVar.a;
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
                qwcVar.f = false;
                CharSequence charSequence = qwcVar.e;
                if (charSequence != null) {
                    if (charSequence.equals("timer")) {
                        qwcVar.e(true);
                    } else {
                        textViewArr[1].setText(qwcVar.e);
                        qwcVar.a(textViewArr[0], textViewArr[1], new toc(this, (byte) 21));
                    }
                    qwcVar.e = null;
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
