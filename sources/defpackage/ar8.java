package defpackage;

import android.content.DialogInterface;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;
import org.telegram.tgnet.TLRPC;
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
public final class ar8 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;

    public ar8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        qj9 qj9Var;
        WeakReference weakReference;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                ((PhotoViewer) obj).T1 = null;
                return;
            case 1:
                j29 j29Var = (j29) obj;
                qg4 qg4Var = j29Var.l2;
                if (qg4Var != null) {
                    qg4Var.setDialogVisible(false);
                }
                j29Var.k2.setPaused(false);
                return;
            case 2:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                boolean g = privacyControlActivity.x0.g();
                qj9 qj9Var2 = privacyControlActivity.y0;
                if (!g) {
                    qj9Var2.L(86);
                    privacyControlActivity.z0.e.d();
                    return;
                }
                qj9Var2.J(0, false, false);
                return;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                boolean g2 = profileActivity.u0.g();
                qj9 qj9Var3 = profileActivity.Y;
                if (!g2) {
                    qj9Var3.L(86);
                    profileActivity.Z.L(86);
                    a69 a69Var = profileActivity.d0;
                    if (a69Var != null) {
                        x59 i = a69.i(14, a69Var.a);
                        if (i != null && (qj9Var = i.k) != null) {
                            qj9Var.start();
                        }
                    } else {
                        profileActivity.s.d();
                    }
                    hod hodVar = profileActivity.Q2;
                    if (hodVar != null) {
                        hodVar.getImageView().d();
                        return;
                    }
                    return;
                }
                qj9Var3.J(0, false, false);
                profileActivity.Z.J(0, false, false);
                return;
            case 4:
                an.x1((k72) obj);
                return;
            case 5:
                ((ey9) obj).S0 = null;
                return;
            case 6:
                an.x1((gea) obj);
                return;
            case 7:
                ((pja) obj).v(0.0f);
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
                ((jbb) obj).run();
                return;
            case 10:
                ((ps9) obj).run();
                return;
            case 11:
                ewb ewbVar = (ewb) obj;
                if (dialogInterface == ewbVar.y0) {
                    ewbVar.y0 = null;
                    ewbVar.U();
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
                    an.x3(themeEditorView.j, themeEditorView.c, themeEditorView.i);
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
                rge rgeVar = (rge) obj;
                rgeVar.l = false;
                if (tge.b != null && (weakReference = tge.e) != null && weakReference.get() == rgeVar) {
                    tge.b.d = null;
                    return;
                }
                return;
            case 16:
                ((yqe) obj).x0.b();
                return;
            case 17:
                g8e g8eVar = (g8e) obj;
                if (g8eVar != null) {
                    g8eVar.run();
                    return;
                }
                return;
            case 18:
                TLRPC.User user = (TLRPC.User) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new c1f(user));
                    return;
                }
                return;
            default:
                c1f c1fVar = (c1f) obj;
                EditTextBoldCursor editTextBoldCursor = c1fVar.L;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    an.J3(c1fVar.L);
                    return;
                }
                return;
        }
    }
}
