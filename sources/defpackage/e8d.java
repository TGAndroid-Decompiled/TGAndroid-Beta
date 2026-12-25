package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class e8d extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public e8d(Object obj, byte b) {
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
                f8d f8dVar = (f8d) this.b;
                f8dVar.R = 0.0f;
                f8dVar.S = 0.0f;
                d8d d8dVar = f8dVar.d;
                d8dVar.setScaleX(f8dVar.a0);
                d8dVar.setScaleY(f8dVar.a0);
                TextureView textureView = f8dVar.e;
                if (textureView != null) {
                    textureView.setScaleX(f8dVar.b0);
                    textureView.setScaleY(f8dVar.b0);
                }
                f8dVar.setTranslationY(0.0f);
                f8dVar.setTranslationX(0.0f);
                f8dVar.d0 = f8dVar.c0;
                f8dVar.f0 = null;
                return;
            case 1:
                i8d i8dVar = (i8d) this.b;
                if (!i8dVar.T) {
                    f = 0.0f;
                }
                i8dVar.U = f;
                i8dVar.a(i8dVar.V, i8dVar.W);
                return;
            case 2:
                ((o8d) this.b).c.e();
                cn.O3(((o8d) this.b).a);
                if (((o8d) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((o8d) this.b).a.getSystemService("window");
                    ((o8d) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((o8d) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    return;
                }
                return;
            case 3:
                u8d u8dVar = (u8d) this.b;
                AnimatorSet animatorSet = u8dVar.U;
                u8dVar.N = false;
                u8dVar.a0.e = false;
                if (u8dVar.b0 && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                u8dVar.c();
                return;
            case 4:
                ((c9d) this.b).e.setVisibility(8);
                return;
            case 5:
                ((cbd) this.b).o();
                return;
            case 6:
                ycd ycdVar = (ycd) this.b;
                if (ycdVar.V0 == animator) {
                    ycdVar.V0 = null;
                    return;
                }
                return;
            case 7:
                wcd wcdVar = (wcd) this.b;
                wcdVar.n = false;
                wcdVar.r = null;
                wcdVar.c.setLayerType(0, null);
                return;
            case 8:
                edd eddVar = (edd) this.b;
                eddVar.R = 0.0f;
                eddVar.S = 0.0f;
                eddVar.f0 = null;
                return;
            case 9:
                ded dedVar = (ded) this.b;
                dedVar.M = null;
                dedVar.m0 = 1.0f;
                dedVar.l0 = 0.0f;
                dedVar.k0 = 0.0f;
                dedVar.b();
                return;
            case 10:
                ufd ufdVar = (ufd) this.b;
                EditTextBoldCursor editTextBoldCursor = ufdVar.b;
                if (ufdVar.s == animator) {
                    ufdVar.s = null;
                    View view = ufdVar.a;
                    if (ufdVar.H) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    view.setVisibility(i);
                    if (ufdVar.H) {
                        i3 = 0;
                    }
                    editTextBoldCursor.setVisibility(i3);
                    if (ufdVar.H && !ufdVar.I) {
                        editTextBoldCursor.requestFocus();
                        cn.I3(editTextBoldCursor);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                jgd jgdVar = (jgd) this.b;
                jgdVar.n = null;
                ded dedVar2 = jgdVar.d;
                if (jgdVar.x) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                dedVar2.setVisibility(i2);
                TextView textView = jgdVar.f;
                if (jgdVar.y) {
                    i3 = 0;
                }
                textView.setVisibility(i3);
                return;
            case 12:
                ((bld) this.b).i0 = null;
                return;
            case 13:
                ((dmd) ((rw) this.b).b).c.setVisibility(4);
                return;
            default:
                ((lqd) this.b).O = null;
                return;
        }
    }
}
