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
import java.util.concurrent.atomic.AtomicBoolean;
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

    public k8(gk4 gk4Var, View view) {
        this.a = (byte) 6;
        this.d = gk4Var;
        this.c = view;
        this.b = new bt3(this, (byte) 3);
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 7:
                w34 w34Var = (w34) this.d;
                if (animator.equals(w34Var.Q0)) {
                    w34Var.Q0 = null;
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
                    d79 d79Var = ((c8) view).c;
                    if (d79Var.getAnimatedDrawable() != null) {
                        d79Var.getAnimatedDrawable().start();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                zs0 zs0Var = (zs0) obj3;
                a aVar = (a) ((sq) obj2).e;
                if (aVar != null) {
                    aVar.setAlpha(1.0f);
                }
                zs0Var.d.setLayerType(0, null);
                zs0Var.w = false;
                zs0Var.s = null;
                zs0Var.y = null;
                zs0Var.u0(1.0f);
                ((Runnable) obj).run();
                return;
            case 2:
                mz0 mz0Var = (mz0) obj3;
                jz0 jz0Var = (jz0) obj;
                cz0 cz0Var = (cz0) obj2;
                ViewGroup viewGroup = cz0Var.b;
                if (viewGroup == null) {
                    viewGroup = cz0Var.c;
                }
                if (viewGroup != null && cz0Var.m == null && (i = cz0Var.g) > 0 && (i2 = cz0Var.h) > 0) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        mz0.g(viewGroup, -cz0Var.i, new x0(cz0Var, jz0Var, (byte) 11));
                        mz0Var.b = null;
                        mz0Var.invalidate();
                        return;
                    }
                    cz0Var.m = Bitmap.createBitmap(i, i2, Bitmap.Config.RGB_565);
                    Canvas canvas = new Canvas(cz0Var.m);
                    canvas.translate(0.0f, -cz0Var.i);
                    viewGroup.draw(canvas);
                }
                jz0Var.mo24d().setDrawingFromOverlay(false);
                jz0Var.release();
                mz0Var.b = null;
                mz0Var.invalidate();
                return;
            case 3:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                if (!atomicBoolean.get()) {
                    atomicBoolean.set(true);
                    ((aa6) obj).setText((String) obj3);
                    return;
                }
                return;
            case 4:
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
                chatActivityEnterView.F2();
                sq0 sq0Var = chatActivityEnterView.p0;
                if (sq0Var != null) {
                    sq0Var.setAlpha(0.0f);
                    chatActivityEnterView.p0.setScaleX(0.0f);
                    chatActivityEnterView.p0.setScaleY(0.0f);
                }
                if (chatActivityEnterView.G2 != null && chatActivityEnterView.T && !chatActivityEnterView.g3() && gg7.g1().getInt("voiceoncehint", 0) < 3) {
                    chatActivityEnterView.G2.k();
                    return;
                }
                return;
            case 5:
                ((ChatAttachAlertPhotoLayout) obj3).l0 = false;
                ((View) obj).setVisibility(4);
                ((ImageView) obj2).sendAccessibilityEvent(8);
                return;
            case 6:
                if (((gk4) obj3).b) {
                    ((View) obj).postDelayed((bt3) obj2, 300L);
                    return;
                }
                return;
            case 7:
                rb9 rb9Var = (rb9) obj;
                va5 va5Var = (va5) obj2;
                w34 w34Var = (w34) obj3;
                if (animator.equals(w34Var.Q0)) {
                    int K0 = va5Var.K0();
                    rb9Var.setTranslationY(0.0f);
                    if (rb9Var == w34Var.H0) {
                        rb9Var.setPadding(0, pm.M(36.0f), 0, pm.M(44.0f) + w34Var.s2);
                    } else if (rb9Var == w34Var.l0) {
                        rb9Var.setPadding(0, w34Var.f1, 0, pm.M(44.0f) + w34Var.s2);
                    } else if (rb9Var == w34Var.T) {
                        rb9Var.setPadding(pm.M(5.0f), pm.M(36.0f), pm.M(5.0f), pm.M(44.0f) + w34Var.s2);
                    }
                    if (K0 != -1) {
                        va5Var.g1(K0, 0);
                    }
                    w34Var.Q0 = null;
                    return;
                }
                return;
            case 8:
                jf5 jf5Var = (jf5) obj3;
                jf5Var.R0 = null;
                ((qe5) obj2).I = false;
                qe5 qe5Var = jf5Var.I;
                if (qe5Var != null) {
                    if (qe5Var.getParent() != null) {
                        jf5Var.removeView(jf5Var.I);
                        ((qe5) obj).e();
                    }
                    jf5Var.I = null;
                    return;
                }
                return;
            case 9:
                sx5 sx5Var = (sx5) obj2;
                sx5Var.setProgress(0.0f);
                sx5Var.invalidate();
                pm.F2(sx5Var);
                ViewTreeObserver viewTreeObserver = ((ViewGroup) obj).getViewTreeObserver();
                wx5 wx5Var = (wx5) obj3;
                View view2 = wx5Var.f;
                viewTreeObserver.removeOnPreDrawListener(wx5Var.F);
                if (wx5Var.g0 && !sx5Var.a) {
                    if (view2 instanceof vx5) {
                        ((vx5) view2).setScrimHidden(false);
                    } else {
                        view2.setVisibility(0);
                    }
                    if (view2 instanceof x15) {
                        x15 x15Var = (x15) view2;
                        FrameLayout frameLayout = x15Var.d;
                        frameLayout.invalidate();
                        frameLayout.invalidateDrawable(x15Var.e);
                        return;
                    }
                    return;
                }
                return;
            case 10:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                launchActivity.I0 = null;
                launchActivity.B0.invalidate();
                launchActivity.q0.invalidate();
                launchActivity.q0.setImageDrawable(null);
                qxe qxeVar = launchActivity.q0;
                qxeVar.c = null;
                qxeVar.a.setShader(null);
                qxeVar.n = null;
                qxeVar.r = null;
                launchActivity.q0.setVisibility(8);
                launchActivity.r0.setVisibility(8);
                d79 d79Var2 = (d79) obj2;
                if (d79Var2 != null) {
                    d79Var2.setImageDrawable((a79) obj);
                }
                ws7.e().k(277, new Object[0]);
                if (d79Var2 != null) {
                    d79Var2.setVisibility(0);
                }
                jl3.I4 = false;
                return;
            case 11:
                x8b x8bVar = (x8b) obj;
                xb8 xb8Var = ((db8) obj3).a;
                xb8Var.Y2 = false;
                xb8Var.Z2 = 1.0f;
                xb8Var.invalidate();
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    xb8Var.U2 = true;
                    try {
                        xb8Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                x8bVar.setAllowDrawReaction(true);
                x8bVar.r = true;
                ImageReceiver imageReceiver = x8bVar.e;
                if (imageReceiver.x() != null) {
                    imageReceiver.x().J(0, false, true);
                }
                en enVar = xb8Var.S2;
                if (enVar != null) {
                    enVar.o(xb8Var);
                    xb8Var.S2 = null;
                    return;
                }
                return;
            default:
                q5a q5aVar = (q5a) obj3;
                q5aVar.w1 = null;
                q5aVar.invalidate();
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ((li7) obj).run();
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
        this.a = (byte) 5;
        this.d = chatAttachAlertPhotoLayout;
        this.c = view;
        this.b = imageView;
    }

    public k8(AtomicBoolean atomicBoolean, aa6 aa6Var, String str) {
        this.a = (byte) 3;
        this.b = atomicBoolean;
        this.c = aa6Var;
        this.d = str;
    }
}
