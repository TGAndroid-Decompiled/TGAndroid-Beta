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

    public k8(hl4 hl4Var, View view) {
        this.a = (byte) 5;
        this.d = hl4Var;
        this.c = view;
        this.b = new qw3(this, (byte) 1);
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 6:
                a54 a54Var = (a54) this.d;
                if (animator.equals(a54Var.N0)) {
                    a54Var.N0 = null;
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
                    la9 la9Var = ((c8) view).c;
                    if (la9Var.getAnimatedDrawable() != null) {
                        la9Var.getAnimatedDrawable().start();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                zs0 zs0Var = (zs0) obj3;
                a aVar = (a) ((dq) obj2).e;
                if (aVar != null) {
                    aVar.setAlpha(1.0f);
                }
                zs0Var.d.setLayerType(0, null);
                zs0Var.w = false;
                zs0Var.s = null;
                zs0Var.y = null;
                zs0Var.n0(1.0f);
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
                mz0Var.mo22d().setDrawingFromOverlay(false);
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
                mq0 mq0Var = chatActivityEnterView.m0;
                if (mq0Var != null) {
                    mq0Var.setAlpha(0.0f);
                    chatActivityEnterView.m0.setScaleX(0.0f);
                    chatActivityEnterView.m0.setScaleY(0.0f);
                }
                if (chatActivityEnterView.D2 != null && chatActivityEnterView.Q && !chatActivityEnterView.P && xi7.e1().getInt("voiceoncehint", 0) < 3) {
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
                if (((hl4) obj3).a) {
                    ((View) obj).postDelayed((qw3) obj2, 300L);
                    return;
                }
                return;
            case 6:
                hf9 hf9Var = (hf9) obj;
                gb5 gb5Var = (gb5) obj2;
                a54 a54Var = (a54) obj3;
                if (animator.equals(a54Var.N0)) {
                    int K0 = gb5Var.K0();
                    hf9Var.setTranslationY(0.0f);
                    if (hf9Var == a54Var.E0) {
                        hf9Var.setPadding(0, bm.M(36.0f), 0, bm.M(44.0f) + a54Var.q2);
                    } else if (hf9Var == a54Var.i0) {
                        hf9Var.setPadding(0, a54Var.c1, 0, bm.M(44.0f) + a54Var.q2);
                    } else if (hf9Var == a54Var.Q) {
                        hf9Var.setPadding(bm.M(5.0f), bm.M(36.0f), bm.M(5.0f), bm.M(44.0f) + a54Var.q2);
                    }
                    if (K0 != -1) {
                        gb5Var.g1(K0, 0);
                    }
                    a54Var.N0 = null;
                    return;
                }
                return;
            case 7:
                zg5 zg5Var = (zg5) obj3;
                zg5Var.O0 = null;
                ((yf5) obj2).F = false;
                yf5 yf5Var = zg5Var.F;
                if (yf5Var != null) {
                    if (yf5Var.getParent() != null) {
                        zg5Var.removeView(zg5Var.F);
                        ((yf5) obj).e();
                    }
                    zg5Var.F = null;
                    return;
                }
                return;
            case 8:
                sz5 sz5Var = (sz5) obj2;
                sz5Var.setProgress(0.0f);
                sz5Var.invalidate();
                bm.E2(sz5Var);
                ViewTreeObserver viewTreeObserver = ((ViewGroup) obj).getViewTreeObserver();
                wz5 wz5Var = (wz5) obj3;
                View view2 = wz5Var.f;
                viewTreeObserver.removeOnPreDrawListener(wz5Var.F);
                if (wz5Var.g0 && !sz5Var.a) {
                    if (view2 instanceof vz5) {
                        ((vz5) view2).setScrimHidden(false);
                    } else {
                        view2.setVisibility(0);
                    }
                    if (view2 instanceof u25) {
                        u25 u25Var = (u25) view2;
                        FrameLayout frameLayout = u25Var.d;
                        frameLayout.invalidate();
                        frameLayout.invalidateDrawable(u25Var.e);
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
                hzb hzbVar = launchActivity.n0;
                hzbVar.c = null;
                hzbVar.a.setShader(null);
                hzbVar.n = null;
                hzbVar.r = null;
                launchActivity.n0.setVisibility(8);
                launchActivity.o0.setVisibility(8);
                la9 la9Var2 = (la9) obj2;
                if (la9Var2 != null) {
                    la9Var2.setImageDrawable((ia9) obj);
                }
                dv7.e().k(273, new Object[0]);
                if (la9Var2 != null) {
                    la9Var2.setVisibility(0);
                }
                bm3.F4 = false;
                return;
            case 10:
                veb vebVar = (veb) obj;
                ie8 ie8Var = ((nd8) obj3).a;
                ie8Var.U2 = false;
                ie8Var.V2 = 1.0f;
                ie8Var.invalidate();
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    ie8Var.Q2 = true;
                    try {
                        ie8Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                vebVar.setAllowDrawReaction(true);
                vebVar.r = true;
                ImageReceiver imageReceiver = vebVar.e;
                if (imageReceiver.y() != null) {
                    imageReceiver.y().J(0, false, true);
                }
                qm qmVar = ie8Var.O2;
                if (qmVar != null) {
                    qmVar.o(ie8Var);
                    ie8Var.O2 = null;
                    return;
                }
                return;
            default:
                m9a m9aVar = (m9a) obj3;
                m9aVar.t1 = null;
                m9aVar.invalidate();
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ((ww7) obj).run();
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
