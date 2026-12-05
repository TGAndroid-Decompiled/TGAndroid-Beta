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
public final class j8 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public j8(bl4 bl4Var, View view) {
        this.a = (byte) 5;
        this.d = bl4Var;
        this.c = view;
        this.b = new hw3(this, (byte) 1);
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
                if (view instanceof b8) {
                    x89 x89Var = ((b8) view).c;
                    if (x89Var.getAnimatedDrawable() != null) {
                        x89Var.getAnimatedDrawable().start();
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
                cz0Var.mo10d().setDrawingFromOverlay(false);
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
                chatActivityEnterView.v2();
                cq0 cq0Var = chatActivityEnterView.m0;
                if (cq0Var != null) {
                    cq0Var.setAlpha(0.0f);
                    chatActivityEnterView.m0.setScaleX(0.0f);
                    chatActivityEnterView.m0.setScaleY(0.0f);
                }
                if (chatActivityEnterView.D2 != null && chatActivityEnterView.Q && !chatActivityEnterView.P && kh7.e1().getInt("voiceoncehint", 0) < 3) {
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
                if (((bl4) obj3).a) {
                    ((View) obj).postDelayed((hw3) obj2, 300L);
                    return;
                }
                return;
            case 6:
                td9 td9Var = (td9) obj;
                v95 v95Var = (v95) obj2;
                s44 s44Var = (s44) obj3;
                if (animator.equals(s44Var.N0)) {
                    int K0 = v95Var.K0();
                    td9Var.setTranslationY(0.0f);
                    if (td9Var == s44Var.E0) {
                        td9Var.setPadding(0, pl.M(36.0f), 0, pl.M(44.0f) + s44Var.q2);
                    } else if (td9Var == s44Var.i0) {
                        td9Var.setPadding(0, s44Var.c1, 0, pl.M(44.0f) + s44Var.q2);
                    } else if (td9Var == s44Var.Q) {
                        td9Var.setPadding(pl.M(5.0f), pl.M(36.0f), pl.M(5.0f), pl.M(44.0f) + s44Var.q2);
                    }
                    if (K0 != -1) {
                        v95Var.g1(K0, 0);
                    }
                    s44Var.N0 = null;
                    return;
                }
                return;
            case 7:
                pf5 pf5Var = (pf5) obj3;
                pf5Var.O0 = null;
                ((ne5) obj2).F = false;
                ne5 ne5Var = pf5Var.F;
                if (ne5Var != null) {
                    if (ne5Var.getParent() != null) {
                        pf5Var.removeView(pf5Var.F);
                        ((ne5) obj).e();
                    }
                    pf5Var.F = null;
                    return;
                }
                return;
            case 8:
                jy5 jy5Var = (jy5) obj2;
                jy5Var.setProgress(0.0f);
                jy5Var.invalidate();
                pl.D2(jy5Var);
                ViewTreeObserver viewTreeObserver = ((ViewGroup) obj).getViewTreeObserver();
                ny5 ny5Var = (ny5) obj3;
                View view2 = ny5Var.f;
                viewTreeObserver.removeOnPreDrawListener(ny5Var.E);
                if (ny5Var.f0 && !jy5Var.a) {
                    if (view2 instanceof my5) {
                        ((my5) view2).setScrimHidden(false);
                    } else {
                        view2.setVisibility(0);
                    }
                    if (view2 instanceof k15) {
                        k15 k15Var = (k15) view2;
                        FrameLayout frameLayout = k15Var.d;
                        frameLayout.invalidate();
                        frameLayout.invalidateDrawable(k15Var.e);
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
                gyb gybVar = launchActivity.n0;
                gybVar.c = null;
                gybVar.a.setShader(null);
                gybVar.n = null;
                gybVar.r = null;
                launchActivity.n0.setVisibility(8);
                launchActivity.o0.setVisibility(8);
                x89 x89Var2 = (x89) obj2;
                if (x89Var2 != null) {
                    x89Var2.setImageDrawable((u89) obj);
                }
                rt7.e().k(273, new Object[0]);
                if (x89Var2 != null) {
                    x89Var2.setVisibility(0);
                }
                rl3.F4 = false;
                return;
            case 10:
                qdb qdbVar = (qdb) obj;
                wc8 wc8Var = ((cc8) obj3).a;
                wc8Var.o3 = false;
                wc8Var.p3 = 1.0f;
                wc8Var.invalidate();
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    wc8Var.k3 = true;
                    try {
                        wc8Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                qdbVar.setAllowDrawReaction(true);
                qdbVar.r = true;
                ImageReceiver imageReceiver = qdbVar.e;
                if (imageReceiver.y() != null) {
                    imageReceiver.y().J(0, false, true);
                }
                em emVar = wc8Var.i3;
                if (emVar != null) {
                    emVar.o(wc8Var);
                    wc8Var.i3 = null;
                    return;
                }
                return;
            default:
                g8a g8aVar = (g8a) obj3;
                g8aVar.t1 = null;
                g8aVar.invalidate();
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ((kv7) obj).run();
                    return;
                }
                return;
        }
    }

    public j8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public j8(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, View view, ImageView imageView) {
        this.a = (byte) 4;
        this.d = chatAttachAlertPhotoLayout;
        this.c = view;
        this.b = imageView;
    }
}
