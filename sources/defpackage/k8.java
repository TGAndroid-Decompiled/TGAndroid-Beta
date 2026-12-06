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

    public k8(dl4 dl4Var, View view) {
        this.a = (byte) 5;
        this.d = dl4Var;
        this.c = view;
        this.b = new lw3(this, (byte) 1);
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 6:
                w44 w44Var = (w44) this.d;
                if (animator.equals(w44Var.N0)) {
                    w44Var.N0 = null;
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
                    g99 g99Var = ((c8) view).c;
                    if (g99Var.getAnimatedDrawable() != null) {
                        g99Var.getAnimatedDrawable().start();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                us0 us0Var = (us0) obj3;
                a aVar = (a) ((wp) obj2).e;
                if (aVar != null) {
                    aVar.setAlpha(1.0f);
                }
                us0Var.d.setLayerType(0, null);
                us0Var.w = false;
                us0Var.s = null;
                us0Var.y = null;
                us0Var.n0(1.0f);
                ((Runnable) obj).run();
                return;
            case 2:
                kz0 kz0Var = (kz0) obj3;
                hz0 hz0Var = (hz0) obj;
                bz0 bz0Var = (bz0) obj2;
                ViewGroup viewGroup = bz0Var.b;
                if (viewGroup == null) {
                    viewGroup = bz0Var.c;
                }
                if (viewGroup != null && bz0Var.m == null && (i = bz0Var.g) > 0 && (i2 = bz0Var.h) > 0) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        kz0.g(viewGroup, -bz0Var.i, new y0(bz0Var, hz0Var, (byte) 9));
                        kz0Var.b = null;
                        kz0Var.invalidate();
                        return;
                    }
                    bz0Var.m = Bitmap.createBitmap(i, i2, Bitmap.Config.RGB_565);
                    Canvas canvas = new Canvas(bz0Var.m);
                    canvas.translate(0.0f, -bz0Var.i);
                    viewGroup.draw(canvas);
                }
                hz0Var.mo18d().setDrawingFromOverlay(false);
                hz0Var.release();
                kz0Var.b = null;
                kz0Var.invalidate();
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
                hq0 hq0Var = chatActivityEnterView.m0;
                if (hq0Var != null) {
                    hq0Var.setAlpha(0.0f);
                    chatActivityEnterView.m0.setScaleX(0.0f);
                    chatActivityEnterView.m0.setScaleY(0.0f);
                }
                if (chatActivityEnterView.D2 != null && chatActivityEnterView.Q && !chatActivityEnterView.P && qh7.e1().getInt("voiceoncehint", 0) < 3) {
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
                if (((dl4) obj3).a) {
                    ((View) obj).postDelayed((lw3) obj2, 300L);
                    return;
                }
                return;
            case 6:
                ce9 ce9Var = (ce9) obj;
                ba5 ba5Var = (ba5) obj2;
                w44 w44Var = (w44) obj3;
                if (animator.equals(w44Var.N0)) {
                    int K0 = ba5Var.K0();
                    ce9Var.setTranslationY(0.0f);
                    if (ce9Var == w44Var.E0) {
                        ce9Var.setPadding(0, ul.M(36.0f), 0, ul.M(44.0f) + w44Var.q2);
                    } else if (ce9Var == w44Var.i0) {
                        ce9Var.setPadding(0, w44Var.c1, 0, ul.M(44.0f) + w44Var.q2);
                    } else if (ce9Var == w44Var.Q) {
                        ce9Var.setPadding(ul.M(5.0f), ul.M(36.0f), ul.M(5.0f), ul.M(44.0f) + w44Var.q2);
                    }
                    if (K0 != -1) {
                        ba5Var.g1(K0, 0);
                    }
                    w44Var.N0 = null;
                    return;
                }
                return;
            case 7:
                vf5 vf5Var = (vf5) obj3;
                vf5Var.O0 = null;
                ((te5) obj2).F = false;
                te5 te5Var = vf5Var.F;
                if (te5Var != null) {
                    if (te5Var.getParent() != null) {
                        vf5Var.removeView(vf5Var.F);
                        ((te5) obj).e();
                    }
                    vf5Var.F = null;
                    return;
                }
                return;
            case 8:
                oy5 oy5Var = (oy5) obj2;
                oy5Var.setProgress(0.0f);
                oy5Var.invalidate();
                ul.D2(oy5Var);
                ViewTreeObserver viewTreeObserver = ((ViewGroup) obj).getViewTreeObserver();
                sy5 sy5Var = (sy5) obj3;
                View view2 = sy5Var.f;
                viewTreeObserver.removeOnPreDrawListener(sy5Var.F);
                if (sy5Var.g0 && !oy5Var.a) {
                    if (view2 instanceof ry5) {
                        ((ry5) view2).setScrimHidden(false);
                    } else {
                        view2.setVisibility(0);
                    }
                    if (view2 instanceof q15) {
                        q15 q15Var = (q15) view2;
                        FrameLayout frameLayout = q15Var.d;
                        frameLayout.invalidate();
                        frameLayout.invalidateDrawable(q15Var.e);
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
                nyb nybVar = launchActivity.n0;
                nybVar.c = null;
                nybVar.a.setShader(null);
                nybVar.n = null;
                nybVar.r = null;
                launchActivity.n0.setVisibility(8);
                launchActivity.o0.setVisibility(8);
                g99 g99Var2 = (g99) obj2;
                if (g99Var2 != null) {
                    g99Var2.setImageDrawable((d99) obj);
                }
                yt7.e().k(273, new Object[0]);
                if (g99Var2 != null) {
                    g99Var2.setVisibility(0);
                }
                xl3.F4 = false;
                return;
            case 10:
                zdb zdbVar = (zdb) obj;
                dd8 dd8Var = ((jc8) obj3).a;
                dd8Var.U2 = false;
                dd8Var.V2 = 1.0f;
                dd8Var.invalidate();
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    dd8Var.Q2 = true;
                    try {
                        dd8Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                zdbVar.setAllowDrawReaction(true);
                zdbVar.r = true;
                ImageReceiver imageReceiver = zdbVar.e;
                if (imageReceiver.y() != null) {
                    imageReceiver.y().J(0, false, true);
                }
                jm jmVar = dd8Var.O2;
                if (jmVar != null) {
                    jmVar.o(dd8Var);
                    dd8Var.O2 = null;
                    return;
                }
                return;
            default:
                r8a r8aVar = (r8a) obj3;
                r8aVar.t1 = null;
                r8aVar.invalidate();
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ((rv7) obj).run();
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
