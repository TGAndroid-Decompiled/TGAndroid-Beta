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

    public i8(tm4 tm4Var, View view) {
        this.a = (byte) 6;
        this.d = tm4Var;
        this.c = view;
        this.b = new ru3(this, (byte) 3);
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 7:
                u54 u54Var = (u54) this.d;
                if (animator.equals(u54Var.Q0)) {
                    u54Var.Q0 = null;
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
                    lc9 lc9Var = ((a8) view).c;
                    if (lc9Var.getAnimatedDrawable() != null) {
                        lc9Var.getAnimatedDrawable().start();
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
                    ((od6) obj).setText((String) obj3);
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
                if (chatActivityEnterView.G2 != null && chatActivityEnterView.T && !chatActivityEnterView.e3() && mk7.g1().getInt("voiceoncehint", 0) < 3) {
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
                if (((tm4) obj3).b) {
                    ((View) obj).postDelayed((ru3) obj2, 300L);
                    return;
                }
                return;
            case 7:
                ch9 ch9Var = (ch9) obj;
                pd5 pd5Var = (pd5) obj2;
                u54 u54Var = (u54) obj3;
                if (animator.equals(u54Var.Q0)) {
                    int K0 = pd5Var.K0();
                    ch9Var.setTranslationY(0.0f);
                    if (ch9Var == u54Var.H0) {
                        ch9Var.setPadding(0, nm.M(36.0f), 0, nm.M(44.0f) + u54Var.s2);
                    } else if (ch9Var == u54Var.l0) {
                        ch9Var.setPadding(0, u54Var.f1, 0, nm.M(44.0f) + u54Var.s2);
                    } else if (ch9Var == u54Var.T) {
                        ch9Var.setPadding(nm.M(5.0f), nm.M(36.0f), nm.M(5.0f), nm.M(44.0f) + u54Var.s2);
                    }
                    if (K0 != -1) {
                        pd5Var.g1(K0, 0);
                    }
                    u54Var.Q0 = null;
                    return;
                }
                return;
            case 8:
                hi5 hi5Var = (hi5) obj3;
                hi5Var.R0 = null;
                ((nh5) obj2).I = false;
                nh5 nh5Var = hi5Var.I;
                if (nh5Var != null) {
                    if (nh5Var.getParent() != null) {
                        hi5Var.removeView(hi5Var.I);
                        ((nh5) obj).e();
                    }
                    hi5Var.I = null;
                    return;
                }
                return;
            case 9:
                d16 d16Var = (d16) obj2;
                d16Var.setProgress(0.0f);
                d16Var.invalidate();
                nm.F2(d16Var);
                ViewTreeObserver viewTreeObserver = ((ViewGroup) obj).getViewTreeObserver();
                h16 h16Var = (h16) obj3;
                View view2 = h16Var.f;
                viewTreeObserver.removeOnPreDrawListener(h16Var.F);
                if (h16Var.g0 && !d16Var.a) {
                    if (view2 instanceof g16) {
                        ((g16) view2).setScrimHidden(false);
                    } else {
                        view2.setVisibility(0);
                    }
                    if (view2 instanceof q45) {
                        q45 q45Var = (q45) view2;
                        FrameLayout frameLayout = q45Var.d;
                        frameLayout.invalidate();
                        frameLayout.invalidateDrawable(q45Var.e);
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
                uoe uoeVar = launchActivity.q0;
                uoeVar.c = null;
                uoeVar.a.setShader(null);
                uoeVar.n = null;
                uoeVar.r = null;
                launchActivity.q0.setVisibility(8);
                launchActivity.r0.setVisibility(8);
                lc9 lc9Var2 = (lc9) obj2;
                if (lc9Var2 != null) {
                    lc9Var2.setImageDrawable((ic9) obj);
                }
                ex7.e().k(277, new Object[0]);
                if (lc9Var2 != null) {
                    lc9Var2.setVisibility(0);
                }
                an3.I4 = false;
                return;
            case 11:
                bgb bgbVar = (bgb) obj;
                tg8 tg8Var = ((zf8) obj3).a;
                tg8Var.Y2 = false;
                tg8Var.Z2 = 1.0f;
                tg8Var.invalidate();
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    tg8Var.U2 = true;
                    try {
                        tg8Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                bgbVar.setAllowDrawReaction(true);
                bgbVar.r = true;
                ImageReceiver imageReceiver = bgbVar.e;
                if (imageReceiver.x() != null) {
                    imageReceiver.x().J(0, false, true);
                }
                cn cnVar = tg8Var.S2;
                if (cnVar != null) {
                    cnVar.o(tg8Var);
                    tg8Var.S2 = null;
                    return;
                }
                return;
            default:
                qba qbaVar = (qba) obj3;
                qbaVar.w1 = null;
                qbaVar.invalidate();
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ((rm7) obj).run();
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

    public i8(AtomicBoolean atomicBoolean, od6 od6Var, String str) {
        this.a = (byte) 3;
        this.b = atomicBoolean;
        this.c = od6Var;
        this.d = str;
    }
}
