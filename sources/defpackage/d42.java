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
public final class d42 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public d42(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                if (view instanceof dg2) {
                    ((dg2) view).getTransitionParams().i = false;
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
                y42 y42Var = (y42) obj4;
                if (y42Var.C2 == animator) {
                    e42 e42Var = y42Var.m1;
                    m42 m42Var = y42Var.K1;
                    Float valueOf = Float.valueOf(1.0f);
                    e42Var.getClass();
                    e42Var.a(m42Var, valueOf);
                    y42Var.l2.b(0.0f);
                    final float M = cn.M(78.0f);
                    h8b h8bVar = new h8b(new rt4(M));
                    i8b i8bVar = new i8b(0.0f);
                    h8bVar.m = i8bVar;
                    i8bVar.a(0.75f);
                    h8bVar.m.b(500.0f);
                    h8bVar.b(new kz3() {
                        @Override
                        public final void a(h8b h8bVar2, float f, float f2) {
                            p00Var.o = f / M;
                            ((y42) d42.this.e).d.invalidate();
                        }
                    });
                    final tt0 tt0Var = (tt0) obj2;
                    final m42 m42Var2 = (m42) obj;
                    h8bVar.a(new jz3() {
                        @Override
                        public final void a(h8b h8bVar2, boolean z, float f, float f2) {
                            y42 y42Var2 = (y42) d42.this.e;
                            if (y42Var2.C2 != h8bVar2) {
                                return;
                            }
                            p00 p00Var2 = p00Var;
                            p00Var2.m = false;
                            p00Var2.o = 0.0f;
                            y42Var2.L1.setTranslationY(0.0f);
                            y42Var2.L1.u();
                            y42Var2.d.invalidate();
                            tt0Var.run();
                            m42Var2.setTranslationY(0.0f);
                            y42Var2.u1();
                        }
                    });
                    y42Var.C2 = h8bVar;
                    h8bVar.h();
                    return;
                }
                return;
            case 1:
                vo9 vo9Var = (vo9) obj3;
                ff2 ff2Var = (ff2) obj4;
                View view = (View) obj2;
                if (view instanceof dg2) {
                    ((dg2) view).getTransitionParams().i = false;
                }
                ((ViewPropertyAnimator) obj).setListener(null);
                if (ff2Var.y.remove(vo9Var)) {
                    ff2Var.u(vo9Var);
                    ff2Var.G();
                    return;
                }
                return;
            case 2:
                ((vo9) obj2).a.setAlpha(1.0f);
                ((AnimatorSet) obj).removeAllListeners();
                do3 do3Var = (do3) obj4;
                ir3 ir3Var = (ir3) obj3;
                do3Var.d(ir3Var.a);
                ArrayList arrayList = do3Var.y;
                arrayList.remove(ir3Var.a);
                do3Var.A();
                do3Var.d(ir3Var.b);
                arrayList.remove(ir3Var.b);
                do3Var.A();
                return;
            case 3:
                ((ViewPropertyAnimator) obj2).setListener(null);
                View view2 = (View) obj;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
                hq4 hq4Var = (hq4) obj4;
                vo9 vo9Var2 = (vo9) obj3;
                hq4Var.d(vo9Var2);
                hq4Var.A.remove(vo9Var2);
                hq4Var.G();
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
                ((a1b) obj4).x1 = false;
                View view3 = (View) obj3;
                if (view3.getParent() != null) {
                    ((wza) obj2).removeView(view3);
                    ((Bitmap) obj).recycle();
                    return;
                }
                return;
            default:
                b8d b8dVar = (b8d) obj4;
                TextView[] textViewArr = b8dVar.a;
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
                b8dVar.f = false;
                CharSequence charSequence = b8dVar.e;
                if (charSequence != null) {
                    if (charSequence.equals("timer")) {
                        b8dVar.e(true);
                    } else {
                        textViewArr[1].setText(b8dVar.e);
                        b8dVar.a(textViewArr[0], textViewArr[1], new z5d(this, (byte) 8));
                    }
                    b8dVar.e = null;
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
