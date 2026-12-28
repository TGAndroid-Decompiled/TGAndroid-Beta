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
public final class igf extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public igf(Object obj, byte b) {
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
                jgf jgfVar = (jgf) this.b;
                jgfVar.i = false;
                jgfVar.l.setAlpha(35);
                jgfVar.k.setAlpha(102);
                jgfVar.j.setAlpha(35);
                jgfVar.c();
                return;
            case 1:
                ugf ugfVar = ((sgf) this.b).c;
                ugfVar.S = false;
                ugfVar.requestLayout();
                return;
            case 2:
                jjf jjfVar = (jjf) this.b;
                jjfVar.R = 0.0f;
                jjfVar.S = 0.0f;
                ijf ijfVar = jjfVar.d;
                ijfVar.setScaleX(jjfVar.a0);
                ijfVar.setScaleY(jjfVar.a0);
                TextureView textureView = jjfVar.e;
                if (textureView != null) {
                    textureView.setScaleX(jjfVar.b0);
                    textureView.setScaleY(jjfVar.b0);
                }
                jjfVar.setTranslationY(0.0f);
                jjfVar.setTranslationX(0.0f);
                jjfVar.d0 = jjfVar.c0;
                jjfVar.f0 = null;
                return;
            case 3:
                mjf mjfVar = (mjf) this.b;
                if (!mjfVar.T) {
                    f = 0.0f;
                }
                mjfVar.U = f;
                mjfVar.a(mjfVar.V, mjfVar.W);
                return;
            case 4:
                ((sjf) this.b).c.e();
                nm.P3(((sjf) this.b).a);
                if (((sjf) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((sjf) this.b).a.getSystemService("window");
                    ((sjf) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((sjf) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    return;
                }
                return;
            case 5:
                yjf yjfVar = (yjf) this.b;
                AnimatorSet animatorSet = yjfVar.U;
                yjfVar.N = false;
                yjfVar.a0.e = false;
                if (yjfVar.b0 && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                yjfVar.c();
                return;
            case 6:
                ((gkf) this.b).e.setVisibility(8);
                return;
            case 7:
            default:
                super.onAnimationEnd(animator);
                return;
            case 8:
                ((gmf) this.b).o();
                return;
            case 9:
                cof cofVar = (cof) this.b;
                if (cofVar.V0 == animator) {
                    cofVar.V0 = null;
                    return;
                }
                return;
            case 10:
                aof aofVar = (aof) this.b;
                aofVar.n = false;
                aofVar.r = null;
                aofVar.c.setLayerType(0, null);
                return;
            case 11:
                iof iofVar = (iof) this.b;
                iofVar.R = 0.0f;
                iofVar.S = 0.0f;
                iofVar.f0 = null;
                return;
            case 12:
                hpf hpfVar = (hpf) this.b;
                hpfVar.M = null;
                hpfVar.m0 = 1.0f;
                hpfVar.l0 = 0.0f;
                hpfVar.k0 = 0.0f;
                hpfVar.b();
                return;
            case 13:
                xqf xqfVar = (xqf) this.b;
                EditTextBoldCursor editTextBoldCursor = xqfVar.b;
                if (xqfVar.s == animator) {
                    xqfVar.s = null;
                    View view = xqfVar.a;
                    if (xqfVar.H) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    view.setVisibility(i);
                    if (xqfVar.H) {
                        i3 = 0;
                    }
                    editTextBoldCursor.setVisibility(i3);
                    if (xqfVar.H && !xqfVar.I) {
                        editTextBoldCursor.requestFocus();
                        nm.J3(editTextBoldCursor);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                mrf mrfVar = (mrf) this.b;
                mrfVar.n = null;
                hpf hpfVar2 = mrfVar.d;
                if (mrfVar.x) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                hpfVar2.setVisibility(i2);
                TextView textView = mrfVar.f;
                if (mrfVar.y) {
                    i3 = 0;
                }
                textView.setVisibility(i3);
                return;
            case 15:
                ((awf) this.b).i0 = null;
                return;
            case 16:
                ((cxf) ((bw) this.b).b).c.setVisibility(4);
                return;
            case 17:
                ((k1g) this.b).O = null;
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator, boolean z) {
        switch (this.a) {
            case 7:
                klf klfVar = (klf) this.b;
                klfVar.e = klfVar.c;
                klfVar.f = klfVar.d;
                SecureRandom secureRandom = Utilities.b;
                klfVar.c = nm.M(12.0f) + secureRandom.nextInt(nm.M(16.0f));
                klfVar.d = nm.M(12.0f) + secureRandom.nextInt(nm.M(16.0f));
                ValueAnimator valueAnimator = klfVar.b;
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
