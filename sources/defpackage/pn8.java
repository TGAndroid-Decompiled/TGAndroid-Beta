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
public final class pn8 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;

    public pn8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        q49 q49Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                wn8 wn8Var = (wn8) obj;
                la4 la4Var = wn8Var.m2;
                if (la4Var != null) {
                    la4Var.setDialogVisible(false);
                }
                wn8Var.l2.setPaused(false);
                return;
            case 1:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                boolean g = privacyControlActivity.u0.g();
                q49 q49Var2 = privacyControlActivity.v0;
                if (!g) {
                    q49Var2.K(86);
                    privacyControlActivity.w0.e.d();
                    return;
                }
                q49Var2.I(0, false, false);
                return;
            case 2:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.e7;
                boolean g2 = profileActivity.r0.g();
                q49 q49Var3 = profileActivity.V;
                if (!g2) {
                    q49Var3.K(86);
                    profileActivity.W.K(86);
                    pr8 pr8Var = profileActivity.a0;
                    if (pr8Var != null) {
                        mr8 i = pr8.i(14, pr8Var.a);
                        if (i != null && (q49Var = i.k) != null) {
                            q49Var.start();
                        }
                    } else {
                        profileActivity.s.d();
                    }
                    tnb tnbVar = profileActivity.N2;
                    if (tnbVar != null) {
                        tnbVar.getImageView().d();
                        return;
                    }
                    return;
                }
                q49Var3.I(0, false, false);
                profileActivity.W.I(0, false, false);
                return;
            case 3:
                hm.t1((g52) obj);
                return;
            case 4:
                ((qj9) obj).P0 = null;
                return;
            case 5:
                hm.t1((cz9) obj);
                return;
            case 6:
                ((g4a) obj).w(0.0f);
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
                ((naa) obj).run();
                return;
            case 9:
                ((wd9) obj).run();
                return;
            case 10:
                lfb lfbVar = (lfb) obj;
                if (dialogInterface == lfbVar.v0) {
                    lfbVar.v0 = null;
                    lfbVar.U();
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
                    hm.s3(themeEditorView.j, themeEditorView.c, themeEditorView.i);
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
                ((pnc) obj).u0.b();
                return;
            case 15:
                l0c l0cVar = (l0c) obj;
                if (l0cVar != null) {
                    l0cVar.run();
                    return;
                }
                return;
            case 16:
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new jxc(user));
                    return;
                }
                return;
            default:
                jxc jxcVar = (jxc) obj;
                EditTextBoldCursor editTextBoldCursor = jxcVar.I;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    hm.E3(jxcVar.I);
                    return;
                }
                return;
        }
    }
}
