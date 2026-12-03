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
public final class if8 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;

    public if8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        k79 k79Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                ((PhotoViewer) obj).Q1 = null;
                return;
            case 1:
                pq8 pq8Var = (pq8) obj;
                ib4 ib4Var = pq8Var.i2;
                if (ib4Var != null) {
                    ib4Var.setDialogVisible(false);
                }
                pq8Var.h2.setPaused(false);
                return;
            case 2:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                boolean g = privacyControlActivity.u0.g();
                k79 k79Var2 = privacyControlActivity.v0;
                if (!g) {
                    k79Var2.L(86);
                    privacyControlActivity.w0.e.d();
                    return;
                }
                k79Var2.J(0, false, false);
                return;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.Z6;
                boolean g2 = profileActivity.r0.g();
                k79 k79Var3 = profileActivity.V;
                if (!g2) {
                    k79Var3.L(86);
                    profileActivity.W.L(86);
                    ju8 ju8Var = profileActivity.a0;
                    if (ju8Var != null) {
                        gu8 i = ju8.i(14, ju8Var.a);
                        if (i != null && (k79Var = i.k) != null) {
                            k79Var.start();
                        }
                    } else {
                        profileActivity.s.d();
                    }
                    pqb pqbVar = profileActivity.N2;
                    if (pqbVar != null) {
                        pqbVar.getImageView().d();
                        return;
                    }
                    return;
                }
                k79Var3.J(0, false, false);
                profileActivity.W.J(0, false, false);
                return;
            case 4:
                ol.u1((n52) obj);
                return;
            case 5:
                ((gm9) obj).P0 = null;
                return;
            case 6:
                ol.u1((t1a) obj);
                return;
            case 7:
                ((x6a) obj).w(0.0f);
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
                ((o2b) obj).run();
                return;
            case 10:
                ((mg9) obj).run();
                return;
            case 11:
                gib gibVar = (gib) obj;
                if (dialogInterface == gibVar.v0) {
                    gibVar.v0 = null;
                    gibVar.U();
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
                    ol.t3(themeEditorView.j, themeEditorView.c, themeEditorView.i);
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
                ((pqc) obj).u0.b();
                return;
            case 16:
                cyb cybVar = (cyb) obj;
                if (cybVar != null) {
                    cybVar.run();
                    return;
                }
                return;
            case 17:
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new j0d(user));
                    return;
                }
                return;
            default:
                j0d j0dVar = (j0d) obj;
                EditTextBoldCursor editTextBoldCursor = j0dVar.I;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    ol.F3(j0dVar.I);
                    return;
                }
                return;
        }
    }
}
