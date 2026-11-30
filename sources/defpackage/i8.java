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

    public i8(si4 si4Var, View view) {
        this.a = (byte) 5;
        this.d = si4Var;
        this.c = view;
        this.b = new p1(this, (byte) 29);
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 6:
                x24 x24Var = (x24) this.d;
                if (animator.equals(x24Var.N0)) {
                    x24Var.N0 = null;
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
                    m49 m49Var = ((a8) view).c;
                    if (m49Var.getAnimatedDrawable() != null) {
                        m49Var.getAnimatedDrawable().start();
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
                rr0Var.l0(1.0f);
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
                ey0Var.mo23d().setDrawingFromOverlay(false);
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
                if (chatActivityEnterView.D2 != null && chatActivityEnterView.Q && !chatActivityEnterView.P && ce7.e1().getInt("voiceoncehint", 0) < 3) {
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
                if (((si4) obj3).a) {
                    ((View) obj).postDelayed((p1) obj2, 300L);
                    return;
                }
                return;
            case 6:
                l99 l99Var = (l99) obj;
                r65 r65Var = (r65) obj2;
                x24 x24Var = (x24) obj3;
                if (animator.equals(x24Var.N0)) {
                    int K0 = r65Var.K0();
                    l99Var.setTranslationY(0.0f);
                    if (l99Var == x24Var.E0) {
                        l99Var.setPadding(0, gl.M(36.0f), 0, gl.M(44.0f) + x24Var.q2);
                    } else if (l99Var == x24Var.i0) {
                        l99Var.setPadding(0, x24Var.c1, 0, gl.M(44.0f) + x24Var.q2);
                    } else if (l99Var == x24Var.Q) {
                        l99Var.setPadding(gl.M(5.0f), gl.M(36.0f), gl.M(5.0f), gl.M(44.0f) + x24Var.q2);
                    }
                    if (K0 != -1) {
                        r65Var.g1(K0, 0);
                    }
                    x24Var.N0 = null;
                    return;
                }
                return;
            case 7:
                kc5 kc5Var = (kc5) obj3;
                kc5Var.O0 = null;
                ((hb5) obj2).F = false;
                hb5 hb5Var = kc5Var.F;
                if (hb5Var != null) {
                    if (hb5Var.getParent() != null) {
                        kc5Var.removeView(kc5Var.F);
                        ((hb5) obj).e();
                    }
                    kc5Var.F = null;
                    return;
                }
                return;
            case 8:
                cv5 cv5Var = (cv5) obj2;
                cv5Var.setProgress(0.0f);
                cv5Var.invalidate();
                gl.C2(cv5Var);
                ViewTreeObserver viewTreeObserver = ((ViewGroup) obj).getViewTreeObserver();
                gv5 gv5Var = (gv5) obj3;
                View view2 = gv5Var.f;
                viewTreeObserver.removeOnPreDrawListener(gv5Var.D);
                if (gv5Var.a0) {
                    if (view2 instanceof fv5) {
                        ((fv5) view2).setScrimHidden(false);
                    } else {
                        view2.setVisibility(0);
                    }
                    if (view2 instanceof py4) {
                        py4 py4Var = (py4) view2;
                        FrameLayout frameLayout = py4Var.d;
                        frameLayout.invalidate();
                        frameLayout.invalidateDrawable(py4Var.e);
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
                jtb jtbVar = launchActivity.n0;
                jtbVar.c = null;
                jtbVar.a.setShader(null);
                jtbVar.n = null;
                jtbVar.r = null;
                launchActivity.n0.setVisibility(8);
                launchActivity.o0.setVisibility(8);
                m49 m49Var2 = (m49) obj2;
                if (m49Var2 != null) {
                    m49Var2.setImageDrawable((j49) obj);
                }
                ep7.e().k(271, new Object[0]);
                if (m49Var2 != null) {
                    m49Var2.setVisibility(0);
                }
                dk3.E4 = false;
                return;
            case 10:
                w8b w8bVar = (w8b) obj;
                m88 m88Var = ((r78) obj3).a;
                m88Var.e3 = false;
                m88Var.f3 = 1.0f;
                m88Var.invalidate();
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    m88Var.a3 = true;
                    try {
                        m88Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                w8bVar.setAllowDrawReaction(true);
                w8bVar.r = true;
                ImageReceiver imageReceiver = w8bVar.e;
                if (imageReceiver.y() != null) {
                    imageReceiver.y().I(0, false, true);
                }
                vl vlVar = m88Var.Y2;
                if (vlVar != null) {
                    vlVar.o(m88Var);
                    m88Var.Y2 = null;
                    return;
                }
                return;
            default:
                y3a y3aVar = (y3a) obj3;
                y3aVar.t1 = null;
                y3aVar.invalidate();
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ((xq7) obj).run();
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
