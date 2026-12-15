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

    public k8(wl4 wl4Var, View view) {
        this.a = (byte) 5;
        this.d = wl4Var;
        this.c = view;
        this.b = new ex3(this, (byte) 1);
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 6:
                p54 p54Var = (p54) this.d;
                if (animator.equals(p54Var.N0)) {
                    p54Var.N0 = null;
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
                    jb9 jb9Var = ((c8) view).c;
                    if (jb9Var.getAnimatedDrawable() != null) {
                        jb9Var.getAnimatedDrawable().start();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                zs0 zs0Var = (zs0) obj3;
                a aVar = (a) ((eq) obj2).e;
                if (aVar != null) {
                    aVar.setAlpha(1.0f);
                }
                zs0Var.d.setLayerType(0, null);
                zs0Var.w = false;
                zs0Var.s = null;
                zs0Var.y = null;
                zs0Var.o0(1.0f);
                ((Runnable) obj).run();
                return;
            case 2:
                pz0 pz0Var = (pz0) obj3;
                mz0 mz0Var = (mz0) obj;
                gz0 gz0Var = (gz0) obj2;
                ViewGroup viewGroup = gz0Var.b;
                if (viewGroup == null) {
                    viewGroup = gz0Var.c;
                }
                if (viewGroup != null && gz0Var.m == null && (i = gz0Var.g) > 0 && (i2 = gz0Var.h) > 0) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        pz0.g(viewGroup, -gz0Var.i, new y0(gz0Var, mz0Var, (byte) 10));
                        pz0Var.b = null;
                        pz0Var.invalidate();
                        return;
                    }
                    gz0Var.m = Bitmap.createBitmap(i, i2, Bitmap.Config.RGB_565);
                    Canvas canvas = new Canvas(gz0Var.m);
                    canvas.translate(0.0f, -gz0Var.i);
                    viewGroup.draw(canvas);
                }
                mz0Var.mo23d().setDrawingFromOverlay(false);
                mz0Var.release();
                pz0Var.b = null;
                pz0Var.invalidate();
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                ViewGroup viewGroup2 = (ViewGroup) obj2;
                if (viewGroup2 != null) {
                    chatActivityEnterView.b2.removeView(chatActivityEnterView.f1);
                    viewGroup2.addView(chatActivityEnterView.f1, (ViewGroup.LayoutParams) obj);
                }
                chatActivityEnterView.f1.setAlpha(1.0f);
                chatActivityEnterView.i1.setAlpha(1.0f);
                chatActivityEnterView.h = 0.0f;
                chatActivityEnterView.n = 0.0f;
                chatActivityEnterView.v2();
                nq0 nq0Var = chatActivityEnterView.m0;
                if (nq0Var != null) {
                    nq0Var.setAlpha(0.0f);
                    chatActivityEnterView.m0.setScaleX(0.0f);
                    chatActivityEnterView.m0.setScaleY(0.0f);
                }
                if (chatActivityEnterView.D2 != null && chatActivityEnterView.Q && !chatActivityEnterView.P && oj7.e1().getInt("voiceoncehint", 0) < 3) {
                    chatActivityEnterView.D2.i();
                    return;
                }
                return;
            case 4:
                ((ChatAttachAlertPhotoLayout) obj3).i0 = false;
                ((View) obj).setVisibility(4);
                ((ImageView) obj2).sendAccessibilityEvent(8);
                return;
            case 5:
                if (((wl4) obj3).a) {
                    ((View) obj).postDelayed((ex3) obj2, 300L);
                    return;
                }
                return;
            case 6:
                gg9 gg9Var = (gg9) obj;
                dc5 dc5Var = (dc5) obj2;
                p54 p54Var = (p54) obj3;
                if (animator.equals(p54Var.N0)) {
                    int K0 = dc5Var.K0();
                    gg9Var.setTranslationY(0.0f);
                    if (gg9Var == p54Var.E0) {
                        gg9Var.setPadding(0, bm.M(36.0f), 0, bm.M(44.0f) + p54Var.q2);
                    } else if (gg9Var == p54Var.i0) {
                        gg9Var.setPadding(0, p54Var.c1, 0, bm.M(44.0f) + p54Var.q2);
                    } else if (gg9Var == p54Var.Q) {
                        gg9Var.setPadding(bm.M(5.0f), bm.M(36.0f), bm.M(5.0f), bm.M(44.0f) + p54Var.q2);
                    }
                    if (K0 != -1) {
                        dc5Var.g1(K0, 0);
                    }
                    p54Var.N0 = null;
                    return;
                }
                return;
            case 7:
                zh5 zh5Var = (zh5) obj3;
                zh5Var.O0 = null;
                ((yg5) obj2).F = false;
                yg5 yg5Var = zh5Var.F;
                if (yg5Var != null) {
                    if (yg5Var.getParent() != null) {
                        zh5Var.removeView(zh5Var.F);
                        ((yg5) obj).e();
                    }
                    zh5Var.F = null;
                    return;
                }
                return;
            case 8:
                r06 r06Var = (r06) obj2;
                r06Var.setProgress(0.0f);
                r06Var.invalidate();
                bm.E2(r06Var);
                ViewTreeObserver viewTreeObserver = ((ViewGroup) obj).getViewTreeObserver();
                v06 v06Var = (v06) obj3;
                View view2 = v06Var.f;
                viewTreeObserver.removeOnPreDrawListener(v06Var.F);
                if (v06Var.g0 && !r06Var.a) {
                    if (view2 instanceof u06) {
                        ((u06) view2).setScrimHidden(false);
                    } else {
                        view2.setVisibility(0);
                    }
                    if (view2 instanceof m35) {
                        m35 m35Var = (m35) view2;
                        FrameLayout frameLayout = m35Var.d;
                        frameLayout.invalidate();
                        frameLayout.invalidateDrawable(m35Var.e);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                launchActivity.F0 = null;
                launchActivity.y0.invalidate();
                launchActivity.n0.invalidate();
                launchActivity.n0.setImageDrawable(null);
                g1c g1cVar = launchActivity.n0;
                g1cVar.c = null;
                g1cVar.a.setShader(null);
                g1cVar.n = null;
                g1cVar.r = null;
                launchActivity.n0.setVisibility(8);
                launchActivity.o0.setVisibility(8);
                jb9 jb9Var2 = (jb9) obj2;
                if (jb9Var2 != null) {
                    jb9Var2.setImageDrawable((gb9) obj);
                }
                uv7.e().k(273, new Object[0]);
                if (jb9Var2 != null) {
                    jb9Var2.setVisibility(0);
                }
                om3.F4 = false;
                return;
            case 10:
                igb igbVar = (igb) obj;
                hf8 hf8Var = ((me8) obj3).a;
                hf8Var.V2 = false;
                hf8Var.W2 = 1.0f;
                hf8Var.invalidate();
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    hf8Var.R2 = true;
                    try {
                        hf8Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                igbVar.setAllowDrawReaction(true);
                igbVar.r = true;
                ImageReceiver imageReceiver = igbVar.e;
                if (imageReceiver.y() != null) {
                    imageReceiver.y().J(0, false, true);
                }
                qm qmVar = hf8Var.P2;
                if (qmVar != null) {
                    qmVar.o(hf8Var);
                    hf8Var.P2 = null;
                    return;
                }
                return;
            default:
                paa paaVar = (paa) obj3;
                paaVar.t1 = null;
                paaVar.invalidate();
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ((e98) obj).run();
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
