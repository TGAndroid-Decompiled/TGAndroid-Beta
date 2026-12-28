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
import java.util.concurrent.atomic.AtomicBoolean;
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

    public i8(sm4 sm4Var, View view) {
        this.a = (byte) 6;
        this.d = sm4Var;
        this.c = view;
        this.b = new qu3(this, (byte) 3);
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 7:
                t54 t54Var = (t54) this.d;
                if (animator.equals(t54Var.Q0)) {
                    t54Var.Q0 = null;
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
                    sa9 sa9Var = ((a8) view).c;
                    if (sa9Var.getAnimatedDrawable() != null) {
                        sa9Var.getAnimatedDrawable().start();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                kt0 kt0Var = (kt0) obj3;
                a aVar = (a) ((qq) obj2).e;
                if (aVar != null) {
                    aVar.setAlpha(1.0f);
                }
                kt0Var.d.setLayerType(0, null);
                kt0Var.w = false;
                kt0Var.s = null;
                kt0Var.y = null;
                kt0Var.v0(1.0f);
                ((Runnable) obj).run();
                return;
            case 2:
                xz0 xz0Var = (xz0) obj3;
                uz0 uz0Var = (uz0) obj;
                nz0 nz0Var = (nz0) obj2;
                ViewGroup viewGroup = nz0Var.b;
                if (viewGroup == null) {
                    viewGroup = nz0Var.c;
                }
                if (viewGroup != null && nz0Var.m == null && (i = nz0Var.g) > 0 && (i2 = nz0Var.h) > 0) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        xz0.g(viewGroup, -nz0Var.i, new x0(nz0Var, uz0Var, (byte) 11));
                        xz0Var.b = null;
                        xz0Var.invalidate();
                        return;
                    }
                    nz0Var.m = Bitmap.createBitmap(i, i2, Bitmap.Config.RGB_565);
                    Canvas canvas = new Canvas(nz0Var.m);
                    canvas.translate(0.0f, -nz0Var.i);
                    viewGroup.draw(canvas);
                }
                uz0Var.mo4d().setDrawingFromOverlay(false);
                uz0Var.release();
                xz0Var.b = null;
                xz0Var.invalidate();
                return;
            case 3:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                if (!atomicBoolean.get()) {
                    atomicBoolean.set(true);
                    ((kd6) obj).setText((String) obj3);
                    return;
                }
                return;
            case 4:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                ViewGroup viewGroup2 = (ViewGroup) obj2;
                if (viewGroup2 != null) {
                    chatActivityEnterView.e2.removeView(chatActivityEnterView.i1);
                    viewGroup2.addView(chatActivityEnterView.i1, (ViewGroup.LayoutParams) obj);
                }
                chatActivityEnterView.i1.setAlpha(1.0f);
                chatActivityEnterView.l1.setAlpha(1.0f);
                chatActivityEnterView.h = 0.0f;
                chatActivityEnterView.n = 0.0f;
                chatActivityEnterView.E2();
                ar0 ar0Var = chatActivityEnterView.p0;
                if (ar0Var != null) {
                    ar0Var.setAlpha(0.0f);
                    chatActivityEnterView.p0.setScaleX(0.0f);
                    chatActivityEnterView.p0.setScaleY(0.0f);
                }
                if (chatActivityEnterView.G2 != null && chatActivityEnterView.T && !chatActivityEnterView.e3() && gj7.g1().getInt("voiceoncehint", 0) < 3) {
                    chatActivityEnterView.G2.k();
                    return;
                }
                return;
            case 5:
                ((ChatAttachAlertPhotoLayout) obj3).l0 = false;
                ((View) obj).setVisibility(4);
                ((ImageView) obj2).sendAccessibilityEvent(8);
                return;
            case 6:
                if (((sm4) obj3).b) {
                    ((View) obj).postDelayed((qu3) obj2, 300L);
                    return;
                }
                return;
            case 7:
                kf9 kf9Var = (kf9) obj;
                nd5 nd5Var = (nd5) obj2;
                t54 t54Var = (t54) obj3;
                if (animator.equals(t54Var.Q0)) {
                    int K0 = nd5Var.K0();
                    kf9Var.setTranslationY(0.0f);
                    if (kf9Var == t54Var.H0) {
                        kf9Var.setPadding(0, nm.M(36.0f), 0, nm.M(44.0f) + t54Var.s2);
                    } else if (kf9Var == t54Var.l0) {
                        kf9Var.setPadding(0, t54Var.f1, 0, nm.M(44.0f) + t54Var.s2);
                    } else if (kf9Var == t54Var.T) {
                        kf9Var.setPadding(nm.M(5.0f), nm.M(36.0f), nm.M(5.0f), nm.M(44.0f) + t54Var.s2);
                    }
                    if (K0 != -1) {
                        nd5Var.g1(K0, 0);
                    }
                    t54Var.Q0 = null;
                    return;
                }
                return;
            case 8:
                fi5 fi5Var = (fi5) obj3;
                fi5Var.R0 = null;
                ((lh5) obj2).I = false;
                lh5 lh5Var = fi5Var.I;
                if (lh5Var != null) {
                    if (lh5Var.getParent() != null) {
                        fi5Var.removeView(fi5Var.I);
                        ((lh5) obj).e();
                    }
                    fi5Var.I = null;
                    return;
                }
                return;
            case 9:
                c16 c16Var = (c16) obj2;
                c16Var.setProgress(0.0f);
                c16Var.invalidate();
                nm.F2(c16Var);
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
                    if (view2 instanceof p45) {
                        p45 p45Var = (p45) view2;
                        FrameLayout frameLayout = p45Var.d;
                        frameLayout.invalidate();
                        frameLayout.invalidateDrawable(p45Var.e);
                        return;
                    }
                    return;
                }
                return;
            case 10:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                launchActivity.I0 = null;
                launchActivity.B0.invalidate();
                launchActivity.q0.invalidate();
                launchActivity.q0.setImageDrawable(null);
                vle vleVar = launchActivity.q0;
                vleVar.c = null;
                vleVar.a.setShader(null);
                vleVar.n = null;
                vleVar.r = null;
                launchActivity.q0.setVisibility(8);
                launchActivity.r0.setVisibility(8);
                sa9 sa9Var2 = (sa9) obj2;
                if (sa9Var2 != null) {
                    sa9Var2.setImageDrawable((pa9) obj);
                }
                yv7.e().k(277, new Object[0]);
                if (sa9Var2 != null) {
                    sa9Var2.setVisibility(0);
                }
                zm3.I4 = false;
                return;
            case 11:
                heb hebVar = (heb) obj;
                bf8 bf8Var = ((he8) obj3).a;
                bf8Var.Y2 = false;
                bf8Var.Z2 = 1.0f;
                bf8Var.invalidate();
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    bf8Var.U2 = true;
                    try {
                        bf8Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                hebVar.setAllowDrawReaction(true);
                hebVar.r = true;
                ImageReceiver imageReceiver = hebVar.e;
                if (imageReceiver.x() != null) {
                    imageReceiver.x().J(0, false, true);
                }
                cn cnVar = bf8Var.S2;
                if (cnVar != null) {
                    cnVar.o(bf8Var);
                    bf8Var.S2 = null;
                    return;
                }
                return;
            default:
                v9a v9aVar = (v9a) obj3;
                v9aVar.w1 = null;
                v9aVar.invalidate();
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ((ml7) obj).run();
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
        this.a = (byte) 5;
        this.d = chatAttachAlertPhotoLayout;
        this.c = view;
        this.b = imageView;
    }

    public i8(AtomicBoolean atomicBoolean, kd6 kd6Var, String str) {
        this.a = (byte) 3;
        this.b = atomicBoolean;
        this.c = kd6Var;
        this.d = str;
    }
}
