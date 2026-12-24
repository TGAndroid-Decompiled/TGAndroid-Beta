package defpackage;

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;
public final class dwa implements View.OnClickListener {
    public final byte a;
    public final jxa b;

    public dwa(jxa jxaVar, byte b) {
        this.a = b;
        this.b = jxaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        jxa jxaVar = this.b;
        switch (b) {
            case 0:
                jxaVar.L0(true);
                return;
            case 1:
                fl2 fl2Var = jxaVar.Y1;
                fl2Var.a(!fl2Var.a.q, true);
                jxaVar.R0();
                return;
            case 2:
                o8 o8Var = jxaVar.D2;
                if (o8Var != null && o8Var.isShowing()) {
                    jxaVar.D2.d(true);
                }
                jxaVar.L0(false);
                return;
            case 3:
                o8 o8Var2 = jxaVar.D2;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    jxaVar.D2.d(true);
                }
                jxaVar.L0(true);
                return;
            case 4:
                String[] strArr = jxaVar.i2;
                if (jxaVar.O1.m() == 0) {
                    if (jxaVar.h2 || strArr[0] != null) {
                        jxaVar.dismiss();
                        PhotoViewer.r0().C(true, false);
                        if (strArr[0] == null && jxaVar.f2) {
                            jxaVar.g2 = true;
                            Toast.makeText(jxaVar.getContext(), xo6.M0(2131748415, null), 0).show();
                            return;
                        }
                        jxaVar.getContext();
                        jxaVar.B0();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                String[] strArr2 = jxaVar.i2;
                if (jxaVar.O1.m() == 0) {
                    if (jxaVar.h2 || strArr2[0] != null) {
                        jxaVar.dismiss();
                        if (strArr2[0] == null && jxaVar.f2) {
                            jxaVar.g2 = true;
                            Toast.makeText(jxaVar.getContext(), xo6.M0(2131748415, null), 0).show();
                            return;
                        }
                        jxaVar.getContext();
                        jxaVar.B0();
                        return;
                    }
                    return;
                }
                return;
            default:
                String[] strArr3 = jxaVar.i2;
                if (jxaVar.O1.m() == 0) {
                    if (jxaVar.h2 || strArr3[0] != null) {
                        jxaVar.dismiss();
                        if (strArr3[0] == null && jxaVar.f2) {
                            jxaVar.g2 = true;
                            Toast.makeText(jxaVar.getContext(), xo6.M0(2131748415, null), 0).show();
                            return;
                        }
                        jxaVar.getContext();
                        jxaVar.B0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
