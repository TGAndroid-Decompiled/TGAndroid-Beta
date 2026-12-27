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

    public k8(mq4 mq4Var, View view) {
        this.a = (byte) 5;
        this.d = mq4Var;
        this.c = view;
        this.b = new u04(this, (byte) 1);
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 6:
                j94 j94Var = (j94) this.d;
                if (animator.equals(j94Var.Q0)) {
                    j94Var.Q0 = null;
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
                    tj9 tj9Var = ((c8) view).c;
                    if (tj9Var.getAnimatedDrawable() != null) {
                        tj9Var.getAnimatedDrawable().start();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                iu0 iu0Var = (iu0) obj3;
                a aVar = (a) ((dr) obj2).e;
                if (aVar != null) {
                    aVar.setAlpha(1.0f);
                }
                iu0Var.d.setLayerType(0, null);
                iu0Var.w = false;
                iu0Var.s = null;
                iu0Var.y = null;
                iu0Var.v0(1.0f);
                ((Runnable) obj).run();
                return;
            case 2:
                x01 x01Var = (x01) obj3;
                u01 u01Var = (u01) obj;
                o01 o01Var = (o01) obj2;
                ViewGroup viewGroup = o01Var.b;
                if (viewGroup == null) {
                    viewGroup = o01Var.c;
                }
                if (viewGroup != null && o01Var.m == null && (i = o01Var.g) > 0 && (i2 = o01Var.h) > 0) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        x01.g(viewGroup, -o01Var.i, new x0(o01Var, u01Var, (byte) 11));
                        x01Var.b = null;
                        x01Var.invalidate();
                        return;
                    }
                    o01Var.m = Bitmap.createBitmap(i, i2, Bitmap.Config.RGB_565);
                    Canvas canvas = new Canvas(o01Var.m);
                    canvas.translate(0.0f, -o01Var.i);
                    viewGroup.draw(canvas);
                }
                u01Var.mo22d().setDrawingFromOverlay(false);
                u01Var.release();
                x01Var.b = null;
                x01Var.invalidate();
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
                yr0 yr0Var = chatActivityEnterView.p0;
                if (yr0Var != null) {
                    yr0Var.setAlpha(0.0f);
                    chatActivityEnterView.p0.setScaleX(0.0f);
                    chatActivityEnterView.p0.setScaleY(0.0f);
                }
                if (chatActivityEnterView.G2 != null && chatActivityEnterView.T && !chatActivityEnterView.e3() && kq7.g1().getInt("voiceoncehint", 0) < 3) {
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
                if (((mq4) obj3).a) {
                    ((View) obj).postDelayed((u04) obj2, 300L);
                    return;
                }
                return;
            case 6:
                oo9 oo9Var = (oo9) obj;
                rh5 rh5Var = (rh5) obj2;
                j94 j94Var = (j94) obj3;
                if (animator.equals(j94Var.Q0)) {
                    int K0 = rh5Var.K0();
                    oo9Var.setTranslationY(0.0f);
                    if (oo9Var == j94Var.H0) {
                        oo9Var.setPadding(0, an.M(36.0f), 0, an.M(44.0f) + j94Var.s2);
                    } else if (oo9Var == j94Var.l0) {
                        oo9Var.setPadding(0, j94Var.f1, 0, an.M(44.0f) + j94Var.s2);
                    } else if (oo9Var == j94Var.T) {
                        oo9Var.setPadding(an.M(5.0f), an.M(36.0f), an.M(5.0f), an.M(44.0f) + j94Var.s2);
                    }
                    if (K0 != -1) {
                        rh5Var.g1(K0, 0);
                    }
                    j94Var.Q0 = null;
                    return;
                }
                return;
            case 7:
                qn5 qn5Var = (qn5) obj3;
                qn5Var.R0 = null;
                ((pm5) obj2).I = false;
                pm5 pm5Var = qn5Var.I;
                if (pm5Var != null) {
                    if (pm5Var.getParent() != null) {
                        qn5Var.removeView(qn5Var.I);
                        ((pm5) obj).e();
                    }
                    qn5Var.I = null;
                    return;
                }
                return;
            case 8:
                u66 u66Var = (u66) obj2;
                u66Var.setProgress(0.0f);
                u66Var.invalidate();
                an.F2(u66Var);
                ViewTreeObserver viewTreeObserver = ((ViewGroup) obj).getViewTreeObserver();
                y66 y66Var = (y66) obj3;
                View view2 = y66Var.f;
                viewTreeObserver.removeOnPreDrawListener(y66Var.F);
                if (y66Var.g0 && !u66Var.a) {
                    if (view2 instanceof x66) {
                        ((x66) view2).setScrimHidden(false);
                    } else {
                        view2.setVisibility(0);
                    }
                    if (view2 instanceof r85) {
                        r85 r85Var = (r85) view2;
                        FrameLayout frameLayout = r85Var.d;
                        frameLayout.invalidate();
                        frameLayout.invalidateDrawable(r85Var.e);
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
                pud pudVar = launchActivity.q0;
                pudVar.c = null;
                pudVar.a.setShader(null);
                pudVar.n = null;
                pudVar.r = null;
                launchActivity.q0.setVisibility(8);
                launchActivity.r0.setVisibility(8);
                tj9 tj9Var2 = (tj9) obj2;
                if (tj9Var2 != null) {
                    tj9Var2.setImageDrawable((qj9) obj);
                }
                e38.e().k(277, new Object[0]);
                if (tj9Var2 != null) {
                    tj9Var2.setVisibility(0);
                }
                zp3.I4 = false;
                return;
            case 10:
                rpb rpbVar = (rpb) obj;
                fn8 fn8Var = ((lm8) obj3).a;
                fn8Var.Y2 = false;
                fn8Var.Z2 = 1.0f;
                fn8Var.invalidate();
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    fn8Var.U2 = true;
                    try {
                        fn8Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                rpbVar.setAllowDrawReaction(true);
                rpbVar.r = true;
                ImageReceiver imageReceiver = rpbVar.e;
                if (imageReceiver.x() != null) {
                    imageReceiver.x().J(0, false, true);
                }
                pn pnVar = fn8Var.S2;
                if (pnVar != null) {
                    pnVar.o(fn8Var);
                    fn8Var.S2 = null;
                    return;
                }
                return;
            default:
                pja pjaVar = (pja) obj3;
                pjaVar.w1 = null;
                pjaVar.invalidate();
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ((qs7) obj).run();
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
