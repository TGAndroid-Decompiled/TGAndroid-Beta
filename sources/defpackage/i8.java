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
public final class i8 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public i8(qk4 qk4Var, View view) {
        this.a = (byte) 5;
        this.d = qk4Var;
        this.c = view;
        this.b = new fw3(this, (byte) 1);
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 6:
                r44 r44Var = (r44) this.d;
                if (animator.equals(r44Var.N0)) {
                    r44Var.N0 = null;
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
                if (view instanceof a8) {
                    o79 o79Var = ((a8) view).c;
                    if (o79Var.getAnimatedDrawable() != null) {
                        o79Var.getAnimatedDrawable().start();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                os0 os0Var = (os0) obj3;
                a aVar = (a) ((qp) obj2).e;
                if (aVar != null) {
                    aVar.setAlpha(1.0f);
                }
                os0Var.d.setLayerType(0, null);
                os0Var.w = false;
                os0Var.s = null;
                os0Var.y = null;
                os0Var.n0(1.0f);
                ((Runnable) obj).run();
                return;
            case 2:
                ez0 ez0Var = (ez0) obj3;
                bz0 bz0Var = (bz0) obj;
                vy0 vy0Var = (vy0) obj2;
                ViewGroup viewGroup = vy0Var.b;
                if (viewGroup == null) {
                    viewGroup = vy0Var.c;
                }
                if (viewGroup != null && vy0Var.m == null && (i = vy0Var.g) > 0 && (i2 = vy0Var.h) > 0) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        ez0.g(viewGroup, -vy0Var.i, new y0(vy0Var, bz0Var, (byte) 9));
                        ez0Var.b = null;
                        ez0Var.invalidate();
                        return;
                    }
                    vy0Var.m = Bitmap.createBitmap(i, i2, Bitmap.Config.RGB_565);
                    Canvas canvas = new Canvas(vy0Var.m);
                    canvas.translate(0.0f, -vy0Var.i);
                    viewGroup.draw(canvas);
                }
                bz0Var.mo9d().setDrawingFromOverlay(false);
                bz0Var.release();
                ez0Var.b = null;
                ez0Var.invalidate();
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
                chatActivityEnterView.x2();
                bq0 bq0Var = chatActivityEnterView.m0;
                if (bq0Var != null) {
                    bq0Var.setAlpha(0.0f);
                    chatActivityEnterView.m0.setScaleX(0.0f);
                    chatActivityEnterView.m0.setScaleY(0.0f);
                }
                if (chatActivityEnterView.D2 != null && chatActivityEnterView.Q && !chatActivityEnterView.P && zg7.e1().getInt("voiceoncehint", 0) < 3) {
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
                if (((qk4) obj3).a) {
                    ((View) obj).postDelayed((fw3) obj2, 300L);
                    return;
                }
                return;
            case 6:
                mc9 mc9Var = (mc9) obj;
                m95 m95Var = (m95) obj2;
                r44 r44Var = (r44) obj3;
                if (animator.equals(r44Var.N0)) {
                    int K0 = m95Var.K0();
                    mc9Var.setTranslationY(0.0f);
                    if (mc9Var == r44Var.E0) {
                        mc9Var.setPadding(0, ol.M(36.0f), 0, ol.M(44.0f) + r44Var.q2);
                    } else if (mc9Var == r44Var.i0) {
                        mc9Var.setPadding(0, r44Var.c1, 0, ol.M(44.0f) + r44Var.q2);
                    } else if (mc9Var == r44Var.Q) {
                        mc9Var.setPadding(ol.M(5.0f), ol.M(36.0f), ol.M(5.0f), ol.M(44.0f) + r44Var.q2);
                    }
                    if (K0 != -1) {
                        m95Var.g1(K0, 0);
                    }
                    r44Var.N0 = null;
                    return;
                }
                return;
            case 7:
                hf5 hf5Var = (hf5) obj3;
                hf5Var.O0 = null;
                ((fe5) obj2).F = false;
                fe5 fe5Var = hf5Var.F;
                if (fe5Var != null) {
                    if (fe5Var.getParent() != null) {
                        hf5Var.removeView(hf5Var.F);
                        ((fe5) obj).e();
                    }
                    hf5Var.F = null;
                    return;
                }
                return;
            case 8:
                yx5 yx5Var = (yx5) obj2;
                yx5Var.setProgress(0.0f);
                yx5Var.invalidate();
                ol.C2(yx5Var);
                ViewTreeObserver viewTreeObserver = ((ViewGroup) obj).getViewTreeObserver();
                cy5 cy5Var = (cy5) obj3;
                View view2 = cy5Var.f;
                viewTreeObserver.removeOnPreDrawListener(cy5Var.D);
                if (cy5Var.a0) {
                    if (view2 instanceof by5) {
                        ((by5) view2).setScrimHidden(false);
                    } else {
                        view2.setVisibility(0);
                    }
                    if (view2 instanceof b15) {
                        b15 b15Var = (b15) view2;
                        FrameLayout frameLayout = b15Var.d;
                        frameLayout.invalidate();
                        frameLayout.invalidateDrawable(b15Var.e);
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
                rwb rwbVar = launchActivity.n0;
                rwbVar.c = null;
                rwbVar.a.setShader(null);
                rwbVar.n = null;
                rwbVar.r = null;
                launchActivity.n0.setVisibility(8);
                launchActivity.o0.setVisibility(8);
                o79 o79Var2 = (o79) obj2;
                if (o79Var2 != null) {
                    o79Var2.setImageDrawable((l79) obj);
                }
                es7.e().k(271, new Object[0]);
                if (o79Var2 != null) {
                    o79Var2.setVisibility(0);
                }
                rl3.E4 = false;
                return;
            case 10:
                bcb bcbVar = (bcb) obj;
                ob8 ob8Var = ((sa8) obj3).a;
                ob8Var.o3 = false;
                ob8Var.p3 = 1.0f;
                ob8Var.invalidate();
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    ob8Var.k3 = true;
                    try {
                        ob8Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                bcbVar.setAllowDrawReaction(true);
                bcbVar.r = true;
                ImageReceiver imageReceiver = bcbVar.e;
                if (imageReceiver.y() != null) {
                    imageReceiver.y().I(0, false, true);
                }
                dm dmVar = ob8Var.i3;
                if (dmVar != null) {
                    dmVar.o(ob8Var);
                    ob8Var.i3 = null;
                    return;
                }
                return;
            default:
                y6a y6aVar = (y6a) obj3;
                y6aVar.t1 = null;
                y6aVar.invalidate();
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ((zt7) obj).run();
                    return;
                }
                return;
        }
    }

    public i8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public i8(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, View view, ImageView imageView) {
        this.a = (byte) 4;
        this.d = chatAttachAlertPhotoLayout;
        this.c = view;
        this.b = imageView;
    }
}
