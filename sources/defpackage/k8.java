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

    public k8(vq4 vq4Var, View view) {
        this.a = (byte) 5;
        this.d = vq4Var;
        this.c = view;
        this.b = new z04(this, (byte) 1);
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 6:
                p94 p94Var = (p94) this.d;
                if (animator.equals(p94Var.Q0)) {
                    p94Var.Q0 = null;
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
                    yj9 yj9Var = ((c8) view).c;
                    if (yj9Var.getAnimatedDrawable() != null) {
                        yj9Var.getAnimatedDrawable().start();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                nu0 nu0Var = (nu0) obj3;
                a aVar = (a) ((fr) obj2).e;
                if (aVar != null) {
                    aVar.setAlpha(1.0f);
                }
                nu0Var.d.setLayerType(0, null);
                nu0Var.w = false;
                nu0Var.s = null;
                nu0Var.y = null;
                nu0Var.u0(1.0f);
                ((Runnable) obj).run();
                return;
            case 2:
                d11 d11Var = (d11) obj3;
                a11 a11Var = (a11) obj;
                u01 u01Var = (u01) obj2;
                ViewGroup viewGroup = u01Var.b;
                if (viewGroup == null) {
                    viewGroup = u01Var.c;
                }
                if (viewGroup != null && u01Var.m == null && (i = u01Var.g) > 0 && (i2 = u01Var.h) > 0) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        d11.g(viewGroup, -u01Var.i, new x0(u01Var, a11Var, (byte) 11));
                        d11Var.b = null;
                        d11Var.invalidate();
                        return;
                    }
                    u01Var.m = Bitmap.createBitmap(i, i2, Bitmap.Config.RGB_565);
                    Canvas canvas = new Canvas(u01Var.m);
                    canvas.translate(0.0f, -u01Var.i);
                    viewGroup.draw(canvas);
                }
                a11Var.mo23d().setDrawingFromOverlay(false);
                a11Var.release();
                d11Var.b = null;
                d11Var.invalidate();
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
                ds0 ds0Var = chatActivityEnterView.p0;
                if (ds0Var != null) {
                    ds0Var.setAlpha(0.0f);
                    chatActivityEnterView.p0.setScaleX(0.0f);
                    chatActivityEnterView.p0.setScaleY(0.0f);
                }
                if (chatActivityEnterView.G2 != null && chatActivityEnterView.T && !chatActivityEnterView.e3() && pq7.f1().getInt("voiceoncehint", 0) < 3) {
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
                if (((vq4) obj3).a) {
                    ((View) obj).postDelayed((z04) obj2, 300L);
                    return;
                }
                return;
            case 6:
                uo9 uo9Var = (uo9) obj;
                ai5 ai5Var = (ai5) obj2;
                p94 p94Var = (p94) obj3;
                if (animator.equals(p94Var.Q0)) {
                    int K0 = ai5Var.K0();
                    uo9Var.setTranslationY(0.0f);
                    if (uo9Var == p94Var.H0) {
                        uo9Var.setPadding(0, cn.M(36.0f), 0, cn.M(44.0f) + p94Var.s2);
                    } else if (uo9Var == p94Var.l0) {
                        uo9Var.setPadding(0, p94Var.f1, 0, cn.M(44.0f) + p94Var.s2);
                    } else if (uo9Var == p94Var.T) {
                        uo9Var.setPadding(cn.M(5.0f), cn.M(36.0f), cn.M(5.0f), cn.M(44.0f) + p94Var.s2);
                    }
                    if (K0 != -1) {
                        ai5Var.g1(K0, 0);
                    }
                    p94Var.Q0 = null;
                    return;
                }
                return;
            case 7:
                zn5 zn5Var = (zn5) obj3;
                zn5Var.R0 = null;
                ((ym5) obj2).I = false;
                ym5 ym5Var = zn5Var.I;
                if (ym5Var != null) {
                    if (ym5Var.getParent() != null) {
                        zn5Var.removeView(zn5Var.I);
                        ((ym5) obj).e();
                    }
                    zn5Var.I = null;
                    return;
                }
                return;
            case 8:
                c76 c76Var = (c76) obj2;
                c76Var.setProgress(0.0f);
                c76Var.invalidate();
                cn.F2(c76Var);
                ViewTreeObserver viewTreeObserver = ((ViewGroup) obj).getViewTreeObserver();
                g76 g76Var = (g76) obj3;
                View view2 = g76Var.f;
                viewTreeObserver.removeOnPreDrawListener(g76Var.F);
                if (g76Var.g0 && !c76Var.a) {
                    if (view2 instanceof f76) {
                        ((f76) view2).setScrimHidden(false);
                    } else {
                        view2.setVisibility(0);
                    }
                    if (view2 instanceof w85) {
                        w85 w85Var = (w85) view2;
                        FrameLayout frameLayout = w85Var.d;
                        frameLayout.invalidate();
                        frameLayout.invalidateDrawable(w85Var.e);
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
                nbc nbcVar = launchActivity.q0;
                nbcVar.c = null;
                nbcVar.a.setShader(null);
                nbcVar.n = null;
                nbcVar.r = null;
                launchActivity.q0.setVisibility(8);
                launchActivity.r0.setVisibility(8);
                yj9 yj9Var2 = (yj9) obj2;
                if (yj9Var2 != null) {
                    yj9Var2.setImageDrawable((vj9) obj);
                }
                j38.e().k(277, new Object[0]);
                if (yj9Var2 != null) {
                    yj9Var2.setVisibility(0);
                }
                gq3.I4 = false;
                return;
            case 10:
                ypb ypbVar = (ypb) obj;
                jn8 jn8Var = ((pm8) obj3).a;
                jn8Var.Y2 = false;
                jn8Var.Z2 = 1.0f;
                jn8Var.invalidate();
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    jn8Var.U2 = true;
                    try {
                        jn8Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                ypbVar.setAllowDrawReaction(true);
                ypbVar.r = true;
                ImageReceiver imageReceiver = ypbVar.e;
                if (imageReceiver.x() != null) {
                    imageReceiver.x().J(0, false, true);
                }
                rn rnVar = jn8Var.S2;
                if (rnVar != null) {
                    rnVar.o(jn8Var);
                    jn8Var.S2 = null;
                    return;
                }
                return;
            default:
                xja xjaVar = (xja) obj3;
                xjaVar.w1 = null;
                xjaVar.invalidate();
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ((tz7) obj).run();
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
