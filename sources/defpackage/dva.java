package defpackage;

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;
public final class dva implements View.OnClickListener {
    public final byte a;
    public final jwa b;

    public dva(jwa jwaVar, byte b) {
        this.a = b;
        this.b = jwaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        jwa jwaVar = this.b;
        switch (b) {
            case 0:
                jwaVar.L0(true);
                return;
            case 1:
                dl2 dl2Var = jwaVar.Y1;
                dl2Var.a(!dl2Var.a.q, true);
                jwaVar.R0();
                return;
            case 2:
                o8 o8Var = jwaVar.D2;
                if (o8Var != null && o8Var.isShowing()) {
                    jwaVar.D2.d(true);
                }
                jwaVar.L0(false);
                return;
            case 3:
                o8 o8Var2 = jwaVar.D2;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    jwaVar.D2.d(true);
                }
                jwaVar.L0(true);
                return;
            case 4:
                String[] strArr = jwaVar.i2;
                if (jwaVar.O1.m() == 0) {
                    if (jwaVar.h2 || strArr[0] != null) {
                        jwaVar.dismiss();
                        PhotoViewer.r0().C(true, false);
                        if (strArr[0] == null && jwaVar.f2) {
                            jwaVar.g2 = true;
                            Toast.makeText(jwaVar.getContext(), uo6.M0(2131748418, null), 0).show();
                            return;
                        }
                        jwaVar.getContext();
                        jwaVar.B0();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                String[] strArr2 = jwaVar.i2;
                if (jwaVar.O1.m() == 0) {
                    if (jwaVar.h2 || strArr2[0] != null) {
                        jwaVar.dismiss();
                        if (strArr2[0] == null && jwaVar.f2) {
                            jwaVar.g2 = true;
                            Toast.makeText(jwaVar.getContext(), uo6.M0(2131748418, null), 0).show();
                            return;
                        }
                        jwaVar.getContext();
                        jwaVar.B0();
                        return;
                    }
                    return;
                }
                return;
            default:
                String[] strArr3 = jwaVar.i2;
                if (jwaVar.O1.m() == 0) {
                    if (jwaVar.h2 || strArr3[0] != null) {
                        jwaVar.dismiss();
                        if (strArr3[0] == null && jwaVar.f2) {
                            jwaVar.g2 = true;
                            Toast.makeText(jwaVar.getContext(), uo6.M0(2131748418, null), 0).show();
                            return;
                        }
                        jwaVar.getContext();
                        jwaVar.B0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
