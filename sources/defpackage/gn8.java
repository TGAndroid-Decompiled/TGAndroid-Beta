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
public final class gn8 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;

    public gn8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        j49 j49Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                on8 on8Var = (on8) obj;
                r94 r94Var = on8Var.m2;
                if (r94Var != null) {
                    r94Var.setDialogVisible(false);
                }
                on8Var.l2.setPaused(false);
                return;
            case 1:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                boolean g = privacyControlActivity.u0.g();
                j49 j49Var2 = privacyControlActivity.v0;
                if (!g) {
                    j49Var2.K(86);
                    privacyControlActivity.w0.e.d();
                    return;
                }
                j49Var2.I(0, false, false);
                return;
            case 2:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.Z6;
                boolean g2 = profileActivity.r0.g();
                j49 j49Var3 = profileActivity.V;
                if (!g2) {
                    j49Var3.K(86);
                    profileActivity.W.K(86);
                    gr8 gr8Var = profileActivity.a0;
                    if (gr8Var != null) {
                        dr8 i = gr8.i(14, gr8Var.a);
                        if (i != null && (j49Var = i.k) != null) {
                            j49Var.start();
                        }
                    } else {
                        profileActivity.s.d();
                    }
                    hnb hnbVar = profileActivity.N2;
                    if (hnbVar != null) {
                        hnbVar.getImageView().d();
                        return;
                    }
                    return;
                }
                j49Var3.I(0, false, false);
                profileActivity.W.I(0, false, false);
                return;
            case 3:
                gl.u1((k42) obj);
                return;
            case 4:
                ((gj9) obj).P0 = null;
                return;
            case 5:
                gl.u1((ty9) obj);
                return;
            case 6:
                ((y3a) obj).w(0.0f);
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
                ((x9a) obj).run();
                return;
            case 9:
                ((ld9) obj).run();
                return;
            case 10:
                cfb cfbVar = (cfb) obj;
                if (dialogInterface == cfbVar.v0) {
                    cfbVar.v0 = null;
                    cfbVar.U();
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
            case 13:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                twoStepVerificationActivity.getNotificationCenter().k(54, new Object[0]);
                twoStepVerificationActivity.finishFragment();
                return;
            case 14:
                ((enc) obj).u0.b();
                return;
            case 15:
                l1c l1cVar = (l1c) obj;
                if (l1cVar != null) {
                    l1cVar.run();
                    return;
                }
                return;
            case 16:
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new zwc(user));
                    return;
                }
                return;
            default:
                zwc zwcVar = (zwc) obj;
                EditTextBoldCursor editTextBoldCursor = zwcVar.I;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    gl.F3(zwcVar.I);
                    return;
                }
                return;
        }
    }
}
