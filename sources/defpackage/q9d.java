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
public final class q9d extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public q9d(Object obj, byte b) {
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
                r9d r9dVar = (r9d) this.b;
                r9dVar.R = 0.0f;
                r9dVar.S = 0.0f;
                p9d p9dVar = r9dVar.d;
                p9dVar.setScaleX(r9dVar.a0);
                p9dVar.setScaleY(r9dVar.a0);
                TextureView textureView = r9dVar.e;
                if (textureView != null) {
                    textureView.setScaleX(r9dVar.b0);
                    textureView.setScaleY(r9dVar.b0);
                }
                r9dVar.setTranslationY(0.0f);
                r9dVar.setTranslationX(0.0f);
                r9dVar.d0 = r9dVar.c0;
                r9dVar.f0 = null;
                return;
            case 1:
                u9d u9dVar = (u9d) this.b;
                if (!u9dVar.T) {
                    f = 0.0f;
                }
                u9dVar.U = f;
                u9dVar.a(u9dVar.V, u9dVar.W);
                return;
            case 2:
                ((aad) this.b).c.e();
                cn.O3(((aad) this.b).a);
                if (((aad) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((aad) this.b).a.getSystemService("window");
                    ((aad) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((aad) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    return;
                }
                return;
            case 3:
                gad gadVar = (gad) this.b;
                AnimatorSet animatorSet = gadVar.U;
                gadVar.N = false;
                gadVar.a0.e = false;
                if (gadVar.b0 && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                gadVar.c();
                return;
            case 4:
                ((oad) this.b).e.setVisibility(8);
                return;
            case 5:
                ((mcd) this.b).o();
                return;
            case 6:
                ied iedVar = (ied) this.b;
                if (iedVar.V0 == animator) {
                    iedVar.V0 = null;
                    return;
                }
                return;
            case 7:
                ged gedVar = (ged) this.b;
                gedVar.n = false;
                gedVar.r = null;
                gedVar.c.setLayerType(0, null);
                return;
            case 8:
                oed oedVar = (oed) this.b;
                oedVar.R = 0.0f;
                oedVar.S = 0.0f;
                oedVar.f0 = null;
                return;
            case 9:
                ofd ofdVar = (ofd) this.b;
                ofdVar.M = null;
                ofdVar.m0 = 1.0f;
                ofdVar.l0 = 0.0f;
                ofdVar.k0 = 0.0f;
                ofdVar.b();
                return;
            case 10:
                chd chdVar = (chd) this.b;
                EditTextBoldCursor editTextBoldCursor = chdVar.b;
                if (chdVar.s == animator) {
                    chdVar.s = null;
                    View view = chdVar.a;
                    if (chdVar.H) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    view.setVisibility(i);
                    if (chdVar.H) {
                        i3 = 0;
                    }
                    editTextBoldCursor.setVisibility(i3);
                    if (chdVar.H && !chdVar.I) {
                        editTextBoldCursor.requestFocus();
                        cn.I3(editTextBoldCursor);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                shd shdVar = (shd) this.b;
                shdVar.n = null;
                ofd ofdVar2 = shdVar.d;
                if (shdVar.x) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                ofdVar2.setVisibility(i2);
                TextView textView = shdVar.f;
                if (shdVar.y) {
                    i3 = 0;
                }
                textView.setVisibility(i3);
                return;
            case 12:
                ((kmd) this.b).i0 = null;
                return;
            case 13:
                ((lnd) ((rw) this.b).b).c.setVisibility(4);
                return;
            default:
                ((urd) this.b).O = null;
                return;
        }
    }
}
