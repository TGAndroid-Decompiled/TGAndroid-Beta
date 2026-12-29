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
public final class jk8 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;

    public jk8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        ic9 ic9Var;
        WeakReference weakReference;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.m9;
                ((PhotoViewer) obj).T1 = null;
                return;
            case 1:
                pv8 pv8Var = (pv8) obj;
                zc4 zc4Var = pv8Var.l2;
                if (zc4Var != null) {
                    zc4Var.setDialogVisible(false);
                }
                pv8Var.k2.setPaused(false);
                return;
            case 2:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                boolean g = privacyControlActivity.x0.g();
                ic9 ic9Var2 = privacyControlActivity.y0;
                if (!g) {
                    ic9Var2.L(86);
                    privacyControlActivity.z0.e.d();
                    return;
                }
                ic9Var2.J(0, false, false);
                return;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                boolean g2 = profileActivity.u0.g();
                ic9 ic9Var3 = profileActivity.Y;
                if (!g2) {
                    ic9Var3.L(86);
                    profileActivity.Z.L(86);
                    dz8 dz8Var = profileActivity.d0;
                    if (dz8Var != null) {
                        az8 i = dz8.i(14, dz8Var.a);
                        if (i != null && (ic9Var = i.k) != null) {
                            ic9Var.start();
                        }
                    } else {
                        profileActivity.s.d();
                    }
                    pie pieVar = profileActivity.Q2;
                    if (pieVar != null) {
                        pieVar.getImageView().d();
                        return;
                    }
                    return;
                }
                ic9Var3.J(0, false, false);
                profileActivity.Z.J(0, false, false);
                return;
            case 4:
                nm.x1((c61) obj);
                return;
            case 5:
                ((qq9) obj).S0 = null;
                return;
            case 6:
                nm.x1((h6a) obj);
                return;
            case 7:
                ((qba) obj).v(0.0f);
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
                ((o1b) obj).run();
                return;
            case 10:
                ((dl9) obj).run();
                return;
            case 11:
                lmb lmbVar = (lmb) obj;
                if (dialogInterface == lmbVar.y0) {
                    lmbVar.y0 = null;
                    lmbVar.U();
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
                waf wafVar = (waf) obj;
                wafVar.l = false;
                if (yaf.b != null && (weakReference = yaf.e) != null && weakReference.get() == wafVar) {
                    yaf.b.e = null;
                    return;
                }
                return;
            case 16:
                ((jlf) obj).x0.b();
                return;
            case 17:
                zff zffVar = (zff) obj;
                if (zffVar != null) {
                    zffVar.run();
                    return;
                }
                return;
            case 18:
                k2d k2dVar = (k2d) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new gvf(k2dVar));
                    return;
                }
                return;
            default:
                gvf gvfVar = (gvf) obj;
                EditTextBoldCursor editTextBoldCursor = gvfVar.L;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    nm.J3(gvfVar.L);
                    return;
                }
                return;
        }
    }
}
