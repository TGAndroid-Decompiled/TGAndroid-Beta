package defpackage;

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;
public final class noa implements View.OnClickListener {
    public final byte a;
    public final tpa b;

    public noa(tpa tpaVar, byte b) {
        this.a = b;
        this.b = tpaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        tpa tpaVar = this.b;
        switch (b) {
            case 0:
                tpaVar.L0(true);
                return;
            case 1:
                yi2 yi2Var = tpaVar.V1;
                yi2Var.a(!yi2Var.a.q, true);
                tpaVar.R0();
                return;
            case 2:
                o8 o8Var = tpaVar.A2;
                if (o8Var != null && o8Var.isShowing()) {
                    tpaVar.A2.d(true);
                }
                tpaVar.L0(false);
                return;
            case 3:
                o8 o8Var2 = tpaVar.A2;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    tpaVar.A2.d(true);
                }
                tpaVar.L0(true);
                return;
            case 4:
                String[] strArr = tpaVar.f2;
                if (tpaVar.L1.m() == 0) {
                    if (tpaVar.e2 || strArr[0] != null) {
                        tpaVar.dismiss();
                        PhotoViewer.s0().C(true, false);
                        if (strArr[0] == null && tpaVar.c2) {
                            tpaVar.d2 = true;
                            Toast.makeText(tpaVar.getContext(), wi6.M0(2131748448, null), 0).show();
                            return;
                        }
                        tpaVar.getContext();
                        tpaVar.B0();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                String[] strArr2 = tpaVar.f2;
                if (tpaVar.L1.m() == 0) {
                    if (tpaVar.e2 || strArr2[0] != null) {
                        tpaVar.dismiss();
                        if (strArr2[0] == null && tpaVar.c2) {
                            tpaVar.d2 = true;
                            Toast.makeText(tpaVar.getContext(), wi6.M0(2131748448, null), 0).show();
                            return;
                        }
                        tpaVar.getContext();
                        tpaVar.B0();
                        return;
                    }
                    return;
                }
                return;
            default:
                String[] strArr3 = tpaVar.f2;
                if (tpaVar.L1.m() == 0) {
                    if (tpaVar.e2 || strArr3[0] != null) {
                        tpaVar.dismiss();
                        if (strArr3[0] == null && tpaVar.c2) {
                            tpaVar.d2 = true;
                            Toast.makeText(tpaVar.getContext(), wi6.M0(2131748448, null), 0).show();
                            return;
                        }
                        tpaVar.getContext();
                        tpaVar.B0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
