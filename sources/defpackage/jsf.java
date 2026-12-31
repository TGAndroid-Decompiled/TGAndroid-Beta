package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.TextureView;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class jsf extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public jsf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        float f = 1.0f;
        int i3 = 4;
        switch (this.a) {
            case 0:
                ksf ksfVar = (ksf) this.b;
                ksfVar.i = false;
                ksfVar.l.setAlpha(35);
                ksfVar.k.setAlpha(102);
                ksfVar.j.setAlpha(35);
                ksfVar.c();
                return;
            case 1:
                wsf wsfVar = ((usf) this.b).c;
                wsfVar.S = false;
                wsfVar.requestLayout();
                return;
            case 2:
                hvf hvfVar = (hvf) this.b;
                hvfVar.R = 0.0f;
                hvfVar.S = 0.0f;
                gvf gvfVar = hvfVar.d;
                gvfVar.setScaleX(hvfVar.a0);
                gvfVar.setScaleY(hvfVar.a0);
                TextureView textureView = hvfVar.e;
                if (textureView != null) {
                    textureView.setScaleX(hvfVar.b0);
                    textureView.setScaleY(hvfVar.b0);
                }
                hvfVar.setTranslationY(0.0f);
                hvfVar.setTranslationX(0.0f);
                hvfVar.d0 = hvfVar.c0;
                hvfVar.f0 = null;
                return;
            case 3:
                kvf kvfVar = (kvf) this.b;
                if (!kvfVar.T) {
                    f = 0.0f;
                }
                kvfVar.U = f;
                kvfVar.a(kvfVar.V, kvfVar.W);
                return;
            case 4:
                ((qvf) this.b).c.e();
                pm.P3(((qvf) this.b).a);
                if (((qvf) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((qvf) this.b).a.getSystemService("window");
                    ((qvf) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((qvf) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    return;
                }
                return;
            case 5:
                wvf wvfVar = (wvf) this.b;
                AnimatorSet animatorSet = wvfVar.U;
                wvfVar.N = false;
                wvfVar.a0.e = false;
                if (wvfVar.b0 && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                wvfVar.c();
                return;
            case 6:
                ((ewf) this.b).e.setVisibility(8);
                return;
            case 7:
            default:
                super.onAnimationEnd(animator);
                return;
            case 8:
                ((dyf) this.b).o();
                return;
            case 9:
                wzf wzfVar = (wzf) this.b;
                if (wzfVar.V0 == animator) {
                    wzfVar.V0 = null;
                    return;
                }
                return;
            case 10:
                uzf uzfVar = (uzf) this.b;
                uzfVar.n = false;
                uzfVar.r = null;
                uzfVar.c.setLayerType(0, null);
                return;
            case 11:
                c0g c0gVar = (c0g) this.b;
                c0gVar.R = 0.0f;
                c0gVar.S = 0.0f;
                c0gVar.f0 = null;
                return;
            case 12:
                b1g b1gVar = (b1g) this.b;
                b1gVar.M = null;
                b1gVar.m0 = 1.0f;
                b1gVar.l0 = 0.0f;
                b1gVar.k0 = 0.0f;
                b1gVar.b();
                return;
            case 13:
                o2g o2gVar = (o2g) this.b;
                EditTextBoldCursor editTextBoldCursor = o2gVar.b;
                if (o2gVar.s == animator) {
                    o2gVar.s = null;
                    View view = o2gVar.a;
                    if (o2gVar.H) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    view.setVisibility(i);
                    if (o2gVar.H) {
                        i3 = 0;
                    }
                    editTextBoldCursor.setVisibility(i3);
                    if (o2gVar.H && !o2gVar.I) {
                        editTextBoldCursor.requestFocus();
                        pm.J3(editTextBoldCursor);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                d3g d3gVar = (d3g) this.b;
                d3gVar.n = null;
                b1g b1gVar2 = d3gVar.d;
                if (d3gVar.x) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                b1gVar2.setVisibility(i2);
                TextView textView = d3gVar.f;
                if (d3gVar.y) {
                    i3 = 0;
                }
                textView.setVisibility(i3);
                return;
            case 15:
                ((n7g) this.b).i0 = null;
                return;
            case 16:
                ((o8g) ((aw) this.b).b).c.setVisibility(4);
                return;
            case 17:
                ((ucg) this.b).O = null;
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator, boolean z) {
        switch (this.a) {
            case 7:
                hxf hxfVar = (hxf) this.b;
                hxfVar.e = hxfVar.c;
                hxfVar.f = hxfVar.d;
                SecureRandom secureRandom = Utilities.b;
                hxfVar.c = pm.M(12.0f) + secureRandom.nextInt(pm.M(16.0f));
                hxfVar.d = pm.M(12.0f) + secureRandom.nextInt(pm.M(16.0f));
                ValueAnimator valueAnimator = hxfVar.b;
                if (valueAnimator != null) {
                    valueAnimator.start();
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator, z);
                return;
        }
    }
}
