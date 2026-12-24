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

    public k8(sl4 sl4Var, View view) {
        this.a = (byte) 5;
        this.d = sl4Var;
        this.c = view;
        this.b = new gx3(this, (byte) 1);
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 6:
                n54 n54Var = (n54) this.d;
                if (animator.equals(n54Var.N0)) {
                    n54Var.N0 = null;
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
                    fd9 fd9Var = ((c8) view).c;
                    if (fd9Var.getAnimatedDrawable() != null) {
                        fd9Var.getAnimatedDrawable().start();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                vs0 vs0Var = (vs0) obj3;
                a aVar = (a) ((eq) obj2).e;
                if (aVar != null) {
                    aVar.setAlpha(1.0f);
                }
                vs0Var.d.setLayerType(0, null);
                vs0Var.w = false;
                vs0Var.s = null;
                vs0Var.y = null;
                vs0Var.n0(1.0f);
                ((Runnable) obj).run();
                return;
            case 2:
                lz0 lz0Var = (lz0) obj3;
                iz0 iz0Var = (iz0) obj;
                cz0 cz0Var = (cz0) obj2;
                ViewGroup viewGroup = cz0Var.b;
                if (viewGroup == null) {
                    viewGroup = cz0Var.c;
                }
                if (viewGroup != null && cz0Var.m == null && (i = cz0Var.g) > 0 && (i2 = cz0Var.h) > 0) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        lz0.g(viewGroup, -cz0Var.i, new y0(cz0Var, iz0Var, (byte) 10));
                        lz0Var.b = null;
                        lz0Var.invalidate();
                        return;
                    }
                    cz0Var.m = Bitmap.createBitmap(i, i2, Bitmap.Config.RGB_565);
                    Canvas canvas = new Canvas(cz0Var.m);
                    canvas.translate(0.0f, -cz0Var.i);
                    viewGroup.draw(canvas);
                }
                iz0Var.mo21d().setDrawingFromOverlay(false);
                iz0Var.release();
                lz0Var.b = null;
                lz0Var.invalidate();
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
                lq0 lq0Var = chatActivityEnterView.m0;
                if (lq0Var != null) {
                    lq0Var.setAlpha(0.0f);
                    chatActivityEnterView.m0.setScaleX(0.0f);
                    chatActivityEnterView.m0.setScaleY(0.0f);
                }
                if (chatActivityEnterView.D2 != null && chatActivityEnterView.Q && !chatActivityEnterView.P && pk7.e1().getInt("voiceoncehint", 0) < 3) {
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
                if (((sl4) obj3).a) {
                    ((View) obj).postDelayed((gx3) obj2, 300L);
                    return;
                }
                return;
            case 6:
                bi9 bi9Var = (bi9) obj;
                jc5 jc5Var = (jc5) obj2;
                n54 n54Var = (n54) obj3;
                if (animator.equals(n54Var.N0)) {
                    int K0 = jc5Var.K0();
                    bi9Var.setTranslationY(0.0f);
                    if (bi9Var == n54Var.E0) {
                        bi9Var.setPadding(0, bm.M(36.0f), 0, bm.M(44.0f) + n54Var.p2);
                    } else if (bi9Var == n54Var.i0) {
                        bi9Var.setPadding(0, n54Var.c1, 0, bm.M(44.0f) + n54Var.p2);
                    } else if (bi9Var == n54Var.Q) {
                        bi9Var.setPadding(bm.M(5.0f), bm.M(36.0f), bm.M(5.0f), bm.M(44.0f) + n54Var.p2);
                    }
                    if (K0 != -1) {
                        jc5Var.g1(K0, 0);
                    }
                    n54Var.N0 = null;
                    return;
                }
                return;
            case 7:
                ki5 ki5Var = (ki5) obj3;
                ki5Var.O0 = null;
                ((jh5) obj2).F = false;
                jh5 jh5Var = ki5Var.F;
                if (jh5Var != null) {
                    if (jh5Var.getParent() != null) {
                        ki5Var.removeView(ki5Var.F);
                        ((jh5) obj).e();
                    }
                    ki5Var.F = null;
                    return;
                }
                return;
            case 8:
                c16 c16Var = (c16) obj2;
                c16Var.setProgress(0.0f);
                c16Var.invalidate();
                bm.F2(c16Var);
                ViewTreeObserver viewTreeObserver = ((ViewGroup) obj).getViewTreeObserver();
                g16 g16Var = (g16) obj3;
                View view2 = g16Var.f;
                viewTreeObserver.removeOnPreDrawListener(g16Var.F);
                if (g16Var.g0 && !c16Var.a) {
                    if (view2 instanceof f16) {
                        ((f16) view2).setScrimHidden(false);
                    } else {
                        view2.setVisibility(0);
                    }
                    if (view2 instanceof u35) {
                        u35 u35Var = (u35) view2;
                        FrameLayout frameLayout = u35Var.d;
                        frameLayout.invalidate();
                        frameLayout.invalidateDrawable(u35Var.e);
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
                q3c q3cVar = launchActivity.n0;
                q3cVar.c = null;
                q3cVar.a.setShader(null);
                q3cVar.n = null;
                q3cVar.r = null;
                launchActivity.n0.setVisibility(8);
                launchActivity.o0.setVisibility(8);
                fd9 fd9Var2 = (fd9) obj2;
                if (fd9Var2 != null) {
                    fd9Var2.setImageDrawable((cd9) obj);
                }
                xw7.e().k(276, new Object[0]);
                if (fd9Var2 != null) {
                    fd9Var2.setVisibility(0);
                }
                om3.F4 = false;
                return;
            case 10:
                cib cibVar = (cib) obj;
                vg8 vg8Var = ((bg8) obj3).a;
                vg8Var.V2 = false;
                vg8Var.W2 = 1.0f;
                vg8Var.invalidate();
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    vg8Var.R2 = true;
                    try {
                        vg8Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                cibVar.setAllowDrawReaction(true);
                cibVar.r = true;
                ImageReceiver imageReceiver = cibVar.e;
                if (imageReceiver.x() != null) {
                    imageReceiver.x().J(0, false, true);
                }
                qm qmVar = vg8Var.P2;
                if (qmVar != null) {
                    qmVar.o(vg8Var);
                    vg8Var.P2 = null;
                    return;
                }
                return;
            default:
                jca jcaVar = (jca) obj3;
                jcaVar.t1 = null;
                jcaVar.invalidate();
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ((ht7) obj).run();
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
