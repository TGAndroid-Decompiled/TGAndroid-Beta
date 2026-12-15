package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class rwc extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public rwc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        int i3 = 4;
        switch (this.a) {
            case 0:
                ((swc) this.b).c.e();
                bm.N3(((swc) this.b).a);
                if (((swc) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((swc) this.b).a.getSystemService("window");
                    ((swc) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((swc) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    return;
                }
                return;
            case 1:
                ywc ywcVar = (ywc) this.b;
                AnimatorSet animatorSet = ywcVar.R;
                ywcVar.K = false;
                ywcVar.U.e = false;
                if (ywcVar.V && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                ywcVar.c();
                return;
            case 2:
                ((gxc) this.b).e.setVisibility(8);
                return;
            case 3:
                ((dzc) this.b).o();
                return;
            case 4:
                z0d z0dVar = (z0d) this.b;
                if (z0dVar.S0 == animator) {
                    z0dVar.S0 = null;
                    return;
                }
                return;
            case 5:
                x0d x0dVar = (x0d) this.b;
                x0dVar.n = false;
                x0dVar.r = null;
                x0dVar.c.setLayerType(0, null);
                return;
            case 6:
                f1d f1dVar = (f1d) this.b;
                f1dVar.O = 0.0f;
                f1dVar.P = 0.0f;
                f1dVar.c0 = null;
                return;
            case 7:
                f2d f2dVar = (f2d) this.b;
                f2dVar.J = null;
                f2dVar.j0 = 1.0f;
                f2dVar.i0 = 0.0f;
                f2dVar.h0 = 0.0f;
                f2dVar.b();
                return;
            case 8:
                s3d s3dVar = (s3d) this.b;
                EditTextBoldCursor editTextBoldCursor = s3dVar.b;
                if (s3dVar.s == animator) {
                    s3dVar.s = null;
                    View view = s3dVar.a;
                    if (s3dVar.E) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    view.setVisibility(i);
                    if (s3dVar.E) {
                        i3 = 0;
                    }
                    editTextBoldCursor.setVisibility(i3);
                    if (s3dVar.E && !s3dVar.F) {
                        editTextBoldCursor.requestFocus();
                        bm.H3(editTextBoldCursor);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                i4d i4dVar = (i4d) this.b;
                i4dVar.n = null;
                f2d f2dVar2 = i4dVar.d;
                if (i4dVar.x) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                f2dVar2.setVisibility(i2);
                TextView textView = i4dVar.f;
                if (i4dVar.y) {
                    i3 = 0;
                }
                textView.setVisibility(i3);
                return;
            case 10:
                ((b9d) this.b).f0 = null;
                return;
            case 11:
                ((cad) ((pv) this.b).b).c.setVisibility(4);
                return;
            default:
                ((hed) this.b).L = null;
                return;
        }
    }
}
