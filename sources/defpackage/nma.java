package defpackage;

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;
public final class nma implements View.OnClickListener {
    public final byte a;
    public final una b;

    public nma(una unaVar, byte b) {
        this.a = b;
        this.b = unaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        una unaVar = this.b;
        switch (b) {
            case 0:
                unaVar.K0(true);
                return;
            case 1:
                yi2 yi2Var = unaVar.V1;
                yi2Var.a(!yi2Var.a.q, true);
                unaVar.Q0();
                return;
            case 2:
                o8 o8Var = unaVar.A2;
                if (o8Var != null && o8Var.isShowing()) {
                    unaVar.A2.d(true);
                }
                unaVar.K0(false);
                return;
            case 3:
                o8 o8Var2 = unaVar.A2;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    unaVar.A2.d(true);
                }
                unaVar.K0(true);
                return;
            case 4:
                String[] strArr = unaVar.f2;
                if (unaVar.L1.m() == 0) {
                    if (unaVar.e2 || strArr[0] != null) {
                        unaVar.dismiss();
                        PhotoViewer.r0().A(true, false);
                        if (strArr[0] == null && unaVar.c2) {
                            unaVar.d2 = true;
                            Toast.makeText(unaVar.getContext(), ii6.M0(2131748497, null), 0).show();
                            return;
                        }
                        unaVar.getContext();
                        unaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                String[] strArr2 = unaVar.f2;
                if (unaVar.L1.m() == 0) {
                    if (unaVar.e2 || strArr2[0] != null) {
                        unaVar.dismiss();
                        if (strArr2[0] == null && unaVar.c2) {
                            unaVar.d2 = true;
                            Toast.makeText(unaVar.getContext(), ii6.M0(2131748497, null), 0).show();
                            return;
                        }
                        unaVar.getContext();
                        unaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            default:
                String[] strArr3 = unaVar.f2;
                if (unaVar.L1.m() == 0) {
                    if (unaVar.e2 || strArr3[0] != null) {
                        unaVar.dismiss();
                        if (strArr3[0] == null && unaVar.c2) {
                            unaVar.d2 = true;
                            Toast.makeText(unaVar.getContext(), ii6.M0(2131748497, null), 0).show();
                            return;
                        }
                        unaVar.getContext();
                        unaVar.A0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
