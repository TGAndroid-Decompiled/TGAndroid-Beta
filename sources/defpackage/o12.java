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
public final class o12 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public o12(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                if (view instanceof yc2) {
                    ((yc2) view).getTransitionParams().i = false;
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
                final ky kyVar = (ky) obj3;
                j22 j22Var = (j22) obj4;
                if (j22Var.z2 == animator) {
                    p12 p12Var = j22Var.j1;
                    x12 x12Var = j22Var.H1;
                    Float valueOf = Float.valueOf(1.0f);
                    p12Var.getClass();
                    p12Var.a(x12Var, valueOf);
                    j22Var.i2.b(0.0f);
                    final float M = gl.M(78.0f);
                    uua uuaVar = new uua(new vm4(M));
                    vua vuaVar = new vua(0.0f);
                    uuaVar.m = vuaVar;
                    vuaVar.a(0.75f);
                    uuaVar.m.b(500.0f);
                    uuaVar.b(new yt3() {
                        @Override
                        public final void a(uua uuaVar2, float f, float f2) {
                            kyVar.o = f / M;
                            ((j22) o12.this.e).d.invalidate();
                        }
                    });
                    final gr0 gr0Var = (gr0) obj2;
                    final x12 x12Var2 = (x12) obj;
                    uuaVar.a(new xt3() {
                        @Override
                        public final void a(uua uuaVar2, boolean z, float f, float f2) {
                            j22 j22Var2 = (j22) o12.this.e;
                            if (j22Var2.z2 != uuaVar2) {
                                return;
                            }
                            ky kyVar2 = kyVar;
                            kyVar2.m = false;
                            kyVar2.o = 0.0f;
                            j22Var2.I1.setTranslationY(0.0f);
                            j22Var2.I1.t();
                            j22Var2.d.invalidate();
                            gr0Var.run();
                            x12Var2.setTranslationY(0.0f);
                            j22Var2.u1();
                        }
                    });
                    j22Var.z2 = uuaVar;
                    uuaVar.h();
                    return;
                }
                return;
            case 1:
                zc9 zc9Var = (zc9) obj3;
                cc2 cc2Var = (cc2) obj4;
                View view = (View) obj2;
                if (view instanceof yc2) {
                    ((yc2) view).getTransitionParams().i = false;
                }
                ((ViewPropertyAnimator) obj).setListener(null);
                if (cc2Var.y.remove(zc9Var)) {
                    cc2Var.u(zc9Var);
                    cc2Var.G();
                    return;
                }
                return;
            case 2:
                ((zc9) obj2).a.setAlpha(1.0f);
                ((AnimatorSet) obj).removeAllListeners();
                xi3 xi3Var = (xi3) obj4;
                cm3 cm3Var = (cm3) obj3;
                xi3Var.d(cm3Var.a);
                ArrayList arrayList = xi3Var.y;
                arrayList.remove(cm3Var.a);
                xi3Var.A();
                xi3Var.d(cm3Var.b);
                arrayList.remove(cm3Var.b);
                xi3Var.A();
                return;
            case 3:
                ((ViewPropertyAnimator) obj2).setListener(null);
                View view2 = (View) obj;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
                mj4 mj4Var = (mj4) obj4;
                zc9 zc9Var2 = (zc9) obj3;
                mj4Var.d(zc9Var2);
                mj4Var.A.remove(zc9Var2);
                mj4Var.G();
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
                ((foa) obj4).L1 = false;
                View view3 = (View) obj3;
                if (view3.getParent() != null) {
                    ((zma) obj2).removeView(view3);
                    ((Bitmap) obj).recycle();
                    return;
                }
                return;
            default:
                mrc mrcVar = (mrc) obj4;
                TextView[] textViewArr = mrcVar.a;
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
                mrcVar.f = false;
                CharSequence charSequence = mrcVar.e;
                if (charSequence != null) {
                    if (charSequence.equals("timer")) {
                        mrcVar.e(true);
                    } else {
                        textViewArr[1].setText(mrcVar.e);
                        mrcVar.a(textViewArr[0], textViewArr[1], new lpc(this, (byte) 10));
                    }
                    mrcVar.e = null;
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
