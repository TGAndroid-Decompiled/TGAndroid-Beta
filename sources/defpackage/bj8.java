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
public final class bj8 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;

    public bj8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        gb9 gb9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                ((PhotoViewer) obj).Q1 = null;
                return;
            case 1:
                hu8 hu8Var = (hu8) obj;
                gc4 gc4Var = hu8Var.i2;
                if (gc4Var != null) {
                    gc4Var.setDialogVisible(false);
                }
                hu8Var.h2.setPaused(false);
                return;
            case 2:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                boolean g = privacyControlActivity.u0.g();
                gb9 gb9Var2 = privacyControlActivity.v0;
                if (!g) {
                    gb9Var2.L(86);
                    privacyControlActivity.w0.e.d();
                    return;
                }
                gb9Var2.J(0, false, false);
                return;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.s7;
                boolean g2 = profileActivity.r0.g();
                gb9 gb9Var3 = profileActivity.V;
                if (!g2) {
                    gb9Var3.L(86);
                    profileActivity.W.L(86);
                    yx8 yx8Var = profileActivity.a0;
                    if (yx8Var != null) {
                        vx8 i = yx8.i(14, yx8Var.a);
                        if (i != null && (gb9Var = i.k) != null) {
                            gb9Var.start();
                        }
                    } else {
                        profileActivity.s.d();
                    }
                    avb avbVar = profileActivity.N2;
                    if (avbVar != null) {
                        avbVar.getImageView().d();
                        return;
                    }
                    return;
                }
                gb9Var3.J(0, false, false);
                profileActivity.W.J(0, false, false);
                return;
            case 4:
                bm.w1((s52) obj);
                return;
            case 5:
                ((wp9) obj).P0 = null;
                return;
            case 6:
                bm.w1((i5a) obj);
                return;
            case 7:
                ((paa) obj).w(0.0f);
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
                ((dra) obj).run();
                return;
            case 10:
                ((fk9) obj).run();
                return;
            case 11:
                smb smbVar = (smb) obj;
                if (dialogInterface == smbVar.v0) {
                    smbVar.v0 = null;
                    smbVar.U();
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
                ((avc) obj).u0.b();
                return;
            case 16:
                tlc tlcVar = (tlc) obj;
                if (tlcVar != null) {
                    tlcVar.run();
                    return;
                }
                return;
            case 17:
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new x4d(user));
                    return;
                }
                return;
            default:
                x4d x4dVar = (x4d) obj;
                EditTextBoldCursor editTextBoldCursor = x4dVar.I;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    bm.H3(x4dVar.I);
                    return;
                }
                return;
        }
    }
}
