package defpackage;

import android.content.DialogInterface;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.t;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ShareActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class fq8 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;

    public fq8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        vi9 vi9Var;
        WeakReference weakReference;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                ((PhotoViewer) obj).T1 = null;
                return;
            case 1:
                n19 n19Var = (n19) obj;
                vg4 vg4Var = n19Var.l2;
                if (vg4Var != null) {
                    vg4Var.setDialogVisible(false);
                }
                n19Var.k2.setPaused(false);
                return;
            case 2:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                boolean g = privacyControlActivity.x0.g();
                vi9 vi9Var2 = privacyControlActivity.y0;
                if (!g) {
                    vi9Var2.L(86);
                    privacyControlActivity.z0.e.d();
                    return;
                }
                vi9Var2.J(0, false, false);
                return;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                boolean g2 = profileActivity.u0.g();
                vi9 vi9Var3 = profileActivity.Y;
                if (!g2) {
                    vi9Var3.L(86);
                    profileActivity.Z.L(86);
                    g59 g59Var = profileActivity.d0;
                    if (g59Var != null) {
                        d59 i = g59.i(14, g59Var.a);
                        if (i != null && (vi9Var = i.k) != null) {
                            vi9Var.start();
                        }
                    } else {
                        profileActivity.s.d();
                    }
                    w3c w3cVar = profileActivity.Q2;
                    if (w3cVar != null) {
                        w3cVar.getImageView().d();
                        return;
                    }
                    return;
                }
                vi9Var3.J(0, false, false);
                profileActivity.Z.J(0, false, false);
                return;
            case 4:
                cn.x1((p72) obj);
                return;
            case 5:
                ((kx9) obj).S0 = null;
                return;
            case 6:
                cn.x1((oda) obj);
                return;
            case 7:
                ((xia) obj).v(0.0f);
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
                ((xab) obj).run();
                return;
            case 10:
                ((vr9) obj).run();
                return;
            case 11:
                nvb nvbVar = (nvb) obj;
                if (dialogInterface == nvbVar.y0) {
                    nvbVar.y0 = null;
                    nvbVar.U();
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
                ThemeEditorView themeEditorView = ((t) obj).d;
                themeEditorView.n = null;
                if (themeEditorView.d != null) {
                    cn.w3(themeEditorView.j, themeEditorView.c, themeEditorView.i);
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
                dwc dwcVar = (dwc) obj;
                dwcVar.l = false;
                if (fwc.b != null && (weakReference = fwc.e) != null && weakReference.get() == dwcVar) {
                    fwc.b.d = null;
                    return;
                }
                return;
            case 16:
                ((h6d) obj).x0.b();
                return;
            case 17:
                ulc ulcVar = (ulc) obj;
                if (ulcVar != null) {
                    ulcVar.run();
                    return;
                }
                return;
            case 18:
                TLRPC.User user = (TLRPC.User) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new kgd(user));
                    return;
                }
                return;
            default:
                kgd kgdVar = (kgd) obj;
                EditTextBoldCursor editTextBoldCursor = kgdVar.L;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    cn.I3(kgdVar.L);
                    return;
                }
                return;
        }
    }
}
