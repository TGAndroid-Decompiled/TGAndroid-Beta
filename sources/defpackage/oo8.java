package defpackage;

import android.content.DialogInterface;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ShareActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class oo8 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;

    public oo8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        p59 p59Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                wo8 wo8Var = (wo8) obj;
                t94 t94Var = wo8Var.m2;
                if (t94Var != null) {
                    t94Var.setDialogVisible(false);
                }
                wo8Var.l2.setPaused(false);
                return;
            case 1:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                boolean g = privacyControlActivity.u0.g();
                p59 p59Var2 = privacyControlActivity.v0;
                if (!g) {
                    p59Var2.K(86);
                    privacyControlActivity.w0.e.d();
                    return;
                }
                p59Var2.I(0, false, false);
                return;
            case 2:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.Z6;
                boolean g2 = profileActivity.r0.g();
                p59 p59Var3 = profileActivity.V;
                if (!g2) {
                    p59Var3.K(86);
                    profileActivity.W.K(86);
                    ps8 ps8Var = profileActivity.a0;
                    if (ps8Var != null) {
                        ms8 i = ps8.i(14, ps8Var.a);
                        if (i != null && (p59Var = i.k) != null) {
                            p59Var.start();
                        }
                    } else {
                        profileActivity.s.d();
                    }
                    pob pobVar = profileActivity.N2;
                    if (pobVar != null) {
                        pobVar.getImageView().d();
                        return;
                    }
                    return;
                }
                p59Var3.I(0, false, false);
                profileActivity.W.I(0, false, false);
                return;
            case 3:
                hl.u1((k42) obj);
                return;
            case 4:
                ((nk9) obj).P0 = null;
                return;
            case 5:
                hl.u1((a0a) obj);
                return;
            case 6:
                ((f5a) obj).w(0.0f);
                return;
            case 7:
                ShareActivity shareActivity = (ShareActivity) obj;
                int i2 = ShareActivity.b;
                if (!shareActivity.isFinishing()) {
                    shareActivity.finish();
                }
                shareActivity.a = null;
                return;
            case 8:
                ((yaa) obj).run();
                return;
            case 9:
                ((te9) obj).run();
                return;
            case 10:
                jgb jgbVar = (jgb) obj;
                if (dialogInterface == jgbVar.v0) {
                    jgbVar.v0 = null;
                    jgbVar.U();
                    return;
                }
                return;
            case 11:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                themeActivity.r = null;
                themeActivity.h = null;
                themeActivity.n = null;
                return;
            case 12:
                ThemeEditorView themeEditorView = ((s) obj).d;
                themeEditorView.n = null;
                if (themeEditorView.d != null) {
                    hl.t3(themeEditorView.j, themeEditorView.c, themeEditorView.i);
                    try {
                        themeEditorView.j.addView(themeEditorView.c, themeEditorView.i);
                        themeEditorView.e();
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 13:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                twoStepVerificationActivity.getNotificationCenter().k(54, new Object[0]);
                twoStepVerificationActivity.finishFragment();
                return;
            case 14:
                ((noc) obj).u0.b();
                return;
            case 15:
                y1c y1cVar = (y1c) obj;
                if (y1cVar != null) {
                    y1cVar.run();
                    return;
                }
                return;
            case 16:
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new kyc(user));
                    return;
                }
                return;
            default:
                kyc kycVar = (kyc) obj;
                EditTextBoldCursor editTextBoldCursor = kycVar.I;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    hl.F3(kycVar.I);
                    return;
                }
                return;
        }
    }
}
