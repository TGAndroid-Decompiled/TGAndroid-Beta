package defpackage;

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;
public final class kka implements View.OnClickListener {
    public final byte a;
    public final qla b;

    public kka(qla qlaVar, byte b) {
        this.a = b;
        this.b = qlaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        qla qlaVar = this.b;
        switch (b) {
            case 0:
                qlaVar.K0(true);
                return;
            case 1:
                ii2 ii2Var = qlaVar.V1;
                ii2Var.a(!ii2Var.a.q, true);
                qlaVar.Q0();
                return;
            case 2:
                o8 o8Var = qlaVar.A2;
                if (o8Var != null && o8Var.isShowing()) {
                    qlaVar.A2.d(true);
                }
                qlaVar.K0(false);
                return;
            case 3:
                o8 o8Var2 = qlaVar.A2;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    qlaVar.A2.d(true);
                }
                qlaVar.K0(true);
                return;
            case 4:
                String[] strArr = qlaVar.f2;
                if (qlaVar.L1.m() == 0) {
                    if (qlaVar.e2 || strArr[0] != null) {
                        qlaVar.dismiss();
                        PhotoViewer.r0().B(true, false);
                        if (strArr[0] == null && qlaVar.c2) {
                            qlaVar.d2 = true;
                            Toast.makeText(qlaVar.getContext(), fg6.M0(2131748523, null), 0).show();
                            return;
                        }
                        qlaVar.getContext();
                        qlaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                String[] strArr2 = qlaVar.f2;
                if (qlaVar.L1.m() == 0) {
                    if (qlaVar.e2 || strArr2[0] != null) {
                        qlaVar.dismiss();
                        if (strArr2[0] == null && qlaVar.c2) {
                            qlaVar.d2 = true;
                            Toast.makeText(qlaVar.getContext(), fg6.M0(2131748523, null), 0).show();
                            return;
                        }
                        qlaVar.getContext();
                        qlaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            default:
                String[] strArr3 = qlaVar.f2;
                if (qlaVar.L1.m() == 0) {
                    if (qlaVar.e2 || strArr3[0] != null) {
                        qlaVar.dismiss();
                        if (strArr3[0] == null && qlaVar.c2) {
                            qlaVar.d2 = true;
                            Toast.makeText(qlaVar.getContext(), fg6.M0(2131748523, null), 0).show();
                            return;
                        }
                        qlaVar.getContext();
                        qlaVar.A0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
