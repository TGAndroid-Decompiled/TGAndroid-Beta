package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewPropertyAnimator;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class hpc implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public hpc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        TLRPC.Chat chat;
        int i;
        float f;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yx1 yx1Var = ((xu1) obj).H;
                if (!yx1Var.getUserConfig().p() && ((chat = yx1Var.e) == null || !chat.autotranslation)) {
                    i = ((e) yx1Var).currentAccount;
                    SharedPreferences.Editor edit = pq7.v1(i).c4.edit();
                    edit.putInt("dialog_show_translate_count" + yx1Var.a(), 14).commit();
                    yx1Var.showDialog(new z19((e) yx1Var, 13, false));
                } else {
                    hqc hqcVar = yx1Var.getMessagesController().o4;
                    long a = yx1Var.a();
                    hqcVar.L(a, !hqcVar.B(a));
                }
                yx1Var.Nd(true);
                return;
            case 1:
                ((evc) obj).dismiss();
                return;
            case 2:
                m31.w((Activity) obj, "https://fragment.com/", false);
                return;
            case 3:
                ((gdd) obj).dismiss();
                return;
            case 4:
                ofd ofdVar = (ofd) obj;
                if (!ofdVar.y && ofdVar.r && !ofdVar.h.b()) {
                    ofdVar.h.setProgress(0.0f);
                    ofdVar.h.d();
                    return;
                }
                return;
            case 5:
                chd chdVar = (chd) obj;
                chdVar.b(!chdVar.H);
                return;
            case 6:
                ohd ohdVar = ((shd) obj).c;
                ohdVar.requestFocus();
                cn.I3(ohdVar);
                return;
            case 7:
                ((pcd) obj).run();
                return;
            default:
                fld fldVar = (fld) obj;
                jl2 jl2Var = fldVar.a;
                jl2Var.c(!jl2Var.b(), true);
                fldVar.c.setEnabled(fldVar.a.b());
                ViewPropertyAnimator animate = fldVar.c.animate();
                if (fldVar.a.b()) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                animate.alpha(f).start();
                return;
        }
    }
}
