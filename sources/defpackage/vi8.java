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
public final class vi8 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;

    public vi8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        ab9 ab9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                ((PhotoViewer) obj).Q1 = null;
                return;
            case 1:
                bu8 bu8Var = (bu8) obj;
                dc4 dc4Var = bu8Var.i2;
                if (dc4Var != null) {
                    dc4Var.setDialogVisible(false);
                }
                bu8Var.h2.setPaused(false);
                return;
            case 2:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                boolean g = privacyControlActivity.u0.g();
                ab9 ab9Var2 = privacyControlActivity.v0;
                if (!g) {
                    ab9Var2.L(86);
                    privacyControlActivity.w0.e.d();
                    return;
                }
                ab9Var2.J(0, false, false);
                return;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.s7;
                boolean g2 = profileActivity.r0.g();
                ab9 ab9Var3 = profileActivity.V;
                if (!g2) {
                    ab9Var3.L(86);
                    profileActivity.W.L(86);
                    sx8 sx8Var = profileActivity.a0;
                    if (sx8Var != null) {
                        px8 i = sx8.i(14, sx8Var.a);
                        if (i != null && (ab9Var = i.k) != null) {
                            ab9Var.start();
                        }
                    } else {
                        profileActivity.s.d();
                    }
                    pub pubVar = profileActivity.N2;
                    if (pubVar != null) {
                        pubVar.getImageView().d();
                        return;
                    }
                    return;
                }
                ab9Var3.J(0, false, false);
                profileActivity.W.J(0, false, false);
                return;
            case 4:
                bm.w1((s52) obj);
                return;
            case 5:
                ((pp9) obj).P0 = null;
                return;
            case 6:
                bm.w1((c5a) obj);
                return;
            case 7:
                ((jaa) obj).w(0.0f);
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
                ((hra) obj).run();
                return;
            case 10:
                ((zj9) obj).run();
                return;
            case 11:
                gmb gmbVar = (gmb) obj;
                if (dialogInterface == gmbVar.v0) {
                    gmbVar.v0 = null;
                    gmbVar.U();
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
                    bm.v3(themeEditorView.j, themeEditorView.c, themeEditorView.i);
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
                ((ouc) obj).u0.b();
                return;
            case 16:
                koc kocVar = (koc) obj;
                if (kocVar != null) {
                    kocVar.run();
                    return;
                }
                return;
            case 17:
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new j4d(user));
                    return;
                }
                return;
            default:
                j4d j4dVar = (j4d) obj;
                EditTextBoldCursor editTextBoldCursor = j4dVar.I;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    bm.H3(j4dVar.I);
                    return;
                }
                return;
        }
    }
}
