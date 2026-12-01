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
public final class pe8 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;

    public pe8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        o69 o69Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                ((PhotoViewer) obj).Q1 = null;
                return;
            case 1:
                xp8 xp8Var = (xp8) obj;
                oa4 oa4Var = xp8Var.i2;
                if (oa4Var != null) {
                    oa4Var.setDialogVisible(false);
                }
                xp8Var.h2.setPaused(false);
                return;
            case 2:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                boolean g = privacyControlActivity.u0.g();
                o69 o69Var2 = privacyControlActivity.v0;
                if (!g) {
                    o69Var2.K(86);
                    privacyControlActivity.w0.e.d();
                    return;
                }
                o69Var2.I(0, false, false);
                return;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.Z6;
                boolean g2 = profileActivity.r0.g();
                o69 o69Var3 = profileActivity.V;
                if (!g2) {
                    o69Var3.K(86);
                    profileActivity.W.K(86);
                    pt8 pt8Var = profileActivity.a0;
                    if (pt8Var != null) {
                        mt8 i = pt8.i(14, pt8Var.a);
                        if (i != null && (o69Var = i.k) != null) {
                            o69Var.start();
                        }
                    } else {
                        profileActivity.s.d();
                    }
                    spb spbVar = profileActivity.N2;
                    if (spbVar != null) {
                        spbVar.getImageView().d();
                        return;
                    }
                    return;
                }
                o69Var3.I(0, false, false);
                profileActivity.W.I(0, false, false);
                return;
            case 4:
                gl.u1((a52) obj);
                return;
            case 5:
                ((nl9) obj).P0 = null;
                return;
            case 6:
                gl.u1((a1a) obj);
                return;
            case 7:
                ((e6a) obj).w(0.0f);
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
                ((yba) obj).run();
                return;
            case 10:
                ((tf9) obj).run();
                return;
            case 11:
                khb khbVar = (khb) obj;
                if (dialogInterface == khbVar.v0) {
                    khbVar.v0 = null;
                    khbVar.U();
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
                    gl.t3(themeEditorView.j, themeEditorView.c, themeEditorView.i);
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
                twoStepVerificationActivity.getNotificationCenter().k(54, new Object[0]);
                twoStepVerificationActivity.finishFragment();
                return;
            case 15:
                ((ppc) obj).u0.b();
                return;
            case 16:
                cxb cxbVar = (cxb) obj;
                if (cxbVar != null) {
                    cxbVar.run();
                    return;
                }
                return;
            case 17:
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new kzc(user));
                    return;
                }
                return;
            default:
                kzc kzcVar = (kzc) obj;
                EditTextBoldCursor editTextBoldCursor = kzcVar.I;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    gl.F3(kzcVar.I);
                    return;
                }
                return;
        }
    }
}
