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
public final class fkf extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public fkf(Object obj, byte b) {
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
                gkf gkfVar = (gkf) this.b;
                gkfVar.i = false;
                gkfVar.l.setAlpha(35);
                gkfVar.k.setAlpha(102);
                gkfVar.j.setAlpha(35);
                gkfVar.c();
                return;
            case 1:
                skf skfVar = ((qkf) this.b).c;
                skfVar.S = false;
                skfVar.requestLayout();
                return;
            case 2:
                enf enfVar = (enf) this.b;
                enfVar.R = 0.0f;
                enfVar.S = 0.0f;
                dnf dnfVar = enfVar.d;
                dnfVar.setScaleX(enfVar.a0);
                dnfVar.setScaleY(enfVar.a0);
                TextureView textureView = enfVar.e;
                if (textureView != null) {
                    textureView.setScaleX(enfVar.b0);
                    textureView.setScaleY(enfVar.b0);
                }
                enfVar.setTranslationY(0.0f);
                enfVar.setTranslationX(0.0f);
                enfVar.d0 = enfVar.c0;
                enfVar.f0 = null;
                return;
            case 3:
                hnf hnfVar = (hnf) this.b;
                if (!hnfVar.T) {
                    f = 0.0f;
                }
                hnfVar.U = f;
                hnfVar.a(hnfVar.V, hnfVar.W);
                return;
            case 4:
                ((nnf) this.b).c.e();
                nm.P3(((nnf) this.b).a);
                if (((nnf) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((nnf) this.b).a.getSystemService("window");
                    ((nnf) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((nnf) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    return;
                }
                return;
            case 5:
                tnf tnfVar = (tnf) this.b;
                AnimatorSet animatorSet = tnfVar.U;
                tnfVar.N = false;
                tnfVar.a0.e = false;
                if (tnfVar.b0 && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                tnfVar.c();
                return;
            case 6:
                ((bof) this.b).e.setVisibility(8);
                return;
            case 7:
            default:
                super.onAnimationEnd(animator);
                return;
            case 8:
                ((aqf) this.b).o();
                return;
            case 9:
                wrf wrfVar = (wrf) this.b;
                if (wrfVar.V0 == animator) {
                    wrfVar.V0 = null;
                    return;
                }
                return;
            case 10:
                urf urfVar = (urf) this.b;
                urfVar.n = false;
                urfVar.r = null;
                urfVar.c.setLayerType(0, null);
                return;
            case 11:
                csf csfVar = (csf) this.b;
                csfVar.R = 0.0f;
                csfVar.S = 0.0f;
                csfVar.f0 = null;
                return;
            case 12:
                btf btfVar = (btf) this.b;
                btfVar.M = null;
                btfVar.m0 = 1.0f;
                btfVar.l0 = 0.0f;
                btfVar.k0 = 0.0f;
                btfVar.b();
                return;
            case 13:
                quf qufVar = (quf) this.b;
                EditTextBoldCursor editTextBoldCursor = qufVar.b;
                if (qufVar.s == animator) {
                    qufVar.s = null;
                    View view = qufVar.a;
                    if (qufVar.H) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    view.setVisibility(i);
                    if (qufVar.H) {
                        i3 = 0;
                    }
                    editTextBoldCursor.setVisibility(i3);
                    if (qufVar.H && !qufVar.I) {
                        editTextBoldCursor.requestFocus();
                        nm.J3(editTextBoldCursor);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                fvf fvfVar = (fvf) this.b;
                fvfVar.n = null;
                btf btfVar2 = fvfVar.d;
                if (fvfVar.x) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                btfVar2.setVisibility(i2);
                TextView textView = fvfVar.f;
                if (fvfVar.y) {
                    i3 = 0;
                }
                textView.setVisibility(i3);
                return;
            case 15:
                ((vzf) this.b).i0 = null;
                return;
            case 16:
                ((w0g) ((bw) this.b).b).c.setVisibility(4);
                return;
            case 17:
                ((e5g) this.b).O = null;
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator, boolean z) {
        switch (this.a) {
            case 7:
                epf epfVar = (epf) this.b;
                epfVar.e = epfVar.c;
                epfVar.f = epfVar.d;
                SecureRandom secureRandom = Utilities.b;
                epfVar.c = nm.M(12.0f) + secureRandom.nextInt(nm.M(16.0f));
                epfVar.d = nm.M(12.0f) + secureRandom.nextInt(nm.M(16.0f));
                ValueAnimator valueAnimator = epfVar.b;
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
