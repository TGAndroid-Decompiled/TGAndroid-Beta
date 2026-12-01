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

    public i8(wj4 wj4Var, View view) {
        this.a = (byte) 5;
        this.d = wj4Var;
        this.c = view;
        this.b = new mv3(this, (byte) 1);
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 6:
                x34 x34Var = (x34) this.d;
                if (animator.equals(x34Var.N0)) {
                    x34Var.N0 = null;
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
                    u69 u69Var = ((a8) view).c;
                    if (u69Var.getAnimatedDrawable() != null) {
                        u69Var.getAnimatedDrawable().start();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                cs0 cs0Var = (cs0) obj3;
                a aVar = (a) ((dp) obj2).e;
                if (aVar != null) {
                    aVar.setAlpha(1.0f);
                }
                cs0Var.d.setLayerType(0, null);
                cs0Var.w = false;
                cs0Var.s = null;
                cs0Var.y = null;
                cs0Var.m0(1.0f);
                ((Runnable) obj).run();
                return;
            case 2:
                sy0 sy0Var = (sy0) obj3;
                py0 py0Var = (py0) obj;
                jy0 jy0Var = (jy0) obj2;
                ViewGroup viewGroup = jy0Var.b;
                if (viewGroup == null) {
                    viewGroup = jy0Var.c;
                }
                if (viewGroup != null && jy0Var.m == null && (i = jy0Var.g) > 0 && (i2 = jy0Var.h) > 0) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        sy0.g(viewGroup, -jy0Var.i, new y0(jy0Var, py0Var, (byte) 9));
                        sy0Var.b = null;
                        sy0Var.invalidate();
                        return;
                    }
                    jy0Var.m = Bitmap.createBitmap(i, i2, Bitmap.Config.RGB_565);
                    Canvas canvas = new Canvas(jy0Var.m);
                    canvas.translate(0.0f, -jy0Var.i);
                    viewGroup.draw(canvas);
                }
                py0Var.mo22d().setDrawingFromOverlay(false);
                py0Var.release();
                sy0Var.b = null;
                sy0Var.invalidate();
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
                pp0 pp0Var = chatActivityEnterView.m0;
                if (pp0Var != null) {
                    pp0Var.setAlpha(0.0f);
                    chatActivityEnterView.m0.setScaleX(0.0f);
                    chatActivityEnterView.m0.setScaleY(0.0f);
                }
                if (chatActivityEnterView.D2 != null && chatActivityEnterView.Q && !chatActivityEnterView.P && fg7.e1().getInt("voiceoncehint", 0) < 3) {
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
                if (((wj4) obj3).a) {
                    ((View) obj).postDelayed((mv3) obj2, 300L);
                    return;
                }
                return;
            case 6:
                tb9 tb9Var = (tb9) obj;
                s85 s85Var = (s85) obj2;
                x34 x34Var = (x34) obj3;
                if (animator.equals(x34Var.N0)) {
                    int K0 = s85Var.K0();
                    tb9Var.setTranslationY(0.0f);
                    if (tb9Var == x34Var.E0) {
                        tb9Var.setPadding(0, gl.M(36.0f), 0, gl.M(44.0f) + x34Var.q2);
                    } else if (tb9Var == x34Var.i0) {
                        tb9Var.setPadding(0, x34Var.c1, 0, gl.M(44.0f) + x34Var.q2);
                    } else if (tb9Var == x34Var.Q) {
                        tb9Var.setPadding(gl.M(5.0f), gl.M(36.0f), gl.M(5.0f), gl.M(44.0f) + x34Var.q2);
                    }
                    if (K0 != -1) {
                        s85Var.g1(K0, 0);
                    }
                    x34Var.N0 = null;
                    return;
                }
                return;
            case 7:
                ne5 ne5Var = (ne5) obj3;
                ne5Var.O0 = null;
                ((ld5) obj2).F = false;
                ld5 ld5Var = ne5Var.F;
                if (ld5Var != null) {
                    if (ld5Var.getParent() != null) {
                        ne5Var.removeView(ne5Var.F);
                        ((ld5) obj).e();
                    }
                    ne5Var.F = null;
                    return;
                }
                return;
            case 8:
                ex5 ex5Var = (ex5) obj2;
                ex5Var.setProgress(0.0f);
                ex5Var.invalidate();
                gl.C2(ex5Var);
                ViewTreeObserver viewTreeObserver = ((ViewGroup) obj).getViewTreeObserver();
                ix5 ix5Var = (ix5) obj3;
                View view2 = ix5Var.f;
                viewTreeObserver.removeOnPreDrawListener(ix5Var.D);
                if (ix5Var.a0) {
                    if (view2 instanceof hx5) {
                        ((hx5) view2).setScrimHidden(false);
                    } else {
                        view2.setVisibility(0);
                    }
                    if (view2 instanceof h05) {
                        h05 h05Var = (h05) view2;
                        FrameLayout frameLayout = h05Var.d;
                        frameLayout.invalidate();
                        frameLayout.invalidateDrawable(h05Var.e);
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
                wvb wvbVar = launchActivity.n0;
                wvbVar.c = null;
                wvbVar.a.setShader(null);
                wvbVar.n = null;
                wvbVar.r = null;
                launchActivity.n0.setVisibility(8);
                launchActivity.o0.setVisibility(8);
                u69 u69Var2 = (u69) obj2;
                if (u69Var2 != null) {
                    u69Var2.setImageDrawable((r69) obj);
                }
                nr7.e().k(271, new Object[0]);
                if (u69Var2 != null) {
                    u69Var2.setVisibility(0);
                }
                yk3.E4 = false;
                return;
            case 10:
                hbb hbbVar = (hbb) obj;
                xa8 xa8Var = ((ba8) obj3).a;
                xa8Var.k3 = false;
                xa8Var.l3 = 1.0f;
                xa8Var.invalidate();
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    xa8Var.g3 = true;
                    try {
                        xa8Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                hbbVar.setAllowDrawReaction(true);
                hbbVar.r = true;
                ImageReceiver imageReceiver = hbbVar.e;
                if (imageReceiver.y() != null) {
                    imageReceiver.y().I(0, false, true);
                }
                vl vlVar = xa8Var.e3;
                if (vlVar != null) {
                    vlVar.o(xa8Var);
                    xa8Var.e3 = null;
                    return;
                }
                return;
            default:
                h6a h6aVar = (h6a) obj3;
                h6aVar.t1 = null;
                h6aVar.invalidate();
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ((it7) obj).run();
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
