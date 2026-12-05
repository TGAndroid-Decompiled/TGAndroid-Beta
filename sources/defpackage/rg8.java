package defpackage;

import android.content.DialogInterface;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ShareActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class rg8 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;

    public rg8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        u89 u89Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                ((PhotoViewer) obj).Q1 = null;
                return;
            case 1:
                zr8 zr8Var = (zr8) obj;
                ib4 ib4Var = zr8Var.i2;
                if (ib4Var != null) {
                    ib4Var.setDialogVisible(false);
                }
                zr8Var.h2.setPaused(false);
                return;
            case 2:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                boolean g = privacyControlActivity.u0.g();
                u89 u89Var2 = privacyControlActivity.v0;
                if (!g) {
                    u89Var2.L(86);
                    privacyControlActivity.w0.e.d();
                    return;
                }
                u89Var2.J(0, false, false);
                return;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.a7;
                boolean g2 = profileActivity.r0.g();
                u89 u89Var3 = profileActivity.V;
                if (!g2) {
                    u89Var3.L(86);
                    profileActivity.W.L(86);
                    rv8 rv8Var = profileActivity.a0;
                    if (rv8Var != null) {
                        ov8 i = rv8.i(14, rv8Var.a);
                        if (i != null && (u89Var = i.k) != null) {
                            u89Var.start();
                        }
                    } else {
                        profileActivity.s.d();
                    }
                    dsb dsbVar = profileActivity.N2;
                    if (dsbVar != null) {
                        dsbVar.getImageView().d();
                        return;
                    }
                    return;
                }
                u89Var3.J(0, false, false);
                profileActivity.W.J(0, false, false);
                return;
            case 4:
                pl.v1((n52) obj);
                return;
            case 5:
                ((nn9) obj).P0 = null;
                return;
            case 6:
                pl.v1((a3a) obj);
                return;
            case 7:
                ((g8a) obj).w(0.0f);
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
                ((pza) obj).run();
                return;
            case 10:
                ((sh9) obj).run();
                return;
            case 11:
                ujb ujbVar = (ujb) obj;
                if (dialogInterface == ujbVar.v0) {
                    ujbVar.v0 = null;
                    ujbVar.U();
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
                ThemeEditorView themeEditorView = ((s) obj).d;
                themeEditorView.n = null;
                if (themeEditorView.d != null) {
                    pl.u3(themeEditorView.j, themeEditorView.c, themeEditorView.i);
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
                ((esc) obj).u0.b();
                return;
            case 16:
                nnc nncVar = (nnc) obj;
                if (nncVar != null) {
                    nncVar.run();
                    return;
                }
                return;
            case 17:
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new x1d(user));
                    return;
                }
                return;
            default:
                x1d x1dVar = (x1d) obj;
                EditTextBoldCursor editTextBoldCursor = x1dVar.I;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    pl.G3(x1dVar.I);
                    return;
                }
                return;
        }
    }
}
