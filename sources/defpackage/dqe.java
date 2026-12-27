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
public final class dqe extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public dqe(Object obj, byte b) {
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
                gqe gqeVar = ((eqe) this.b).c;
                gqeVar.S = false;
                gqeVar.requestLayout();
                return;
            case 1:
                xse xseVar = (xse) this.b;
                xseVar.R = 0.0f;
                xseVar.S = 0.0f;
                wse wseVar = xseVar.d;
                wseVar.setScaleX(xseVar.a0);
                wseVar.setScaleY(xseVar.a0);
                TextureView textureView = xseVar.e;
                if (textureView != null) {
                    textureView.setScaleX(xseVar.b0);
                    textureView.setScaleY(xseVar.b0);
                }
                xseVar.setTranslationY(0.0f);
                xseVar.setTranslationX(0.0f);
                xseVar.d0 = xseVar.c0;
                xseVar.f0 = null;
                return;
            case 2:
                ate ateVar = (ate) this.b;
                if (!ateVar.T) {
                    f = 0.0f;
                }
                ateVar.U = f;
                ateVar.a(ateVar.V, ateVar.W);
                return;
            case 3:
                ((gte) this.b).c.e();
                an.P3(((gte) this.b).a);
                if (((gte) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((gte) this.b).a.getSystemService("window");
                    ((gte) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((gte) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    return;
                }
                return;
            case 4:
                mte mteVar = (mte) this.b;
                AnimatorSet animatorSet = mteVar.U;
                mteVar.N = false;
                mteVar.a0.e = false;
                if (mteVar.b0 && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                mteVar.c();
                return;
            case 5:
                ((ute) this.b).e.setVisibility(8);
                return;
            case 6:
                ((tve) this.b).o();
                return;
            case 7:
                pxe pxeVar = (pxe) this.b;
                if (pxeVar.V0 == animator) {
                    pxeVar.V0 = null;
                    return;
                }
                return;
            case 8:
                nxe nxeVar = (nxe) this.b;
                nxeVar.n = false;
                nxeVar.r = null;
                nxeVar.c.setLayerType(0, null);
                return;
            case 9:
                vxe vxeVar = (vxe) this.b;
                vxeVar.R = 0.0f;
                vxeVar.S = 0.0f;
                vxeVar.f0 = null;
                return;
            case 10:
                vye vyeVar = (vye) this.b;
                vyeVar.M = null;
                vyeVar.m0 = 1.0f;
                vyeVar.l0 = 0.0f;
                vyeVar.k0 = 0.0f;
                vyeVar.b();
                return;
            case 11:
                k0f k0fVar = (k0f) this.b;
                EditTextBoldCursor editTextBoldCursor = k0fVar.b;
                if (k0fVar.s == animator) {
                    k0fVar.s = null;
                    View view = k0fVar.a;
                    if (k0fVar.H) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    view.setVisibility(i);
                    if (k0fVar.H) {
                        i3 = 0;
                    }
                    editTextBoldCursor.setVisibility(i3);
                    if (k0fVar.H && !k0fVar.I) {
                        editTextBoldCursor.requestFocus();
                        an.J3(editTextBoldCursor);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                b1f b1fVar = (b1f) this.b;
                b1fVar.n = null;
                vye vyeVar2 = b1fVar.d;
                if (b1fVar.x) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                vyeVar2.setVisibility(i2);
                TextView textView = b1fVar.f;
                if (b1fVar.y) {
                    i3 = 0;
                }
                textView.setVisibility(i3);
                return;
            case 13:
                ((p5f) this.b).i0 = null;
                return;
            case 14:
                ((r6f) ((pw) this.b).b).c.setVisibility(4);
                return;
            default:
                ((abf) this.b).O = null;
                return;
        }
    }
}
