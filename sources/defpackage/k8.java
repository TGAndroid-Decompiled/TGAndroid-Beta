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

    public k8(pp4 pp4Var, View view) {
        this.a = (byte) 5;
        this.d = pp4Var;
        this.c = view;
        this.b = new rz3(this, (byte) 1);
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 6:
                i84 i84Var = (i84) this.d;
                if (animator.equals(i84Var.Q0)) {
                    i84Var.Q0 = null;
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
                    ei9 ei9Var = ((c8) view).c;
                    if (ei9Var.getAnimatedDrawable() != null) {
                        ei9Var.getAnimatedDrawable().start();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                nt0 nt0Var = (nt0) obj3;
                a aVar = (a) ((fq) obj2).e;
                if (aVar != null) {
                    aVar.setAlpha(1.0f);
                }
                nt0Var.d.setLayerType(0, null);
                nt0Var.w = false;
                nt0Var.s = null;
                nt0Var.y = null;
                nt0Var.u0(1.0f);
                ((Runnable) obj).run();
                return;
            case 2:
                d01 d01Var = (d01) obj3;
                a01 a01Var = (a01) obj;
                uz0 uz0Var = (uz0) obj2;
                ViewGroup viewGroup = uz0Var.b;
                if (viewGroup == null) {
                    viewGroup = uz0Var.c;
                }
                if (viewGroup != null && uz0Var.m == null && (i = uz0Var.g) > 0 && (i2 = uz0Var.h) > 0) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        d01.g(viewGroup, -uz0Var.i, new x0(uz0Var, a01Var, (byte) 10));
                        d01Var.b = null;
                        d01Var.invalidate();
                        return;
                    }
                    uz0Var.m = Bitmap.createBitmap(i, i2, Bitmap.Config.RGB_565);
                    Canvas canvas = new Canvas(uz0Var.m);
                    canvas.translate(0.0f, -uz0Var.i);
                    viewGroup.draw(canvas);
                }
                a01Var.mo22d().setDrawingFromOverlay(false);
                a01Var.release();
                d01Var.b = null;
                d01Var.invalidate();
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
                chatActivityEnterView.y2();
                dr0 dr0Var = chatActivityEnterView.p0;
                if (dr0Var != null) {
                    dr0Var.setAlpha(0.0f);
                    chatActivityEnterView.p0.setScaleX(0.0f);
                    chatActivityEnterView.p0.setScaleY(0.0f);
                }
                if (chatActivityEnterView.G2 != null && chatActivityEnterView.T && !chatActivityEnterView.Y2() && ep7.e1().getInt("voiceoncehint", 0) < 3) {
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
                if (((pp4) obj3).a) {
                    ((View) obj).postDelayed((rz3) obj2, 300L);
                    return;
                }
                return;
            case 6:
                bn9 bn9Var = (bn9) obj;
                tg5 tg5Var = (tg5) obj2;
                i84 i84Var = (i84) obj3;
                if (animator.equals(i84Var.Q0)) {
                    int K0 = tg5Var.K0();
                    bn9Var.setTranslationY(0.0f);
                    if (bn9Var == i84Var.H0) {
                        bn9Var.setPadding(0, cm.M(36.0f), 0, cm.M(44.0f) + i84Var.s2);
                    } else if (bn9Var == i84Var.l0) {
                        bn9Var.setPadding(0, i84Var.f1, 0, cm.M(44.0f) + i84Var.s2);
                    } else if (bn9Var == i84Var.T) {
                        bn9Var.setPadding(cm.M(5.0f), cm.M(36.0f), cm.M(5.0f), cm.M(44.0f) + i84Var.s2);
                    }
                    if (K0 != -1) {
                        tg5Var.g1(K0, 0);
                    }
                    i84Var.Q0 = null;
                    return;
                }
                return;
            case 7:
                sm5 sm5Var = (sm5) obj3;
                sm5Var.R0 = null;
                ((rl5) obj2).I = false;
                rl5 rl5Var = sm5Var.I;
                if (rl5Var != null) {
                    if (rl5Var.getParent() != null) {
                        sm5Var.removeView(sm5Var.I);
                        ((rl5) obj).e();
                    }
                    sm5Var.I = null;
                    return;
                }
                return;
            case 8:
                u56 u56Var = (u56) obj2;
                u56Var.setProgress(0.0f);
                u56Var.invalidate();
                cm.E2(u56Var);
                ViewTreeObserver viewTreeObserver = ((ViewGroup) obj).getViewTreeObserver();
                y56 y56Var = (y56) obj3;
                View view2 = y56Var.f;
                viewTreeObserver.removeOnPreDrawListener(y56Var.F);
                if (y56Var.g0 && !u56Var.a) {
                    if (view2 instanceof x56) {
                        ((x56) view2).setScrimHidden(false);
                    } else {
                        view2.setVisibility(0);
                    }
                    if (view2 instanceof o75) {
                        o75 o75Var = (o75) view2;
                        FrameLayout frameLayout = o75Var.d;
                        frameLayout.invalidate();
                        frameLayout.invalidateDrawable(o75Var.e);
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
                l9c l9cVar = launchActivity.q0;
                l9cVar.c = null;
                l9cVar.a.setShader(null);
                l9cVar.n = null;
                l9cVar.r = null;
                launchActivity.q0.setVisibility(8);
                launchActivity.r0.setVisibility(8);
                ei9 ei9Var2 = (ei9) obj2;
                if (ei9Var2 != null) {
                    ei9Var2.setImageDrawable((bi9) obj);
                }
                v18.e().k(273, new Object[0]);
                if (ei9Var2 != null) {
                    ei9Var2.setVisibility(0);
                }
                bp3.I4 = false;
                return;
            case 10:
                znb znbVar = (znb) obj;
                xl8 xl8Var = ((dl8) obj3).a;
                xl8Var.Y2 = false;
                xl8Var.Z2 = 1.0f;
                xl8Var.invalidate();
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    xl8Var.U2 = true;
                    try {
                        xl8Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                znbVar.setAllowDrawReaction(true);
                znbVar.r = true;
                ImageReceiver imageReceiver = znbVar.e;
                if (imageReceiver.x() != null) {
                    imageReceiver.x().J(0, false, true);
                }
                rm rmVar = xl8Var.S2;
                if (rmVar != null) {
                    rmVar.o(xl8Var);
                    xl8Var.S2 = null;
                    return;
                }
                return;
            default:
                iia iiaVar = (iia) obj3;
                iiaVar.w1 = null;
                iiaVar.invalidate();
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ((uf8) obj).run();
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
