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
public final class jf8 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;

    public jf8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        l79 l79Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                ((PhotoViewer) obj).Q1 = null;
                return;
            case 1:
                qq8 qq8Var = (qq8) obj;
                jb4 jb4Var = qq8Var.i2;
                if (jb4Var != null) {
                    jb4Var.setDialogVisible(false);
                }
                qq8Var.h2.setPaused(false);
                return;
            case 2:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                boolean g = privacyControlActivity.u0.g();
                l79 l79Var2 = privacyControlActivity.v0;
                if (!g) {
                    l79Var2.L(86);
                    privacyControlActivity.w0.e.d();
                    return;
                }
                l79Var2.J(0, false, false);
                return;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.a7;
                boolean g2 = profileActivity.r0.g();
                l79 l79Var3 = profileActivity.V;
                if (!g2) {
                    l79Var3.L(86);
                    profileActivity.W.L(86);
                    ku8 ku8Var = profileActivity.a0;
                    if (ku8Var != null) {
                        hu8 i = ku8.i(14, ku8Var.a);
                        if (i != null && (l79Var = i.k) != null) {
                            l79Var.start();
                        }
                    } else {
                        profileActivity.s.d();
                    }
                    qqb qqbVar = profileActivity.N2;
                    if (qqbVar != null) {
                        qqbVar.getImageView().d();
                        return;
                    }
                    return;
                }
                l79Var3.J(0, false, false);
                profileActivity.W.J(0, false, false);
                return;
            case 4:
                pl.v1((o52) obj);
                return;
            case 5:
                ((hm9) obj).P0 = null;
                return;
            case 6:
                pl.v1((u1a) obj);
                return;
            case 7:
                ((y6a) obj).w(0.0f);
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
                ((p2b) obj).run();
                return;
            case 10:
                ((ng9) obj).run();
                return;
            case 11:
                hib hibVar = (hib) obj;
                if (dialogInterface == hibVar.v0) {
                    hibVar.v0 = null;
                    hibVar.U();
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
                twoStepVerificationActivity.getNotificationCenter().k(54, new Object[0]);
                twoStepVerificationActivity.finishFragment();
                return;
            case 15:
                ((qqc) obj).u0.b();
                return;
            case 16:
                byb bybVar = (byb) obj;
                if (bybVar != null) {
                    bybVar.run();
                    return;
                }
                return;
            case 17:
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new k0d(user));
                    return;
                }
                return;
            default:
                k0d k0dVar = (k0d) obj;
                EditTextBoldCursor editTextBoldCursor = k0dVar.I;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    pl.G3(k0dVar.I);
                    return;
                }
                return;
        }
    }
}
