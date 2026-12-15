package defpackage;

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;
public final class mma implements View.OnClickListener {
    public final byte a;
    public final tna b;

    public mma(tna tnaVar, byte b) {
        this.a = b;
        this.b = tnaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        tna tnaVar = this.b;
        switch (b) {
            case 0:
                tnaVar.K0(true);
                return;
            case 1:
                yi2 yi2Var = tnaVar.V1;
                yi2Var.a(!yi2Var.a.q, true);
                tnaVar.Q0();
                return;
            case 2:
                o8 o8Var = tnaVar.A2;
                if (o8Var != null && o8Var.isShowing()) {
                    tnaVar.A2.d(true);
                }
                tnaVar.K0(false);
                return;
            case 3:
                o8 o8Var2 = tnaVar.A2;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    tnaVar.A2.d(true);
                }
                tnaVar.K0(true);
                return;
            case 4:
                String[] strArr = tnaVar.f2;
                if (tnaVar.L1.m() == 0) {
                    if (tnaVar.e2 || strArr[0] != null) {
                        tnaVar.dismiss();
                        PhotoViewer.r0().A(true, false);
                        if (strArr[0] == null && tnaVar.c2) {
                            tnaVar.d2 = true;
                            Toast.makeText(tnaVar.getContext(), hi6.M0(2131748497, null), 0).show();
                            return;
                        }
                        tnaVar.getContext();
                        tnaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                String[] strArr2 = tnaVar.f2;
                if (tnaVar.L1.m() == 0) {
                    if (tnaVar.e2 || strArr2[0] != null) {
                        tnaVar.dismiss();
                        if (strArr2[0] == null && tnaVar.c2) {
                            tnaVar.d2 = true;
                            Toast.makeText(tnaVar.getContext(), hi6.M0(2131748497, null), 0).show();
                            return;
                        }
                        tnaVar.getContext();
                        tnaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            default:
                String[] strArr3 = tnaVar.f2;
                if (tnaVar.L1.m() == 0) {
                    if (tnaVar.e2 || strArr3[0] != null) {
                        tnaVar.dismiss();
                        if (strArr3[0] == null && tnaVar.c2) {
                            tnaVar.d2 = true;
                            Toast.makeText(tnaVar.getContext(), hi6.M0(2131748497, null), 0).show();
                            return;
                        }
                        tnaVar.getContext();
                        tnaVar.A0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
