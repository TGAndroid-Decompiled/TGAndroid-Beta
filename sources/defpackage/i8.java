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
        this.b = new gw3(this, (byte) 1);
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 6:
                s44 s44Var = (s44) this.d;
                if (animator.equals(s44Var.N0)) {
                    s44Var.N0 = null;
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
                ps0 ps0Var = (ps0) obj3;
                a aVar = (a) ((rp) obj2).e;
                if (aVar != null) {
                    aVar.setAlpha(1.0f);
                }
                ps0Var.d.setLayerType(0, null);
                ps0Var.w = false;
                ps0Var.s = null;
                ps0Var.y = null;
                ps0Var.n0(1.0f);
                ((Runnable) obj).run();
                return;
            case 2:
                fz0 fz0Var = (fz0) obj3;
                cz0 cz0Var = (cz0) obj;
                wy0 wy0Var = (wy0) obj2;
                ViewGroup viewGroup = wy0Var.b;
                if (viewGroup == null) {
                    viewGroup = wy0Var.c;
                }
                if (viewGroup != null && wy0Var.m == null && (i = wy0Var.g) > 0 && (i2 = wy0Var.h) > 0) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        fz0.g(viewGroup, -wy0Var.i, new y0(wy0Var, cz0Var, (byte) 9));
                        fz0Var.b = null;
                        fz0Var.invalidate();
                        return;
                    }
                    wy0Var.m = Bitmap.createBitmap(i, i2, Bitmap.Config.RGB_565);
                    Canvas canvas = new Canvas(wy0Var.m);
                    canvas.translate(0.0f, -wy0Var.i);
                    viewGroup.draw(canvas);
                }
                cz0Var.mo9d().setDrawingFromOverlay(false);
                cz0Var.release();
                fz0Var.b = null;
                fz0Var.invalidate();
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
                chatActivityEnterView.w2();
                cq0 cq0Var = chatActivityEnterView.m0;
                if (cq0Var != null) {
                    cq0Var.setAlpha(0.0f);
                    chatActivityEnterView.m0.setScaleX(0.0f);
                    chatActivityEnterView.m0.setScaleY(0.0f);
                }
                if (chatActivityEnterView.D2 != null && chatActivityEnterView.Q && !chatActivityEnterView.P && ah7.e1().getInt("voiceoncehint", 0) < 3) {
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
                    ((View) obj).postDelayed((gw3) obj2, 300L);
                    return;
                }
                return;
            case 6:
                mc9 mc9Var = (mc9) obj;
                n95 n95Var = (n95) obj2;
                s44 s44Var = (s44) obj3;
                if (animator.equals(s44Var.N0)) {
                    int K0 = n95Var.K0();
                    mc9Var.setTranslationY(0.0f);
                    if (mc9Var == s44Var.E0) {
                        mc9Var.setPadding(0, pl.M(36.0f), 0, pl.M(44.0f) + s44Var.q2);
                    } else if (mc9Var == s44Var.i0) {
                        mc9Var.setPadding(0, s44Var.c1, 0, pl.M(44.0f) + s44Var.q2);
                    } else if (mc9Var == s44Var.Q) {
                        mc9Var.setPadding(pl.M(5.0f), pl.M(36.0f), pl.M(5.0f), pl.M(44.0f) + s44Var.q2);
                    }
                    if (K0 != -1) {
                        n95Var.g1(K0, 0);
                    }
                    s44Var.N0 = null;
                    return;
                }
                return;
            case 7:
                if5 if5Var = (if5) obj3;
                if5Var.O0 = null;
                ((ge5) obj2).F = false;
                ge5 ge5Var = if5Var.F;
                if (ge5Var != null) {
                    if (ge5Var.getParent() != null) {
                        if5Var.removeView(if5Var.F);
                        ((ge5) obj).e();
                    }
                    if5Var.F = null;
                    return;
                }
                return;
            case 8:
                zx5 zx5Var = (zx5) obj2;
                zx5Var.setProgress(0.0f);
                zx5Var.invalidate();
                pl.D2(zx5Var);
                ViewTreeObserver viewTreeObserver = ((ViewGroup) obj).getViewTreeObserver();
                dy5 dy5Var = (dy5) obj3;
                View view2 = dy5Var.f;
                viewTreeObserver.removeOnPreDrawListener(dy5Var.D);
                if (dy5Var.a0) {
                    if (view2 instanceof cy5) {
                        ((cy5) view2).setScrimHidden(false);
                    } else {
                        view2.setVisibility(0);
                    }
                    if (view2 instanceof c15) {
                        c15 c15Var = (c15) view2;
                        FrameLayout frameLayout = c15Var.d;
                        frameLayout.invalidate();
                        frameLayout.invalidateDrawable(c15Var.e);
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
                qwb qwbVar = launchActivity.n0;
                qwbVar.c = null;
                qwbVar.a.setShader(null);
                qwbVar.n = null;
                qwbVar.r = null;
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
                sl3.E4 = false;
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
                    imageReceiver.y().J(0, false, true);
                }
                em emVar = ob8Var.i3;
                if (emVar != null) {
                    emVar.o(ob8Var);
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
