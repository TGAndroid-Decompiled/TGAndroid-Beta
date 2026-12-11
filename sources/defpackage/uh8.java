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
public final class uh8 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;

    public uh8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        z99 z99Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                ((PhotoViewer) obj).Q1 = null;
                return;
            case 1:
                bt8 bt8Var = (bt8) obj;
                pb4 pb4Var = bt8Var.i2;
                if (pb4Var != null) {
                    pb4Var.setDialogVisible(false);
                }
                bt8Var.h2.setPaused(false);
                return;
            case 2:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                boolean g = privacyControlActivity.u0.g();
                z99 z99Var2 = privacyControlActivity.v0;
                if (!g) {
                    z99Var2.L(86);
                    privacyControlActivity.w0.e.d();
                    return;
                }
                z99Var2.J(0, false, false);
                return;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.s7;
                boolean g2 = profileActivity.r0.g();
                z99 z99Var3 = profileActivity.V;
                if (!g2) {
                    z99Var3.L(86);
                    profileActivity.W.L(86);
                    sw8 sw8Var = profileActivity.a0;
                    if (sw8Var != null) {
                        pw8 i = sw8.i(14, sw8Var.a);
                        if (i != null && (z99Var = i.k) != null) {
                            z99Var.start();
                        }
                    } else {
                        profileActivity.s.d();
                    }
                    btb btbVar = profileActivity.N2;
                    if (btbVar != null) {
                        btbVar.getImageView().d();
                        return;
                    }
                    return;
                }
                z99Var3.J(0, false, false);
                profileActivity.W.J(0, false, false);
                return;
            case 4:
                am.w1((s52) obj);
                return;
            case 5:
                ((ko9) obj).P0 = null;
                return;
            case 6:
                am.w1((x3a) obj);
                return;
            case 7:
                ((e9a) obj).w(0.0f);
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
                ((zpa) obj).run();
                return;
            case 10:
                ((xi9) obj).run();
                return;
            case 11:
                ukb ukbVar = (ukb) obj;
                if (dialogInterface == ukbVar.v0) {
                    ukbVar.v0 = null;
                    ukbVar.U();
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
                    am.v3(themeEditorView.j, themeEditorView.c, themeEditorView.i);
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
                ((vsc) obj).u0.b();
                return;
            case 16:
                jnc jncVar = (jnc) obj;
                if (jncVar != null) {
                    jncVar.run();
                    return;
                }
                return;
            case 17:
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new p2d(user));
                    return;
                }
                return;
            default:
                p2d p2dVar = (p2d) obj;
                EditTextBoldCursor editTextBoldCursor = p2dVar.I;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    am.H3(p2dVar.I);
                    return;
                }
                return;
        }
    }
}
