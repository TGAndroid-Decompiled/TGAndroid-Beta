package defpackage;

import android.content.DialogInterface;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.t;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ShareActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ri8 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;

    public ri8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        pa9 pa9Var;
        WeakReference weakReference;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                ((PhotoViewer) obj).T1 = null;
                return;
            case 1:
                xt8 xt8Var = (xt8) obj;
                yc4 yc4Var = xt8Var.l2;
                if (yc4Var != null) {
                    yc4Var.setDialogVisible(false);
                }
                xt8Var.k2.setPaused(false);
                return;
            case 2:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                boolean g = privacyControlActivity.x0.g();
                pa9 pa9Var2 = privacyControlActivity.y0;
                if (!g) {
                    pa9Var2.L(86);
                    privacyControlActivity.z0.e.d();
                    return;
                }
                pa9Var2.J(0, false, false);
                return;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                boolean g2 = profileActivity.u0.g();
                pa9 pa9Var3 = profileActivity.Y;
                if (!g2) {
                    pa9Var3.L(86);
                    profileActivity.Z.L(86);
                    mx8 mx8Var = profileActivity.d0;
                    if (mx8Var != null) {
                        jx8 i = mx8.i(14, mx8Var.a);
                        if (i != null && (pa9Var = i.k) != null) {
                            pa9Var.start();
                        }
                    } else {
                        profileActivity.s.d();
                    }
                    tfe tfeVar = profileActivity.Q2;
                    if (tfeVar != null) {
                        tfeVar.getImageView().d();
                        return;
                    }
                    return;
                }
                pa9Var3.J(0, false, false);
                profileActivity.Z.J(0, false, false);
                return;
            case 4:
                nm.x1((b61) obj);
                return;
            case 5:
                ((xo9) obj).S0 = null;
                return;
            case 6:
                nm.x1((m4a) obj);
                return;
            case 7:
                ((v9a) obj).v(0.0f);
                return;
            case 8:
                ShareActivity shareActivity = (ShareActivity) obj;
                int i2 = ShareActivity.b;
                if (!shareActivity.isFinishing()) {
                    shareActivity.finish();
                }
                shareActivity.a = null;
                return;
            case 9:
                ((r0b) obj).run();
                return;
            case 10:
                ((lj9) obj).run();
                return;
            case 11:
                qkb qkbVar = (qkb) obj;
                if (dialogInterface == qkbVar.y0) {
                    qkbVar.y0 = null;
                    qkbVar.U();
                    return;
                }
                return;
            case 12:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                themeActivity.r = null;
                themeActivity.h = null;
                themeActivity.n = null;
                return;
            case 13:
                ThemeEditorView themeEditorView = ((t) obj).d;
                themeEditorView.n = null;
                if (themeEditorView.d != null) {
                    nm.x3(themeEditorView.j, themeEditorView.c, themeEditorView.i);
                    try {
                        themeEditorView.j.addView(themeEditorView.c, themeEditorView.i);
                        themeEditorView.e();
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 14:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                twoStepVerificationActivity.getNotificationCenter().k(56, new Object[0]);
                twoStepVerificationActivity.finishFragment();
                return;
            case 15:
                d7f d7fVar = (d7f) obj;
                d7fVar.l = false;
                if (f7f.b != null && (weakReference = f7f.e) != null && weakReference.get() == d7fVar) {
                    f7f.b.e = null;
                    return;
                }
                return;
            case 16:
                ((lhf) obj).x0.b();
                return;
            case 17:
                dwe dweVar = (dwe) obj;
                if (dweVar != null) {
                    dweVar.run();
                    return;
                }
                return;
            case 18:
                qzc qzcVar = (qzc) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new nrf(qzcVar));
                    return;
                }
                return;
            default:
                nrf nrfVar = (nrf) obj;
                EditTextBoldCursor editTextBoldCursor = nrfVar.L;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    nm.J3(nrfVar.L);
                    return;
                }
                return;
        }
    }
}
