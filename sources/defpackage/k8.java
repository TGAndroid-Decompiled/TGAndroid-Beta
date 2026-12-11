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
        this.b = new ow3(this, (byte) 1);
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 6:
                y44 y44Var = (y44) this.d;
                if (animator.equals(y44Var.N0)) {
                    y44Var.N0 = null;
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
                    ca9 ca9Var = ((c8) view).c;
                    if (ca9Var.getAnimatedDrawable() != null) {
                        ca9Var.getAnimatedDrawable().start();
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
                mz0Var.mo21d().setDrawingFromOverlay(false);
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
                if (chatActivityEnterView.D2 != null && chatActivityEnterView.Q && !chatActivityEnterView.P && li7.e1().getInt("voiceoncehint", 0) < 3) {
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
                    ((View) obj).postDelayed((ow3) obj2, 300L);
                    return;
                }
                return;
            case 6:
                ye9 ye9Var = (ye9) obj;
                gb5 gb5Var = (gb5) obj2;
                y44 y44Var = (y44) obj3;
                if (animator.equals(y44Var.N0)) {
                    int K0 = gb5Var.K0();
                    ye9Var.setTranslationY(0.0f);
                    if (ye9Var == y44Var.E0) {
                        ye9Var.setPadding(0, am.M(36.0f), 0, am.M(44.0f) + y44Var.q2);
                    } else if (ye9Var == y44Var.i0) {
                        ye9Var.setPadding(0, y44Var.c1, 0, am.M(44.0f) + y44Var.q2);
                    } else if (ye9Var == y44Var.Q) {
                        ye9Var.setPadding(am.M(5.0f), am.M(36.0f), am.M(5.0f), am.M(44.0f) + y44Var.q2);
                    }
                    if (K0 != -1) {
                        gb5Var.g1(K0, 0);
                    }
                    y44Var.N0 = null;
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
                qz5 qz5Var = (qz5) obj2;
                qz5Var.setProgress(0.0f);
                qz5Var.invalidate();
                am.E2(qz5Var);
                ViewTreeObserver viewTreeObserver = ((ViewGroup) obj).getViewTreeObserver();
                uz5 uz5Var = (uz5) obj3;
                View view2 = uz5Var.f;
                viewTreeObserver.removeOnPreDrawListener(uz5Var.F);
                if (uz5Var.g0 && !qz5Var.a) {
                    if (view2 instanceof tz5) {
                        ((tz5) view2).setScrimHidden(false);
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
                dzb dzbVar = launchActivity.n0;
                dzbVar.c = null;
                dzbVar.a.setShader(null);
                dzbVar.n = null;
                dzbVar.r = null;
                launchActivity.n0.setVisibility(8);
                launchActivity.o0.setVisibility(8);
                ca9 ca9Var2 = (ca9) obj2;
                if (ca9Var2 != null) {
                    ca9Var2.setImageDrawable((z99) obj);
                }
                ru7.e().k(273, new Object[0]);
                if (ca9Var2 != null) {
                    ca9Var2.setVisibility(0);
                }
                am3.F4 = false;
                return;
            case 10:
                qeb qebVar = (qeb) obj;
                zd8 zd8Var = ((ed8) obj3).a;
                zd8Var.U2 = false;
                zd8Var.V2 = 1.0f;
                zd8Var.invalidate();
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    zd8Var.Q2 = true;
                    try {
                        zd8Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                qebVar.setAllowDrawReaction(true);
                qebVar.r = true;
                ImageReceiver imageReceiver = qebVar.e;
                if (imageReceiver.y() != null) {
                    imageReceiver.y().J(0, false, true);
                }
                pm pmVar = zd8Var.O2;
                if (pmVar != null) {
                    pmVar.o(zd8Var);
                    zd8Var.O2 = null;
                    return;
                }
                return;
            default:
                e9a e9aVar = (e9a) obj3;
                e9aVar.t1 = null;
                e9aVar.invalidate();
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ((w78) obj).run();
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
