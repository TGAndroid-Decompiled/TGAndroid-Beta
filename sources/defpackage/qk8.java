package defpackage;

import android.content.DialogInterface;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;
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
public final class qk8 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;

    public qk8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        cd9 cd9Var;
        WeakReference weakReference;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                ((PhotoViewer) obj).Q1 = null;
                return;
            case 1:
                yv8 yv8Var = (yv8) obj;
                dc4 dc4Var = yv8Var.i2;
                if (dc4Var != null) {
                    dc4Var.setDialogVisible(false);
                }
                yv8Var.h2.setPaused(false);
                return;
            case 2:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                boolean g = privacyControlActivity.u0.g();
                cd9 cd9Var2 = privacyControlActivity.v0;
                if (!g) {
                    cd9Var2.L(86);
                    privacyControlActivity.w0.e.d();
                    return;
                }
                cd9Var2.J(0, false, false);
                return;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.g7;
                boolean g2 = profileActivity.r0.g();
                cd9 cd9Var3 = profileActivity.V;
                if (!g2) {
                    cd9Var3.L(86);
                    profileActivity.W.L(86);
                    nz8 nz8Var = profileActivity.a0;
                    if (nz8Var != null) {
                        kz8 i = nz8.i(14, nz8Var.a);
                        if (i != null && (cd9Var = i.k) != null) {
                            cd9Var.start();
                        }
                    } else {
                        profileActivity.s.d();
                    }
                    gxb gxbVar = profileActivity.N2;
                    if (gxbVar != null) {
                        gxbVar.getImageView().d();
                        return;
                    }
                    return;
                }
                cd9Var3.J(0, false, false);
                profileActivity.W.J(0, false, false);
                return;
            case 4:
                bm.x1((m52) obj);
                return;
            case 5:
                ((sr9) obj).P0 = null;
                return;
            case 6:
                bm.x1((e7a) obj);
                return;
            case 7:
                ((jca) obj).v(0.0f);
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
                ((c7b) obj).run();
                return;
            case 10:
                ((bm9) obj).run();
                return;
            case 11:
                qob qobVar = (qob) obj;
                if (dialogInterface == qobVar.v0) {
                    qobVar.v0 = null;
                    qobVar.U();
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
                    bm.w3(themeEditorView.j, themeEditorView.c, themeEditorView.i);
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
                cpc cpcVar = (cpc) obj;
                cpcVar.l = false;
                if (epc.b != null && (weakReference = epc.e) != null && weakReference.get() == cpcVar) {
                    epc.b.d = null;
                    return;
                }
                return;
            case 16:
                ((hyc) obj).u0.b();
                return;
            case 17:
                hsc hscVar = (hsc) obj;
                if (hscVar != null) {
                    hscVar.run();
                    return;
                }
                return;
            case 18:
                TLRPC.User user = (TLRPC.User) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new e8d(user));
                    return;
                }
                return;
            default:
                e8d e8dVar = (e8d) obj;
                EditTextBoldCursor editTextBoldCursor = e8dVar.I;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    bm.I3(e8dVar.I);
                    return;
                }
                return;
        }
    }
}
