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
public final class fr8 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;

    public fr8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        vj9 vj9Var;
        WeakReference weakReference;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                ((PhotoViewer) obj).T1 = null;
                return;
            case 1:
                n29 n29Var = (n29) obj;
                xg4 xg4Var = n29Var.l2;
                if (xg4Var != null) {
                    xg4Var.setDialogVisible(false);
                }
                n29Var.k2.setPaused(false);
                return;
            case 2:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                boolean g = privacyControlActivity.x0.g();
                vj9 vj9Var2 = privacyControlActivity.y0;
                if (!g) {
                    vj9Var2.L(86);
                    privacyControlActivity.z0.e.d();
                    return;
                }
                vj9Var2.J(0, false, false);
                return;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                boolean g2 = profileActivity.u0.g();
                vj9 vj9Var3 = profileActivity.Y;
                if (!g2) {
                    vj9Var3.L(86);
                    profileActivity.Z.L(86);
                    f69 f69Var = profileActivity.d0;
                    if (f69Var != null) {
                        c69 i = f69.i(14, f69Var.a);
                        if (i != null && (vj9Var = i.k) != null) {
                            vj9Var.start();
                        }
                    } else {
                        profileActivity.s.d();
                    }
                    c5c c5cVar = profileActivity.Q2;
                    if (c5cVar != null) {
                        c5cVar.getImageView().d();
                        return;
                    }
                    return;
                }
                vj9Var3.J(0, false, false);
                profileActivity.Z.J(0, false, false);
                return;
            case 4:
                cn.x1((r72) obj);
                return;
            case 5:
                ((ly9) obj).S0 = null;
                return;
            case 6:
                cn.x1((oea) obj);
                return;
            case 7:
                ((xja) obj).v(0.0f);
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
                ((abb) obj).run();
                return;
            case 10:
                ((vs9) obj).run();
                return;
            case 11:
                lwb lwbVar = (lwb) obj;
                if (dialogInterface == lwbVar.y0) {
                    lwbVar.y0 = null;
                    lwbVar.U();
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
                lxc lxcVar = (lxc) obj;
                lxcVar.l = false;
                if (nxc.b != null && (weakReference = nxc.e) != null && weakReference.get() == lxcVar) {
                    nxc.b.d = null;
                    return;
                }
                return;
            case 16:
                ((r7d) obj).x0.b();
                return;
            case 17:
                bpc bpcVar = (bpc) obj;
                if (bpcVar != null) {
                    bpcVar.run();
                    return;
                }
                return;
            case 18:
                TLRPC.User user = (TLRPC.User) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new thd(user));
                    return;
                }
                return;
            default:
                thd thdVar = (thd) obj;
                EditTextBoldCursor editTextBoldCursor = thdVar.L;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    cn.I3(thdVar.L);
                    return;
                }
                return;
        }
    }
}
