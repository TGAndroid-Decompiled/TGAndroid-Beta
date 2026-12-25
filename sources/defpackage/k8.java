package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
public final class k8 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public k8(tq4 tq4Var, View view) {
        this.a = (byte) 5;
        this.d = tq4Var;
        this.c = view;
        this.b = new x04(this, (byte) 1);
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 6:
                n94 n94Var = (n94) this.d;
                if (animator.equals(n94Var.Q0)) {
                    n94Var.Q0 = null;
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
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj3).y.remove((AnimatorSet) obj2);
                View view = (View) obj;
                if (view instanceof c8) {
                    yi9 yi9Var = ((c8) view).c;
                    if (yi9Var.getAnimatedDrawable() != null) {
                        yi9Var.getAnimatedDrawable().start();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                mu0 mu0Var = (mu0) obj3;
                a aVar = (a) ((fr) obj2).e;
                if (aVar != null) {
                    aVar.setAlpha(1.0f);
                }
                mu0Var.d.setLayerType(0, null);
                mu0Var.w = false;
                mu0Var.s = null;
                mu0Var.y = null;
                mu0Var.v0(1.0f);
                ((Runnable) obj).run();
                return;
            case 2:
                c11 c11Var = (c11) obj3;
                z01 z01Var = (z01) obj;
                t01 t01Var = (t01) obj2;
                ViewGroup viewGroup = t01Var.b;
                if (viewGroup == null) {
                    viewGroup = t01Var.c;
                }
                if (viewGroup != null && t01Var.m == null && (i = t01Var.g) > 0 && (i2 = t01Var.h) > 0) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        c11.g(viewGroup, -t01Var.i, new x0(t01Var, z01Var, (byte) 11));
                        c11Var.b = null;
                        c11Var.invalidate();
                        return;
                    }
                    t01Var.m = Bitmap.createBitmap(i, i2, Bitmap.Config.RGB_565);
                    Canvas canvas = new Canvas(t01Var.m);
                    canvas.translate(0.0f, -t01Var.i);
                    viewGroup.draw(canvas);
                }
                z01Var.d().setDrawingFromOverlay(false);
                z01Var.release();
                c11Var.b = null;
                c11Var.invalidate();
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                ViewGroup viewGroup2 = (ViewGroup) obj2;
                if (viewGroup2 != null) {
                    chatActivityEnterView.e2.removeView(chatActivityEnterView.i1);
                    viewGroup2.addView(chatActivityEnterView.i1, (ViewGroup.LayoutParams) obj);
                }
                chatActivityEnterView.i1.setAlpha(1.0f);
                chatActivityEnterView.l1.setAlpha(1.0f);
                chatActivityEnterView.h = 0.0f;
                chatActivityEnterView.n = 0.0f;
                chatActivityEnterView.E2();
                cs0 cs0Var = chatActivityEnterView.p0;
                if (cs0Var != null) {
                    cs0Var.setAlpha(0.0f);
                    chatActivityEnterView.p0.setScaleX(0.0f);
                    chatActivityEnterView.p0.setScaleY(0.0f);
                }
                if (chatActivityEnterView.G2 != null && chatActivityEnterView.T && !chatActivityEnterView.f3() && cq7.g1().getInt("voiceoncehint", 0) < 3) {
                    chatActivityEnterView.G2.k();
                    return;
                }
                return;
            case 4:
                ((ChatAttachAlertPhotoLayout) obj3).l0 = false;
                ((View) obj).setVisibility(4);
                ((ImageView) obj2).sendAccessibilityEvent(8);
                return;
            case 5:
                if (((tq4) obj3).a) {
                    ((View) obj).postDelayed((x04) obj2, 300L);
                    return;
                }
                return;
            case 6:
                un9 un9Var = (un9) obj;
                wh5 wh5Var = (wh5) obj2;
                n94 n94Var = (n94) obj3;
                if (animator.equals(n94Var.Q0)) {
                    int K0 = wh5Var.K0();
                    un9Var.setTranslationY(0.0f);
                    if (un9Var == n94Var.H0) {
                        un9Var.setPadding(0, cn.M(36.0f), 0, cn.M(44.0f) + n94Var.s2);
                    } else if (un9Var == n94Var.l0) {
                        un9Var.setPadding(0, n94Var.f1, 0, cn.M(44.0f) + n94Var.s2);
                    } else if (un9Var == n94Var.T) {
                        un9Var.setPadding(cn.M(5.0f), cn.M(36.0f), cn.M(5.0f), cn.M(44.0f) + n94Var.s2);
                    }
                    if (K0 != -1) {
                        wh5Var.g1(K0, 0);
                    }
                    n94Var.Q0 = null;
                    return;
                }
                return;
            case 7:
                vn5 vn5Var = (vn5) obj3;
                vn5Var.R0 = null;
                ((um5) obj2).I = false;
                um5 um5Var = vn5Var.I;
                if (um5Var != null) {
                    if (um5Var.getParent() != null) {
                        vn5Var.removeView(vn5Var.I);
                        ((um5) obj).e();
                    }
                    vn5Var.I = null;
                    return;
                }
                return;
            case 8:
                z66 z66Var = (z66) obj2;
                z66Var.setProgress(0.0f);
                z66Var.invalidate();
                cn.F2(z66Var);
                ViewTreeObserver viewTreeObserver = ((ViewGroup) obj).getViewTreeObserver();
                d76 d76Var = (d76) obj3;
                View view2 = d76Var.f;
                viewTreeObserver.removeOnPreDrawListener(d76Var.F);
                if (d76Var.g0 && !z66Var.a) {
                    if (view2 instanceof c76) {
                        ((c76) view2).setScrimHidden(false);
                    } else {
                        view2.setVisibility(0);
                    }
                    if (view2 instanceof u85) {
                        u85 u85Var = (u85) view2;
                        FrameLayout frameLayout = u85Var.d;
                        frameLayout.invalidate();
                        frameLayout.invalidateDrawable(u85Var.e);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                launchActivity.I0 = null;
                launchActivity.B0.invalidate();
                launchActivity.q0.invalidate();
                launchActivity.q0.setImageDrawable(null);
                eac eacVar = launchActivity.q0;
                eacVar.c = null;
                eacVar.a.setShader(null);
                eacVar.n = null;
                eacVar.r = null;
                launchActivity.q0.setVisibility(8);
                launchActivity.r0.setVisibility(8);
                yi9 yi9Var2 = (yi9) obj2;
                if (yi9Var2 != null) {
                    yi9Var2.setImageDrawable((vi9) obj);
                }
                v28.e().k(277, new Object[0]);
                if (yi9Var2 != null) {
                    yi9Var2.setVisibility(0);
                }
                eq3.I4 = false;
                return;
            case 10:
                yob yobVar = (yob) obj;
                jm8 jm8Var = ((pl8) obj3).a;
                jm8Var.Y2 = false;
                jm8Var.Z2 = 1.0f;
                jm8Var.invalidate();
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    jm8Var.U2 = true;
                    try {
                        jm8Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                yobVar.setAllowDrawReaction(true);
                yobVar.r = true;
                ImageReceiver imageReceiver = yobVar.e;
                if (imageReceiver.x() != null) {
                    imageReceiver.x().J(0, false, true);
                }
                rn rnVar = jm8Var.S2;
                if (rnVar != null) {
                    rnVar.o(jm8Var);
                    jm8Var.S2 = null;
                    return;
                }
                return;
            default:
                xia xiaVar = (xia) obj3;
                xiaVar.w1 = null;
                xiaVar.invalidate();
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ((fz7) obj).run();
                    return;
                }
                return;
        }
    }

    public k8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public k8(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, View view, ImageView imageView) {
        this.a = (byte) 4;
        this.d = chatAttachAlertPhotoLayout;
        this.c = view;
        this.b = imageView;
    }
}
