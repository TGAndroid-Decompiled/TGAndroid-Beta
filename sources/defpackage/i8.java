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

    public i8(zi4 zi4Var, View view) {
        this.a = (byte) 5;
        this.d = zi4Var;
        this.c = view;
        this.b = new p1(this, (byte) 29);
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 6:
                a34 a34Var = (a34) this.d;
                if (animator.equals(a34Var.N0)) {
                    a34Var.N0 = null;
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
                    s59 s59Var = ((a8) view).c;
                    if (s59Var.getAnimatedDrawable() != null) {
                        s59Var.getAnimatedDrawable().start();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                rr0 rr0Var = (rr0) obj3;
                a aVar = (a) ((ep) obj2).e;
                if (aVar != null) {
                    aVar.setAlpha(1.0f);
                }
                rr0Var.d.setLayerType(0, null);
                rr0Var.w = false;
                rr0Var.s = null;
                rr0Var.y = null;
                rr0Var.m0(1.0f);
                ((Runnable) obj).run();
                return;
            case 2:
                hy0 hy0Var = (hy0) obj3;
                ey0 ey0Var = (ey0) obj;
                yx0 yx0Var = (yx0) obj2;
                ViewGroup viewGroup = yx0Var.b;
                if (viewGroup == null) {
                    viewGroup = yx0Var.c;
                }
                if (viewGroup != null && yx0Var.m == null && (i = yx0Var.g) > 0 && (i2 = yx0Var.h) > 0) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        hy0.g(viewGroup, -yx0Var.i, new y0(yx0Var, ey0Var, (byte) 9));
                        hy0Var.b = null;
                        hy0Var.invalidate();
                        return;
                    }
                    yx0Var.m = Bitmap.createBitmap(i, i2, Bitmap.Config.RGB_565);
                    Canvas canvas = new Canvas(yx0Var.m);
                    canvas.translate(0.0f, -yx0Var.i);
                    viewGroup.draw(canvas);
                }
                ey0Var.mo24d().setDrawingFromOverlay(false);
                ey0Var.release();
                hy0Var.b = null;
                hy0Var.invalidate();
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
                ep0 ep0Var = chatActivityEnterView.m0;
                if (ep0Var != null) {
                    ep0Var.setAlpha(0.0f);
                    chatActivityEnterView.m0.setScaleX(0.0f);
                    chatActivityEnterView.m0.setScaleY(0.0f);
                }
                if (chatActivityEnterView.D2 != null && chatActivityEnterView.Q && !chatActivityEnterView.P && ef7.e1().getInt("voiceoncehint", 0) < 3) {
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
                if (((zi4) obj3).a) {
                    ((View) obj).postDelayed((p1) obj2, 300L);
                    return;
                }
                return;
            case 6:
                ra9 ra9Var = (ra9) obj;
                u75 u75Var = (u75) obj2;
                a34 a34Var = (a34) obj3;
                if (animator.equals(a34Var.N0)) {
                    int K0 = u75Var.K0();
                    ra9Var.setTranslationY(0.0f);
                    if (ra9Var == a34Var.E0) {
                        ra9Var.setPadding(0, hl.M(36.0f), 0, hl.M(44.0f) + a34Var.q2);
                    } else if (ra9Var == a34Var.i0) {
                        ra9Var.setPadding(0, a34Var.c1, 0, hl.M(44.0f) + a34Var.q2);
                    } else if (ra9Var == a34Var.Q) {
                        ra9Var.setPadding(hl.M(5.0f), hl.M(36.0f), hl.M(5.0f), hl.M(44.0f) + a34Var.q2);
                    }
                    if (K0 != -1) {
                        u75Var.g1(K0, 0);
                    }
                    a34Var.N0 = null;
                    return;
                }
                return;
            case 7:
                od5 od5Var = (od5) obj3;
                od5Var.O0 = null;
                ((mc5) obj2).F = false;
                mc5 mc5Var = od5Var.F;
                if (mc5Var != null) {
                    if (mc5Var.getParent() != null) {
                        od5Var.removeView(od5Var.F);
                        ((mc5) obj).e();
                    }
                    od5Var.F = null;
                    return;
                }
                return;
            case 8:
                fw5 fw5Var = (fw5) obj2;
                fw5Var.setProgress(0.0f);
                fw5Var.invalidate();
                hl.C2(fw5Var);
                ViewTreeObserver viewTreeObserver = ((ViewGroup) obj).getViewTreeObserver();
                jw5 jw5Var = (jw5) obj3;
                View view2 = jw5Var.f;
                viewTreeObserver.removeOnPreDrawListener(jw5Var.D);
                if (jw5Var.a0) {
                    if (view2 instanceof iw5) {
                        ((iw5) view2).setScrimHidden(false);
                    } else {
                        view2.setVisibility(0);
                    }
                    if (view2 instanceof kz4) {
                        kz4 kz4Var = (kz4) view2;
                        FrameLayout frameLayout = kz4Var.d;
                        frameLayout.invalidate();
                        frameLayout.invalidateDrawable(kz4Var.e);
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
                rub rubVar = launchActivity.n0;
                rubVar.c = null;
                rubVar.a.setShader(null);
                rubVar.n = null;
                rubVar.r = null;
                launchActivity.n0.setVisibility(8);
                launchActivity.o0.setVisibility(8);
                s59 s59Var2 = (s59) obj2;
                if (s59Var2 != null) {
                    s59Var2.setImageDrawable((p59) obj);
                }
                lq7.e().k(271, new Object[0]);
                if (s59Var2 != null) {
                    s59Var2.setVisibility(0);
                }
                gk3.E4 = false;
                return;
            case 10:
                dab dabVar = (dab) obj;
                t98 t98Var = ((y88) obj3).a;
                t98Var.k3 = false;
                t98Var.l3 = 1.0f;
                t98Var.invalidate();
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    t98Var.g3 = true;
                    try {
                        t98Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                dabVar.setAllowDrawReaction(true);
                dabVar.r = true;
                ImageReceiver imageReceiver = dabVar.e;
                if (imageReceiver.y() != null) {
                    imageReceiver.y().I(0, false, true);
                }
                wl wlVar = t98Var.e3;
                if (wlVar != null) {
                    wlVar.o(t98Var);
                    t98Var.e3 = null;
                    return;
                }
                return;
            default:
                f5a f5aVar = (f5a) obj3;
                f5aVar.t1 = null;
                f5aVar.invalidate();
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ((fs7) obj).run();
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
