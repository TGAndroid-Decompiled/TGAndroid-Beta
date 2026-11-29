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

    public i8(bj4 bj4Var, View view) {
        this.a = (byte) 5;
        this.d = bj4Var;
        this.c = view;
        this.b = new p1(this, (byte) 29);
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 6:
                t34 t34Var = (t34) this.d;
                if (animator.equals(t34Var.N0)) {
                    t34Var.N0 = null;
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
                    t49 t49Var = ((a8) view).c;
                    if (t49Var.getAnimatedDrawable() != null) {
                        t49Var.getAnimatedDrawable().start();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                rs0 rs0Var = (rs0) obj3;
                a aVar = (a) ((eq) obj2).e;
                if (aVar != null) {
                    aVar.setAlpha(1.0f);
                }
                rs0Var.d.setLayerType(0, null);
                rs0Var.w = false;
                rs0Var.s = null;
                rs0Var.y = null;
                rs0Var.n0(1.0f);
                ((Runnable) obj).run();
                return;
            case 2:
                gz0 gz0Var = (gz0) obj3;
                dz0 dz0Var = (dz0) obj;
                xy0 xy0Var = (xy0) obj2;
                ViewGroup viewGroup = xy0Var.b;
                if (viewGroup == null) {
                    viewGroup = xy0Var.c;
                }
                if (viewGroup != null && xy0Var.m == null && (i = xy0Var.g) > 0 && (i2 = xy0Var.h) > 0) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        gz0.g(viewGroup, -xy0Var.i, new y0(xy0Var, dz0Var, (byte) 10));
                        gz0Var.b = null;
                        gz0Var.invalidate();
                        return;
                    }
                    xy0Var.m = Bitmap.createBitmap(i, i2, Bitmap.Config.RGB_565);
                    Canvas canvas = new Canvas(xy0Var.m);
                    canvas.translate(0.0f, -xy0Var.i);
                    viewGroup.draw(canvas);
                }
                dz0Var.mo21d().setDrawingFromOverlay(false);
                dz0Var.release();
                gz0Var.b = null;
                gz0Var.invalidate();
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
                chatActivityEnterView.B2();
                eq0 eq0Var = chatActivityEnterView.m0;
                if (eq0Var != null) {
                    eq0Var.setAlpha(0.0f);
                    chatActivityEnterView.m0.setScaleX(0.0f);
                    chatActivityEnterView.m0.setScaleY(0.0f);
                }
                if (chatActivityEnterView.D2 != null && chatActivityEnterView.Q && !chatActivityEnterView.P && ye7.f1().getInt("voiceoncehint", 0) < 3) {
                    chatActivityEnterView.D2.i();
                    return;
                }
                return;
            case 4:
                ((ChatAttachAlertPhotoLayout) obj3).U = false;
                ((View) obj).setVisibility(4);
                ((ImageView) obj2).sendAccessibilityEvent(8);
                return;
            case 5:
                if (((bj4) obj3).a) {
                    ((View) obj).postDelayed((p1) obj2, 300L);
                    return;
                }
                return;
            case 6:
                u99 u99Var = (u99) obj;
                m75 m75Var = (m75) obj2;
                t34 t34Var = (t34) obj3;
                if (animator.equals(t34Var.N0)) {
                    int K0 = m75Var.K0();
                    u99Var.setTranslationY(0.0f);
                    if (u99Var == t34Var.E0) {
                        u99Var.setPadding(0, hm.L(36.0f), 0, hm.L(44.0f) + t34Var.q2);
                    } else if (u99Var == t34Var.i0) {
                        u99Var.setPadding(0, t34Var.c1, 0, hm.L(44.0f) + t34Var.q2);
                    } else if (u99Var == t34Var.Q) {
                        u99Var.setPadding(hm.L(5.0f), hm.L(36.0f), hm.L(5.0f), hm.L(44.0f) + t34Var.q2);
                    }
                    if (K0 != -1) {
                        m75Var.g1(K0, 0);
                    }
                    t34Var.N0 = null;
                    return;
                }
                return;
            case 7:
                gd5 gd5Var = (gd5) obj3;
                gd5Var.O0 = null;
                ((ec5) obj2).F = false;
                ec5 ec5Var = gd5Var.F;
                if (ec5Var != null) {
                    if (ec5Var.getParent() != null) {
                        gd5Var.removeView(gd5Var.F);
                        ((ec5) obj).e();
                    }
                    gd5Var.F = null;
                    return;
                }
                return;
            case 8:
                xv5 xv5Var = (xv5) obj2;
                xv5Var.setProgress(0.0f);
                xv5Var.invalidate();
                hm.B2(xv5Var);
                ViewTreeObserver viewTreeObserver = ((ViewGroup) obj).getViewTreeObserver();
                bw5 bw5Var = (bw5) obj3;
                View view2 = bw5Var.f;
                viewTreeObserver.removeOnPreDrawListener(bw5Var.y);
                if (bw5Var.V) {
                    if (view2 instanceof aw5) {
                        ((aw5) view2).setScrimHidden(false);
                    } else {
                        view2.setVisibility(0);
                    }
                    if (view2 instanceof lz4) {
                        lz4 lz4Var = (lz4) view2;
                        FrameLayout frameLayout = lz4Var.d;
                        frameLayout.invalidate();
                        frameLayout.invalidateDrawable(lz4Var.e);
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
                wtb wtbVar = launchActivity.n0;
                wtbVar.c = null;
                wtbVar.a.setShader(null);
                wtbVar.n = null;
                wtbVar.r = null;
                launchActivity.n0.setVisibility(8);
                launchActivity.o0.setVisibility(8);
                t49 t49Var2 = (t49) obj2;
                if (t49Var2 != null) {
                    t49Var2.setImageDrawable((q49) obj);
                }
                op7.e().k(271, new Object[0]);
                if (t49Var2 != null) {
                    t49Var2.setVisibility(0);
                }
                bl3.E4 = false;
                return;
            case 10:
                e9b e9bVar = (e9b) obj;
                x88 x88Var = ((b88) obj3).a;
                x88Var.k3 = false;
                x88Var.l3 = 1.0f;
                x88Var.invalidate();
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    x88Var.g3 = true;
                    try {
                        x88Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                e9bVar.setAllowDrawReaction(true);
                e9bVar.r = true;
                ImageReceiver imageReceiver = e9bVar.e;
                if (imageReceiver.y() != null) {
                    imageReceiver.y().I(0, false, true);
                }
                wm wmVar = x88Var.e3;
                if (wmVar != null) {
                    wmVar.o(x88Var);
                    x88Var.e3 = null;
                    return;
                }
                return;
            default:
                g4a g4aVar = (g4a) obj3;
                g4aVar.t1 = null;
                g4aVar.invalidate();
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ((hr7) obj).run();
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
