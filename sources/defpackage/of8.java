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
public final class of8 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;

    public of8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        a79 a79Var;
        WeakReference weakReference;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.m9;
                ((PhotoViewer) obj).T1 = null;
                return;
            case 1:
                sq8 sq8Var = (sq8) obj;
                ya4 ya4Var = sq8Var.l2;
                if (ya4Var != null) {
                    ya4Var.setDialogVisible(false);
                }
                sq8Var.k2.setPaused(false);
                return;
            case 2:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                boolean g = privacyControlActivity.x0.g();
                a79 a79Var2 = privacyControlActivity.y0;
                if (!g) {
                    a79Var2.L(86);
                    privacyControlActivity.z0.e.d();
                    return;
                }
                a79Var2.J(0, false, false);
                return;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                boolean g2 = profileActivity.u0.g();
                a79 a79Var3 = profileActivity.Y;
                if (!g2) {
                    a79Var3.L(86);
                    profileActivity.Z.L(86);
                    du8 du8Var = profileActivity.d0;
                    if (du8Var != null) {
                        au8 i = du8.i(14, du8Var.a);
                        if (i != null && (a79Var = i.k) != null) {
                            a79Var.start();
                        }
                    } else {
                        profileActivity.s.d();
                    }
                    rre rreVar = profileActivity.Q2;
                    if (rreVar != null) {
                        rreVar.getImageView().d();
                        return;
                    }
                    return;
                }
                a79Var3.J(0, false, false);
                profileActivity.Z.J(0, false, false);
                return;
            case 4:
                pm.x1((q51) obj);
                return;
            case 5:
                ((zk9) obj).S0 = null;
                return;
            case 6:
                pm.x1((q51) obj);
                return;
            case 7:
                ((q5a) obj).v(0.0f);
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
                ((jua) obj).run();
                return;
            case 10:
                ((sf9) obj).run();
                return;
            case 11:
                efb efbVar = (efb) obj;
                if (dialogInterface == efbVar.y0) {
                    efbVar.y0 = null;
                    efbVar.U();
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
                    pm.x3(themeEditorView.j, themeEditorView.c, themeEditorView.i);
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
                zif zifVar = (zif) obj;
                zifVar.l = false;
                if (bjf.b != null && (weakReference = bjf.e) != null && weakReference.get() == zifVar) {
                    bjf.b.e = null;
                    return;
                }
                return;
            case 16:
                ((mtf) obj).x0.b();
                return;
            case 17:
                tof tofVar = (tof) obj;
                if (tofVar != null) {
                    tofVar.run();
                    return;
                }
                return;
            case 18:
                s8d s8dVar = (s8d) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new e3g(s8dVar));
                    return;
                }
                return;
            default:
                e3g e3gVar = (e3g) obj;
                EditTextBoldCursor editTextBoldCursor = e3gVar.L;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    pm.J3(e3gVar.L);
                    return;
                }
                return;
        }
    }
}
